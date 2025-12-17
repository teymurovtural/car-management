package com.mybrand.carsalon.service;

import com.mybrand.carsalon.dto.request.CarRequestDto;
import com.mybrand.carsalon.dto.response.CarResponseDto;
import com.mybrand.carsalon.entity.CarEntity;

import java.math.BigDecimal;
import java.util.List;

public interface CarService {

    CarResponseDto addNewCar(CarRequestDto carRequestDto);
    List<CarResponseDto> getAllCars();
    CarResponseDto getCarById(Long id);
    void deleteById(Long id);
    CarResponseDto updateCar(Long id, CarRequestDto carRequestDto);
    CarResponseDto addNewCarWithPrice(CarRequestDto carRequestDto);
    CarResponseDto updateCarPrice(Long id, BigDecimal newPrice);
    List<CarEntity> findAllByBrandIgnoreCase(String brand);

}
