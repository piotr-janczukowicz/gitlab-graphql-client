package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestDuoWorkflowLinksFilterBuilder {

    private GitLabDuoWorkflowMergeRequestLinkType linkType;

    private GitLabMergeRequestDuoWorkflowLinksFilterBuilder() {}

    public static GitLabMergeRequestDuoWorkflowLinksFilterBuilder builder() {
        return new GitLabMergeRequestDuoWorkflowLinksFilterBuilder();
    }

    public static GitLabMergeRequestDuoWorkflowLinksFilterBuilder builder(final GitLabMergeRequestDuoWorkflowLinksFilter from) {
        return new GitLabMergeRequestDuoWorkflowLinksFilterBuilder()
                .linkType(from.linkType());
    }

    public GitLabMergeRequestDuoWorkflowLinksFilterBuilder linkType(final GitLabDuoWorkflowMergeRequestLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabMergeRequestDuoWorkflowLinksFilter build() {
        return new GitLabMergeRequestDuoWorkflowLinksFilter(linkType);
    }
}
