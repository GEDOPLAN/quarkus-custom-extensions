package de.gedoplan.showcase.central.registry.extension.deployment;

import de.gedoplan.seminar.extension.registry.listener.CentralRegistryClient;
import de.gedoplan.seminar.extension.registry.listener.StartupListener;
import io.quarkus.test.QuarkusUnitTest;
import jakarta.inject.Inject;
import org.jboss.shrinkwrap.api.ShrinkWrap;
import org.jboss.shrinkwrap.api.spec.JavaArchive;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

class CentralRegistryExtensionTest {
  @RegisterExtension
  static final QuarkusUnitTest unitTest = new QuarkusUnitTest()
      .setArchiveProducer(() -> ShrinkWrap.create(JavaArchive.class)
          .addClasses(StartupListener.class, CentralRegistryClient.class));

  @Inject
  StartupListener startupListener;

  @Test
  void registerApplicationTest() {
    Assertions.assertTrue(startupListener.isRegistered());
  }
}
