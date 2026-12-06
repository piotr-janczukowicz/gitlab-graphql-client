package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryActivateInputBuilder {

    private String clientMutationId;
    private String slug;

    private GitLabArtifactRegistryActivateInputBuilder() {}

    public static GitLabArtifactRegistryActivateInputBuilder builder() {
        return new GitLabArtifactRegistryActivateInputBuilder();
    }

    public static GitLabArtifactRegistryActivateInputBuilder builder(final GitLabArtifactRegistryActivateInput from) {
        return new GitLabArtifactRegistryActivateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .slug(from.slug());
    }

    public GitLabArtifactRegistryActivateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryActivateInputBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitLabArtifactRegistryActivateInput build() {
        return new GitLabArtifactRegistryActivateInput(clientMutationId, slug);
    }
}
