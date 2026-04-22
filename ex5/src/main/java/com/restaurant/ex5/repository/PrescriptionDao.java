package com.restaurant.ex5.repository;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;
import com.restaurant.ex5.entity.Prescription;

@Repository
public class PrescriptionDao {

    private final SessionFactory sessionFactory;

    public PrescriptionDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Prescription> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("from Prescription p order by p.prescribedDate desc, p.prescriptionCode asc", Prescription.class)
                    .getResultList();
        }
    }

    public List<Prescription> findByPatientCode(String patientCode) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("""
                            from Prescription p
                            where lower(p.patient.patientCode) like :patientCode
                            order by p.prescribedDate desc, p.prescriptionCode asc
                            """, Prescription.class)
                    .setParameter("patientCode", "%" + patientCode.toLowerCase() + "%")
                    .getResultList();
        }
    }

    public Prescription findById(Long id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Prescription.class, id);
        }
    }

    public Prescription findByPrescriptionCode(String prescriptionCode) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("from Prescription p where p.prescriptionCode = :code", Prescription.class)
                    .setParameter("code", prescriptionCode)
                    .uniqueResult();
        }
    }

    public void save(Prescription prescription) {
        executeInTransaction(session -> session.merge(prescription));
    }

    public void deleteById(Long id) {
        executeInTransaction(session -> {
            Prescription prescription = session.get(Prescription.class, id);
            if (prescription != null) {
                session.remove(prescription);
            }
        });
    }

    private void executeInTransaction(SessionWork work) {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                work.accept(session);
                transaction.commit();
            } catch (Exception exception) {
                transaction.rollback();
                throw exception;
            }
        }
    }

    @FunctionalInterface
    private interface SessionWork {
        void accept(Session session);
    }
}
