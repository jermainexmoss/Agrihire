package com.agrihire.agrihire.resources;

import com.agrihire.agrihire.model.Report;
import com.agrihire.agrihire.service.ReportService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/api/reports")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ReportController {
    @Inject
    private ReportService reportService;

    @GET
    public List<Report> getAllReports() {
        return reportService.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getReport(@PathParam("id") Integer id) {
        Report report = reportService.findById(id);
        if (report != null) {
            return Response.ok(report).build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @GET
    @Path("/tool/{toolId}")
    public List<Report> getReportsByTool(@PathParam("toolId") Integer toolId) {
        return reportService.findByToolId(toolId);
    }

    @GET
    @Path("/pending")
    public List<Report> getPendingReports() {
        return reportService.findPendingReports();
    }

    @POST
    public Response createReport(Report report) {
        try {
            Report created = reportService.createReport(report);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }

    @PUT
    @Path("/{id}/review")
    public Response reviewReport(@PathParam("id") Integer id, @QueryParam("action") String action) {
        Report report = reportService.findById(id);
        if (report != null) {
            try {
                if ("approve".equals(action)) {
                    reportService.approveReport(id);
                } else if ("reject".equals(action)) {
                    reportService.rejectReport(id);
                } else {
                    return Response.status(Response.Status.BAD_REQUEST)
                            .entity("{\"error\": \"Invalid action. Use 'approve' or 'reject'\"}")
                            .build();
                }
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
    public Response deleteReport(@PathParam("id") Integer id) {
        Report report = reportService.findById(id);
        if (report != null) {
            reportService.deleteReport(report);
            return Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }
} 