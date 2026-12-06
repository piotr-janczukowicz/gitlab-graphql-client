package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabProjectCiCdSettingSelector {

    @Nullable Boolean crossProjectPushForJobTokenAllowed();

    @Nullable Boolean displayPipelineVariables();

    @Nullable Boolean groupRunnersEnabled();

    @Nullable Boolean inboundJobTokenScopeEnabled();

    @Nullable Boolean jobTokenScopeEnabled();

    @Nullable Boolean keepLatestArtifact();

    @Nullable Integer maxPipelinesPerMergeTrain();

    @Nullable Boolean mergePipelinesEnabled();

    GitLabMergeTrainEnforcement mergeTrainEnforcement();

    @Nullable Boolean mergeTrainsEnabled();

    boolean mergeTrainsSkipTrainAllowed();

    String pipelineVariablesMinimumOverrideRole();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    @Nullable Boolean pushRepositoryForJobTokenAllowed();

    @Nullable GitLabResourceGroupsProcessMode resourceGroupDefaultProcessMode();

    @Nullable Boolean skipBranchPipelinesForMrs();
}
