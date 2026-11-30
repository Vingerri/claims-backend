package ru.diploma.gateway.controller;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.eclipse.microprofile.rest.client.inject.RestClient;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ru.diploma.gateway.client.NotificationsClient;

@Path("/api/notifications")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class NotificationsGatewayResource {
    @Inject @RestClient NotificationsClient notifications;

    @GET
    public List<Map<String, Object>> list() { return notifications.list(); }

    @POST
    public Response create(Map<String, Object> request) { return notifications.create(request); }

    @PATCH @Path("/{id}/read")
    public Map<String, Object> markRead(@PathParam("id") UUID id) { return notifications.markRead(id); }

    @PATCH @Path("/read-all")
    public Response markAllRead() { return notifications.markAllRead(); }
}
