package com.agrihire.agrihire.resources;

import com.agrihire.agrihire.model.Booking;
import com.agrihire.agrihire.service.BookingService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/api/bookings")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BookingResource {
    @Inject
    private BookingService bookingService;

    @GET
    public List<Booking> getAllBookings() {
        return bookingService.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getBooking(@PathParam("id") Integer id) {
        Booking booking = bookingService.findById(id);
        if (booking != null) {
            return Response.ok(booking).build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @POST
    public Response createBooking(Booking booking) {
        bookingService.createBooking(booking);
        return Response.status(Response.Status.CREATED).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateBooking(@PathParam("id") Integer id, Booking booking) {
        Booking existing = bookingService.findById(id);
        if (existing != null) {
            booking.setId(id);
            bookingService.updateBooking(booking);
            return Response.ok().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteBooking(@PathParam("id") Integer id) {
        Booking booking = bookingService.findById(id);
        if (booking != null) {
            bookingService.deleteBooking(booking);
            return Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }
} 