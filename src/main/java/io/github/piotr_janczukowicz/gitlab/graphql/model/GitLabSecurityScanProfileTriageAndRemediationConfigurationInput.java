package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSecurityScanProfileTriageAndRemediationConfigurationInput(
        @Experimental @Nullable GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInput sbomIngested,

        @Experimental @Nullable GitLabSecurityScanProfileSastFalsePositiveInput sastFalsePositive,
        @Experimental @Nullable GitLabSecurityScanProfileSastVulnerabilityResolutionInput sastVulnerabilityResolution,
        @Experimental @Nullable GitLabSecurityScanProfileSecretDetectionFalsePositiveInput secretDetectionFalsePositive,
        @Experimental @Nullable GitLabSecurityScanProfileVulnerabilityEnrichmentInput vulnerabilityEnrichment) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value(
                        "sbomIngested",
                        sbomIngested,
                        GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInput::toVariable)
                .value(
                        "sastFalsePositive",
                        sastFalsePositive,
                        GitLabSecurityScanProfileSastFalsePositiveInput::toVariable)
                .value(
                        "sastVulnerabilityResolution",
                        sastVulnerabilityResolution,
                        GitLabSecurityScanProfileSastVulnerabilityResolutionInput::toVariable)
                .value(
                        "secretDetectionFalsePositive",
                        secretDetectionFalsePositive,
                        GitLabSecurityScanProfileSecretDetectionFalsePositiveInput::toVariable)
                .value(
                        "vulnerabilityEnrichment",
                        vulnerabilityEnrichment,
                        GitLabSecurityScanProfileVulnerabilityEnrichmentInput::toVariable)
                .build();
    }
}
