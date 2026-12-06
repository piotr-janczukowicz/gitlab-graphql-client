package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryArtifactDeleteInputBuilder {

    private String clientMutationId;
    private String name;
    private String id;

    private GitLabArtifactRegistryArtifactDeleteInputBuilder() {}

    public static GitLabArtifactRegistryArtifactDeleteInputBuilder builder() {
        return new GitLabArtifactRegistryArtifactDeleteInputBuilder();
    }

    public static GitLabArtifactRegistryArtifactDeleteInputBuilder builder(final GitLabArtifactRegistryArtifactDeleteInput from) {
        return new GitLabArtifactRegistryArtifactDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .id(from.id());
    }

    public GitLabArtifactRegistryArtifactDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryArtifactDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactRegistryArtifactDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabArtifactRegistryArtifactDeleteInput build() {
        return new GitLabArtifactRegistryArtifactDeleteInput(clientMutationId, name, id);
    }
}
