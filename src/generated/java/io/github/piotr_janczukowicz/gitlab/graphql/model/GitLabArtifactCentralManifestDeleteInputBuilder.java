package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralManifestDeleteInputBuilder {

    private String clientMutationId;
    private String name;
    private String imageId;
    private String digest;

    private GitLabArtifactCentralManifestDeleteInputBuilder() {}

    public static GitLabArtifactCentralManifestDeleteInputBuilder builder() {
        return new GitLabArtifactCentralManifestDeleteInputBuilder();
    }

    public static GitLabArtifactCentralManifestDeleteInputBuilder builder(final GitLabArtifactCentralManifestDeleteInput from) {
        return new GitLabArtifactCentralManifestDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .imageId(from.imageId())
                .digest(from.digest());
    }

    public GitLabArtifactCentralManifestDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralManifestDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactCentralManifestDeleteInputBuilder imageId(final String imageId) {
        this.imageId = imageId;
        return this;
    }

    public GitLabArtifactCentralManifestDeleteInputBuilder digest(final String digest) {
        this.digest = digest;
        return this;
    }

    public GitLabArtifactCentralManifestDeleteInput build() {
        return new GitLabArtifactCentralManifestDeleteInput(clientMutationId, name, imageId, digest);
    }
}
