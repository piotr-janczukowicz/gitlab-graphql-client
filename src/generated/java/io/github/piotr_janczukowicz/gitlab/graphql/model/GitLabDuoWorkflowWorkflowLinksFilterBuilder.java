package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowWorkflowLinksFilterBuilder {

    private GitLabDuoWorkflowWorkflowLinkType linkType;

    private GitLabDuoWorkflowWorkflowLinksFilterBuilder() {}

    public static GitLabDuoWorkflowWorkflowLinksFilterBuilder builder() {
        return new GitLabDuoWorkflowWorkflowLinksFilterBuilder();
    }

    public static GitLabDuoWorkflowWorkflowLinksFilterBuilder builder(final GitLabDuoWorkflowWorkflowLinksFilter from) {
        return new GitLabDuoWorkflowWorkflowLinksFilterBuilder()
                .linkType(from.linkType());
    }

    public GitLabDuoWorkflowWorkflowLinksFilterBuilder linkType(final GitLabDuoWorkflowWorkflowLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabDuoWorkflowWorkflowLinksFilter build() {
        return new GitLabDuoWorkflowWorkflowLinksFilter(linkType);
    }
}
