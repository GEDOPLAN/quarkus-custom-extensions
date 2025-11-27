package de.gedoplan.showcase.central.registry;

import de.gedoplan.showcase.central.registry.persistence.RegistryEntry;
import de.gedoplan.showcase.central.registry.persistence.RegistryRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import org.jboss.logging.Logger;

@Path("/registry")
public class CentralRegistryEndpoint {
  @Inject
  Logger logger;

  @Inject
  RegistryRepository registryRepository;

  @GET
  public String ping() {
    return "hello";
  }

  @POST
  @Path("{id}")
  @Transactional
  public void register(@PathParam("id") String id, @HeaderParam("launch-mode") String launchMode) {
    logger.infof("Registering application with id %s at %s", id, launchMode);
//    registryRepository.persist(new RegistryEntry(id, launchMode));
  }
}
