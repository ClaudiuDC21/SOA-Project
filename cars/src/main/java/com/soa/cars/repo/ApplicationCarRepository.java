package com.soa.cars.repo;

import com.soa.cars.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationCarRepository extends JpaRepository<Car, Long> {

}
