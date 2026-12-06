package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabJobArtifactsDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabJobArtifactsDestroyInputBuilder() {}

    public static GitLabJobArtifactsDestroyInputBuilder builder() {
        return new GitLabJobArtifactsDestroyInputBuilder();
    }

    public static GitLabJobArtifactsDestroyInputBuilder builder(final GitLabJobArtifactsDestroyInput from) {
        return new GitLabJobArtifactsDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabJobArtifactsDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabJobArtifactsDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabJobArtifactsDestroyInput build() {
        return new GitLabJobArtifactsDestroyInput(clientMutationId, id);
    }
}
