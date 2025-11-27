package de.gedoplan.seminar.extension.registry.listener;

import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/registry")
public interface CentralRegistryClient {
    @POST
    @Path("{id}")
    void register(@PathParam("id") String id, @HeaderParam("launch-mode") String launchMode);
}
