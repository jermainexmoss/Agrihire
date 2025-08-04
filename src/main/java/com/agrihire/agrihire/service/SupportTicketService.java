package com.agrihire.agrihire.service;

import com.agrihire.agrihire.dao.SupportTicketDAO;
import com.agrihire.agrihire.model.SupportTicket;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.time.LocalDateTime;
import java.util.List;

@Stateless
public class SupportTicketService {
    @Inject
    private SupportTicketDAO supportTicketDAO;
    
    public List<SupportTicket> findAll() {
        return supportTicketDAO.findAll();
    }
    
    public SupportTicket findById(Integer id) {
        return supportTicketDAO.findById(id);
    }
    
    public List<SupportTicket> findByUserId(Integer userId) {
        return supportTicketDAO.findByUserId(userId);
    }
    
    public List<SupportTicket> findByStatus(String status) {
        return supportTicketDAO.findByStatus(SupportTicket.TicketStatus.valueOf(status.toUpperCase()));
    }
    
    public SupportTicket createTicket(SupportTicket ticket) {
        // Validate ticket data
        validateTicket(ticket);
        
        // Set initial status
        ticket.setStatus(SupportTicket.TicketStatus.OPEN);
        ticket.setCreatedAt(LocalDateTime.now());
        
        return supportTicketDAO.create(ticket);
    }
    
    public void updateTicket(SupportTicket ticket) {
        ticket.setUpdatedAt(LocalDateTime.now());
        supportTicketDAO.update(ticket);
    }
    
    public void updateStatus(Integer ticketId, String status) {
        SupportTicket ticket = findById(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("Ticket not found");
        }
        
        try {
            SupportTicket.TicketStatus newStatus = SupportTicket.TicketStatus.valueOf(status.toUpperCase());
            ticket.setStatus(newStatus);
            
            // Set resolved date if status is RESOLVED
            if (newStatus == SupportTicket.TicketStatus.RESOLVED) {
                ticket.setResolvedAt(LocalDateTime.now());
            }
            
            ticket.setUpdatedAt(LocalDateTime.now());
            supportTicketDAO.update(ticket);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid status: " + status);
        }
    }
    
    public void assignTicket(Integer ticketId, Integer assignedTo) {
        SupportTicket ticket = findById(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("Ticket not found");
        }
        
        // Here you would typically validate that assignedTo is a valid user ID
        // For now, we'll just set it directly
        ticket.setAssignedTo(new com.agrihire.agrihire.model.User()); // This should be a proper user lookup
        ticket.setAssignedAt(LocalDateTime.now());
        ticket.setUpdatedAt(LocalDateTime.now());
        
        supportTicketDAO.update(ticket);
    }
    
    public void deleteTicket(SupportTicket ticket) {
        supportTicketDAO.delete(ticket);
    }
    
    private void validateTicket(SupportTicket ticket) {
        if (ticket.getUser() == null) {
            throw new IllegalArgumentException("User is required");
        }
        
        if (ticket.getSubject() == null || ticket.getSubject().trim().isEmpty()) {
            throw new IllegalArgumentException("Subject is required");
        }
        
        if (ticket.getSubject().length() > 200) {
            throw new IllegalArgumentException("Subject cannot exceed 200 characters");
        }
        
        if (ticket.getDescription() == null || ticket.getDescription().trim().isEmpty()) {
            throw new IllegalArgumentException("Description is required");
        }
        
        if (ticket.getDescription().length() > 2000) {
            throw new IllegalArgumentException("Description cannot exceed 2000 characters");
        }
        
        if (ticket.getCategory() == null) {
            throw new IllegalArgumentException("Category is required");
        }
        
        if (ticket.getPriority() == null) {
            throw new IllegalArgumentException("Priority is required");
        }
    }
} 