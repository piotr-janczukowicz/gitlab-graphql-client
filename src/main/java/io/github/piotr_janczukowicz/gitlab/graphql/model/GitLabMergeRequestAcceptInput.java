package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestAcceptInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        @Nullable GitLabMergeStrategyEnum strategy,
        @Nullable String commitMessage,
        String sha,
        @Nullable String squashCommitMessage,
        @Nullable Boolean shouldRemoveSourceBranch,
        @Nullable Boolean squash) {
    public GitLabMergeRequestAcceptInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        requireNonNull(sha, "sha");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("strategy", strategy, GitLabMergeStrategyEnum::value)
                .value("commitMessage", commitMessage)
                .value("sha", sha)
                .value("squashCommitMessage", squashCommitMessage)
                .value("shouldRemoveSourceBranch", shouldRemoveSourceBranch)
                .value("squash", squash)
                .build();
    }
}
