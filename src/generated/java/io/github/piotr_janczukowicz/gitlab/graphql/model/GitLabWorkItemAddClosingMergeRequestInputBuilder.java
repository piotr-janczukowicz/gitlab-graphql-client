package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemAddClosingMergeRequestInputBuilder {

    private String clientMutationId;
    private String contextNamespacePath;
    private String id;
    private String mergeRequestReference;

    private GitLabWorkItemAddClosingMergeRequestInputBuilder() {}

    public static GitLabWorkItemAddClosingMergeRequestInputBuilder builder() {
        return new GitLabWorkItemAddClosingMergeRequestInputBuilder();
    }

    public static GitLabWorkItemAddClosingMergeRequestInputBuilder builder(final GitLabWorkItemAddClosingMergeRequestInput from) {
        return new GitLabWorkItemAddClosingMergeRequestInputBuilder()
                .clientMutationId(from.clientMutationId())
                .contextNamespacePath(from.contextNamespacePath())
                .id(from.id())
                .mergeRequestReference(from.mergeRequestReference());
    }

    public GitLabWorkItemAddClosingMergeRequestInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemAddClosingMergeRequestInputBuilder contextNamespacePath(final String contextNamespacePath) {
        this.contextNamespacePath = contextNamespacePath;
        return this;
    }

    public GitLabWorkItemAddClosingMergeRequestInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemAddClosingMergeRequestInputBuilder mergeRequestReference(final String mergeRequestReference) {
        this.mergeRequestReference = mergeRequestReference;
        return this;
    }

    public GitLabWorkItemAddClosingMergeRequestInput build() {
        return new GitLabWorkItemAddClosingMergeRequestInput(clientMutationId, contextNamespacePath, id, mergeRequestReference);
    }
}
