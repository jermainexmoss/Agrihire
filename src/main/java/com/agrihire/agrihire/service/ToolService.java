/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.agrihire.agrihire.service;

/**
 *
 * @author JERMAINE
 */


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
