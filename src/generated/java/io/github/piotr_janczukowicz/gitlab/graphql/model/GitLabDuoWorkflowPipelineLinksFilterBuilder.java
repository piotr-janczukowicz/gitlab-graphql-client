package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowPipelineLinksFilterBuilder {

    private GitLabDuoWorkflowPipelineLinkType linkType;

    private GitLabDuoWorkflowPipelineLinksFilterBuilder() {}

    public static GitLabDuoWorkflowPipelineLinksFilterBuilder builder() {
        return new GitLabDuoWorkflowPipelineLinksFilterBuilder();
    }

    public static GitLabDuoWorkflowPipelineLinksFilterBuilder builder(final GitLabDuoWorkflowPipelineLinksFilter from) {
        return new GitLabDuoWorkflowPipelineLinksFilterBuilder()
                .linkType(from.linkType());
    }

    public GitLabDuoWorkflowPipelineLinksFilterBuilder linkType(final GitLabDuoWorkflowPipelineLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabDuoWorkflowPipelineLinksFilter build() {
        return new GitLabDuoWorkflowPipelineLinksFilter(linkType);
    }
}
