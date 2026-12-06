package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestSetBlockingMergeRequestsInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private List<String> blockingMergeRequestReferences;

    private GitLabMergeRequestSetBlockingMergeRequestsInputBuilder() {}

    public static GitLabMergeRequestSetBlockingMergeRequestsInputBuilder builder() {
        return new GitLabMergeRequestSetBlockingMergeRequestsInputBuilder();
    }

    public static GitLabMergeRequestSetBlockingMergeRequestsInputBuilder builder(final GitLabMergeRequestSetBlockingMergeRequestsInput from) {
        return new GitLabMergeRequestSetBlockingMergeRequestsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .blockingMergeRequestReferences(from.blockingMergeRequestReferences());
    }

    public GitLabMergeRequestSetBlockingMergeRequestsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestSetBlockingMergeRequestsInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestSetBlockingMergeRequestsInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestSetBlockingMergeRequestsInputBuilder blockingMergeRequestReferences(final List<String> blockingMergeRequestReferences) {
        this.blockingMergeRequestReferences = blockingMergeRequestReferences;
        return this;
    }

    public GitLabMergeRequestSetBlockingMergeRequestsInput build() {
        return new GitLabMergeRequestSetBlockingMergeRequestsInput(clientMutationId, projectPath, iid, blockingMergeRequestReferences);
    }
}
