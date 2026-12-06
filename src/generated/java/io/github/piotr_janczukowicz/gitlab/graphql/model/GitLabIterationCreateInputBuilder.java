package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIterationCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String groupPath;
    private String iterationsCadenceId;
    private String title;
    private String description;
    private String startDate;
    private String dueDate;

    private GitLabIterationCreateInputBuilder() {}

    public static GitLabIterationCreateInputBuilder builder() {
        return new GitLabIterationCreateInputBuilder();
    }

    public static GitLabIterationCreateInputBuilder builder(final GitLabIterationCreateInput from) {
        return new GitLabIterationCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .groupPath(from.groupPath())
                .iterationsCadenceId(from.iterationsCadenceId())
                .title(from.title())
                .description(from.description())
                .startDate(from.startDate())
                .dueDate(from.dueDate());
    }

    public GitLabIterationCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIterationCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabIterationCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabIterationCreateInputBuilder iterationsCadenceId(final String iterationsCadenceId) {
        this.iterationsCadenceId = iterationsCadenceId;
        return this;
    }

    public GitLabIterationCreateInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabIterationCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabIterationCreateInputBuilder startDate(final String startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabIterationCreateInputBuilder dueDate(final String dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabIterationCreateInput build() {
        return new GitLabIterationCreateInput(clientMutationId, projectPath, groupPath, iterationsCadenceId, title, description, startDate, dueDate);
    }
}
