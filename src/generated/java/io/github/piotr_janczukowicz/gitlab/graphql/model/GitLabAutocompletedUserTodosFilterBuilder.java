package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAutocompletedUserTodosFilterBuilder {

    private List<GitLabTodoActionEnum> action;
    private List<String> authorId;
    private List<String> projectId;
    private List<String> groupId;
    private List<GitLabTodoStateEnum> state;
    private Boolean isSnoozed;
    private List<GitLabTodoTargetEnum> type;
    private GitLabTodoSort sort;

    private GitLabAutocompletedUserTodosFilterBuilder() {}

    public static GitLabAutocompletedUserTodosFilterBuilder builder() {
        return new GitLabAutocompletedUserTodosFilterBuilder();
    }

    public static GitLabAutocompletedUserTodosFilterBuilder builder(final GitLabAutocompletedUserTodosFilter from) {
        return new GitLabAutocompletedUserTodosFilterBuilder()
                .action(from.action())
                .authorId(from.authorId())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .state(from.state())
                .isSnoozed(from.isSnoozed())
                .type(from.type())
                .sort(from.sort());
    }

    public GitLabAutocompletedUserTodosFilterBuilder action(final List<GitLabTodoActionEnum> action) {
        this.action = action;
        return this;
    }

    public GitLabAutocompletedUserTodosFilterBuilder authorId(final List<String> authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabAutocompletedUserTodosFilterBuilder projectId(final List<String> projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAutocompletedUserTodosFilterBuilder groupId(final List<String> groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAutocompletedUserTodosFilterBuilder state(final List<GitLabTodoStateEnum> state) {
        this.state = state;
        return this;
    }

    public GitLabAutocompletedUserTodosFilterBuilder isSnoozed(final Boolean isSnoozed) {
        this.isSnoozed = isSnoozed;
        return this;
    }

    public GitLabAutocompletedUserTodosFilterBuilder type(final List<GitLabTodoTargetEnum> type) {
        this.type = type;
        return this;
    }

    public GitLabAutocompletedUserTodosFilterBuilder sort(final GitLabTodoSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabAutocompletedUserTodosFilter build() {
        return new GitLabAutocompletedUserTodosFilter(action, authorId, projectId, groupId, state, isSnoozed, type, sort);
    }
}
