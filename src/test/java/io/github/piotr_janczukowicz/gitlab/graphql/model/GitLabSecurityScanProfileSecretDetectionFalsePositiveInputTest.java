package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityScanProfileSecretDetectionFalsePositiveInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityScanProfileSecretDetectionFalsePositiveInput input =
                GitLabSecurityScanProfileSecretDetectionFalsePositiveInputBuilder.builder()
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityScanProfileSecretDetectionFalsePositiveInput input =
                GitLabSecurityScanProfileSecretDetectionFalsePositiveInputBuilder.builder()
                        .severityLevel(GitLabVulnerabilitySeverity.INFO)
                        .runMode(GitLabSecurityScanProfileRunMode.MANUAL)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("severityLevel", "INFO"), entry("runMode", "MANUAL"));
    }
}
