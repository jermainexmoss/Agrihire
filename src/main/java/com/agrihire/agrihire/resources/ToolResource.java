/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.agrihire.agrihire.resources;

/**
 *
 * @author JERMAINE
 */


import com.agrihire.agrihire.model.Tool;
import com.agrihire.agrihire.service.ToolService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/api/tools")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ToolResource {
    @Inject
    private ToolService toolService;

    @GET
    public List<Tool> getAllTools() {
        return toolService.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getTool(@PathParam("id") Integer id) {
        Tool tool = toolService.findById(id);
        if (tool != null) {
            return Response.ok(tool).build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @POST
    public Response addTool(Tool tool) {
        toolService.addTool(tool);
        return Response.status(Response.Status.CREATED).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateTool(@PathParam("id") Integer id, Tool tool) {
        Tool existing = toolService.findById(id);
        if (existing != null) {
            tool.setId(id);
            toolService.updateTool(tool);
            return Response.ok().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteTool(@PathParam("id") Integer id) {
        Tool tool = toolService.findById(id);
        if (tool != null) {
            toolService.deleteTool(tool);
            return Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }
}

