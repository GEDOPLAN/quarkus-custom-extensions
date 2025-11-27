package de.gedoplan.seminar.extension.registry.listener;

import io.quarkus.runtime.annotations.ConfigPhase;
import io.quarkus.runtime.annotations.ConfigRoot;
import io.smallrye.config.ConfigMapping;
import io.smallrye.config.WithDefault;

/**
 * Central Registry Configuration.
 */
@ConfigMapping(prefix = "gedoplan.central-registry")
@ConfigRoot(phase = ConfigPhase.RUN_TIME)
public interface CentralRegistryConfig {
  /**
   * Host of the central registry.
   * @return
   */
  @WithDefault("localhost")
  String host();

  /**
   * Port of the central registry.
   * @return port
   */
  @WithDefault("8899")
  int port();

  /**
   * ID of the application.
   * @return
   */
  @WithDefault("0815")
  String id();
}
