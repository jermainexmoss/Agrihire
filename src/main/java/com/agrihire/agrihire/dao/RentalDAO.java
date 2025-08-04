package com.agrihire.agrihire.dao;

import com.agrihire.agrihire.model.Rental;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

public class RentalDAO {
    @PersistenceContext
    private EntityManager em;

    @Transactional
    public Rental create(Rental rental) {
        em.persist(rental);
        return rental;
    }

    public Rental findById(Integer id) {
        return em.find(Rental.class, id);
    }

    public List<Rental> findAll() {
        return em.createQuery("SELECT r FROM Rental r", Rental.class).getResultList();
    }

    public List<Rental> findByUserId(Integer userId) {
        return em.createQuery("SELECT r FROM Rental r WHERE r.user.id = :userId", Rental.class)
                .setParameter("userId", userId)
                .getResultList();
    }

    public List<Rental> findByToolId(Integer toolId) {
        return em.createQuery("SELECT r FROM Rental r WHERE r.tool.id = :toolId", Rental.class)
                .setParameter("toolId", toolId)
                .getResultList();
    }

    @Transactional
    public void update(Rental rental) {
        em.merge(rental);
    }

    @Transactional
    public void delete(Rental rental) {
        em.remove(em.contains(rental) ? rental : em.merge(rental));
    }
} 