package com.agrihire.agrihire.dao;

import com.agrihire.agrihire.model.Tool;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

public class ToolDAO {
    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void create(Tool tool) {
        em.persist(tool);
    }

    public Tool findById(Integer id) {
        return em.find(Tool.class, id);
    }

    public List<Tool> findAll() {
        return em.createQuery("SELECT t FROM Tool t", Tool.class).getResultList();
    }

    @Transactional
    public void update(Tool tool) {
        em.merge(tool);
    }

    @Transactional
    public void delete(Tool tool) {
        em.remove(em.contains(tool) ? tool : em.merge(tool));
    }
} 