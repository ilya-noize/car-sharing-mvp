package com.noize.mvp.customer.repository;

import com.noize.mvp.customer.model.entity.Customer;
import com.noize.mvp.customer.model.enums.DocumentTypeName;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    boolean existsByIdAndBookings_Id(Long customerId, Long bookingId);

    boolean existsByIdAndDocuments_TypeAndDocuments_IsValid(Long id, DocumentTypeName type, Boolean isValid);
}