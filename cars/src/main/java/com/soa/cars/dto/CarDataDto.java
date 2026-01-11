package com.soa.cars.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarDataDto {
    protected String make;
    protected String model;
    protected Integer year;
    protected Integer price;
    protected String status;


}
