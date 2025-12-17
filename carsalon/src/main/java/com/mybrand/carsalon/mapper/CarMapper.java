package com.mybrand.carsalon.mapper;

import com.mybrand.carsalon.dto.request.CarRequestDto;
import com.mybrand.carsalon.dto.response.CarResponseDto;
import com.mybrand.carsalon.entity.CarEntity;
import org.springframework.stereotype.Component;

@Component
public class CarMapper {


    public CarEntity dtoToEntity(CarRequestDto carRequestDto){
        return CarEntity.builder()
                .brand(carRequestDto.getBrand())
                .model(carRequestDto.getModel())
                .productionYear(carRequestDto.getProductionYear())
                .color(carRequestDto.getColor())
                .price(carRequestDto.getPrice())
                .build();
    }


    public CarResponseDto entityToDto(CarEntity carEntity){
        return CarResponseDto.builder()
                .id(carEntity.getId())
                .brand(carEntity.getBrand())
                .model(carEntity.getModel())
                .productionYear(carEntity.getProductionYear())
                .color(carEntity.getColor())
                .price(carEntity.getPrice())
                .build();
    }


    public CarResponseDto updateEntityToDto(CarEntity carEntity, CarRequestDto carRequestDto){
        carEntity.setBrand(carRequestDto.getBrand());
        carEntity.setModel(carRequestDto.getModel());
        carEntity.setProductionYear(carRequestDto.getProductionYear());
        carEntity.setColor(carRequestDto.getColor());
        carEntity.setPrice(carRequestDto.getPrice());


        return entityToDto(carEntity);
    }
}
