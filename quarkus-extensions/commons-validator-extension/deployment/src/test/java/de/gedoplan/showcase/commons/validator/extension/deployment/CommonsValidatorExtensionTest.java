package de.gedoplan.showcase.commons.validator.extension.deployment;

import io.quarkus.test.QuarkusUnitTest;
import jakarta.inject.Inject;
import org.apache.commons.validator.routines.IBANValidator;
import org.jboss.shrinkwrap.api.ShrinkWrap;
import org.jboss.shrinkwrap.api.spec.JavaArchive;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

class CommonsValidatorExtensionTest {
  @RegisterExtension
  static final QuarkusUnitTest unitTest = new QuarkusUnitTest()
      .setArchiveProducer(() -> ShrinkWrap.create(JavaArchive.class));

  @Inject
  IBANValidator ibanValidator;

  @Test
  void testIbanValidator() {
    assert ibanValidator != null;
  }

}
