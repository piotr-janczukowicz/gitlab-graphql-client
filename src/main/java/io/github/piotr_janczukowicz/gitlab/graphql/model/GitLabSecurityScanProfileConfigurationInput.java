package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSecurityScanProfileConfigurationInput(
        @Experimental @Nullable GitLabSecurityScanProfileDependencyScanningConfigurationInput dependencyScanning,

        @Experimental @Nullable GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInput dependencyScanningPostProcessing,

        @Experimental @Nullable GitLabSecurityScanProfileSecretDetectionConfigurationInput secretDetection,
        @Experimental @Nullable GitLabSecurityScanProfileSastConfigurationInput sast,
        @Experimental @Nullable GitLabSecurityScanProfileTriageAndRemediationConfigurationInput triageAndRemediation) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value(
                        "dependencyScanning",
                        dependencyScanning,
                        GitLabSecurityScanProfileDependencyScanningConfigurationInput::toVariable)
                .value(
                        "dependencyScanningPostProcessing",
                        dependencyScanningPostProcessing,
                        GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInput::toVariable)
                .value(
                        "secretDetection",
                        secretDetection,
                        GitLabSecurityScanProfileSecretDetectionConfigurationInput::toVariable)
                .value("sast", sast, GitLabSecurityScanProfileSastConfigurationInput::toVariable)
                .value(
                        "triageAndRemediation",
                        triageAndRemediation,
                        GitLabSecurityScanProfileTriageAndRemediationConfigurationInput::toVariable)
                .build();
    }
}
