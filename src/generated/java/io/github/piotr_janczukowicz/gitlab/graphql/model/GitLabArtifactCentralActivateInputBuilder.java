package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralActivateInputBuilder {

    private String clientMutationId;
    private String slug;

    private GitLabArtifactCentralActivateInputBuilder() {}

    public static GitLabArtifactCentralActivateInputBuilder builder() {
        return new GitLabArtifactCentralActivateInputBuilder();
    }

    public static GitLabArtifactCentralActivateInputBuilder builder(final GitLabArtifactCentralActivateInput from) {
        return new GitLabArtifactCentralActivateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .slug(from.slug());
    }

    public GitLabArtifactCentralActivateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralActivateInputBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitLabArtifactCentralActivateInput build() {
        return new GitLabArtifactCentralActivateInput(clientMutationId, slug);
    }
}
