package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateRequirementInputBuilder {

    private String clientMutationId;
    private String title;
    private String description;
    private String projectPath;

    private GitLabCreateRequirementInputBuilder() {}

    public static GitLabCreateRequirementInputBuilder builder() {
        return new GitLabCreateRequirementInputBuilder();
    }

    public static GitLabCreateRequirementInputBuilder builder(final GitLabCreateRequirementInput from) {
        return new GitLabCreateRequirementInputBuilder()
                .clientMutationId(from.clientMutationId())
                .title(from.title())
                .description(from.description())
                .projectPath(from.projectPath());
    }

    public GitLabCreateRequirementInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateRequirementInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabCreateRequirementInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCreateRequirementInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCreateRequirementInput build() {
        return new GitLabCreateRequirementInput(clientMutationId, title, description, projectPath);
    }
}
