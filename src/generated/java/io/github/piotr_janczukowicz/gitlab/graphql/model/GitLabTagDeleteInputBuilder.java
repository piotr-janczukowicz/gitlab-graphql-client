package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTagDeleteInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String name;

    private GitLabTagDeleteInputBuilder() {}

    public static GitLabTagDeleteInputBuilder builder() {
        return new GitLabTagDeleteInputBuilder();
    }

    public static GitLabTagDeleteInputBuilder builder(final GitLabTagDeleteInput from) {
        return new GitLabTagDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .name(from.name());
    }

    public GitLabTagDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTagDeleteInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabTagDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabTagDeleteInput build() {
        return new GitLabTagDeleteInput(clientMutationId, projectPath, name);
    }
}
