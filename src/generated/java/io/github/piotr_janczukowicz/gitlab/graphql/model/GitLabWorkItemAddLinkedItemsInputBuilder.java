package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemAddLinkedItemsInputBuilder {

    private String clientMutationId;
    private String id;
    private GitLabWorkItemRelatedLinkType linkType;
    private List<String> workItemsIds;

    private GitLabWorkItemAddLinkedItemsInputBuilder() {}

    public static GitLabWorkItemAddLinkedItemsInputBuilder builder() {
        return new GitLabWorkItemAddLinkedItemsInputBuilder();
    }

    public static GitLabWorkItemAddLinkedItemsInputBuilder builder(final GitLabWorkItemAddLinkedItemsInput from) {
        return new GitLabWorkItemAddLinkedItemsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .linkType(from.linkType())
                .workItemsIds(from.workItemsIds());
    }

    public GitLabWorkItemAddLinkedItemsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemAddLinkedItemsInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemAddLinkedItemsInputBuilder linkType(final GitLabWorkItemRelatedLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabWorkItemAddLinkedItemsInputBuilder workItemsIds(final List<String> workItemsIds) {
        this.workItemsIds = workItemsIds;
        return this;
    }

    public GitLabWorkItemAddLinkedItemsInput build() {
        return new GitLabWorkItemAddLinkedItemsInput(clientMutationId, id, linkType, workItemsIds);
    }
}
