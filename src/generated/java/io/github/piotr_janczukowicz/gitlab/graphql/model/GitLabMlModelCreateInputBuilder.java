package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlModelCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String name;
    private String description;

    private GitLabMlModelCreateInputBuilder() {}

    public static GitLabMlModelCreateInputBuilder builder() {
        return new GitLabMlModelCreateInputBuilder();
    }

    public static GitLabMlModelCreateInputBuilder builder(final GitLabMlModelCreateInput from) {
        return new GitLabMlModelCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .name(from.name())
                .description(from.description());
    }

    public GitLabMlModelCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMlModelCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMlModelCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMlModelCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMlModelCreateInput build() {
        return new GitLabMlModelCreateInput(clientMutationId, projectPath, name, description);
    }
}
