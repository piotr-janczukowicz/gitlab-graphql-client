package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestReviewerRereviewInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        String userId,
        @Experimental @Nullable GitLabDuoCodeReviewLevel duoCodeReviewLevel) {
    public GitLabMergeRequestReviewerRereviewInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        requireNonNull(userId, "userId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("userId", userId)
                .value("duoCodeReviewLevel", duoCodeReviewLevel, GitLabDuoCodeReviewLevel::value)
                .build();
    }
}
