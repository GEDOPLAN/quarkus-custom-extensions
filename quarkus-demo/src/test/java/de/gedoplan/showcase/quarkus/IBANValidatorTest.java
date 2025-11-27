package de.gedoplan.showcase.quarkus;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.apache.commons.validator.routines.IBANValidator;
import org.junit.jupiter.api.Test;

@QuarkusTest
class IBANValidatorTest {
  @Inject
  IBANValidator validator;

  @Test
  void testGson() {
    assert validator != null;
  }
}
