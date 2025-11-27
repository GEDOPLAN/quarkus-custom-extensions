package de.gedoplan.showcase.commons.validator.extension.runtime;

import io.quarkus.runtime.annotations.Recorder;
import org.apache.commons.validator.routines.IBANValidator;

import java.util.function.Supplier;

@Recorder
public class CommonsValidatorRecorder {
  public Supplier<IBANValidator> ibanValidatorSupplier() {
    return IBANValidator::getInstance;
  }
}
