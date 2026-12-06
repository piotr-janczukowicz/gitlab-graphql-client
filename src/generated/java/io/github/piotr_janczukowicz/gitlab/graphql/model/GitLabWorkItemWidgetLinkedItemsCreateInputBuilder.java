package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemWidgetLinkedItemsCreateInputBuilder {

    private GitLabWorkItemRelatedLinkType linkType;
    private List<String> workItemsIds;

    private GitLabWorkItemWidgetLinkedItemsCreateInputBuilder() {}

    public static GitLabWorkItemWidgetLinkedItemsCreateInputBuilder builder() {
        return new GitLabWorkItemWidgetLinkedItemsCreateInputBuilder();
    }

    public static GitLabWorkItemWidgetLinkedItemsCreateInputBuilder builder(final GitLabWorkItemWidgetLinkedItemsCreateInput from) {
        return new GitLabWorkItemWidgetLinkedItemsCreateInputBuilder()
                .linkType(from.linkType())
                .workItemsIds(from.workItemsIds());
    }

    public GitLabWorkItemWidgetLinkedItemsCreateInputBuilder linkType(final GitLabWorkItemRelatedLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabWorkItemWidgetLinkedItemsCreateInputBuilder workItemsIds(final List<String> workItemsIds) {
        this.workItemsIds = workItemsIds;
        return this;
    }

    public GitLabWorkItemWidgetLinkedItemsCreateInput build() {
        return new GitLabWorkItemWidgetLinkedItemsCreateInput(linkType, workItemsIds);
    }
}
