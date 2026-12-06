package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityScanProfileSastFalsePositiveInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityScanProfileSastFalsePositiveInput input =
                GitLabSecurityScanProfileSastFalsePositiveInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityScanProfileSastFalsePositiveInput input =
                GitLabSecurityScanProfileSastFalsePositiveInputBuilder.builder()
                        .severityLevel(GitLabVulnerabilitySeverity.INFO)
                        .cweClasses(List.of("x"))
                        .runMode(GitLabSecurityScanProfileRunMode.MANUAL)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("severityLevel", "INFO"), entry("cweClasses", List.of("x")), entry("runMode", "MANUAL"));
    }
}
