package com.expensetracker.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String title;

    private String description;

    @NotNull
    @Positive
    private BigDecimal amount;

    @NotBlank
    private String category;

    private String paymentMode;

    @NotNull
    private LocalDate expenseDate;

    private String merchantName;

    private String location;

    @Column(updatable = false)
    private LocalDate createdAt;

    @PrePersist
    void onCreate() {
        createdAt = LocalDate.now();
    }

}
