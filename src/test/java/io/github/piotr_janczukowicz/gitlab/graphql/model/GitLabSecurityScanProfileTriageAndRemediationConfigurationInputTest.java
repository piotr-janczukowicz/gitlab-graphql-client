package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityScanProfileTriageAndRemediationConfigurationInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityScanProfileTriageAndRemediationConfigurationInput input =
                GitLabSecurityScanProfileTriageAndRemediationConfigurationInputBuilder.builder()
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityScanProfileTriageAndRemediationConfigurationInput input =
                GitLabSecurityScanProfileTriageAndRemediationConfigurationInputBuilder.builder()
                        .sbomIngested(
                                GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInputBuilder
                                        .builder()
                                        .build())
                        .sastFalsePositive(GitLabSecurityScanProfileSastFalsePositiveInputBuilder.builder()
                                .build())
                        .sastVulnerabilityResolution(
                                GitLabSecurityScanProfileSastVulnerabilityResolutionInputBuilder.builder()
                                        .build())
                        .secretDetectionFalsePositive(
                                GitLabSecurityScanProfileSecretDetectionFalsePositiveInputBuilder.builder()
                                        .build())
                        .vulnerabilityEnrichment(GitLabSecurityScanProfileVulnerabilityEnrichmentInputBuilder.builder()
                                .build())
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("sbomIngested", Map.ofEntries()),
                        entry("sastFalsePositive", Map.ofEntries()),
                        entry("sastVulnerabilityResolution", Map.ofEntries()),
                        entry("secretDetectionFalsePositive", Map.ofEntries()),
                        entry("vulnerabilityEnrichment", Map.ofEntries()));
    }
}
