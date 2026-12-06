package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabProjectSecurityExclusionCreateInput(
        @Nullable String clientMutationId,
        String projectPath,
        GitLabExclusionTypeEnum type,
        GitLabExclusionScannerEnum scanner,
        String value,
        Boolean active,
        @Nullable String description) {
    public GitLabProjectSecurityExclusionCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(type, "type");
        requireNonNull(scanner, "scanner");
        requireNonNull(value, "value");
        requireNonNull(active, "active");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("type", type, GitLabExclusionTypeEnum::value)
                .value("scanner", scanner, GitLabExclusionScannerEnum::value)
                .value("value", value)
                .value("active", active)
                .value("description", description)
                .build();
    }
}
