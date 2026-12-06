package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateIterationInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private String id;
    private String title;
    private String description;
    private String startDate;
    private String dueDate;

    private GitLabUpdateIterationInputBuilder() {}

    public static GitLabUpdateIterationInputBuilder builder() {
        return new GitLabUpdateIterationInputBuilder();
    }

    public static GitLabUpdateIterationInputBuilder builder(final GitLabUpdateIterationInput from) {
        return new GitLabUpdateIterationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .id(from.id())
                .title(from.title())
                .description(from.description())
                .startDate(from.startDate())
                .dueDate(from.dueDate());
    }

    public GitLabUpdateIterationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateIterationInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabUpdateIterationInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabUpdateIterationInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabUpdateIterationInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabUpdateIterationInputBuilder startDate(final String startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabUpdateIterationInputBuilder dueDate(final String dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabUpdateIterationInput build() {
        return new GitLabUpdateIterationInput(clientMutationId, groupPath, id, title, description, startDate, dueDate);
    }
}
