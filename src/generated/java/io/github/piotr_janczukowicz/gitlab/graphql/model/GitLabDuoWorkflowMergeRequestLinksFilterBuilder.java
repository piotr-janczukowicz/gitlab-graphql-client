package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowMergeRequestLinksFilterBuilder {

    private GitLabDuoWorkflowMergeRequestLinkType linkType;

    private GitLabDuoWorkflowMergeRequestLinksFilterBuilder() {}

    public static GitLabDuoWorkflowMergeRequestLinksFilterBuilder builder() {
        return new GitLabDuoWorkflowMergeRequestLinksFilterBuilder();
    }

    public static GitLabDuoWorkflowMergeRequestLinksFilterBuilder builder(final GitLabDuoWorkflowMergeRequestLinksFilter from) {
        return new GitLabDuoWorkflowMergeRequestLinksFilterBuilder()
                .linkType(from.linkType());
    }

    public GitLabDuoWorkflowMergeRequestLinksFilterBuilder linkType(final GitLabDuoWorkflowMergeRequestLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabDuoWorkflowMergeRequestLinksFilter build() {
        return new GitLabDuoWorkflowMergeRequestLinksFilter(linkType);
    }
}
