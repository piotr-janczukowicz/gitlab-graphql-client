package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralArtifactDeleteInputBuilder {

    private String clientMutationId;
    private String name;
    private String id;

    private GitLabArtifactCentralArtifactDeleteInputBuilder() {}

    public static GitLabArtifactCentralArtifactDeleteInputBuilder builder() {
        return new GitLabArtifactCentralArtifactDeleteInputBuilder();
    }

    public static GitLabArtifactCentralArtifactDeleteInputBuilder builder(final GitLabArtifactCentralArtifactDeleteInput from) {
        return new GitLabArtifactCentralArtifactDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .id(from.id());
    }

    public GitLabArtifactCentralArtifactDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralArtifactDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactCentralArtifactDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabArtifactCentralArtifactDeleteInput build() {
        return new GitLabArtifactCentralArtifactDeleteInput(clientMutationId, name, id);
    }
}
