package com.mybrand.carsalon.dto.response;
import lombok.*;
import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarResponseDto {

    private Long id;

    private String brand;

    private String model;

    private Integer productionYear;

    private String color;

    private BigDecimal price;

}
