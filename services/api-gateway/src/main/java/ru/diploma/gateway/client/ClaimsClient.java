package ru.diploma.gateway.client;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/requests")
@RegisterRestClient(configKey = "claims-api")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ClaimsClient {
    @GET List<Map<String, Object>> list(@QueryParam("q") String query, @QueryParam("category") String category, @QueryParam("status") String status, @QueryParam("page") Integer page, @QueryParam("size") Integer size);
    @GET @Path("/{id}") Map<String, Object> get(@PathParam("id") UUID id);
    @POST Response create(Map<String, Object> request);
    @PUT @Path("/{id}") Map<String, Object> update(@PathParam("id") UUID id, Map<String, Object> request);
    @PATCH @Path("/{id}/status") Map<String, Object> updateStatus(@PathParam("id") UUID id, Map<String, Object> request);
    @PATCH @Path("/{id}/assignment") Map<String, Object> assign(@PathParam("id") UUID id, Map<String, Object> request);
    @DELETE @Path("/{id}") Response delete(@PathParam("id") UUID id);
}
