package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemRemoveLinkedItemsInputBuilder {

    private String clientMutationId;
    private String id;
    private List<String> workItemsIds;

    private GitLabWorkItemRemoveLinkedItemsInputBuilder() {}

    public static GitLabWorkItemRemoveLinkedItemsInputBuilder builder() {
        return new GitLabWorkItemRemoveLinkedItemsInputBuilder();
    }

    public static GitLabWorkItemRemoveLinkedItemsInputBuilder builder(final GitLabWorkItemRemoveLinkedItemsInput from) {
        return new GitLabWorkItemRemoveLinkedItemsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .workItemsIds(from.workItemsIds());
    }

    public GitLabWorkItemRemoveLinkedItemsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemRemoveLinkedItemsInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemRemoveLinkedItemsInputBuilder workItemsIds(final List<String> workItemsIds) {
        this.workItemsIds = workItemsIds;
        return this;
    }

    public GitLabWorkItemRemoveLinkedItemsInput build() {
        return new GitLabWorkItemRemoveLinkedItemsInput(clientMutationId, id, workItemsIds);
    }
}
