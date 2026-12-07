package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabGroupUpdateInput(
        @Nullable String clientMutationId,
        String fullPath,
        @Nullable Boolean lockMathRenderingLimitsEnabled,
        @Nullable Boolean mathRenderingLimitsEnabled,
        @Nullable String name,
        @Nullable String path,
        @Nullable GitLabSharedRunnersSetting sharedRunnersSetting,
        @Nullable String stepUpAuthRequiredOauthProvider,
        @Nullable GitLabVisibilityLevelsEnum visibility,
        @Experimental @Nullable Boolean duoFeaturesEnabled,
        @Experimental @Nullable Boolean lockDuoFeaturesEnabled,
        @Experimental @Nullable Boolean webBasedCommitSigningEnabled,
        @Experimental @Nullable Boolean aiAuditEventsStorageEnabled,
        @Experimental @Nullable Boolean lockAiAuditEventsStorageEnabled,
        @Experimental @Nullable Boolean aiGovernanceDapDashboardEnabled,
        @Experimental @Nullable Boolean lockAiGovernanceDapDashboardEnabled,
        @Experimental @Nullable Boolean aiGovernanceExternalAgentsDashboardEnabled,
        @Experimental @Nullable Boolean lockAiGovernanceExternalAgentsDashboardEnabled,
        @Experimental @Nullable Boolean aiGovernanceMcpAuditingEnabled,
        @Experimental @Nullable Boolean lockAiGovernanceMcpAuditingEnabled,
        @Experimental @Nullable Boolean toolApprovalForSessionEnabled,
        @Experimental @Nullable Boolean lockToolApprovalForSessionEnabled,
        @Experimental @Nullable Boolean duoAutoModeEnabled,
        @Experimental @Nullable Boolean lockDuoAutoModeEnabled,
        @Experimental @Nullable Boolean builtInProjectTemplatesEnabled,
        @Experimental @Nullable Boolean lockBuiltInProjectTemplatesEnabled) {
    public GitLabGroupUpdateInput {
        requireNonNull(fullPath, "fullPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value("lockMathRenderingLimitsEnabled", lockMathRenderingLimitsEnabled)
                .value("mathRenderingLimitsEnabled", mathRenderingLimitsEnabled)
                .value("name", name)
                .value("path", path)
                .value("sharedRunnersSetting", sharedRunnersSetting, GitLabSharedRunnersSetting::value)
                .value("stepUpAuthRequiredOauthProvider", stepUpAuthRequiredOauthProvider)
                .value("visibility", visibility, GitLabVisibilityLevelsEnum::value)
                .value("duoFeaturesEnabled", duoFeaturesEnabled)
                .value("lockDuoFeaturesEnabled", lockDuoFeaturesEnabled)
                .value("webBasedCommitSigningEnabled", webBasedCommitSigningEnabled)
                .value("aiAuditEventsStorageEnabled", aiAuditEventsStorageEnabled)
                .value("lockAiAuditEventsStorageEnabled", lockAiAuditEventsStorageEnabled)
                .value("aiGovernanceDapDashboardEnabled", aiGovernanceDapDashboardEnabled)
                .value("lockAiGovernanceDapDashboardEnabled", lockAiGovernanceDapDashboardEnabled)
                .value("aiGovernanceExternalAgentsDashboardEnabled", aiGovernanceExternalAgentsDashboardEnabled)
                .value("lockAiGovernanceExternalAgentsDashboardEnabled", lockAiGovernanceExternalAgentsDashboardEnabled)
                .value("aiGovernanceMcpAuditingEnabled", aiGovernanceMcpAuditingEnabled)
                .value("lockAiGovernanceMcpAuditingEnabled", lockAiGovernanceMcpAuditingEnabled)
                .value("toolApprovalForSessionEnabled", toolApprovalForSessionEnabled)
                .value("lockToolApprovalForSessionEnabled", lockToolApprovalForSessionEnabled)
                .value("duoAutoModeEnabled", duoAutoModeEnabled)
                .value("lockDuoAutoModeEnabled", lockDuoAutoModeEnabled)
                .value("builtInProjectTemplatesEnabled", builtInProjectTemplatesEnabled)
                .value("lockBuiltInProjectTemplatesEnabled", lockBuiltInProjectTemplatesEnabled)
                .build();
    }
}
