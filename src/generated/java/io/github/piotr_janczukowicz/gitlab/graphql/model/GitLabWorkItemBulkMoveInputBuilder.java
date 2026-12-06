package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemBulkMoveInputBuilder {

    private String clientMutationId;
    private List<String> ids;
    private String sourceFullPath;
    private String targetFullPath;

    private GitLabWorkItemBulkMoveInputBuilder() {}

    public static GitLabWorkItemBulkMoveInputBuilder builder() {
        return new GitLabWorkItemBulkMoveInputBuilder();
    }

    public static GitLabWorkItemBulkMoveInputBuilder builder(final GitLabWorkItemBulkMoveInput from) {
        return new GitLabWorkItemBulkMoveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .ids(from.ids())
                .sourceFullPath(from.sourceFullPath())
                .targetFullPath(from.targetFullPath());
    }

    public GitLabWorkItemBulkMoveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemBulkMoveInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabWorkItemBulkMoveInputBuilder sourceFullPath(final String sourceFullPath) {
        this.sourceFullPath = sourceFullPath;
        return this;
    }

    public GitLabWorkItemBulkMoveInputBuilder targetFullPath(final String targetFullPath) {
        this.targetFullPath = targetFullPath;
        return this;
    }

    public GitLabWorkItemBulkMoveInput build() {
        return new GitLabWorkItemBulkMoveInput(clientMutationId, ids, sourceFullPath, targetFullPath);
    }
}
