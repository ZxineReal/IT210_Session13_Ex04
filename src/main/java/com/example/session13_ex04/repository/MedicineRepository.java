package com.example.session13_ex04.repository;

import com.example.session13_ex04.model.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class MedicineRepository {

    @Autowired
    private SessionFactory sessionFactory;

    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

    public List<Medicine> findExpiredMedicines() {
        String hql = "FROM Medicine m WHERE m.expiryDate < :today";

        Query<Medicine> query = getCurrentSession()
                .createQuery(hql, Medicine.class);
        query.setParameter("today", LocalDate.now());

        return query.getResultList();
    }

    public List<Medicine> findMedicinesExpiredBefore(LocalDate date) {
        String hql = "FROM Medicine m WHERE m.expiryDate < :targetDate";

        return getCurrentSession()
                .createQuery(hql, Medicine.class)
                .setParameter("targetDate", date)
                .getResultList();
    }

    public List<Medicine> findExpiredMedicinesByName(String nameKeyword) {
        String hql = "FROM Medicine m WHERE m.expiryDate < :today AND m.name LIKE :keyword";

        return getCurrentSession()
                .createQuery(hql, Medicine.class)
                .setParameter("today", LocalDate.now())
                .setParameter("keyword", "%" + nameKeyword + "%")
                .getResultList();
    }
}