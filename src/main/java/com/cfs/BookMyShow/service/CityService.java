package com.cfs.BookMyShow.service;

import com.cfs.BookMyShow.dto.CityRequest;
import com.cfs.BookMyShow.entity.City;
import com.cfs.BookMyShow.repository.CityRepository;
import com.cfs.BookMyShow.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CityService { 
    private final CityRepository cityRepository;

    public City addCity(CityRequest cityRequest){
        City city = City.builder() 
                .name(cityRequest.getName())
                .state(cityRequest.getState())
                .build();
       
        return cityRepository.save(city);
    }
     public List<CityRequest> getAllCities(){
         List<City> cities = cityRepository.findAll();
         List<CityRequest> responseList = new ArrayList<>();
         for(City city:cities){
    CityRequest cityRequest = new CityRequest();
    cityRequest.setName(city.getName());
    cityRequest.setState(city.getState());
    responseList.add(cityRequest);

         }
         return responseList;
     }

    public City getCityById(Long id){
        City city = cityRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("city not found by id"+id)); 
        return city;
     }

}
