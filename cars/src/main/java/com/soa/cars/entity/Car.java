package com.soa.cars.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    protected Long id;

    @Column(nullable = false)
    protected String make;

    @Column(nullable = false)
    protected String model;

    @Column(nullable = false)
    protected Integer year;

    @Column(nullable = false)
    protected Integer price;


    @Column(nullable = false)
    protected String status;



}
