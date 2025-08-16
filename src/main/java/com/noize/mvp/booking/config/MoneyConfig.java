package com.noize.mvp.booking.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.text.DecimalFormat;
import java.text.NumberFormat;

@Configuration
public class MoneyConfig {

    @Bean
    public NumberFormat numberFormat() {
        return new DecimalFormat("#.##");
    }
}
