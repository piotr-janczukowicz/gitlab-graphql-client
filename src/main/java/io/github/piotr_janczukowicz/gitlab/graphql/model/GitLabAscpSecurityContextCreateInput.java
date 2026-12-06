package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAscpSecurityContextCreateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String componentId,
        String scanId,
        @Nullable String summary,
        @Nullable String authenticationModel,
        @Nullable String authorizationModel,
        @Nullable String dataSensitivity,
        @Nullable List<GitLabAscpSecurityBoundary> securityBoundary,
        List<GitLabAscpSecurityGuidelineInput> guidelines) {
    public GitLabAscpSecurityContextCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(componentId, "componentId");
        requireNonNull(scanId, "scanId");
        securityBoundary = ListUtils.copy(securityBoundary);
        guidelines = ListUtils.copyOf(guidelines, "guidelines");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("componentId", componentId)
                .value("scanId", scanId)
                .value("summary", summary)
                .value("authenticationModel", authenticationModel)
                .value("authorizationModel", authorizationModel)
                .value("dataSensitivity", dataSensitivity)
                .values("securityBoundary", securityBoundary, GitLabAscpSecurityBoundary::value)
                .values("guidelines", guidelines, GitLabAscpSecurityGuidelineInput::toVariable)
                .build();
    }
}
