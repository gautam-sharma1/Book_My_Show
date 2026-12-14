package com.cfs.BookMyShow.entity;

import com.cfs.BookMyShow.enums.SeatType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "seats") 
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder 
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String seatNumber; 
    @Column(name = "seat_row")
    private String row;
    @Column(name = "seat_col")
    private String col;

    @Enumerated(EnumType.STRING)
    private SeatType seatType;
   @ManyToOne
   @JoinColumn(name="screen_id",nullable = false)
    private Screen screen;

}
