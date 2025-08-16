package com.noize.mvp.booking.controller;

import com.noize.mvp.booking.model.entity.Booking;
import com.noize.mvp.booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/v1/booking")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;

    @PostMapping("/new")
    @ResponseStatus(HttpStatus.CREATED)
    public Booking create(@RequestBody Booking booking) {
        return bookingService.save(booking);
    }

    @PatchMapping("/{id}")
    public Booking update(@PathVariable Long id, @RequestBody Booking booking) {
        return bookingService.update(id, booking);
    }

    @PutMapping("/{id}/confirm")
    public Map<String, String> confirm(@PathVariable Long id) {
        log.debug("Confirm booking with id{}", id);
            return bookingService.confirm(id);
    }

    @PutMapping("/{id}/cancel")
    public Map<String, String> cancel(@PathVariable Long id) {
        log.debug("Cancel booking with id{}", id);
        return bookingService.cancel(id);
    }

    @GetMapping("/{id}")
    public Booking getById(@PathVariable Long id) {
        log.debug("Print booking with id{}", id);
        return bookingService.getById(id);
    }
}
