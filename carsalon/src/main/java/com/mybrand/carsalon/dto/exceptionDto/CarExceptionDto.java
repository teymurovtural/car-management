package com.mybrand.carsalon.dto.exceptionDto;

import com.mybrand.carsalon.utils.ErrorStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CarExceptionDto {
    private String message;
    private ErrorStatus errorStatus;
    private LocalDateTime timestamp;
}
