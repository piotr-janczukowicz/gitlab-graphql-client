package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralNpmDistTagDeleteInputBuilder {

    private String clientMutationId;
    private String name;
    private String id;

    private GitLabArtifactCentralNpmDistTagDeleteInputBuilder() {}

    public static GitLabArtifactCentralNpmDistTagDeleteInputBuilder builder() {
        return new GitLabArtifactCentralNpmDistTagDeleteInputBuilder();
    }

    public static GitLabArtifactCentralNpmDistTagDeleteInputBuilder builder(final GitLabArtifactCentralNpmDistTagDeleteInput from) {
        return new GitLabArtifactCentralNpmDistTagDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .id(from.id());
    }

    public GitLabArtifactCentralNpmDistTagDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralNpmDistTagDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactCentralNpmDistTagDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabArtifactCentralNpmDistTagDeleteInput build() {
        return new GitLabArtifactCentralNpmDistTagDeleteInput(clientMutationId, name, id);
    }
}
