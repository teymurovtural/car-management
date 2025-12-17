package com.mybrand.carsalon.repository;

import com.mybrand.carsalon.entity.CarEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<CarEntity, Long> {

    List<CarEntity> findAllByBrandIgnoreCase(String brand);
}
