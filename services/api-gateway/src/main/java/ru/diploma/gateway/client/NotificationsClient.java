package ru.diploma.gateway.client;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;

@Path("/api/notifications")
@RegisterRestClient(configKey = "notifications-api")
public interface NotificationsClient {
    @GET List<Map<String, Object>> list();
    @POST Response create(Map<String, Object> request);
    @PATCH @Path("/{id}/read") Map<String, Object> markRead(@PathParam("id") UUID id);
    @PATCH @Path("/read-all") Response markAllRead();
}
