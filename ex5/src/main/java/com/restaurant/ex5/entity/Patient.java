package com.restaurant.ex5.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "benh_nhan")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ma_benh_nhan", nullable = false, unique = true, length = 20)
    private String patientCode;

    @Column(name = "ho_ten", nullable = false, length = 100)
    private String fullName;

    @Column(name = "so_dien_thoai", length = 20)
    private String phoneNumber;

    @Column(name = "dia_chi", length = 255)
    private String address;

    public Patient() {
    }

    public Patient(String patientCode, String fullName, String phoneNumber, String address) {
        this.patientCode = patientCode;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public Long getId() {
        return id;
    }

    public String getPatientCode() {
        return patientCode;
    }

    public void setPatientCode(String patientCode) {
        this.patientCode = patientCode;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
