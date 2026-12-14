package com.cfs.BookMyShow.service;

import com.cfs.BookMyShow.dto.BookingRequest;
import com.cfs.BookMyShow.entity.Booking;
import com.cfs.BookMyShow.entity.Seat;
import com.cfs.BookMyShow.entity.Show;
import com.cfs.BookMyShow.entity.User;
import com.cfs.BookMyShow.enums.BookingStatus;
import com.cfs.BookMyShow.repository.BookingRepository;
import com.cfs.BookMyShow.repository.ScreenRepository;
import com.cfs.BookMyShow.repository.SeatRepository;
import com.cfs.BookMyShow.exception.ResourceNotFoundException;
import com.cfs.BookMyShow.exception.SeatAlreadyBookedException;
import com.cfs.BookMyShow.exception.InvalidRequestException;
import lombok.RequiredArgsConstructor;
import com.cfs.BookMyShow.enums.Role;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;
    private final SeatRepository seatRepository;
    private final UserService userService;
    private final ShowService showService;

 
    @Transactional
    public Booking createBooking(BookingRequest bookingRequest){

        User user = getLoggedInUser();
        Show show = showService.getShowByIdForUpdate(bookingRequest.getShowId()); 
        List<Long> alreadyBookedseat = bookingRepository.findBookedSeatIdsByShowId(show.getId());

 for(Long seatId:bookingRequest.getSeatIds()){
    if(alreadyBookedseat.contains(seatId)){
        throw new SeatAlreadyBookedException("Seat with Id"+seatId+ "is already booked"); 
    }

 }
 List<Seat> seats = seatRepository.findAllById(bookingRequest.getSeatIds());
        if(seats.size()!= bookingRequest.getSeatIds().size()){
            throw new InvalidRequestException("some seatsare Invalid"); 
        }
        double totalPrice = seats.size()*show.getTicketPrice();
        Booking booking = Booking.builder()
                .user(user)
                .show(show)
                .seats(seats)
                .totalPrice(totalPrice)
                .status(BookingStatus.CONFIRMED)
                .build();
        return bookingRepository.save(booking);
}

public Booking getBookingById(Long bookingId){
 Booking booking = bookingRepository.findById(bookingId).orElseThrow(()-> new ResourceNotFoundException("booking id not found by id "+bookingId)); 
 checkOwnership(booking, getLoggedInUser());
 return booking;
}

private Booking findBookingOrThrow(Long bookingId){
 return bookingRepository.findById(bookingId).orElseThrow(()-> new ResourceNotFoundException("booking id not found by id "+bookingId)); 
}

@Transactional
public Booking CancelBooking(Long BookingId){
    Booking booking = findBookingOrThrow(BookingId);
    checkOwnership(booking, getLoggedInUser());
    if(booking.getStatus() == BookingStatus.CANCELLED){
        throw new InvalidRequestException("This booking is already cancelled"); 
    }
    booking.setStatus(BookingStatus.CANCELLED);
return bookingRepository.save(booking);
}
public List<Seat> getAvailableSeatsbyShowId(Long showId){
    Show show = showService.getShowById(showId);
    List<Seat> allSeats = seatRepository.findByScreenId(show.getScreen().getId());
  List <Long> bookingSeatIds=  bookingRepository.findBookedSeatIdsByShowId(showId);
return allSeats.stream().filter(seat -> !bookingSeatIds.contains(seat.getId())).toList();
}
    private User getLoggedInUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication == null || !authentication.isAuthenticated()){
            throw new RuntimeException("You must be logged in to do this");
        }
        return userService.getUserByEmail(authentication.getName());
    }

    private void checkOwnership(Booking booking, User currentUser){
        boolean isOwner = booking.getUser().getId().equals(currentUser.getId());
        boolean isAdmin = currentUser.getRole() == Role.ADMIN;
        if(!isOwner && !isAdmin){
            throw new AccessDeniedException("This booking does not belong to you");
        }
    }
    public List<Booking> getMyBookings(){
        User user = getLoggedInUser();
        return bookingRepository.findByUserId(user.getId());
    }
}
