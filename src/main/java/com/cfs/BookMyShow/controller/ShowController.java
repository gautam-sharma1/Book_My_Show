package com.cfs.BookMyShow.controller;

import jakarta.validation.Valid;
import com.cfs.BookMyShow.dto.ShowRequest;
import com.cfs.BookMyShow.entity.Show;
import com.cfs.BookMyShow.repository.ShowRepository;
import com.cfs.BookMyShow.service.ShowService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/shows")
@RequiredArgsConstructor
public class ShowController {
private final ShowService showService;

@PostMapping("/show")
public ResponseEntity<Show> addShow(@Valid @RequestBody ShowRequest show){
    return ResponseEntity.ok(showService.addShow(show));
}

@GetMapping
    public ResponseEntity<List<Show>> getAllShows(){
    return ResponseEntity.ok(showService.getAllShow());

}
@GetMapping("/movie/{MovieId}")
   public ResponseEntity<List<Show>> getShowByMovieId(@PathVariable Long MovieId){
    return ResponseEntity.ok(showService.getShowByMovieId(MovieId));
    }
    @GetMapping("/movie/{movieId}/date")
    public ResponseEntity<List<Show>> getShowByMovieIdAndDate(@PathVariable Long movieId ,@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date){
      return ResponseEntity.ok(showService.getShowByMovieIdAndDate(movieId,date));
    }
    @GetMapping("/screen/{screenId}")
   public ResponseEntity<List<Show>> getShowByScreenId(@PathVariable Long screenId){
 return ResponseEntity.ok(showService.getShowByScreenId(screenId));
    }

@GetMapping("/screen/{ScreenId}/date")
    public ResponseEntity<List<Show>> findByScreenIdAndShowDate(@PathVariable Long ScreenId,@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date ){
            return ResponseEntity.ok(showService.findByScreenIdAndShowDate(ScreenId,date));
    }
}

