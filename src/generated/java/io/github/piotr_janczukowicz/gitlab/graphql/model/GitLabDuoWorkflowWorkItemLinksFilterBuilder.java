package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowWorkItemLinksFilterBuilder {

    private GitLabDuoWorkflowWorkItemLinkType linkType;

    private GitLabDuoWorkflowWorkItemLinksFilterBuilder() {}

    public static GitLabDuoWorkflowWorkItemLinksFilterBuilder builder() {
        return new GitLabDuoWorkflowWorkItemLinksFilterBuilder();
    }

    public static GitLabDuoWorkflowWorkItemLinksFilterBuilder builder(final GitLabDuoWorkflowWorkItemLinksFilter from) {
        return new GitLabDuoWorkflowWorkItemLinksFilterBuilder()
                .linkType(from.linkType());
    }

    public GitLabDuoWorkflowWorkItemLinksFilterBuilder linkType(final GitLabDuoWorkflowWorkItemLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabDuoWorkflowWorkItemLinksFilter build() {
        return new GitLabDuoWorkflowWorkItemLinksFilter(linkType);
    }
}
