package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabIssueSetDueDateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        @Nullable OptionalNull<Instant> dueDate) {
    public GitLabIssueSetDueDateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .clearable("dueDate", dueDate, Object::toString)
                .build();
    }
}
