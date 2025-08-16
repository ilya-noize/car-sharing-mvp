package com.noize.mvp.booking.exception;

import lombok.Getter;

import java.util.Map;

@Getter
public class BookingValidatorException extends RuntimeException {
    private final Map<String, String> errors;

    public BookingValidatorException(Map<String, String> errors) {
        this.errors = errors;
    }
}
