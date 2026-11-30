package ru.diploma.claims.client;

import java.util.Map;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.core.MediaType;

@Path("/api/notifications")
@RegisterRestClient(configKey = "notifications-api")
@Consumes(MediaType.APPLICATION_JSON)
public interface NotificationsClient {
    @POST void create(Map<String, String> request);
}
