package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAddOnUserTodosFilterBuilder {

    private List<GitLabTodoActionEnum> action;
    private List<String> authorId;
    private List<String> projectId;
    private List<String> groupId;
    private List<GitLabTodoStateEnum> state;
    private Boolean isSnoozed;
    private List<GitLabTodoTargetEnum> type;
    private GitLabTodoSort sort;

    private GitLabAddOnUserTodosFilterBuilder() {}

    public static GitLabAddOnUserTodosFilterBuilder builder() {
        return new GitLabAddOnUserTodosFilterBuilder();
    }

    public static GitLabAddOnUserTodosFilterBuilder builder(final GitLabAddOnUserTodosFilter from) {
        return new GitLabAddOnUserTodosFilterBuilder()
                .action(from.action())
                .authorId(from.authorId())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .state(from.state())
                .isSnoozed(from.isSnoozed())
                .type(from.type())
                .sort(from.sort());
    }

    public GitLabAddOnUserTodosFilterBuilder action(final List<GitLabTodoActionEnum> action) {
        this.action = action;
        return this;
    }

    public GitLabAddOnUserTodosFilterBuilder authorId(final List<String> authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabAddOnUserTodosFilterBuilder projectId(final List<String> projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAddOnUserTodosFilterBuilder groupId(final List<String> groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAddOnUserTodosFilterBuilder state(final List<GitLabTodoStateEnum> state) {
        this.state = state;
        return this;
    }

    public GitLabAddOnUserTodosFilterBuilder isSnoozed(final Boolean isSnoozed) {
        this.isSnoozed = isSnoozed;
        return this;
    }

    public GitLabAddOnUserTodosFilterBuilder type(final List<GitLabTodoTargetEnum> type) {
        this.type = type;
        return this;
    }

    public GitLabAddOnUserTodosFilterBuilder sort(final GitLabTodoSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabAddOnUserTodosFilter build() {
        return new GitLabAddOnUserTodosFilter(action, authorId, projectId, groupId, state, isSnoozed, type, sort);
    }
}
