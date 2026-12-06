package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabPromoteToEpicInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        @Nullable String groupPath) {
    public GitLabPromoteToEpicInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("groupPath", groupPath)
                .build();
    }
}
