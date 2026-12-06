package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabIssueSetEpicInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        @Deprecated(since = "17.5") @Nullable OptionalNull<String> epicId) {
    public GitLabIssueSetEpicInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .clearable("epicId", epicId)
                .build();
    }
}
