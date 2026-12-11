package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralVersionDeleteInputBuilder {

    private String clientMutationId;
    private String name;
    private String id;

    private GitLabArtifactCentralVersionDeleteInputBuilder() {}

    public static GitLabArtifactCentralVersionDeleteInputBuilder builder() {
        return new GitLabArtifactCentralVersionDeleteInputBuilder();
    }

    public static GitLabArtifactCentralVersionDeleteInputBuilder builder(final GitLabArtifactCentralVersionDeleteInput from) {
        return new GitLabArtifactCentralVersionDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .id(from.id());
    }

    public GitLabArtifactCentralVersionDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralVersionDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactCentralVersionDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabArtifactCentralVersionDeleteInput build() {
        return new GitLabArtifactCentralVersionDeleteInput(clientMutationId, name, id);
    }
}
