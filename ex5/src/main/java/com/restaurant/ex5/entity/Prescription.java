package com.restaurant.ex5.entity;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "don_thuoc")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ma_don_thuoc", nullable = false, unique = true, length = 20)
    private String prescriptionCode;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "benh_nhan_id", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "thuoc_id", nullable = false)
    private Medicine medicine;

    @Column(name = "ngay_ke_don", nullable = false)
    private LocalDate prescribedDate;

    @Column(name = "so_luong", nullable = false)
    private Integer quantity;

    @Column(name = "ghi_chu", length = 255)
    private String note;

    public Prescription() {
    }

    public Prescription(String prescriptionCode, Patient patient, Medicine medicine, LocalDate prescribedDate, Integer quantity,
            String note) {
        this.prescriptionCode = prescriptionCode;
        this.patient = patient;
        this.medicine = medicine;
        this.prescribedDate = prescribedDate;
        this.quantity = quantity;
        this.note = note;
    }

    public Long getId() {
        return id;
    }

    public String getPrescriptionCode() {
        return prescriptionCode;
    }

    public void setPrescriptionCode(String prescriptionCode) {
        this.prescriptionCode = prescriptionCode;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Medicine getMedicine() {
        return medicine;
    }

    public void setMedicine(Medicine medicine) {
        this.medicine = medicine;
    }

    public LocalDate getPrescribedDate() {
        return prescribedDate;
    }

    public void setPrescribedDate(LocalDate prescribedDate) {
        this.prescribedDate = prescribedDate;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
