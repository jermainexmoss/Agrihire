package com.agrihire.agrihire.dao;

import com.agrihire.agrihire.model.SupportTicket;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

public class SupportTicketDAO {
    @PersistenceContext
    private EntityManager em;

    @Transactional
    public SupportTicket create(SupportTicket ticket) {
        em.persist(ticket);
        return ticket;
    }

    public SupportTicket findById(Integer id) {
        return em.find(SupportTicket.class, id);
    }

    public List<SupportTicket> findAll() {
        return em.createQuery("SELECT t FROM SupportTicket t", SupportTicket.class).getResultList();
    }

    public List<SupportTicket> findByUserId(Integer userId) {
        return em.createQuery("SELECT t FROM SupportTicket t WHERE t.user.id = :userId", SupportTicket.class)
                .setParameter("userId", userId)
                .getResultList();
    }

    public List<SupportTicket> findByStatus(SupportTicket.TicketStatus status) {
        return em.createQuery("SELECT t FROM SupportTicket t WHERE t.status = :status", SupportTicket.class)
                .setParameter("status", status)
                .getResultList();
    }

    @Transactional
    public void update(SupportTicket ticket) {
        em.merge(ticket);
    }

    @Transactional
    public void delete(SupportTicket ticket) {
        em.remove(em.contains(ticket) ? ticket : em.merge(ticket));
    }
} 