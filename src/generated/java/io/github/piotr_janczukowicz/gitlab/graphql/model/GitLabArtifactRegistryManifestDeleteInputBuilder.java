package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryManifestDeleteInputBuilder {

    private String clientMutationId;
    private String name;
    private String imageId;
    private String digest;

    private GitLabArtifactRegistryManifestDeleteInputBuilder() {}

    public static GitLabArtifactRegistryManifestDeleteInputBuilder builder() {
        return new GitLabArtifactRegistryManifestDeleteInputBuilder();
    }

    public static GitLabArtifactRegistryManifestDeleteInputBuilder builder(final GitLabArtifactRegistryManifestDeleteInput from) {
        return new GitLabArtifactRegistryManifestDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .imageId(from.imageId())
                .digest(from.digest());
    }

    public GitLabArtifactRegistryManifestDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryManifestDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactRegistryManifestDeleteInputBuilder imageId(final String imageId) {
        this.imageId = imageId;
        return this;
    }

    public GitLabArtifactRegistryManifestDeleteInputBuilder digest(final String digest) {
        this.digest = digest;
        return this;
    }

    public GitLabArtifactRegistryManifestDeleteInput build() {
        return new GitLabArtifactRegistryManifestDeleteInput(clientMutationId, name, imageId, digest);
    }
}
