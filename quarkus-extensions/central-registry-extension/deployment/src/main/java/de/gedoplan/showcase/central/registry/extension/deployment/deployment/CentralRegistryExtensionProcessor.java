package de.gedoplan.showcase.central.registry.extension.deployment.deployment;

import de.gedoplan.seminar.extension.registry.listener.CentralRegistryClient;
import de.gedoplan.seminar.extension.registry.listener.StartupListener;
import io.quarkus.arc.deployment.AdditionalBeanBuildItem;
import io.quarkus.deployment.IsDevServicesSupportedByLaunchMode;
import io.quarkus.deployment.annotations.BuildStep;
import io.quarkus.deployment.builditem.AdditionalIndexedClassesBuildItem;
import io.quarkus.deployment.builditem.DevServicesResultBuildItem;
import io.quarkus.deployment.builditem.FeatureBuildItem;
import io.quarkus.deployment.dev.devservices.DevServicesConfig;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.utility.DockerImageName;

import java.util.Map;

class CentralRegistryExtensionProcessor {

  private static final String FEATURE = "central-registry-extension";

  @BuildStep
  FeatureBuildItem feature() {
    return new FeatureBuildItem(FEATURE);
  }

  @BuildStep
  AdditionalBeanBuildItem registerStartupListener() {
    return AdditionalBeanBuildItem.builder()
        .addBeanClass(CentralRegistryClient.class)
        .addBeanClass(StartupListener.class)
        .setUnremovable()
        .build();
  }

  @BuildStep
  AdditionalIndexedClassesBuildItem indexAdditionalClasses() {
    return new AdditionalIndexedClassesBuildItem(
        CentralRegistryClient.class.getName(),
        StartupListener.class.getName()
    );
  }

  private static final int SERVICE_PORT = 8080;

  @BuildStep(onlyIf = { IsDevServicesSupportedByLaunchMode.class, DevServicesConfig.Enabled.class })
  public DevServicesResultBuildItem createDevContainer() {
    DockerImageName dockerImageName = DockerImageName.parse("markus/central-registry:1.0.0-SNAPSHOT");
    GenericContainer container = new GenericContainer<>(dockerImageName)
        .withExposedPorts(SERVICE_PORT)
        .waitingFor(Wait.forListeningPorts(SERVICE_PORT))
//        .withLogConsumer(outputFrame -> System.out.print(outputFrame.getUtf8String()))
        .withReuse(true);

    container.start();

    String newUrl = "http://%s:%d".formatted(container.getHost(),
        container.getMappedPort(SERVICE_PORT));
    Map<String, String> configOverrides = Map.of("gedoplan.central-registry.host", container.getHost(), "gedoplan.central-registry.port", container.getMappedPort(SERVICE_PORT).toString());

    return new DevServicesResultBuildItem.RunningDevService(FEATURE,
        container.getContainerId(),
        container::close,
        configOverrides).toBuildItem();
  }
}
