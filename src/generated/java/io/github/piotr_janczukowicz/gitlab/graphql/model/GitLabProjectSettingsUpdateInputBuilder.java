package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSettingsUpdateInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private Boolean duoFeaturesEnabled;
    private Boolean toolApprovalForSessionEnabled;
    private Boolean duoAutoModeEnabled;
    private GitLabDuoContextExclusionSettingsInput duoContextExclusionSettings;
    private Boolean webBasedCommitSigningEnabled;
    private Boolean aiAuditEventsStorageEnabled;
    private Boolean aiGovernanceDapDashboardEnabled;
    private Boolean aiGovernanceExternalAgentsDashboardEnabled;
    private Boolean aiGovernanceMcpAuditingEnabled;
    private Boolean duoSastVrWorkflowEnabled;
    private Boolean duoSastFpDetectionEnabled;
    private Boolean duoSecretDetectionFpEnabled;

    private GitLabProjectSettingsUpdateInputBuilder() {}

    public static GitLabProjectSettingsUpdateInputBuilder builder() {
        return new GitLabProjectSettingsUpdateInputBuilder();
    }

    public static GitLabProjectSettingsUpdateInputBuilder builder(final GitLabProjectSettingsUpdateInput from) {
        return new GitLabProjectSettingsUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .duoFeaturesEnabled(from.duoFeaturesEnabled())
                .toolApprovalForSessionEnabled(from.toolApprovalForSessionEnabled())
                .duoAutoModeEnabled(from.duoAutoModeEnabled())
                .duoContextExclusionSettings(from.duoContextExclusionSettings())
                .webBasedCommitSigningEnabled(from.webBasedCommitSigningEnabled())
                .aiAuditEventsStorageEnabled(from.aiAuditEventsStorageEnabled())
                .aiGovernanceDapDashboardEnabled(from.aiGovernanceDapDashboardEnabled())
                .aiGovernanceExternalAgentsDashboardEnabled(from.aiGovernanceExternalAgentsDashboardEnabled())
                .aiGovernanceMcpAuditingEnabled(from.aiGovernanceMcpAuditingEnabled())
                .duoSastVrWorkflowEnabled(from.duoSastVrWorkflowEnabled())
                .duoSastFpDetectionEnabled(from.duoSastFpDetectionEnabled())
                .duoSecretDetectionFpEnabled(from.duoSecretDetectionFpEnabled());
    }

    public GitLabProjectSettingsUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSettingsUpdateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabProjectSettingsUpdateInputBuilder duoFeaturesEnabled(final Boolean duoFeaturesEnabled) {
        this.duoFeaturesEnabled = duoFeaturesEnabled;
        return this;
    }

    public GitLabProjectSettingsUpdateInputBuilder toolApprovalForSessionEnabled(final Boolean toolApprovalForSessionEnabled) {
        this.toolApprovalForSessionEnabled = toolApprovalForSessionEnabled;
        return this;
    }

    public GitLabProjectSettingsUpdateInputBuilder duoAutoModeEnabled(final Boolean duoAutoModeEnabled) {
        this.duoAutoModeEnabled = duoAutoModeEnabled;
        return this;
    }

    public GitLabProjectSettingsUpdateInputBuilder duoContextExclusionSettings(final GitLabDuoContextExclusionSettingsInput duoContextExclusionSettings) {
        this.duoContextExclusionSettings = duoContextExclusionSettings;
        return this;
    }

    public GitLabProjectSettingsUpdateInputBuilder webBasedCommitSigningEnabled(final Boolean webBasedCommitSigningEnabled) {
        this.webBasedCommitSigningEnabled = webBasedCommitSigningEnabled;
        return this;
    }

    public GitLabProjectSettingsUpdateInputBuilder aiAuditEventsStorageEnabled(final Boolean aiAuditEventsStorageEnabled) {
        this.aiAuditEventsStorageEnabled = aiAuditEventsStorageEnabled;
        return this;
    }

    public GitLabProjectSettingsUpdateInputBuilder aiGovernanceDapDashboardEnabled(final Boolean aiGovernanceDapDashboardEnabled) {
        this.aiGovernanceDapDashboardEnabled = aiGovernanceDapDashboardEnabled;
        return this;
    }

    public GitLabProjectSettingsUpdateInputBuilder aiGovernanceExternalAgentsDashboardEnabled(final Boolean aiGovernanceExternalAgentsDashboardEnabled) {
        this.aiGovernanceExternalAgentsDashboardEnabled = aiGovernanceExternalAgentsDashboardEnabled;
        return this;
    }

    public GitLabProjectSettingsUpdateInputBuilder aiGovernanceMcpAuditingEnabled(final Boolean aiGovernanceMcpAuditingEnabled) {
        this.aiGovernanceMcpAuditingEnabled = aiGovernanceMcpAuditingEnabled;
        return this;
    }

    public GitLabProjectSettingsUpdateInputBuilder duoSastVrWorkflowEnabled(final Boolean duoSastVrWorkflowEnabled) {
        this.duoSastVrWorkflowEnabled = duoSastVrWorkflowEnabled;
        return this;
    }

    public GitLabProjectSettingsUpdateInputBuilder duoSastFpDetectionEnabled(final Boolean duoSastFpDetectionEnabled) {
        this.duoSastFpDetectionEnabled = duoSastFpDetectionEnabled;
        return this;
    }

    public GitLabProjectSettingsUpdateInputBuilder duoSecretDetectionFpEnabled(final Boolean duoSecretDetectionFpEnabled) {
        this.duoSecretDetectionFpEnabled = duoSecretDetectionFpEnabled;
        return this;
    }

    public GitLabProjectSettingsUpdateInput build() {
        return new GitLabProjectSettingsUpdateInput(clientMutationId, fullPath, duoFeaturesEnabled, toolApprovalForSessionEnabled, duoAutoModeEnabled, duoContextExclusionSettings, webBasedCommitSigningEnabled, aiAuditEventsStorageEnabled, aiGovernanceDapDashboardEnabled, aiGovernanceExternalAgentsDashboardEnabled, aiGovernanceMcpAuditingEnabled, duoSastVrWorkflowEnabled, duoSastFpDetectionEnabled, duoSecretDetectionFpEnabled);
    }
}
