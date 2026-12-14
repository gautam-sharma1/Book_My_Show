package com.cfs.BookMyShow.repository;

import com.cfs.BookMyShow.entity.Booking;
import com.cfs.BookMyShow.entity.City;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface  BookingRepository extends JpaRepository<Booking,Long> {
List<Booking> findByUserId (Long userId);
 List<Booking> findByShowId(Long showId);
 
 @Query("SELECT s.id from Booking b JOIN b.seats s WHERE b.show.id=:showId AND b.status='CONFIRMED'") 
 
 List<Long> findBookedSeatIdsByShowId (@Param("showId") Long showId);
}

