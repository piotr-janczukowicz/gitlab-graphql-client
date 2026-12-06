package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemDuoWorkflowLinksFilterBuilder {

    private GitLabDuoWorkflowWorkItemLinkType linkType;

    private GitLabWorkItemDuoWorkflowLinksFilterBuilder() {}

    public static GitLabWorkItemDuoWorkflowLinksFilterBuilder builder() {
        return new GitLabWorkItemDuoWorkflowLinksFilterBuilder();
    }

    public static GitLabWorkItemDuoWorkflowLinksFilterBuilder builder(final GitLabWorkItemDuoWorkflowLinksFilter from) {
        return new GitLabWorkItemDuoWorkflowLinksFilterBuilder()
                .linkType(from.linkType());
    }

    public GitLabWorkItemDuoWorkflowLinksFilterBuilder linkType(final GitLabDuoWorkflowWorkItemLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabWorkItemDuoWorkflowLinksFilter build() {
        return new GitLabWorkItemDuoWorkflowLinksFilter(linkType);
    }
}
