package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabProjectCiCdSettingsUpdateInput(
        @Nullable String clientMutationId,
        String fullPath,
        @Nullable Boolean groupRunnersEnabled,
        @Nullable Boolean keepLatestArtifact,
        @Deprecated(since = "16.0") @Nullable Boolean jobTokenScopeEnabled,
        @Nullable Boolean inboundJobTokenScopeEnabled,
        @Nullable Boolean pushRepositoryForJobTokenAllowed,
        @Nullable Boolean crossProjectPushForJobTokenAllowed,
        @Nullable Boolean displayPipelineVariables,
        @Nullable Boolean skipBranchPipelinesForMrs,
        @Nullable String pipelineVariablesMinimumOverrideRole,
        @Nullable GitLabResourceGroupsProcessMode resourceGroupDefaultProcessMode,
        @Nullable Boolean mergePipelinesEnabled,
        @Nullable Boolean mergeTrainsEnabled,
        @Nullable Boolean mergeTrainsSkipTrainAllowed,
        @Nullable GitLabMergeTrainEnforcement mergeTrainEnforcement,
        @Nullable Integer maxPipelinesPerMergeTrain) {
    public GitLabProjectCiCdSettingsUpdateInput {
        requireNonNull(fullPath, "fullPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value("groupRunnersEnabled", groupRunnersEnabled)
                .value("keepLatestArtifact", keepLatestArtifact)
                .value("jobTokenScopeEnabled", jobTokenScopeEnabled)
                .value("inboundJobTokenScopeEnabled", inboundJobTokenScopeEnabled)
                .value("pushRepositoryForJobTokenAllowed", pushRepositoryForJobTokenAllowed)
                .value("crossProjectPushForJobTokenAllowed", crossProjectPushForJobTokenAllowed)
                .value("displayPipelineVariables", displayPipelineVariables)
                .value("skipBranchPipelinesForMrs", skipBranchPipelinesForMrs)
                .value("pipelineVariablesMinimumOverrideRole", pipelineVariablesMinimumOverrideRole)
                .value(
                        "resourceGroupDefaultProcessMode",
                        resourceGroupDefaultProcessMode,
                        GitLabResourceGroupsProcessMode::value)
                .value("mergePipelinesEnabled", mergePipelinesEnabled)
                .value("mergeTrainsEnabled", mergeTrainsEnabled)
                .value("mergeTrainsSkipTrainAllowed", mergeTrainsSkipTrainAllowed)
                .value("mergeTrainEnforcement", mergeTrainEnforcement, GitLabMergeTrainEnforcement::value)
                .value("maxPipelinesPerMergeTrain", maxPipelinesPerMergeTrain)
                .build();
    }
}
