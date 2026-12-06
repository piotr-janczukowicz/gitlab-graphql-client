package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabTodosMarkAllDoneInput(
        @Nullable String clientMutationId,
        @Nullable String targetId,
        @Nullable List<String> authorId,
        @Nullable List<String> projectId,
        @Nullable List<String> groupId,
        @Nullable List<GitLabTodoActionEnum> action,
        @Nullable List<GitLabTodoTargetEnum> type) {
    public GitLabTodosMarkAllDoneInput {
        authorId = ListUtils.copy(authorId);
        projectId = ListUtils.copy(projectId);
        groupId = ListUtils.copy(groupId);
        action = ListUtils.copy(action);
        type = ListUtils.copy(type);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("targetId", targetId)
                .value("authorId", authorId)
                .value("projectId", projectId)
                .value("groupId", groupId)
                .values("action", action, GitLabTodoActionEnum::value)
                .values("type", type, GitLabTodoTargetEnum::value)
                .build();
    }
}
