package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestParticipantTodosFilter(
        @Nullable List<GitLabTodoActionEnum> action,
        @Nullable List<String> authorId,
        @Nullable List<String> projectId,
        @Nullable List<String> groupId,
        @Nullable List<GitLabTodoStateEnum> state,
        @Nullable Boolean isSnoozed,
        @Nullable List<GitLabTodoTargetEnum> type,
        @Nullable GitLabTodoSort sort) {
    public GitLabMergeRequestParticipantTodosFilter {
        action = ListUtils.copy(action);
        authorId = ListUtils.copy(authorId);
        projectId = ListUtils.copy(projectId);
        groupId = ListUtils.copy(groupId);
        state = ListUtils.copy(state);
        type = ListUtils.copy(type);
    }
}
