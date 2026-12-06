package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestParticipantTodosFilterBuilder {

    private List<GitLabTodoActionEnum> action;
    private List<String> authorId;
    private List<String> projectId;
    private List<String> groupId;
    private List<GitLabTodoStateEnum> state;
    private Boolean isSnoozed;
    private List<GitLabTodoTargetEnum> type;
    private GitLabTodoSort sort;

    private GitLabMergeRequestParticipantTodosFilterBuilder() {}

    public static GitLabMergeRequestParticipantTodosFilterBuilder builder() {
        return new GitLabMergeRequestParticipantTodosFilterBuilder();
    }

    public static GitLabMergeRequestParticipantTodosFilterBuilder builder(final GitLabMergeRequestParticipantTodosFilter from) {
        return new GitLabMergeRequestParticipantTodosFilterBuilder()
                .action(from.action())
                .authorId(from.authorId())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .state(from.state())
                .isSnoozed(from.isSnoozed())
                .type(from.type())
                .sort(from.sort());
    }

    public GitLabMergeRequestParticipantTodosFilterBuilder action(final List<GitLabTodoActionEnum> action) {
        this.action = action;
        return this;
    }

    public GitLabMergeRequestParticipantTodosFilterBuilder authorId(final List<String> authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabMergeRequestParticipantTodosFilterBuilder projectId(final List<String> projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabMergeRequestParticipantTodosFilterBuilder groupId(final List<String> groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabMergeRequestParticipantTodosFilterBuilder state(final List<GitLabTodoStateEnum> state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestParticipantTodosFilterBuilder isSnoozed(final Boolean isSnoozed) {
        this.isSnoozed = isSnoozed;
        return this;
    }

    public GitLabMergeRequestParticipantTodosFilterBuilder type(final List<GitLabTodoTargetEnum> type) {
        this.type = type;
        return this;
    }

    public GitLabMergeRequestParticipantTodosFilterBuilder sort(final GitLabTodoSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestParticipantTodosFilter build() {
        return new GitLabMergeRequestParticipantTodosFilter(action, authorId, projectId, groupId, state, isSnoozed, type, sort);
    }
}
