
package com.supercars.service;

import com.supercars.entity.Car;
import com.supercars.repository.CarRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarService {

    private final CarRepository carRepository;

    // Constructor injection
    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    // Get all cars
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    // Get a car by ID
    public Optional<Car> getCarById(Long id) {
        return carRepository.findById(id);
    }

    // Add or update a car
    public Car saveCar(Car car) {
        return carRepository.save(car);
    }

    // Delete a car
    public void deleteCar(Long id) {
        carRepository.deleteById(id);
    }
}
