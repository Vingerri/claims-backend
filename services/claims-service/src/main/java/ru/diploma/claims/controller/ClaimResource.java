package ru.diploma.claims.controller;

import ru.diploma.claims.dto.AssignmentRequest;
import ru.diploma.claims.dto.ClaimResponse;
import ru.diploma.claims.dto.CreateClaimRequest;
import ru.diploma.claims.dto.UpdateClaimRequest;
import ru.diploma.claims.dto.UpdateStatusRequest;
import ru.diploma.claims.service.ClaimService;

import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/requests")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ClaimResource {
    private final ClaimService service;

    public ClaimResource(ClaimService service) {
        this.service = service;
    }

    @GET
    public List<ClaimResponse> list(@QueryParam("q") String query, @QueryParam("category") String category, @QueryParam("status") String status, @QueryParam("page") Integer page, @QueryParam("size") Integer size) {
        return service.list(query, category, status, page, size);
    }

    @GET
    @Path("/{id}")
    public ClaimResponse get(@PathParam("id") UUID id) {
        return service.get(id);
    }

    @POST
    public Response create(@Valid CreateClaimRequest request) {
        return Response.status(Response.Status.CREATED).entity(service.create(request)).build();
    }

    @PUT
    @Path("/{id}")
    public ClaimResponse update(@PathParam("id") UUID id, @Valid UpdateClaimRequest request) {
        return service.update(id, request);
    }

    @PATCH
    @Path("/{id}/status")
    public ClaimResponse updateStatus(@PathParam("id") UUID id, @Valid UpdateStatusRequest request) {
        return service.updateStatus(id, request);
    }

    @PATCH
    @Path("/{id}/assignment")
    public ClaimResponse assign(@PathParam("id") UUID id, @Valid AssignmentRequest request) {
        return service.assign(id, request);
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") UUID id) {
        service.delete(id);
        return Response.noContent().build();
    }
}
