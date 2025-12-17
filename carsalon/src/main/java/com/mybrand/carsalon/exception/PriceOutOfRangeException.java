package com.mybrand.carsalon.exception;

public class PriceOutOfRangeException extends RuntimeException {
    public PriceOutOfRangeException(String message) {
        super(message);
    }
}
