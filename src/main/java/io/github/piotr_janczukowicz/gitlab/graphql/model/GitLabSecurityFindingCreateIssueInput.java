package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSecurityFindingCreateIssueInput(
        @Nullable String clientMutationId, String uuid, String project) {
    public GitLabSecurityFindingCreateIssueInput {
        requireNonNull(uuid, "uuid");
        requireNonNull(project, "project");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("uuid", uuid)
                .value("project", project)
                .build();
    }
}
