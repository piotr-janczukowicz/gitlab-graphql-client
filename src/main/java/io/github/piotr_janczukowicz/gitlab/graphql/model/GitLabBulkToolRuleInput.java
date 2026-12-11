package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabBulkToolRuleInput(
        String toolId,
        @Nullable GitLabAiToolPermission webAccess,
        @Nullable GitLabAiToolPermission localAccess,
        @Experimental @Nullable GitLabAiBackgroundToolPermission backgroundAccess,
        @Experimental @Nullable GitLabAiToolPermission externalSurfaceAccess) {
    public GitLabBulkToolRuleInput {
        requireNonNull(toolId, "toolId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("toolId", toolId)
                .value("webAccess", webAccess, GitLabAiToolPermission::value)
                .value("localAccess", localAccess, GitLabAiToolPermission::value)
                .value("backgroundAccess", backgroundAccess, GitLabAiBackgroundToolPermission::value)
                .value("externalSurfaceAccess", externalSurfaceAccess, GitLabAiToolPermission::value)
                .build();
    }
}
