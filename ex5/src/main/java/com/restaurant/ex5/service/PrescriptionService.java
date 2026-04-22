package com.restaurant.ex5.service;

import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.restaurant.ex5.dto.PrescriptionForm;
import com.restaurant.ex5.entity.Medicine;
import com.restaurant.ex5.entity.Patient;
import com.restaurant.ex5.entity.Prescription;
import com.restaurant.ex5.repository.MedicineDao;
import com.restaurant.ex5.repository.PatientDao;
import com.restaurant.ex5.repository.PrescriptionDao;

@Service
@Transactional
public class PrescriptionService {

    private final PrescriptionDao prescriptionDao;
    private final PatientDao patientDao;
    private final MedicineDao medicineDao;

    public PrescriptionService(PrescriptionDao prescriptionDao, PatientDao patientDao, MedicineDao medicineDao) {
        this.prescriptionDao = prescriptionDao;
        this.patientDao = patientDao;
        this.medicineDao = medicineDao;
    }

    @Transactional(readOnly = true)
    public List<Prescription> findAll(String patientCode) {
        if (patientCode == null || patientCode.isBlank()) {
            return prescriptionDao.findAll();
        }
        return prescriptionDao.findByPatientCode(patientCode.trim());
    }

    @Transactional(readOnly = true)
    public PrescriptionForm buildCreateForm() {
        PrescriptionForm form = new PrescriptionForm();
        form.setPrescribedDate(LocalDate.now());
        form.setQuantity(0);
        return form;
    }

    @Transactional(readOnly = true)
    public PrescriptionForm buildEditForm(Long id) {
        Prescription prescription = getById(id);
        PrescriptionForm form = new PrescriptionForm();
        form.setId(prescription.getId());
        form.setPrescriptionCode(prescription.getPrescriptionCode());
        form.setPatientId(prescription.getPatient().getId());
        form.setMedicineId(prescription.getMedicine().getId());
        form.setPrescribedDate(prescription.getPrescribedDate());
        form.setQuantity(prescription.getQuantity());
        form.setNote(prescription.getNote());
        return form;
    }

    @Transactional(readOnly = true)
    public List<Patient> getPatients() {
        return patientDao.findAll();
    }

    @Transactional(readOnly = true)
    public List<Medicine> getMedicines() {
        return medicineDao.findAll();
    }

    public void save(PrescriptionForm form) {
        validateUniqueCode(form);

        Patient patient = patientDao.findById(form.getPatientId());
        if (patient == null) {
            throw new IllegalArgumentException("Benh nhan khong hop le");
        }

        Medicine medicine = medicineDao.findById(form.getMedicineId());
        if (medicine == null) {
            throw new IllegalArgumentException("Thuoc khong hop le");
        }

        Prescription prescription = form.getId() == null ? new Prescription() : getById(form.getId());
        prescription.setPrescriptionCode(form.getPrescriptionCode().trim());
        prescription.setPatient(patient);
        prescription.setMedicine(medicine);
        prescription.setPrescribedDate(form.getPrescribedDate());
        prescription.setQuantity(form.getQuantity());
        prescription.setNote(form.getNote());
        prescriptionDao.save(prescription);
    }

    public void delete(Long id) {
        prescriptionDao.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Prescription getById(Long id) {
        Prescription prescription = prescriptionDao.findById(id);
        if (prescription == null) {
            throw new IllegalArgumentException("Khong tim thay don thuoc co id = " + id);
        }
        return prescription;
    }

    private void validateUniqueCode(PrescriptionForm form) {
        Prescription existing = prescriptionDao.findByPrescriptionCode(form.getPrescriptionCode().trim());
        if (existing != null && (form.getId() == null || !existing.getId().equals(form.getId()))) {
            throw new IllegalArgumentException("Ma don thuoc da ton tai");
        }
    }
}
