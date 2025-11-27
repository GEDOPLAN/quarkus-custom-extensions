package de.gedoplan.showcase.quarkus;

import io.quarkus.arc.properties.IfBuildProperty;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import org.apache.commons.validator.routines.IBANValidator;

@ApplicationScoped
@IfBuildProperty(name = "gedoplan.iban-validator.producer.enabled", stringValue = "true", enableIfMissing = true)
public class IbanValidatorProducer {
  @Produces
  IBANValidator crateIBANValidator() {
    return IBANValidator.getInstance();
  }
}
