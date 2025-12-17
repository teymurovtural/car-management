package com.mybrand.carsalon.controller;

import com.mybrand.carsalon.dto.request.CarRequestDto;
import com.mybrand.carsalon.dto.response.CarResponseDto;
import com.mybrand.carsalon.entity.CarEntity;

import java.math.BigDecimal;
import java.util.List;

public interface CarController {
    CarResponseDto addNewCar(CarRequestDto carRequestDto);
    List<CarResponseDto> getAllCars();
    public CarResponseDto getCarById(Long id);
    public void deleteById(Long id);
    CarResponseDto updateCar(Long id, CarRequestDto carRequestDto);
    CarResponseDto updateCarPrice(Long id, BigDecimal newPrice);
    List<CarEntity> findAllByBrandIgnoreCase(String brand);
}
