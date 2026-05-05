package com.thuan.cinema.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Seat Entity - Represents a cinema seat
 */
@Entity
@Table(name = "seats")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seat {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "cinema_id")
    private Long cinemaId;
    
    @Column(nullable = false)
    private String row;
    
    @Column(nullable = false)
    private Integer number;
    
    @Column
    private String type;  // VIP, Standard, etc.
    
    @Column
    private String status;  // Available, Booked, etc.
}
