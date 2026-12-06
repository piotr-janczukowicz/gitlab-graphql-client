package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabArtifactRegistryManifestsBulkDeleteInputBuilder {

    private String clientMutationId;
    private String name;
    private String imageId;
    private List<String> ids;

    private GitLabArtifactRegistryManifestsBulkDeleteInputBuilder() {}

    public static GitLabArtifactRegistryManifestsBulkDeleteInputBuilder builder() {
        return new GitLabArtifactRegistryManifestsBulkDeleteInputBuilder();
    }

    public static GitLabArtifactRegistryManifestsBulkDeleteInputBuilder builder(final GitLabArtifactRegistryManifestsBulkDeleteInput from) {
        return new GitLabArtifactRegistryManifestsBulkDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .imageId(from.imageId())
                .ids(from.ids());
    }

    public GitLabArtifactRegistryManifestsBulkDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryManifestsBulkDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactRegistryManifestsBulkDeleteInputBuilder imageId(final String imageId) {
        this.imageId = imageId;
        return this;
    }

    public GitLabArtifactRegistryManifestsBulkDeleteInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabArtifactRegistryManifestsBulkDeleteInput build() {
        return new GitLabArtifactRegistryManifestsBulkDeleteInput(clientMutationId, name, imageId, ids);
    }
}
