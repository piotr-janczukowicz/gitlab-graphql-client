package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestSetReviewersInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        List<String> reviewerUsernames,
        @Nullable GitLabMutationOperationMode operationMode) {
    public GitLabMergeRequestSetReviewersInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        reviewerUsernames = ListUtils.copyOf(reviewerUsernames, "reviewerUsernames");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("reviewerUsernames", reviewerUsernames)
                .value("operationMode", operationMode, GitLabMutationOperationMode::value)
                .build();
    }
}
