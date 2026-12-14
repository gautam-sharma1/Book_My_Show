package com.cfs.BookMyShow.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "shows") 
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder 
public class Show { 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate showDate;

    @Column(nullable = false)
    private LocalTime startTime;

    private LocalTime endTime;

    private Double ticketPrice;

    @ManyToOne 
    @JoinColumn(name ="movie_id", nullable = false)
    private Movie movie;

    @ManyToOne 
    @JoinColumn(name ="screen_id", nullable = false)
    private Screen screen;

}
