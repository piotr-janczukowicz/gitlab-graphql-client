package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiSummarizeNewMergeRequestInput(
        String resourceId, @Nullable String sourceProjectId, String sourceBranch, String targetBranch) {
    public GitLabAiSummarizeNewMergeRequestInput {
        requireNonNull(resourceId, "resourceId");
        requireNonNull(sourceBranch, "sourceBranch");
        requireNonNull(targetBranch, "targetBranch");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("resourceId", resourceId)
                .value("sourceProjectId", sourceProjectId)
                .value("sourceBranch", sourceBranch)
                .value("targetBranch", targetBranch)
                .build();
    }
}
