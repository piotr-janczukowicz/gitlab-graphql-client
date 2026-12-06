package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestReviewerTodosFilterBuilder {

    private List<GitLabTodoActionEnum> action;
    private List<String> authorId;
    private List<String> projectId;
    private List<String> groupId;
    private List<GitLabTodoStateEnum> state;
    private Boolean isSnoozed;
    private List<GitLabTodoTargetEnum> type;
    private GitLabTodoSort sort;

    private GitLabMergeRequestReviewerTodosFilterBuilder() {}

    public static GitLabMergeRequestReviewerTodosFilterBuilder builder() {
        return new GitLabMergeRequestReviewerTodosFilterBuilder();
    }

    public static GitLabMergeRequestReviewerTodosFilterBuilder builder(final GitLabMergeRequestReviewerTodosFilter from) {
        return new GitLabMergeRequestReviewerTodosFilterBuilder()
                .action(from.action())
                .authorId(from.authorId())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .state(from.state())
                .isSnoozed(from.isSnoozed())
                .type(from.type())
                .sort(from.sort());
    }

    public GitLabMergeRequestReviewerTodosFilterBuilder action(final List<GitLabTodoActionEnum> action) {
        this.action = action;
        return this;
    }

    public GitLabMergeRequestReviewerTodosFilterBuilder authorId(final List<String> authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabMergeRequestReviewerTodosFilterBuilder projectId(final List<String> projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabMergeRequestReviewerTodosFilterBuilder groupId(final List<String> groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabMergeRequestReviewerTodosFilterBuilder state(final List<GitLabTodoStateEnum> state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestReviewerTodosFilterBuilder isSnoozed(final Boolean isSnoozed) {
        this.isSnoozed = isSnoozed;
        return this;
    }

    public GitLabMergeRequestReviewerTodosFilterBuilder type(final List<GitLabTodoTargetEnum> type) {
        this.type = type;
        return this;
    }

    public GitLabMergeRequestReviewerTodosFilterBuilder sort(final GitLabTodoSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestReviewerTodosFilter build() {
        return new GitLabMergeRequestReviewerTodosFilter(action, authorId, projectId, groupId, state, isSnoozed, type, sort);
    }
}
