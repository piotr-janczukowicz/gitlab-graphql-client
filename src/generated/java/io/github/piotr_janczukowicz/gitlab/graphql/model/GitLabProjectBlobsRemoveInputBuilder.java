package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectBlobsRemoveInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private List<String> blobOids;

    private GitLabProjectBlobsRemoveInputBuilder() {}

    public static GitLabProjectBlobsRemoveInputBuilder builder() {
        return new GitLabProjectBlobsRemoveInputBuilder();
    }

    public static GitLabProjectBlobsRemoveInputBuilder builder(final GitLabProjectBlobsRemoveInput from) {
        return new GitLabProjectBlobsRemoveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .blobOids(from.blobOids());
    }

    public GitLabProjectBlobsRemoveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectBlobsRemoveInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabProjectBlobsRemoveInputBuilder blobOids(final List<String> blobOids) {
        this.blobOids = blobOids;
        return this;
    }

    public GitLabProjectBlobsRemoveInput build() {
        return new GitLabProjectBlobsRemoveInput(clientMutationId, projectPath, blobOids);
    }
}
