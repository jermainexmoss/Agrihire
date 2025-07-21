/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.agrihire.agrihire.dao;

/**
 *
 * @author JERMAINE
 */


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

