package com.cfs.BookMyShow.service;

import com.cfs.BookMyShow.entity.Screen;
import com.cfs.BookMyShow.repository.ScreenRepository;
import com.cfs.BookMyShow.exception.ResourceNotFoundException;
import com.cfs.BookMyShow.exception.InvalidRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScreenService {
    private final ScreenRepository screenRepository;
    private final TheaterService theaterService;
    public Screen addScreen(Screen screen){
        if(screen.getId() != null){
            
            throw new InvalidRequestException("New screen cannot have an ID"); 
        }
       return screenRepository.save(screen);
    }
    public List<Screen> getAllScreen(){
       return screenRepository.findAll();
    }
    public Screen getScreenById(Long Id){
       return screenRepository.findById(Id).orElseThrow(()-> new ResourceNotFoundException("screen not found by id "+Id)); 
    }
    public List<Screen> getScreenByTheaterId(Long theaterid){
       return screenRepository.findByTheaterId(theaterid);
    }


}
