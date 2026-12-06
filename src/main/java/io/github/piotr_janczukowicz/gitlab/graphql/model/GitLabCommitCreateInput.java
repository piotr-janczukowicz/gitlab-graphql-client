package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCommitCreateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String branch,
        @Nullable String startBranch,
        @Nullable String startSha,
        @Nullable String startProjectPath,
        String message,
        @Nullable List<GitLabCommitAction> actions,
        @Nullable Boolean allowEmpty) {
    public GitLabCommitCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(branch, "branch");
        requireNonNull(message, "message");
        actions = ListUtils.copy(actions);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("branch", branch)
                .value("startBranch", startBranch)
                .value("startSha", startSha)
                .value("startProjectPath", startProjectPath)
                .value("message", message)
                .values("actions", actions, GitLabCommitAction::toVariable)
                .value("allowEmpty", allowEmpty)
                .build();
    }
}
