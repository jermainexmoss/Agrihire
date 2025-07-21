package com.agrihire.agrihire.dao;

import com.agrihire.agrihire.model.Booking;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

public class BookingDAO {
    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void create(Booking booking) {
        em.persist(booking);
    }

    public Booking findById(Integer id) {
        return em.find(Booking.class, id);
    }

    public List<Booking> findAll() {
        return em.createQuery("SELECT b FROM Booking b", Booking.class).getResultList();
    }

    @Transactional
    public void update(Booking booking) {
        em.merge(booking);
    }

    @Transactional
    public void delete(Booking booking) {
        em.remove(em.contains(booking) ? booking : em.merge(booking));
    }
} 