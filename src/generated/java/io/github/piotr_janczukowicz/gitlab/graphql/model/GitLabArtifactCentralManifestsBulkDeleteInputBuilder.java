package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabArtifactCentralManifestsBulkDeleteInputBuilder {

    private String clientMutationId;
    private String name;
    private String imageId;
    private List<String> ids;

    private GitLabArtifactCentralManifestsBulkDeleteInputBuilder() {}

    public static GitLabArtifactCentralManifestsBulkDeleteInputBuilder builder() {
        return new GitLabArtifactCentralManifestsBulkDeleteInputBuilder();
    }

    public static GitLabArtifactCentralManifestsBulkDeleteInputBuilder builder(final GitLabArtifactCentralManifestsBulkDeleteInput from) {
        return new GitLabArtifactCentralManifestsBulkDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .imageId(from.imageId())
                .ids(from.ids());
    }

    public GitLabArtifactCentralManifestsBulkDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralManifestsBulkDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactCentralManifestsBulkDeleteInputBuilder imageId(final String imageId) {
        this.imageId = imageId;
        return this;
    }

    public GitLabArtifactCentralManifestsBulkDeleteInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabArtifactCentralManifestsBulkDeleteInput build() {
        return new GitLabArtifactCentralManifestsBulkDeleteInput(clientMutationId, name, imageId, ids);
    }
}
