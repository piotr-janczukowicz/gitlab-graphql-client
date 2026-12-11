package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabArtifactCentralVersionsBulkDeleteInputBuilder {

    private String clientMutationId;
    private String name;
    private String packageId;
    private List<String> ids;

    private GitLabArtifactCentralVersionsBulkDeleteInputBuilder() {}

    public static GitLabArtifactCentralVersionsBulkDeleteInputBuilder builder() {
        return new GitLabArtifactCentralVersionsBulkDeleteInputBuilder();
    }

    public static GitLabArtifactCentralVersionsBulkDeleteInputBuilder builder(final GitLabArtifactCentralVersionsBulkDeleteInput from) {
        return new GitLabArtifactCentralVersionsBulkDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .packageId(from.packageId())
                .ids(from.ids());
    }

    public GitLabArtifactCentralVersionsBulkDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralVersionsBulkDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactCentralVersionsBulkDeleteInputBuilder packageId(final String packageId) {
        this.packageId = packageId;
        return this;
    }

    public GitLabArtifactCentralVersionsBulkDeleteInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabArtifactCentralVersionsBulkDeleteInput build() {
        return new GitLabArtifactCentralVersionsBulkDeleteInput(clientMutationId, name, packageId, ids);
    }
}
