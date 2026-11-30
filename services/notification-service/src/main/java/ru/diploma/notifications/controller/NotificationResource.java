package ru.diploma.notifications.controller;

import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ru.diploma.notifications.dto.CreateNotificationRequest;
import ru.diploma.notifications.dto.NotificationResponse;
import ru.diploma.notifications.service.NotificationService;

@Path("/api/notifications")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class NotificationResource {
    private final NotificationService service;

    public NotificationResource(NotificationService service) {
        this.service = service;
    }

    @GET
    public List<NotificationResponse> list() {
        return service.list();
    }

    @POST
    public Response create(@Valid CreateNotificationRequest request) {
        return Response.status(Response.Status.CREATED).entity(service.create(request)).build();
    }

    @PATCH
    @Path("/{id}/read")
    public NotificationResponse markRead(@PathParam("id") UUID id) {
        return service.markRead(id);
    }

    @PATCH
    @Path("/read-all")
    public Response markAllRead() {
        service.markAllRead();
        return Response.noContent().build();
    }
}
