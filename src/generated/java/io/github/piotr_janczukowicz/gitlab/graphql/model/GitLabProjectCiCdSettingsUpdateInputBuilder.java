package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCiCdSettingsUpdateInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private Boolean groupRunnersEnabled;
    private Boolean keepLatestArtifact;
    private Boolean jobTokenScopeEnabled;
    private Boolean inboundJobTokenScopeEnabled;
    private Boolean pushRepositoryForJobTokenAllowed;
    private Boolean crossProjectPushForJobTokenAllowed;
    private Boolean displayPipelineVariables;
    private Boolean skipBranchPipelinesForMrs;
    private String pipelineVariablesMinimumOverrideRole;
    private GitLabResourceGroupsProcessMode resourceGroupDefaultProcessMode;
    private Boolean mergePipelinesEnabled;
    private Boolean mergeTrainsEnabled;
    private Boolean mergeTrainsSkipTrainAllowed;
    private GitLabMergeTrainEnforcement mergeTrainEnforcement;
    private Integer maxPipelinesPerMergeTrain;

    private GitLabProjectCiCdSettingsUpdateInputBuilder() {}

    public static GitLabProjectCiCdSettingsUpdateInputBuilder builder() {
        return new GitLabProjectCiCdSettingsUpdateInputBuilder();
    }

    public static GitLabProjectCiCdSettingsUpdateInputBuilder builder(final GitLabProjectCiCdSettingsUpdateInput from) {
        return new GitLabProjectCiCdSettingsUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .groupRunnersEnabled(from.groupRunnersEnabled())
                .keepLatestArtifact(from.keepLatestArtifact())
                .jobTokenScopeEnabled(from.jobTokenScopeEnabled())
                .inboundJobTokenScopeEnabled(from.inboundJobTokenScopeEnabled())
                .pushRepositoryForJobTokenAllowed(from.pushRepositoryForJobTokenAllowed())
                .crossProjectPushForJobTokenAllowed(from.crossProjectPushForJobTokenAllowed())
                .displayPipelineVariables(from.displayPipelineVariables())
                .skipBranchPipelinesForMrs(from.skipBranchPipelinesForMrs())
                .pipelineVariablesMinimumOverrideRole(from.pipelineVariablesMinimumOverrideRole())
                .resourceGroupDefaultProcessMode(from.resourceGroupDefaultProcessMode())
                .mergePipelinesEnabled(from.mergePipelinesEnabled())
                .mergeTrainsEnabled(from.mergeTrainsEnabled())
                .mergeTrainsSkipTrainAllowed(from.mergeTrainsSkipTrainAllowed())
                .mergeTrainEnforcement(from.mergeTrainEnforcement())
                .maxPipelinesPerMergeTrain(from.maxPipelinesPerMergeTrain());
    }

    public GitLabProjectCiCdSettingsUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectCiCdSettingsUpdateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabProjectCiCdSettingsUpdateInputBuilder groupRunnersEnabled(final Boolean groupRunnersEnabled) {
        this.groupRunnersEnabled = groupRunnersEnabled;
        return this;
    }

    public GitLabProjectCiCdSettingsUpdateInputBuilder keepLatestArtifact(final Boolean keepLatestArtifact) {
        this.keepLatestArtifact = keepLatestArtifact;
        return this;
    }

    public GitLabProjectCiCdSettingsUpdateInputBuilder jobTokenScopeEnabled(final Boolean jobTokenScopeEnabled) {
        this.jobTokenScopeEnabled = jobTokenScopeEnabled;
        return this;
    }

    public GitLabProjectCiCdSettingsUpdateInputBuilder inboundJobTokenScopeEnabled(final Boolean inboundJobTokenScopeEnabled) {
        this.inboundJobTokenScopeEnabled = inboundJobTokenScopeEnabled;
        return this;
    }

    public GitLabProjectCiCdSettingsUpdateInputBuilder pushRepositoryForJobTokenAllowed(final Boolean pushRepositoryForJobTokenAllowed) {
        this.pushRepositoryForJobTokenAllowed = pushRepositoryForJobTokenAllowed;
        return this;
    }

    public GitLabProjectCiCdSettingsUpdateInputBuilder crossProjectPushForJobTokenAllowed(final Boolean crossProjectPushForJobTokenAllowed) {
        this.crossProjectPushForJobTokenAllowed = crossProjectPushForJobTokenAllowed;
        return this;
    }

    public GitLabProjectCiCdSettingsUpdateInputBuilder displayPipelineVariables(final Boolean displayPipelineVariables) {
        this.displayPipelineVariables = displayPipelineVariables;
        return this;
    }

    public GitLabProjectCiCdSettingsUpdateInputBuilder skipBranchPipelinesForMrs(final Boolean skipBranchPipelinesForMrs) {
        this.skipBranchPipelinesForMrs = skipBranchPipelinesForMrs;
        return this;
    }

    public GitLabProjectCiCdSettingsUpdateInputBuilder pipelineVariablesMinimumOverrideRole(final String pipelineVariablesMinimumOverrideRole) {
        this.pipelineVariablesMinimumOverrideRole = pipelineVariablesMinimumOverrideRole;
        return this;
    }

    public GitLabProjectCiCdSettingsUpdateInputBuilder resourceGroupDefaultProcessMode(final GitLabResourceGroupsProcessMode resourceGroupDefaultProcessMode) {
        this.resourceGroupDefaultProcessMode = resourceGroupDefaultProcessMode;
        return this;
    }

    public GitLabProjectCiCdSettingsUpdateInputBuilder mergePipelinesEnabled(final Boolean mergePipelinesEnabled) {
        this.mergePipelinesEnabled = mergePipelinesEnabled;
        return this;
    }

    public GitLabProjectCiCdSettingsUpdateInputBuilder mergeTrainsEnabled(final Boolean mergeTrainsEnabled) {
        this.mergeTrainsEnabled = mergeTrainsEnabled;
        return this;
    }

    public GitLabProjectCiCdSettingsUpdateInputBuilder mergeTrainsSkipTrainAllowed(final Boolean mergeTrainsSkipTrainAllowed) {
        this.mergeTrainsSkipTrainAllowed = mergeTrainsSkipTrainAllowed;
        return this;
    }

    public GitLabProjectCiCdSettingsUpdateInputBuilder mergeTrainEnforcement(final GitLabMergeTrainEnforcement mergeTrainEnforcement) {
        this.mergeTrainEnforcement = mergeTrainEnforcement;
        return this;
    }

    public GitLabProjectCiCdSettingsUpdateInputBuilder maxPipelinesPerMergeTrain(final Integer maxPipelinesPerMergeTrain) {
        this.maxPipelinesPerMergeTrain = maxPipelinesPerMergeTrain;
        return this;
    }

    public GitLabProjectCiCdSettingsUpdateInput build() {
        return new GitLabProjectCiCdSettingsUpdateInput(clientMutationId, fullPath, groupRunnersEnabled, keepLatestArtifact, jobTokenScopeEnabled, inboundJobTokenScopeEnabled, pushRepositoryForJobTokenAllowed, crossProjectPushForJobTokenAllowed, displayPipelineVariables, skipBranchPipelinesForMrs, pipelineVariablesMinimumOverrideRole, resourceGroupDefaultProcessMode, mergePipelinesEnabled, mergeTrainsEnabled, mergeTrainsSkipTrainAllowed, mergeTrainEnforcement, maxPipelinesPerMergeTrain);
    }
}
