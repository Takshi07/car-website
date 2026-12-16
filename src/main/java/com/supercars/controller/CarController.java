package com.supercars.controller;

import com.supercars.entity.Car;
import com.supercars.service.CarService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping
    public List<Car> getAllCars() {
        return carService.getAllCars();
    }

    @GetMapping("/{id}")
    public Car getCarById(@PathVariable Long id) {
        return carService.getCarById(id).orElse(null);
    }

    @PostMapping
    public Car addCar(@RequestBody Car car) {
        return carService.saveCar(car);
    }

    @PutMapping("/{id}")
    public Car updateCar(@PathVariable Long id, @RequestBody Car updatedCar) {

        // Find the existing car
        Car existingCar = carService.getCarById(id).orElse(null);

        // Check whether the car exists
        if (existingCar == null) {
            return null;
        }

        // Update the car details
        existingCar.setBrand(updatedCar.getBrand());
        existingCar.setModel(updatedCar.getModel());
        existingCar.setYear(updatedCar.getYear());
        existingCar.setKilometresDriven(updatedCar.getKilometresDriven());
        existingCar.setFuelType(updatedCar.getFuelType());
        existingCar.setPowertrainType(updatedCar.getPowertrainType());
        existingCar.setTransmission(updatedCar.getTransmission());
        existingCar.setOwnershipCount(updatedCar.getOwnershipCount());
        existingCar.setColour(updatedCar.getColour());
        existingCar.setPrice(updatedCar.getPrice());
        existingCar.setDescription(updatedCar.getDescription());
        existingCar.setStatus(updatedCar.getStatus());

        // Save the updated car
        return carService.saveCar(existingCar);
    }

    @DeleteMapping("/{id}")
    public void deleteCar(@PathVariable Long id) {
        carService.deleteCar(id);
    }
}
