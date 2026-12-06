package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemConvertInputBuilder {

    private String clientMutationId;
    private String id;
    private String workItemTypeId;

    private GitLabWorkItemConvertInputBuilder() {}

    public static GitLabWorkItemConvertInputBuilder builder() {
        return new GitLabWorkItemConvertInputBuilder();
    }

    public static GitLabWorkItemConvertInputBuilder builder(final GitLabWorkItemConvertInput from) {
        return new GitLabWorkItemConvertInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .workItemTypeId(from.workItemTypeId());
    }

    public GitLabWorkItemConvertInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemConvertInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemConvertInputBuilder workItemTypeId(final String workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabWorkItemConvertInput build() {
        return new GitLabWorkItemConvertInput(clientMutationId, id, workItemTypeId);
    }
}
