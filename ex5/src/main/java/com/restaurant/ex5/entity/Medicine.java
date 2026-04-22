package com.restaurant.ex5.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "thuoc")
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ma_thuoc", nullable = false, unique = true, length = 20)
    private String medicineCode;

    @Column(name = "ten_thuoc", nullable = false, length = 100)
    private String medicineName;

    @Column(name = "don_vi_tinh", nullable = false, length = 30)
    private String unit;

    @Column(name = "gia", nullable = false)
    private Double price;

    public Medicine() {
    }

    public Medicine(String medicineCode, String medicineName, String unit, Double price) {
        this.medicineCode = medicineCode;
        this.medicineName = medicineName;
        this.unit = unit;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public String getMedicineCode() {
        return medicineCode;
    }

    public void setMedicineCode(String medicineCode) {
        this.medicineCode = medicineCode;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
