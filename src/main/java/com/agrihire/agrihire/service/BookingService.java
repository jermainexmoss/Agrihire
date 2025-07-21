/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.agrihire.agrihire.service;

/**
 *
 * @author JERMAINE
 */


import com.agrihire.agrihire.dao.BookingDAO;
import com.agrihire.agrihire.model.Booking;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;

@Stateless
public class BookingService {
    @Inject
    private BookingDAO bookingDAO;

    public void createBooking(Booking booking) {
        bookingDAO.create(booking);
    }

    public Booking findById(Integer id) {
        return bookingDAO.findById(id);
    }

    public List<Booking> findAll() {
        return bookingDAO.findAll();
    }

    public void updateBooking(Booking booking) {
        bookingDAO.update(booking);
    }

    public void deleteBooking(Booking booking) {
        bookingDAO.delete(booking);
    }
}

