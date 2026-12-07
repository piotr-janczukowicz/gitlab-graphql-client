package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFullPathIsNull() {
        final GitLabGroupUpdateInputBuilder builder = GitLabGroupUpdateInputBuilder.builder(
                        ModelCatalogFixtures.groupUpdateInput())
                .fullPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabGroupUpdateInput input =
                GitLabGroupUpdateInputBuilder.builder().fullPath("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("fullPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabGroupUpdateInput input = GitLabGroupUpdateInputBuilder.builder()
                .clientMutationId("x")
                .fullPath("x")
                .lockMathRenderingLimitsEnabled(true)
                .mathRenderingLimitsEnabled(true)
                .name("x")
                .path("x")
                .sharedRunnersSetting(GitLabSharedRunnersSetting.DISABLED_AND_UNOVERRIDABLE)
                .stepUpAuthRequiredOauthProvider("x")
                .visibility(GitLabVisibilityLevelsEnum.PRIVATE)
                .duoFeaturesEnabled(true)
                .lockDuoFeaturesEnabled(true)
                .webBasedCommitSigningEnabled(true)
                .aiAuditEventsStorageEnabled(true)
                .lockAiAuditEventsStorageEnabled(true)
                .aiGovernanceDapDashboardEnabled(true)
                .lockAiGovernanceDapDashboardEnabled(true)
                .aiGovernanceExternalAgentsDashboardEnabled(true)
                .lockAiGovernanceExternalAgentsDashboardEnabled(true)
                .aiGovernanceMcpAuditingEnabled(true)
                .lockAiGovernanceMcpAuditingEnabled(true)
                .toolApprovalForSessionEnabled(true)
                .lockToolApprovalForSessionEnabled(true)
                .duoAutoModeEnabled(true)
                .lockDuoAutoModeEnabled(true)
                .builtInProjectTemplatesEnabled(true)
                .lockBuiltInProjectTemplatesEnabled(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("fullPath", "x"),
                        entry("lockMathRenderingLimitsEnabled", true),
                        entry("mathRenderingLimitsEnabled", true),
                        entry("name", "x"),
                        entry("path", "x"),
                        entry("sharedRunnersSetting", "DISABLED_AND_UNOVERRIDABLE"),
                        entry("stepUpAuthRequiredOauthProvider", "x"),
                        entry("visibility", "private"),
                        entry("duoFeaturesEnabled", true),
                        entry("lockDuoFeaturesEnabled", true),
                        entry("webBasedCommitSigningEnabled", true),
                        entry("aiAuditEventsStorageEnabled", true),
                        entry("lockAiAuditEventsStorageEnabled", true),
                        entry("aiGovernanceDapDashboardEnabled", true),
                        entry("lockAiGovernanceDapDashboardEnabled", true),
                        entry("aiGovernanceExternalAgentsDashboardEnabled", true),
                        entry("lockAiGovernanceExternalAgentsDashboardEnabled", true),
                        entry("aiGovernanceMcpAuditingEnabled", true),
                        entry("lockAiGovernanceMcpAuditingEnabled", true),
                        entry("toolApprovalForSessionEnabled", true),
                        entry("lockToolApprovalForSessionEnabled", true),
                        entry("duoAutoModeEnabled", true),
                        entry("lockDuoAutoModeEnabled", true),
                        entry("builtInProjectTemplatesEnabled", true),
                        entry("lockBuiltInProjectTemplatesEnabled", true));
    }
}
