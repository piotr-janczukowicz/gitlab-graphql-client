package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityScanProfileConfigurationInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityScanProfileConfigurationInput input =
                GitLabSecurityScanProfileConfigurationInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityScanProfileConfigurationInput input =
                GitLabSecurityScanProfileConfigurationInputBuilder.builder()
                        .dependencyScanning(
                                GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder.builder()
                                        .build())
                        .dependencyScanningPostProcessing(
                                GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInputBuilder
                                        .builder()
                                        .build())
                        .secretDetection(GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder.builder()
                                .build())
                        .sast(GitLabSecurityScanProfileSastConfigurationInputBuilder.builder()
                                .build())
                        .triageAndRemediation(
                                GitLabSecurityScanProfileTriageAndRemediationConfigurationInputBuilder.builder()
                                        .build())
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("dependencyScanning", Map.ofEntries()),
                        entry("dependencyScanningPostProcessing", Map.ofEntries()),
                        entry("secretDetection", Map.ofEntries()),
                        entry("sast", Map.ofEntries()),
                        entry("triageAndRemediation", Map.ofEntries()));
    }
}
