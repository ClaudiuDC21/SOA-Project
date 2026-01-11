package com.soa.cars.controller;

import com.soa.cars.dto.CarDataDto;
import com.soa.cars.entity.Car;
import com.soa.cars.service.ApplicationCarDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CarController {

    @Autowired
    private ApplicationCarDetailsService carDetailsService;

    @GetMapping("/cars")
    public ResponseEntity<?> displayCars() {
        List<Car> cars = carDetailsService.getAllCars();

        if (cars.isEmpty()) {
            return ResponseEntity.noContent().build(); // Return 204 if no cars available
        }

        return ResponseEntity.ok(cars); // Return the list of cars with HTTP 200
    }

    @PostMapping("/cars")
    public ResponseEntity<String> addCar(@RequestBody CarDataDto carDataDto) {
        carDetailsService.addCar(carDataDto);
        return ResponseEntity.ok("Car successfully added");
    }

}
