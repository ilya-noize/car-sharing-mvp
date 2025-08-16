package com.noize.mvp.customer.model.entity;

import com.noize.mvp.customer.model.enums.DocumentTypeName;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDocument extends CustomerEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer owner;

    @Enumerated(EnumType.STRING)
    private DocumentTypeName type;

    @Column(unique = true)
    private String documentNumber;

    private Boolean isValid;

    @Lob
    private byte[] scanDocument;
}
