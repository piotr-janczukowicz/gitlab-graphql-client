package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowNoteLinksFilterBuilder {

    private GitLabDuoWorkflowNoteLinkType linkType;

    private GitLabDuoWorkflowNoteLinksFilterBuilder() {}

    public static GitLabDuoWorkflowNoteLinksFilterBuilder builder() {
        return new GitLabDuoWorkflowNoteLinksFilterBuilder();
    }

    public static GitLabDuoWorkflowNoteLinksFilterBuilder builder(final GitLabDuoWorkflowNoteLinksFilter from) {
        return new GitLabDuoWorkflowNoteLinksFilterBuilder()
                .linkType(from.linkType());
    }

    public GitLabDuoWorkflowNoteLinksFilterBuilder linkType(final GitLabDuoWorkflowNoteLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabDuoWorkflowNoteLinksFilter build() {
        return new GitLabDuoWorkflowNoteLinksFilter(linkType);
    }
}
