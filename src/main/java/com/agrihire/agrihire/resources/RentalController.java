package com.agrihire.agrihire.resources;

import com.agrihire.agrihire.model.Rental;
import com.agrihire.agrihire.service.RentalService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/api/rentals")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RentalController {
    @Inject
    private RentalService rentalService;

    @GET
    public List<Rental> getAllRentals() {
        return rentalService.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getRental(@PathParam("id") Integer id) {
        Rental rental = rentalService.findById(id);
        if (rental != null) {
            return Response.ok(rental).build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @GET
    @Path("/user/{userId}")
    public List<Rental> getRentalsByUser(@PathParam("userId") Integer userId) {
        return rentalService.findByUserId(userId);
    }

    @GET
    @Path("/tool/{toolId}")
    public List<Rental> getRentalsByTool(@PathParam("toolId") Integer toolId) {
        return rentalService.findByToolId(toolId);
    }

    @POST
    public Response createRental(Rental rental) {
        try {
            Rental created = rentalService.createRental(rental);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response updateRental(@PathParam("id") Integer id, Rental rental) {
        Rental existing = rentalService.findById(id);
        if (existing != null) {
            rental.setId(id);
            rentalService.updateRental(rental);
            return Response.ok().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteRental(@PathParam("id") Integer id) {
        Rental rental = rentalService.findById(id);
        if (rental != null) {
            rentalService.deleteRental(rental);
            return Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }
} 