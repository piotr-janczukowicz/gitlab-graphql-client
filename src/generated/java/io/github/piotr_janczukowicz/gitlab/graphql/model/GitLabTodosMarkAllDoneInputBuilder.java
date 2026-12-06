package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabTodosMarkAllDoneInputBuilder {

    private String clientMutationId;
    private String targetId;
    private List<String> authorId;
    private List<String> projectId;
    private List<String> groupId;
    private List<GitLabTodoActionEnum> action;
    private List<GitLabTodoTargetEnum> type;

    private GitLabTodosMarkAllDoneInputBuilder() {}

    public static GitLabTodosMarkAllDoneInputBuilder builder() {
        return new GitLabTodosMarkAllDoneInputBuilder();
    }

    public static GitLabTodosMarkAllDoneInputBuilder builder(final GitLabTodosMarkAllDoneInput from) {
        return new GitLabTodosMarkAllDoneInputBuilder()
                .clientMutationId(from.clientMutationId())
                .targetId(from.targetId())
                .authorId(from.authorId())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .action(from.action())
                .type(from.type());
    }

    public GitLabTodosMarkAllDoneInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTodosMarkAllDoneInputBuilder targetId(final String targetId) {
        this.targetId = targetId;
        return this;
    }

    public GitLabTodosMarkAllDoneInputBuilder authorId(final List<String> authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabTodosMarkAllDoneInputBuilder projectId(final List<String> projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabTodosMarkAllDoneInputBuilder groupId(final List<String> groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabTodosMarkAllDoneInputBuilder action(final List<GitLabTodoActionEnum> action) {
        this.action = action;
        return this;
    }

    public GitLabTodosMarkAllDoneInputBuilder type(final List<GitLabTodoTargetEnum> type) {
        this.type = type;
        return this;
    }

    public GitLabTodosMarkAllDoneInput build() {
        return new GitLabTodosMarkAllDoneInput(clientMutationId, targetId, authorId, projectId, groupId, action, type);
    }
}
