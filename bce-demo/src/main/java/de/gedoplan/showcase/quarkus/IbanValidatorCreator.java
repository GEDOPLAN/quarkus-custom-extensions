package de.gedoplan.showcase.quarkus;

import jakarta.enterprise.inject.Instance;
import jakarta.enterprise.inject.build.compatible.spi.Parameters;
import jakarta.enterprise.inject.build.compatible.spi.SyntheticBeanCreator;
import org.apache.commons.validator.routines.IBANValidator;

public class IbanValidatorCreator implements SyntheticBeanCreator<IBANValidator> {
  @Override
  public IBANValidator create(Instance<Object> lookup, Parameters params) {
    return IBANValidator.getInstance();
  }
}
