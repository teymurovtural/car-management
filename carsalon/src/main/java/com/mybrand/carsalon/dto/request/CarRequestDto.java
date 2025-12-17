package com.mybrand.carsalon.dto.request;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;


@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Validated
public class CarRequestDto {

    public Boolean getIsAvailable;
    @NotBlank(message = "Brand name cannot be empty")
    @Size(min = 2, max = 50, message = "Brand name must be between 2 and 50 characters")
    private String brand;


    @NotBlank(message = "Model cannot be empty")
    @Size(min=1, max=50)
    private String model;

    @NotNull(message = "Production year is required")
    @Min(value = 1886, message = "Production year must be no earlier than 1886")
    @Max(value = 2050, message = "Production year seems invalid")
    private Integer productionYear;

    @NotBlank(message = "Color cannot be empty")
    private String color;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private BigDecimal price;
}
