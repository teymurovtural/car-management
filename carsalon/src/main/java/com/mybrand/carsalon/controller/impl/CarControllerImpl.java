package com.mybrand.carsalon.controller.impl;


import com.mybrand.carsalon.controller.CarController;
import com.mybrand.carsalon.dto.request.CarRequestDto;
import com.mybrand.carsalon.dto.response.CarResponseDto;
import com.mybrand.carsalon.entity.CarEntity;
import com.mybrand.carsalon.service.CarService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/car-inventory")
@RequiredArgsConstructor
public class CarControllerImpl implements CarController {

    private final CarService carService;

    @Override
    @PostMapping("/add-car")
    public CarResponseDto addNewCar(@Valid @RequestBody CarRequestDto carRequestDto) {
        return carService.addNewCar(carRequestDto);
    }

    @Override
    @GetMapping("/get-all-cars")
    public List<CarResponseDto> getAllCars() {
        return carService.getAllCars();
    }

    @Override
    @GetMapping("/get-car-by-id/{id}")
    public CarResponseDto getCarById(@Valid @PathVariable(name = "id") Long id) {
        return carService.getCarById(id);
    }

    @Override
    @DeleteMapping("/delete-by-id/{id}")
    public void deleteById( @PathVariable(name = "id") Long id) {
        carService.deleteById(id);
    }

    @Override
    @PutMapping("/update-car/{id}")
    public CarResponseDto updateCar(@Valid @PathVariable(name = "id") Long id, @RequestBody CarRequestDto carRequestDto) {
        return carService.updateCar(id, carRequestDto);
    }

    @Override
    @PutMapping("/new-price/{id}")
    public CarResponseDto updateCarPrice(@Valid @PathVariable(name = "id") Long id,@RequestBody BigDecimal newPrice) {
        return carService.updateCarPrice(id, newPrice);
    }

    @Override
    @GetMapping("/get-by-brand")
    public List<CarEntity> findAllByBrandIgnoreCase(@RequestParam(name = "brand") String brand) {
        return carService.findAllByBrandIgnoreCase(brand);
    }


}
