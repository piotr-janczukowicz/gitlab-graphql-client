package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabLabelCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String groupPath;
    private String title;
    private String description;
    private String color;

    private GitLabLabelCreateInputBuilder() {}

    public static GitLabLabelCreateInputBuilder builder() {
        return new GitLabLabelCreateInputBuilder();
    }

    public static GitLabLabelCreateInputBuilder builder(final GitLabLabelCreateInput from) {
        return new GitLabLabelCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .groupPath(from.groupPath())
                .title(from.title())
                .description(from.description())
                .color(from.color());
    }

    public GitLabLabelCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabLabelCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabLabelCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabLabelCreateInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabLabelCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabLabelCreateInputBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabLabelCreateInput build() {
        return new GitLabLabelCreateInput(clientMutationId, projectPath, groupPath, title, description, color);
    }
}
