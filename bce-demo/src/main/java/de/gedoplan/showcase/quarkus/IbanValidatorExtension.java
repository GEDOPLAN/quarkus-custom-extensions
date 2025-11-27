package de.gedoplan.showcase.quarkus;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.build.compatible.spi.BuildCompatibleExtension;
import jakarta.enterprise.inject.build.compatible.spi.Synthesis;
import jakarta.enterprise.inject.build.compatible.spi.SyntheticComponents;
import jakarta.interceptor.Interceptor;
import org.apache.commons.validator.routines.IBANValidator;
import org.jboss.logging.Logger;

public class IbanValidatorExtension implements BuildCompatibleExtension {

  private static final Logger LOGGER = Logger.getLogger(IbanValidatorExtension.class);

  /**
   * Synthesis phase.
   * Here synthetic beans and observers may be registered.
   */
  @Synthesis
  @Priority(Interceptor.Priority.APPLICATION + 3)
  public void synthesis(SyntheticComponents syntheticComponents) {
    syntheticComponents
        .addBean(IBANValidator.class)
        .type(IBANValidator.class)
        .scope(ApplicationScoped.class)
        .createWith(IbanValidatorCreator.class);
    LOGGER.debugf("synthesis");
  }
}
