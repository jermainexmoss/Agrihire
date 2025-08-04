package com.agrihire.agrihire.dao;

import com.agrihire.agrihire.model.Report;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

public class ReportDAO {
    @PersistenceContext
    private EntityManager em;

    @Transactional
    public Report create(Report report) {
        em.persist(report);
        return report;
    }

    public Report findById(Integer id) {
        return em.find(Report.class, id);
    }

    public List<Report> findAll() {
        return em.createQuery("SELECT r FROM Report r", Report.class).getResultList();
    }

    public List<Report> findByToolId(Integer toolId) {
        return em.createQuery("SELECT r FROM Report r WHERE r.tool.id = :toolId", Report.class)
                .setParameter("toolId", toolId)
                .getResultList();
    }

    public List<Report> findByStatus(Report.ReportStatus status) {
        return em.createQuery("SELECT r FROM Report r WHERE r.status = :status", Report.class)
                .setParameter("status", status)
                .getResultList();
    }

    @Transactional
    public void update(Report report) {
        em.merge(report);
    }

    @Transactional
    public void delete(Report report) {
        em.remove(em.contains(report) ? report : em.merge(report));
    }
} 