package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryVersionDeleteInputBuilder {

    private String clientMutationId;
    private String name;
    private String id;

    private GitLabArtifactRegistryVersionDeleteInputBuilder() {}

    public static GitLabArtifactRegistryVersionDeleteInputBuilder builder() {
        return new GitLabArtifactRegistryVersionDeleteInputBuilder();
    }

    public static GitLabArtifactRegistryVersionDeleteInputBuilder builder(final GitLabArtifactRegistryVersionDeleteInput from) {
        return new GitLabArtifactRegistryVersionDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .id(from.id());
    }

    public GitLabArtifactRegistryVersionDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryVersionDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactRegistryVersionDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabArtifactRegistryVersionDeleteInput build() {
        return new GitLabArtifactRegistryVersionDeleteInput(clientMutationId, name, id);
    }
}
