package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabBulkDestroyJobArtifactsInputBuilder {

    private String clientMutationId;
    private List<String> ids;
    private String projectId;

    private GitLabBulkDestroyJobArtifactsInputBuilder() {}

    public static GitLabBulkDestroyJobArtifactsInputBuilder builder() {
        return new GitLabBulkDestroyJobArtifactsInputBuilder();
    }

    public static GitLabBulkDestroyJobArtifactsInputBuilder builder(final GitLabBulkDestroyJobArtifactsInput from) {
        return new GitLabBulkDestroyJobArtifactsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .ids(from.ids())
                .projectId(from.projectId());
    }

    public GitLabBulkDestroyJobArtifactsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBulkDestroyJobArtifactsInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabBulkDestroyJobArtifactsInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabBulkDestroyJobArtifactsInput build() {
        return new GitLabBulkDestroyJobArtifactsInput(clientMutationId, ids, projectId);
    }
}
