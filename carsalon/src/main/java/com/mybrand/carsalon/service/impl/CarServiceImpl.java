package com.mybrand.carsalon.service.impl;

import com.mybrand.carsalon.dto.request.CarRequestDto;
import com.mybrand.carsalon.dto.response.CarResponseDto;
import com.mybrand.carsalon.entity.CarEntity;
import com.mybrand.carsalon.exception.IdNotFound;
import com.mybrand.carsalon.exception.InvalidPriceException;
import com.mybrand.carsalon.exception.PriceOutOfRangeException;
import com.mybrand.carsalon.mapper.CarMapper;
import com.mybrand.carsalon.repository.CarRepository;
import com.mybrand.carsalon.service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class CarServiceImpl implements CarService {

    private final CarRepository carRepository;
    private final CarMapper carMapper;

    @Override
    public CarResponseDto addNewCar(CarRequestDto carRequestDto) {
        CarEntity carEntity = carRepository.save(carMapper.dtoToEntity(carRequestDto));
        return carMapper.entityToDto(carEntity);

    }

    @Override
    public List<CarResponseDto> getAllCars() {

        List<CarEntity> carEntities = carRepository.findAll();
        List<CarResponseDto> responseList = new ArrayList<>();

        for (CarEntity car : carEntities){
            CarResponseDto carResponseDto = carMapper.entityToDto(car);
            responseList.add(carResponseDto);
        }

        return responseList;


    }

    @Override
    public CarResponseDto getCarById(Long id) {
        CarEntity carEntity = carRepository.findById(id).orElseThrow(
                () -> new IdNotFound("Car with id " + id + " not found")
        );

        return carMapper.entityToDto(carEntity);
    }

    @Override
    public void deleteById(Long id) {
        carRepository.findById(id).orElseThrow(
                () -> new IdNotFound("Carwith id " + id + " not Found" )
        );
        carRepository.deleteById(id);
    }

    @Override
    public CarResponseDto updateCar(Long id, CarRequestDto carRequestDto) {
        CarEntity carEntity = carRepository.findById(id).orElseThrow(
                () -> new IdNotFound("Car with id " + id + " not found")
        );

        CarResponseDto carResponseDto = carMapper.updateEntityToDto(carEntity, carRequestDto);

        carRepository.save(carEntity);

        return carResponseDto;

    }

    @Override
    public CarResponseDto addNewCarWithPrice(CarRequestDto carRequestDto) {
        if (carRequestDto.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidPriceException("Price must be greater than zero!");
        }
        CarEntity carEntity = carRepository.save(carMapper.dtoToEntity(carRequestDto));
        return carMapper.entityToDto(carEntity);
    }

    @Override
    public CarResponseDto updateCarPrice(Long id, BigDecimal newPrice) {
        CarEntity carEntity = carRepository.findById(id).orElseThrow(
                () -> new IdNotFound("Car with id " + id + " not found")
        );

        if (newPrice.compareTo(BigDecimal.valueOf(1000)) < 0 || newPrice.compareTo(BigDecimal.valueOf(1_000_000)) > 0) {
            throw new PriceOutOfRangeException("Price must be between 1000 and 1,000,000");
        }

        carEntity.setPrice(newPrice);
        carRepository.save(carEntity);

        return carMapper.entityToDto(carEntity);
    }

    @Override
    public List<CarEntity> findAllByBrandIgnoreCase(String brand) {
        List<CarEntity> carEntities = carRepository.findAllByBrandIgnoreCase(brand);
        if (carEntities.isEmpty()) {
            throw new IdNotFound("No cars found for brand: " + brand);
        }
        return carEntities;
    }



}
