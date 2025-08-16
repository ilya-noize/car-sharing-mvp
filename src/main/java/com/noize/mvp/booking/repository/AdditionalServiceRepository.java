package com.noize.mvp.booking.repository;

import com.noize.mvp.booking.model.entity.AdditionalService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdditionalServiceRepository extends JpaRepository<AdditionalService, Long> {
}