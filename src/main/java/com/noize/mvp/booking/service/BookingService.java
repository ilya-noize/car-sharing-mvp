package com.noize.mvp.booking.service;

import com.noize.mvp.booking.model.entity.Booking;

import java.util.Map;

public interface BookingService {
    Booking save(Booking booking);

    Booking update(Long id, Booking booking);

    Map<String, String> confirm(Long id);

    Map<String, String> cancel(Long id);

    Booking getById(Long id);
}
