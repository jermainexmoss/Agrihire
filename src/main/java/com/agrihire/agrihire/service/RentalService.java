package com.agrihire.agrihire.service;

import com.agrihire.agrihire.dao.RentalDAO;
import com.agrihire.agrihire.model.Rental;
import com.agrihire.agrihire.model.Tool;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Stateless
public class RentalService {
    @Inject
    private RentalDAO rentalDAO;
    
    @Inject
    private ToolService toolService;
    
    public List<Rental> findAll() {
        return rentalDAO.findAll();
    }
    
    public Rental findById(Integer id) {
        return rentalDAO.findById(id);
    }
    
    public List<Rental> findByUserId(Integer userId) {
        return rentalDAO.findByUserId(userId);
    }
    
    public List<Rental> findByToolId(Integer toolId) {
        return rentalDAO.findByToolId(toolId);
    }
    
    public Rental createRental(Rental rental) {
        // Validate rental dates
        validateRentalDates(rental);
        
        // Check tool availability
        validateToolAvailability(rental);
        
        // Calculate total price
        calculateTotalPrice(rental);
        
        // Set status to pending
        rental.setStatus(Rental.RentalStatus.PENDING);
        
        return rentalDAO.create(rental);
    }
    
    public void updateRental(Rental rental) {
        rental.setUpdatedAt(java.time.LocalDateTime.now());
        rentalDAO.update(rental);
    }
    
    public void deleteRental(Rental rental) {
        rentalDAO.delete(rental);
    }
    
    private void validateRentalDates(Rental rental) {
        LocalDate today = LocalDate.now();
        
        if (rental.getStartDate() == null || rental.getEndDate() == null) {
            throw new IllegalArgumentException("Start date and end date are required");
        }
        
        if (rental.getStartDate().isBefore(today)) {
            throw new IllegalArgumentException("Start date cannot be in the past");
        }
        
        if (rental.getEndDate().isBefore(rental.getStartDate())) {
            throw new IllegalArgumentException("End date must be after start date");
        }
        
        // Check if rental period is not too long (e.g., max 30 days)
        long daysBetween = ChronoUnit.DAYS.between(rental.getStartDate(), rental.getEndDate());
        if (daysBetween > 30) {
            throw new IllegalArgumentException("Rental period cannot exceed 30 days");
        }
    }
    
    private void validateToolAvailability(Rental rental) {
        Tool tool = toolService.findById(rental.getTool().getId());
        if (tool == null) {
            throw new IllegalArgumentException("Tool not found");
        }
        
        if (!tool.isAvailable()) {
            throw new IllegalArgumentException("Tool is not available for rental");
        }
        
        // Check for overlapping rentals
        List<Rental> existingRentals = rentalDAO.findByToolId(tool.getId());
        for (Rental existing : existingRentals) {
            if (existing.getStatus() == Rental.RentalStatus.CONFIRMED || 
                existing.getStatus() == Rental.RentalStatus.PENDING) {
                if (datesOverlap(rental.getStartDate(), rental.getEndDate(), 
                                existing.getStartDate(), existing.getEndDate())) {
                    throw new IllegalArgumentException("Tool is not available for the selected dates");
                }
            }
        }
    }
    
    private boolean datesOverlap(LocalDate start1, LocalDate end1, 
                                LocalDate start2, LocalDate end2) {
        return !start1.isAfter(end2) && !start2.isAfter(end1);
    }
    
    private void calculateTotalPrice(Rental rental) {
        Tool tool = rental.getTool();
        long days = ChronoUnit.DAYS.between(rental.getStartDate(), rental.getEndDate());
        double totalPrice = tool.getPricePerDay().doubleValue() * days;
        rental.setTotalPrice(totalPrice);
    }
} 