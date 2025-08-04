package com.agrihire.agrihire.resources;

import com.agrihire.agrihire.model.SupportTicket;
import com.agrihire.agrihire.service.SupportTicketService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/api/support-tickets")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SupportTicketController {
    @Inject
    private SupportTicketService supportTicketService;

    @GET
    public List<SupportTicket> getAllTickets() {
        return supportTicketService.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getTicket(@PathParam("id") Integer id) {
        SupportTicket ticket = supportTicketService.findById(id);
        if (ticket != null) {
            return Response.ok(ticket).build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @GET
    @Path("/user/{userId}")
    public List<SupportTicket> getTicketsByUser(@PathParam("userId") Integer userId) {
        return supportTicketService.findByUserId(userId);
    }

    @GET
    @Path("/status/{status}")
    public List<SupportTicket> getTicketsByStatus(@PathParam("status") String status) {
        return supportTicketService.findByStatus(status);
    }

    @POST
    public Response createTicket(SupportTicket ticket) {
        try {
            SupportTicket created = supportTicketService.createTicket(ticket);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response updateTicket(@PathParam("id") Integer id, SupportTicket ticket) {
        SupportTicket existing = supportTicketService.findById(id);
        if (existing != null) {
            ticket.setId(id);
            supportTicketService.updateTicket(ticket);
            return Response.ok().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @PUT
    @Path("/{id}/status")
    public Response updateTicketStatus(@PathParam("id") Integer id, @QueryParam("status") String status) {
        SupportTicket ticket = supportTicketService.findById(id);
        if (ticket != null) {
            try {
                supportTicketService.updateStatus(id, status);
                return Response.ok().build();
            } catch (IllegalArgumentException e) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"" + e.getMessage() + "\"}")
                        .build();
            }
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @PUT
    @Path("/{id}/assign")
    public Response assignTicket(@PathParam("id") Integer id, @QueryParam("assignedTo") Integer assignedTo) {
        SupportTicket ticket = supportTicketService.findById(id);
        if (ticket != null) {
            try {
                supportTicketService.assignTicket(id, assignedTo);
                return Response.ok().build();
            } catch (IllegalArgumentException e) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"" + e.getMessage() + "\"}")
                        .build();
            }
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteTicket(@PathParam("id") Integer id) {
        SupportTicket ticket = supportTicketService.findById(id);
        if (ticket != null) {
            supportTicketService.deleteTicket(ticket);
            return Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }
} 