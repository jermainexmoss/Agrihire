package com.agrihire.agrihire.service;

import com.agrihire.agrihire.dao.ToolDAO;
import com.agrihire.agrihire.model.Tool;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;

@Stateless
public class ToolService {
    @Inject
    private ToolDAO toolDAO;

    public void addTool(Tool tool) {
        toolDAO.create(tool);
    }

    public Tool findById(Integer id) {
        return toolDAO.findById(id);
    }

    public List<Tool> findAll() {
        return toolDAO.findAll();
    }

    public void updateTool(Tool tool) {
        toolDAO.update(tool);
    }

    public void deleteTool(Tool tool) {
        toolDAO.delete(tool);
    }
} 