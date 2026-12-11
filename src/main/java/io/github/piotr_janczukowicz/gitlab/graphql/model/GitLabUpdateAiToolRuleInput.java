package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabUpdateAiToolRuleInput(
        @Nullable String clientMutationId,
        @Experimental @Nullable GitLabAiBackgroundToolPermission backgroundAccess,
        @Experimental @Nullable GitLabAiToolPermission externalSurfaceAccess,
        String fullPath,
        @Nullable GitLabAiToolPermission localAccess,
        @Nullable String projectPath,
        String toolId,
        @Experimental @Nullable List<GitLabAiToolAccessType> unsetAccessTypes,
        @Nullable GitLabAiToolPermission webAccess) {
    public GitLabUpdateAiToolRuleInput {
        requireNonNull(fullPath, "fullPath");
        requireNonNull(toolId, "toolId");
        unsetAccessTypes = ListUtils.copy(unsetAccessTypes);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("backgroundAccess", backgroundAccess, GitLabAiBackgroundToolPermission::value)
                .value("externalSurfaceAccess", externalSurfaceAccess, GitLabAiToolPermission::value)
                .value("fullPath", fullPath)
                .value("localAccess", localAccess, GitLabAiToolPermission::value)
                .value("projectPath", projectPath)
                .value("toolId", toolId)
                .values("unsetAccessTypes", unsetAccessTypes, GitLabAiToolAccessType::value)
                .value("webAccess", webAccess, GitLabAiToolPermission::value)
                .build();
    }
}
