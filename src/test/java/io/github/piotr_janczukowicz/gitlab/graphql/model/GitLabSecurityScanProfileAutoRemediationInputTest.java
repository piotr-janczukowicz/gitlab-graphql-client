package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityScanProfileAutoRemediationInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityScanProfileAutoRemediationInput input =
                GitLabSecurityScanProfileAutoRemediationInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityScanProfileAutoRemediationInput input =
                GitLabSecurityScanProfileAutoRemediationInputBuilder.builder()
                        .enabled(true)
                        .cooldown(1)
                        .severityLevel(GitLabVulnerabilitySeverity.INFO)
                        .upgradePolicy(GitLabSecurityScanProfileUpgradePolicy.PATCH)
                        .openMergeRequestsLimit(1)
                        .runnerTags(List.of("x"))
                        .batchUpdates(true)
                        .maxUpdatesPerBatch(1)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("enabled", true),
                        entry("cooldown", 1),
                        entry("severityLevel", "INFO"),
                        entry("upgradePolicy", "PATCH"),
                        entry("openMergeRequestsLimit", 1),
                        entry("runnerTags", List.of("x")),
                        entry("batchUpdates", true),
                        entry("maxUpdatesPerBatch", 1));
    }
}
