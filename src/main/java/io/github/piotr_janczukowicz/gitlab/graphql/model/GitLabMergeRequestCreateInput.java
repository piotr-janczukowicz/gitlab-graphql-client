package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestCreateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String title,
        String sourceBranch,
        String targetBranch,
        @Nullable String description,
        @Nullable List<String> labels,
        @Nullable Instant mergeAfter,
        @Experimental @Nullable Instant mergeBefore,
        @Nullable Boolean removeSourceBranch) {
    public GitLabMergeRequestCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(title, "title");
        requireNonNull(sourceBranch, "sourceBranch");
        requireNonNull(targetBranch, "targetBranch");
        labels = ListUtils.copy(labels);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("title", title)
                .value("sourceBranch", sourceBranch)
                .value("targetBranch", targetBranch)
                .value("description", description)
                .value("labels", labels)
                .value("mergeAfter", mergeAfter, Object::toString)
                .value("mergeBefore", mergeBefore, Object::toString)
                .value("removeSourceBranch", removeSourceBranch)
                .build();
    }
}
