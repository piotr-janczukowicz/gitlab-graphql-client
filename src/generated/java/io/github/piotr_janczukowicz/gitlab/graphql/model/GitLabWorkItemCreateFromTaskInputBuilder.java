package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemCreateFromTaskInputBuilder {

    private String clientMutationId;
    private String id;
    private GitLabWorkItemConvertTaskInput workItemData;

    private GitLabWorkItemCreateFromTaskInputBuilder() {}

    public static GitLabWorkItemCreateFromTaskInputBuilder builder() {
        return new GitLabWorkItemCreateFromTaskInputBuilder();
    }

    public static GitLabWorkItemCreateFromTaskInputBuilder builder(final GitLabWorkItemCreateFromTaskInput from) {
        return new GitLabWorkItemCreateFromTaskInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .workItemData(from.workItemData());
    }

    public GitLabWorkItemCreateFromTaskInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemCreateFromTaskInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemCreateFromTaskInputBuilder workItemData(final GitLabWorkItemConvertTaskInput workItemData) {
        this.workItemData = workItemData;
        return this;
    }

    public GitLabWorkItemCreateFromTaskInput build() {
        return new GitLabWorkItemCreateFromTaskInput(clientMutationId, id, workItemData);
    }
}
