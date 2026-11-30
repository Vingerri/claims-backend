package ru.diploma.gateway.controller;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.eclipse.microprofile.rest.client.inject.RestClient;
import jakarta.inject.Inject;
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
import ru.diploma.gateway.client.ClaimsClient;

@Path("/api/requests")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ClaimsGatewayResource {
    @Inject @RestClient ClaimsClient claims;

    @GET
    public List<Map<String, Object>> list(@QueryParam("q") String q, @QueryParam("category") String category, @QueryParam("status") String status, @QueryParam("page") Integer page, @QueryParam("size") Integer size) {
        return claims.list(q, category, status, page, size);
    }

    @GET @Path("/{id}")
    public Map<String, Object> get(@PathParam("id") UUID id) { return claims.get(id); }

    @POST
    public Response create(Map<String, Object> request) { return claims.create(request); }

    @PUT @Path("/{id}")
    public Map<String, Object> update(@PathParam("id") UUID id, Map<String, Object> request) { return claims.update(id, request); }

    @PATCH @Path("/{id}/status")
    public Map<String, Object> updateStatus(@PathParam("id") UUID id, Map<String, Object> request) { return claims.updateStatus(id, request); }

    @PATCH @Path("/{id}/assignment")
    public Map<String, Object> assign(@PathParam("id") UUID id, Map<String, Object> request) { return claims.assign(id, request); }

    @DELETE @Path("/{id}")
    public Response delete(@PathParam("id") UUID id) { return claims.delete(id); }
}
