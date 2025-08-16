package com.noize.mvp.payment.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Tariff extends PaymentEntity {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private BigDecimal baseRate;

    @Column(nullable = false)
    private Double seasonCoefficient;

    @Column(nullable = false)
    private String vehicleClass;
}
