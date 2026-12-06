package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabArtifactDestroyInputBuilder() {}

    public static GitLabArtifactDestroyInputBuilder builder() {
        return new GitLabArtifactDestroyInputBuilder();
    }

    public static GitLabArtifactDestroyInputBuilder builder(final GitLabArtifactDestroyInput from) {
        return new GitLabArtifactDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabArtifactDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabArtifactDestroyInput build() {
        return new GitLabArtifactDestroyInput(clientMutationId, id);
    }
}
