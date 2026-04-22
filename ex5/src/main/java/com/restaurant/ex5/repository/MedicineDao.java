package com.restaurant.ex5.repository;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import com.restaurant.ex5.entity.Medicine;

@Repository
public class MedicineDao {

    private final SessionFactory sessionFactory;

    public MedicineDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Medicine> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("from Medicine m order by m.medicineCode", Medicine.class).getResultList();
        }
    }

    public Medicine findById(Long id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Medicine.class, id);
        }
    }
}
