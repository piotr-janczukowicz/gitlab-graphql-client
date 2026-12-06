package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCiCdSettingsUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFullPathIsNull() {
        final GitLabProjectCiCdSettingsUpdateInputBuilder builder = GitLabProjectCiCdSettingsUpdateInputBuilder.builder(
                        ModelCatalogFixtures.projectCiCdSettingsUpdateInput())
                .fullPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabProjectCiCdSettingsUpdateInput input = GitLabProjectCiCdSettingsUpdateInputBuilder.builder()
                .fullPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("fullPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabProjectCiCdSettingsUpdateInput input = GitLabProjectCiCdSettingsUpdateInputBuilder.builder()
                .clientMutationId("x")
                .fullPath("x")
                .groupRunnersEnabled(true)
                .keepLatestArtifact(true)
                .jobTokenScopeEnabled(true)
                .inboundJobTokenScopeEnabled(true)
                .pushRepositoryForJobTokenAllowed(true)
                .crossProjectPushForJobTokenAllowed(true)
                .displayPipelineVariables(true)
                .skipBranchPipelinesForMrs(true)
                .pipelineVariablesMinimumOverrideRole("x")
                .resourceGroupDefaultProcessMode(GitLabResourceGroupsProcessMode.UNORDERED)
                .mergePipelinesEnabled(true)
                .mergeTrainsEnabled(true)
                .mergeTrainsSkipTrainAllowed(true)
                .mergeTrainEnforcement(GitLabMergeTrainEnforcement.ALLOW_BYPASS)
                .maxPipelinesPerMergeTrain(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("fullPath", "x"),
                        entry("groupRunnersEnabled", true),
                        entry("keepLatestArtifact", true),
                        entry("jobTokenScopeEnabled", true),
                        entry("inboundJobTokenScopeEnabled", true),
                        entry("pushRepositoryForJobTokenAllowed", true),
                        entry("crossProjectPushForJobTokenAllowed", true),
                        entry("displayPipelineVariables", true),
                        entry("skipBranchPipelinesForMrs", true),
                        entry("pipelineVariablesMinimumOverrideRole", "x"),
                        entry("resourceGroupDefaultProcessMode", "UNORDERED"),
                        entry("mergePipelinesEnabled", true),
                        entry("mergeTrainsEnabled", true),
                        entry("mergeTrainsSkipTrainAllowed", true),
                        entry("mergeTrainEnforcement", "ALLOW_BYPASS"),
                        entry("maxPipelinesPerMergeTrain", 1));
    }
}
