package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateIterationInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String groupPath;
    private String iterationsCadenceId;
    private String title;
    private String description;
    private String startDate;
    private String dueDate;

    private GitLabCreateIterationInputBuilder() {}

    public static GitLabCreateIterationInputBuilder builder() {
        return new GitLabCreateIterationInputBuilder();
    }

    public static GitLabCreateIterationInputBuilder builder(final GitLabCreateIterationInput from) {
        return new GitLabCreateIterationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .groupPath(from.groupPath())
                .iterationsCadenceId(from.iterationsCadenceId())
                .title(from.title())
                .description(from.description())
                .startDate(from.startDate())
                .dueDate(from.dueDate());
    }

    public GitLabCreateIterationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateIterationInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCreateIterationInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabCreateIterationInputBuilder iterationsCadenceId(final String iterationsCadenceId) {
        this.iterationsCadenceId = iterationsCadenceId;
        return this;
    }

    public GitLabCreateIterationInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabCreateIterationInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCreateIterationInputBuilder startDate(final String startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabCreateIterationInputBuilder dueDate(final String dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabCreateIterationInput build() {
        return new GitLabCreateIterationInput(clientMutationId, projectPath, groupPath, iterationsCadenceId, title, description, startDate, dueDate);
    }
}
