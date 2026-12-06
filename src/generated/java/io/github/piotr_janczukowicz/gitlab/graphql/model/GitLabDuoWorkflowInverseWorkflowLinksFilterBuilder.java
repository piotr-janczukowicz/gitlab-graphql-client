package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowInverseWorkflowLinksFilterBuilder {

    private GitLabDuoWorkflowWorkflowLinkType linkType;

    private GitLabDuoWorkflowInverseWorkflowLinksFilterBuilder() {}

    public static GitLabDuoWorkflowInverseWorkflowLinksFilterBuilder builder() {
        return new GitLabDuoWorkflowInverseWorkflowLinksFilterBuilder();
    }

    public static GitLabDuoWorkflowInverseWorkflowLinksFilterBuilder builder(final GitLabDuoWorkflowInverseWorkflowLinksFilter from) {
        return new GitLabDuoWorkflowInverseWorkflowLinksFilterBuilder()
                .linkType(from.linkType());
    }

    public GitLabDuoWorkflowInverseWorkflowLinksFilterBuilder linkType(final GitLabDuoWorkflowWorkflowLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabDuoWorkflowInverseWorkflowLinksFilter build() {
        return new GitLabDuoWorkflowInverseWorkflowLinksFilter(linkType);
    }
}
