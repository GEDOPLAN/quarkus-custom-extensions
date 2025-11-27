package de.gedoplan.seminar.extension.registry.listener;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.jboss.logging.Logger;

/* QUARKUS_EXTENSIONS:SOLUTION... */
import io.quarkus.runtime.LaunchMode;
import jakarta.enterprise.event.Observes;
import org.eclipse.microprofile.rest.client.RestClientBuilder;

@ApplicationScoped
public class StartupListener {
  @Inject
  Logger logger;

  @Inject
  @ConfigProperty(name = "gedoplan.central-registry.id")
  String centralRegistryId;

  @Inject
  @ConfigProperty(name = "gedoplan.central-registry.host")
  String centralRegistryHost;

  @Inject
  @ConfigProperty(name = "gedoplan.central-registry.port")
  int centralRegistryPort;

  private boolean registered = false;

  public boolean isRegistered() {
    return registered;
  }

  CentralRegistryClient centralRegistryClient;

  void onStart(@Observes StartupEvent event) {
    var launchMode = LaunchMode.current();
    var centralRegistryUrl = String.format("http://%s:%d", centralRegistryHost, centralRegistryPort);
    try {
      centralRegistryClient = RestClientBuilder.newBuilder()
          .baseUri(centralRegistryUrl)
          .build(CentralRegistryClient.class);
      centralRegistryClient.register(centralRegistryId, launchMode.name());
      logger.infof("Anwendung wurde mit der ID %s und der Laufzeit %s registriert.", centralRegistryId, launchMode.name());
      registered = true;
    } catch (Exception exception) {
      logger.errorf("Konnte die Anwendung bei %s nicht registrieren.", centralRegistryUrl);
      exception.printStackTrace();
    }
  }
}
