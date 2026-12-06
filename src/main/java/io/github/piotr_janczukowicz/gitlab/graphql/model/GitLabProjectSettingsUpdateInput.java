package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProjectSettingsUpdateInput(
        @Nullable String clientMutationId,
        String fullPath,
        @Nullable Boolean duoFeaturesEnabled,
        @Nullable Boolean toolApprovalForSessionEnabled,
        @Nullable Boolean duoAutoModeEnabled,
        @Nullable GitLabDuoContextExclusionSettingsInput duoContextExclusionSettings,
        @Experimental @Nullable Boolean webBasedCommitSigningEnabled,
        @Experimental @Nullable Boolean aiAuditEventsStorageEnabled,
        @Nullable Boolean duoSastVrWorkflowEnabled,
        @Nullable Boolean duoSastFpDetectionEnabled,
        @Nullable Boolean duoSecretDetectionFpEnabled) {
    public GitLabProjectSettingsUpdateInput {
        requireNonNull(fullPath, "fullPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value("duoFeaturesEnabled", duoFeaturesEnabled)
                .value("toolApprovalForSessionEnabled", toolApprovalForSessionEnabled)
                .value("duoAutoModeEnabled", duoAutoModeEnabled)
                .value(
                        "duoContextExclusionSettings",
                        duoContextExclusionSettings,
                        GitLabDuoContextExclusionSettingsInput::toVariable)
                .value("webBasedCommitSigningEnabled", webBasedCommitSigningEnabled)
                .value("aiAuditEventsStorageEnabled", aiAuditEventsStorageEnabled)
                .value("duoSastVrWorkflowEnabled", duoSastVrWorkflowEnabled)
                .value("duoSastFpDetectionEnabled", duoSastFpDetectionEnabled)
                .value("duoSecretDetectionFpEnabled", duoSecretDetectionFpEnabled)
                .build();
    }
}
