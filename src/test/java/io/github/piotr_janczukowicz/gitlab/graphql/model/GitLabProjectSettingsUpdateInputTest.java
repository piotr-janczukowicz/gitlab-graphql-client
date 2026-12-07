package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSettingsUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFullPathIsNull() {
        final GitLabProjectSettingsUpdateInputBuilder builder = GitLabProjectSettingsUpdateInputBuilder.builder(
                        ModelCatalogFixtures.projectSettingsUpdateInput())
                .fullPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabProjectSettingsUpdateInput input =
                GitLabProjectSettingsUpdateInputBuilder.builder().fullPath("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("fullPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabProjectSettingsUpdateInput input = GitLabProjectSettingsUpdateInputBuilder.builder()
                .clientMutationId("x")
                .fullPath("x")
                .duoFeaturesEnabled(true)
                .toolApprovalForSessionEnabled(true)
                .duoAutoModeEnabled(true)
                .duoContextExclusionSettings(GitLabDuoContextExclusionSettingsInputBuilder.builder()
                        .exclusionRules(List.of("x"))
                        .build())
                .webBasedCommitSigningEnabled(true)
                .aiAuditEventsStorageEnabled(true)
                .aiGovernanceDapDashboardEnabled(true)
                .aiGovernanceExternalAgentsDashboardEnabled(true)
                .aiGovernanceMcpAuditingEnabled(true)
                .duoSastVrWorkflowEnabled(true)
                .duoSastFpDetectionEnabled(true)
                .duoSecretDetectionFpEnabled(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("fullPath", "x"),
                        entry("duoFeaturesEnabled", true),
                        entry("toolApprovalForSessionEnabled", true),
                        entry("duoAutoModeEnabled", true),
                        entry("duoContextExclusionSettings", Map.ofEntries(entry("exclusionRules", List.of("x")))),
                        entry("webBasedCommitSigningEnabled", true),
                        entry("aiAuditEventsStorageEnabled", true),
                        entry("aiGovernanceDapDashboardEnabled", true),
                        entry("aiGovernanceExternalAgentsDashboardEnabled", true),
                        entry("aiGovernanceMcpAuditingEnabled", true),
                        entry("duoSastVrWorkflowEnabled", true),
                        entry("duoSastFpDetectionEnabled", true),
                        entry("duoSecretDetectionFpEnabled", true));
    }
}
