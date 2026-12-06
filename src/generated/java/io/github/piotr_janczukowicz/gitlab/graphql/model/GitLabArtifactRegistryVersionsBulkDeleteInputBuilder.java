package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabArtifactRegistryVersionsBulkDeleteInputBuilder {

    private String clientMutationId;
    private String name;
    private String packageId;
    private List<String> ids;

    private GitLabArtifactRegistryVersionsBulkDeleteInputBuilder() {}

    public static GitLabArtifactRegistryVersionsBulkDeleteInputBuilder builder() {
        return new GitLabArtifactRegistryVersionsBulkDeleteInputBuilder();
    }

    public static GitLabArtifactRegistryVersionsBulkDeleteInputBuilder builder(final GitLabArtifactRegistryVersionsBulkDeleteInput from) {
        return new GitLabArtifactRegistryVersionsBulkDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .packageId(from.packageId())
                .ids(from.ids());
    }

    public GitLabArtifactRegistryVersionsBulkDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryVersionsBulkDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactRegistryVersionsBulkDeleteInputBuilder packageId(final String packageId) {
        this.packageId = packageId;
        return this;
    }

    public GitLabArtifactRegistryVersionsBulkDeleteInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabArtifactRegistryVersionsBulkDeleteInput build() {
        return new GitLabArtifactRegistryVersionsBulkDeleteInput(clientMutationId, name, packageId, ids);
    }
}
