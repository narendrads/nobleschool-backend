package com.snk.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String studentName;
    private LocalDate dob;
    private String classApplied;
    private String parentName;
    private String phone;
    private String status; // PENDING, APPROVED, REJECTED
    @Column(length = 1000)
    private String address;

    // ✅ NEW FIELD
    @Column(updatable = false)
    private LocalDate appliedDate;
}