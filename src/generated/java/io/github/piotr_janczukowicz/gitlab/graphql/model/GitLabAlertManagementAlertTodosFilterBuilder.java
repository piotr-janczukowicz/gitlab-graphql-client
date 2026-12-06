package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAlertManagementAlertTodosFilterBuilder {

    private List<GitLabTodoActionEnum> action;
    private List<String> authorId;
    private List<String> projectId;
    private List<String> groupId;
    private List<GitLabTodoStateEnum> state;
    private Boolean isSnoozed;
    private List<GitLabTodoTargetEnum> type;
    private GitLabTodoSort sort;

    private GitLabAlertManagementAlertTodosFilterBuilder() {}

    public static GitLabAlertManagementAlertTodosFilterBuilder builder() {
        return new GitLabAlertManagementAlertTodosFilterBuilder();
    }

    public static GitLabAlertManagementAlertTodosFilterBuilder builder(final GitLabAlertManagementAlertTodosFilter from) {
        return new GitLabAlertManagementAlertTodosFilterBuilder()
                .action(from.action())
                .authorId(from.authorId())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .state(from.state())
                .isSnoozed(from.isSnoozed())
                .type(from.type())
                .sort(from.sort());
    }

    public GitLabAlertManagementAlertTodosFilterBuilder action(final List<GitLabTodoActionEnum> action) {
        this.action = action;
        return this;
    }

    public GitLabAlertManagementAlertTodosFilterBuilder authorId(final List<String> authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabAlertManagementAlertTodosFilterBuilder projectId(final List<String> projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAlertManagementAlertTodosFilterBuilder groupId(final List<String> groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAlertManagementAlertTodosFilterBuilder state(final List<GitLabTodoStateEnum> state) {
        this.state = state;
        return this;
    }

    public GitLabAlertManagementAlertTodosFilterBuilder isSnoozed(final Boolean isSnoozed) {
        this.isSnoozed = isSnoozed;
        return this;
    }

    public GitLabAlertManagementAlertTodosFilterBuilder type(final List<GitLabTodoTargetEnum> type) {
        this.type = type;
        return this;
    }

    public GitLabAlertManagementAlertTodosFilterBuilder sort(final GitLabTodoSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabAlertManagementAlertTodosFilter build() {
        return new GitLabAlertManagementAlertTodosFilter(action, authorId, projectId, groupId, state, isSnoozed, type, sort);
    }
}
