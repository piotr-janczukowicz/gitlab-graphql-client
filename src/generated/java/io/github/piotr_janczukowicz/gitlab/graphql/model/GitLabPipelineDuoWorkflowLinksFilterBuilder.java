package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPipelineDuoWorkflowLinksFilterBuilder {

    private GitLabDuoWorkflowPipelineLinkType linkType;

    private GitLabPipelineDuoWorkflowLinksFilterBuilder() {}

    public static GitLabPipelineDuoWorkflowLinksFilterBuilder builder() {
        return new GitLabPipelineDuoWorkflowLinksFilterBuilder();
    }

    public static GitLabPipelineDuoWorkflowLinksFilterBuilder builder(final GitLabPipelineDuoWorkflowLinksFilter from) {
        return new GitLabPipelineDuoWorkflowLinksFilterBuilder()
                .linkType(from.linkType());
    }

    public GitLabPipelineDuoWorkflowLinksFilterBuilder linkType(final GitLabDuoWorkflowPipelineLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabPipelineDuoWorkflowLinksFilter build() {
        return new GitLabPipelineDuoWorkflowLinksFilter(linkType);
    }
}
