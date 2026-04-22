package com.restaurant.ex5.config;

import java.time.LocalDate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import com.restaurant.ex5.entity.Medicine;
import com.restaurant.ex5.entity.Patient;
import com.restaurant.ex5.entity.Prescription;

@Component
@Order(1)
public class SampleDataRunner implements CommandLineRunner {

    private final SessionFactory sessionFactory;

    public SampleDataRunner(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public void run(String... args) {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                Long patientCount = session.createQuery("select count(p.id) from Patient p", Long.class).getSingleResult();
                if (patientCount != null && patientCount > 0) {
                    transaction.commit();
                    return;
                }

                Patient patientOne = new Patient("BN001", "Nguyen Van An", "0901000001", "Ha Noi");
                Patient patientTwo = new Patient("BN002", "Tran Thi Binh", "0901000002", "Da Nang");

                Medicine medicineOne = new Medicine("TH001", "Paracetamol", "Vien", 2500.0);
                Medicine medicineTwo = new Medicine("TH002", "Amoxicillin", "Hop", 85000.0);
                Medicine medicineThree = new Medicine("TH003", "Vitamin C", "Lo", 45000.0);

                session.persist(patientOne);
                session.persist(patientTwo);
                session.persist(medicineOne);
                session.persist(medicineTwo);
                session.persist(medicineThree);

                session.persist(new Prescription(
                        "DT001", patientOne, medicineOne, LocalDate.now().minusDays(1), 10, "Uong sau bua an"));
                session.persist(new Prescription(
                        "DT002", patientTwo, medicineTwo, LocalDate.now(), 2, "Dung theo huong dan bac si"));

                transaction.commit();
            } catch (Exception exception) {
                transaction.rollback();
                throw exception;
            }
        } catch (Exception exception) {
            throw new IllegalStateException("Khong the khoi tao du lieu mau", exception);
        }
    }
}
