package com.cfs.BookMyShow.service;

import com.cfs.BookMyShow.dto.TheaterRequest;
import com.cfs.BookMyShow.entity.City;
import com.cfs.BookMyShow.entity.Theater;
import com.cfs.BookMyShow.repository.TheaterRepository;
import com.cfs.BookMyShow.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class TheaterService {
    private final TheaterRepository theaterRepository;
    private final CityService cityservice;
    public Theater addTheater(TheaterRequest request){
          City   city = cityservice.getCityById(request.getCityId());

        Theater theater = Theater.builder()
                .name(request.getName())
                .address(request.getAddress())
                .city(city)
                .build();
        return theaterRepository.save(theater);
    }
    public List<Theater> getAllTheater(){
      return  theaterRepository.findAll();
    }
    public Theater gettheaterByid(Long id){
        
        return theaterRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("theater not found by id"+id)); 
    }

    public List<Theater> getTheaterByCity(Long cityid){
              return theaterRepository.findByCityId(cityid);

    }

}
