package com.mybrand.carsalon.exception;

import com.mybrand.carsalon.dto.exceptionDto.CarExceptionDto;
import com.mybrand.carsalon.utils.ErrorStatus;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IdNotFound.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public CarExceptionDto handleIdNotFound(IdNotFound ex) {

        return new CarExceptionDto(
                ex.getMessage(),
                ErrorStatus.ID_NOT_FOUND,
                LocalDateTime.now()
        );
    }


    @ExceptionHandler(InvalidPriceException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public CarExceptionDto handleInvalidPriceException(InvalidPriceException ex){

        return new CarExceptionDto(
                ex.getMessage(),
                ErrorStatus.INVALID_PRICE,
                LocalDateTime.now()
        );
    }


    @ExceptionHandler(PriceOutOfRangeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public CarExceptionDto handlePriceOutOfRangeException(PriceOutOfRangeException ex){
        return new CarExceptionDto(
                ex.getMessage(),
                ErrorStatus.PRICE_OUT_OF_RANGE,
                LocalDateTime.now()
        );
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public CarExceptionDto handleValidationExceptions(MethodArgumentNotValidException ex) {


        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .collect(Collectors.joining(", "));

        return new CarExceptionDto(
                errorMessage,
                ErrorStatus.INVALID_REQUEST,
                LocalDateTime.now()
        );
    }
}
