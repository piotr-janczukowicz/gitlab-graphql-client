package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryNpmDistTagDeleteInputBuilder {

    private String clientMutationId;
    private String name;
    private String id;

    private GitLabArtifactRegistryNpmDistTagDeleteInputBuilder() {}

    public static GitLabArtifactRegistryNpmDistTagDeleteInputBuilder builder() {
        return new GitLabArtifactRegistryNpmDistTagDeleteInputBuilder();
    }

    public static GitLabArtifactRegistryNpmDistTagDeleteInputBuilder builder(final GitLabArtifactRegistryNpmDistTagDeleteInput from) {
        return new GitLabArtifactRegistryNpmDistTagDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .id(from.id());
    }

    public GitLabArtifactRegistryNpmDistTagDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryNpmDistTagDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactRegistryNpmDistTagDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabArtifactRegistryNpmDistTagDeleteInput build() {
        return new GitLabArtifactRegistryNpmDistTagDeleteInput(clientMutationId, name, id);
    }
}
