package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNoteDuoWorkflowLinksFilterBuilder {

    private GitLabDuoWorkflowNoteLinkType linkType;

    private GitLabNoteDuoWorkflowLinksFilterBuilder() {}

    public static GitLabNoteDuoWorkflowLinksFilterBuilder builder() {
        return new GitLabNoteDuoWorkflowLinksFilterBuilder();
    }

    public static GitLabNoteDuoWorkflowLinksFilterBuilder builder(final GitLabNoteDuoWorkflowLinksFilter from) {
        return new GitLabNoteDuoWorkflowLinksFilterBuilder()
                .linkType(from.linkType());
    }

    public GitLabNoteDuoWorkflowLinksFilterBuilder linkType(final GitLabDuoWorkflowNoteLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabNoteDuoWorkflowLinksFilter build() {
        return new GitLabNoteDuoWorkflowLinksFilter(linkType);
    }
}
