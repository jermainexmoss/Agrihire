package com.agrihire.agrihire.service;

import com.agrihire.agrihire.dao.ReportDAO;
import com.agrihire.agrihire.model.Report;
import com.agrihire.agrihire.model.Tool;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.time.LocalDateTime;
import java.util.List;

@Stateless
public class ReportService {
    @Inject
    private ReportDAO reportDAO;
    
    @Inject
    private ToolService toolService;
    
    public List<Report> findAll() {
        return reportDAO.findAll();
    }
    
    public Report findById(Integer id) {
        return reportDAO.findById(id);
    }
    
    public List<Report> findByToolId(Integer toolId) {
        return reportDAO.findByToolId(toolId);
    }
    
    public List<Report> findPendingReports() {
        return reportDAO.findByStatus(Report.ReportStatus.PENDING);
    }
    
    public Report createReport(Report report) {
        // Validate report data
        validateReport(report);
        
        // Set status to pending
        report.setStatus(Report.ReportStatus.PENDING);
        
        return reportDAO.create(report);
    }
    
    public void approveReport(Integer reportId) {
        Report report = findById(reportId);
        if (report == null) {
            throw new IllegalArgumentException("Report not found");
        }
        
        if (report.getStatus() != Report.ReportStatus.PENDING) {
            throw new IllegalArgumentException("Report is not pending");
        }
        
        // Update report status
        report.setStatus(Report.ReportStatus.APPROVED);
        report.setReviewedAt(LocalDateTime.now());
        
        // Optionally hide or remove the reported tool
        Tool tool = report.getTool();
        tool.setAvailable(false);
        toolService.updateTool(tool);
        
        reportDAO.update(report);
    }
    
    public void rejectReport(Integer reportId) {
        Report report = findById(reportId);
        if (report == null) {
            throw new IllegalArgumentException("Report not found");
        }
        
        if (report.getStatus() != Report.ReportStatus.PENDING) {
            throw new IllegalArgumentException("Report is not pending");
        }
        
        // Update report status
        report.setStatus(Report.ReportStatus.REJECTED);
        report.setReviewedAt(LocalDateTime.now());
        
        reportDAO.update(report);
    }
    
    public void updateReport(Report report) {
        reportDAO.update(report);
    }
    
    public void deleteReport(Report report) {
        reportDAO.delete(report);
    }
    
    private void validateReport(Report report) {
        if (report.getReporter() == null) {
            throw new IllegalArgumentException("Reporter is required");
        }
        
        if (report.getTool() == null) {
            throw new IllegalArgumentException("Tool is required");
        }
        
        if (report.getReason() == null || report.getReason().trim().isEmpty()) {
            throw new IllegalArgumentException("Reason is required");
        }
        
        if (report.getReason().length() > 500) {
            throw new IllegalArgumentException("Reason cannot exceed 500 characters");
        }
        
        if (report.getDescription() != null && report.getDescription().length() > 1000) {
            throw new IllegalArgumentException("Description cannot exceed 1000 characters");
        }
    }
} 