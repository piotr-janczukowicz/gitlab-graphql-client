package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProjectSyncForkInput(@Nullable String clientMutationId, String projectPath, String targetBranch) {
    public GitLabProjectSyncForkInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(targetBranch, "targetBranch");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("targetBranch", targetBranch)
                .build();
    }
}
