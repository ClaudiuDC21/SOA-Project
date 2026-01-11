package com.soa.cars.service;

import com.soa.cars.dto.CarDataDto;
import com.soa.cars.entity.Car;
import com.soa.cars.repo.ApplicationCarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationCarDetailsService {

    @Autowired
    protected ApplicationCarRepository carRepository;

    public List<Car> getAllCars() {
        return carRepository.findAll(); // Fetch all cars
    }

    public void addCar(CarDataDto carDataDto) {
        Car car = Car.builder()
                .make(carDataDto.getMake())
                .model(carDataDto.getModel())
                .year(carDataDto.getYear())
                .price(carDataDto.getPrice())
                .status(carDataDto.getStatus())
                .build();
        carRepository.save(car);
    }
}
