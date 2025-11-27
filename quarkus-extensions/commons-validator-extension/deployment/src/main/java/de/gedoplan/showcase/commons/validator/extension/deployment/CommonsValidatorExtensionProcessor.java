package de.gedoplan.showcase.commons.validator.extension.deployment;

import de.gedoplan.showcase.commons.validator.extension.runtime.CommonsValidatorRecorder;
import io.quarkus.arc.deployment.SyntheticBeanBuildItem;
import io.quarkus.deployment.annotations.BuildStep;
import io.quarkus.deployment.annotations.ExecutionTime;
import io.quarkus.deployment.annotations.Record;
import io.quarkus.deployment.builditem.FeatureBuildItem;
import jakarta.enterprise.context.ApplicationScoped;
import org.apache.commons.validator.routines.IBANValidator;

class CommonsValidatorExtensionProcessor {

  private static final String FEATURE = "commons-validator-extension";

  @BuildStep
  FeatureBuildItem feature() {
    return new FeatureBuildItem(FEATURE);
  }

  @BuildStep
  @Record(ExecutionTime.STATIC_INIT)
  SyntheticBeanBuildItem configureIbanValidator(CommonsValidatorRecorder recorder) {
    return SyntheticBeanBuildItem.configure(IBANValidator.class)
        .scope(ApplicationScoped.class)
        .unremovable()
        .supplier(recorder.ibanValidatorSupplier())
        .done();
  }
}
