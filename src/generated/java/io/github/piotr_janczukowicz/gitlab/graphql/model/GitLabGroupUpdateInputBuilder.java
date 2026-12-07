package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupUpdateInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private Boolean lockMathRenderingLimitsEnabled;
    private Boolean mathRenderingLimitsEnabled;
    private String name;
    private String path;
    private GitLabSharedRunnersSetting sharedRunnersSetting;
    private String stepUpAuthRequiredOauthProvider;
    private GitLabVisibilityLevelsEnum visibility;
    private Boolean duoFeaturesEnabled;
    private Boolean lockDuoFeaturesEnabled;
    private Boolean webBasedCommitSigningEnabled;
    private Boolean aiAuditEventsStorageEnabled;
    private Boolean lockAiAuditEventsStorageEnabled;
    private Boolean aiGovernanceDapDashboardEnabled;
    private Boolean lockAiGovernanceDapDashboardEnabled;
    private Boolean aiGovernanceExternalAgentsDashboardEnabled;
    private Boolean lockAiGovernanceExternalAgentsDashboardEnabled;
    private Boolean aiGovernanceMcpAuditingEnabled;
    private Boolean lockAiGovernanceMcpAuditingEnabled;
    private Boolean toolApprovalForSessionEnabled;
    private Boolean lockToolApprovalForSessionEnabled;
    private Boolean duoAutoModeEnabled;
    private Boolean lockDuoAutoModeEnabled;
    private Boolean builtInProjectTemplatesEnabled;
    private Boolean lockBuiltInProjectTemplatesEnabled;

    private GitLabGroupUpdateInputBuilder() {}

    public static GitLabGroupUpdateInputBuilder builder() {
        return new GitLabGroupUpdateInputBuilder();
    }

    public static GitLabGroupUpdateInputBuilder builder(final GitLabGroupUpdateInput from) {
        return new GitLabGroupUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .lockMathRenderingLimitsEnabled(from.lockMathRenderingLimitsEnabled())
                .mathRenderingLimitsEnabled(from.mathRenderingLimitsEnabled())
                .name(from.name())
                .path(from.path())
                .sharedRunnersSetting(from.sharedRunnersSetting())
                .stepUpAuthRequiredOauthProvider(from.stepUpAuthRequiredOauthProvider())
                .visibility(from.visibility())
                .duoFeaturesEnabled(from.duoFeaturesEnabled())
                .lockDuoFeaturesEnabled(from.lockDuoFeaturesEnabled())
                .webBasedCommitSigningEnabled(from.webBasedCommitSigningEnabled())
                .aiAuditEventsStorageEnabled(from.aiAuditEventsStorageEnabled())
                .lockAiAuditEventsStorageEnabled(from.lockAiAuditEventsStorageEnabled())
                .aiGovernanceDapDashboardEnabled(from.aiGovernanceDapDashboardEnabled())
                .lockAiGovernanceDapDashboardEnabled(from.lockAiGovernanceDapDashboardEnabled())
                .aiGovernanceExternalAgentsDashboardEnabled(from.aiGovernanceExternalAgentsDashboardEnabled())
                .lockAiGovernanceExternalAgentsDashboardEnabled(from.lockAiGovernanceExternalAgentsDashboardEnabled())
                .aiGovernanceMcpAuditingEnabled(from.aiGovernanceMcpAuditingEnabled())
                .lockAiGovernanceMcpAuditingEnabled(from.lockAiGovernanceMcpAuditingEnabled())
                .toolApprovalForSessionEnabled(from.toolApprovalForSessionEnabled())
                .lockToolApprovalForSessionEnabled(from.lockToolApprovalForSessionEnabled())
                .duoAutoModeEnabled(from.duoAutoModeEnabled())
                .lockDuoAutoModeEnabled(from.lockDuoAutoModeEnabled())
                .builtInProjectTemplatesEnabled(from.builtInProjectTemplatesEnabled())
                .lockBuiltInProjectTemplatesEnabled(from.lockBuiltInProjectTemplatesEnabled());
    }

    public GitLabGroupUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGroupUpdateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabGroupUpdateInputBuilder lockMathRenderingLimitsEnabled(final Boolean lockMathRenderingLimitsEnabled) {
        this.lockMathRenderingLimitsEnabled = lockMathRenderingLimitsEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder mathRenderingLimitsEnabled(final Boolean mathRenderingLimitsEnabled) {
        this.mathRenderingLimitsEnabled = mathRenderingLimitsEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupUpdateInputBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabGroupUpdateInputBuilder sharedRunnersSetting(final GitLabSharedRunnersSetting sharedRunnersSetting) {
        this.sharedRunnersSetting = sharedRunnersSetting;
        return this;
    }

    public GitLabGroupUpdateInputBuilder stepUpAuthRequiredOauthProvider(final String stepUpAuthRequiredOauthProvider) {
        this.stepUpAuthRequiredOauthProvider = stepUpAuthRequiredOauthProvider;
        return this;
    }

    public GitLabGroupUpdateInputBuilder visibility(final GitLabVisibilityLevelsEnum visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabGroupUpdateInputBuilder duoFeaturesEnabled(final Boolean duoFeaturesEnabled) {
        this.duoFeaturesEnabled = duoFeaturesEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder lockDuoFeaturesEnabled(final Boolean lockDuoFeaturesEnabled) {
        this.lockDuoFeaturesEnabled = lockDuoFeaturesEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder webBasedCommitSigningEnabled(final Boolean webBasedCommitSigningEnabled) {
        this.webBasedCommitSigningEnabled = webBasedCommitSigningEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder aiAuditEventsStorageEnabled(final Boolean aiAuditEventsStorageEnabled) {
        this.aiAuditEventsStorageEnabled = aiAuditEventsStorageEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder lockAiAuditEventsStorageEnabled(final Boolean lockAiAuditEventsStorageEnabled) {
        this.lockAiAuditEventsStorageEnabled = lockAiAuditEventsStorageEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder aiGovernanceDapDashboardEnabled(final Boolean aiGovernanceDapDashboardEnabled) {
        this.aiGovernanceDapDashboardEnabled = aiGovernanceDapDashboardEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder lockAiGovernanceDapDashboardEnabled(final Boolean lockAiGovernanceDapDashboardEnabled) {
        this.lockAiGovernanceDapDashboardEnabled = lockAiGovernanceDapDashboardEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder aiGovernanceExternalAgentsDashboardEnabled(final Boolean aiGovernanceExternalAgentsDashboardEnabled) {
        this.aiGovernanceExternalAgentsDashboardEnabled = aiGovernanceExternalAgentsDashboardEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder lockAiGovernanceExternalAgentsDashboardEnabled(final Boolean lockAiGovernanceExternalAgentsDashboardEnabled) {
        this.lockAiGovernanceExternalAgentsDashboardEnabled = lockAiGovernanceExternalAgentsDashboardEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder aiGovernanceMcpAuditingEnabled(final Boolean aiGovernanceMcpAuditingEnabled) {
        this.aiGovernanceMcpAuditingEnabled = aiGovernanceMcpAuditingEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder lockAiGovernanceMcpAuditingEnabled(final Boolean lockAiGovernanceMcpAuditingEnabled) {
        this.lockAiGovernanceMcpAuditingEnabled = lockAiGovernanceMcpAuditingEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder toolApprovalForSessionEnabled(final Boolean toolApprovalForSessionEnabled) {
        this.toolApprovalForSessionEnabled = toolApprovalForSessionEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder lockToolApprovalForSessionEnabled(final Boolean lockToolApprovalForSessionEnabled) {
        this.lockToolApprovalForSessionEnabled = lockToolApprovalForSessionEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder duoAutoModeEnabled(final Boolean duoAutoModeEnabled) {
        this.duoAutoModeEnabled = duoAutoModeEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder lockDuoAutoModeEnabled(final Boolean lockDuoAutoModeEnabled) {
        this.lockDuoAutoModeEnabled = lockDuoAutoModeEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder builtInProjectTemplatesEnabled(final Boolean builtInProjectTemplatesEnabled) {
        this.builtInProjectTemplatesEnabled = builtInProjectTemplatesEnabled;
        return this;
    }

    public GitLabGroupUpdateInputBuilder lockBuiltInProjectTemplatesEnabled(final Boolean lockBuiltInProjectTemplatesEnabled) {
        this.lockBuiltInProjectTemplatesEnabled = lockBuiltInProjectTemplatesEnabled;
        return this;
    }

    public GitLabGroupUpdateInput build() {
        return new GitLabGroupUpdateInput(clientMutationId, fullPath, lockMathRenderingLimitsEnabled, mathRenderingLimitsEnabled, name, path, sharedRunnersSetting, stepUpAuthRequiredOauthProvider, visibility, duoFeaturesEnabled, lockDuoFeaturesEnabled, webBasedCommitSigningEnabled, aiAuditEventsStorageEnabled, lockAiAuditEventsStorageEnabled, aiGovernanceDapDashboardEnabled, lockAiGovernanceDapDashboardEnabled, aiGovernanceExternalAgentsDashboardEnabled, lockAiGovernanceExternalAgentsDashboardEnabled, aiGovernanceMcpAuditingEnabled, lockAiGovernanceMcpAuditingEnabled, toolApprovalForSessionEnabled, lockToolApprovalForSessionEnabled, duoAutoModeEnabled, lockDuoAutoModeEnabled, builtInProjectTemplatesEnabled, lockBuiltInProjectTemplatesEnabled);
    }
}
