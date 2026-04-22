package com.restaurant.ex5.repository;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import com.restaurant.ex5.entity.Patient;

@Repository
public class PatientDao {

    private final SessionFactory sessionFactory;

    public PatientDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Patient> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("from Patient p order by p.patientCode", Patient.class).getResultList();
        }
    }

    public Patient findById(Long id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Patient.class, id);
        }
    }
}
