package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestConflictSectionResolutionInputBuilder {

    private String sectionId;
    private GitLabMergeRequestConflictSide resolution;

    private GitLabMergeRequestConflictSectionResolutionInputBuilder() {}

    public static GitLabMergeRequestConflictSectionResolutionInputBuilder builder() {
        return new GitLabMergeRequestConflictSectionResolutionInputBuilder();
    }

    public static GitLabMergeRequestConflictSectionResolutionInputBuilder builder(final GitLabMergeRequestConflictSectionResolutionInput from) {
        return new GitLabMergeRequestConflictSectionResolutionInputBuilder()
                .sectionId(from.sectionId())
                .resolution(from.resolution());
    }

    public GitLabMergeRequestConflictSectionResolutionInputBuilder sectionId(final String sectionId) {
        this.sectionId = sectionId;
        return this;
    }

    public GitLabMergeRequestConflictSectionResolutionInputBuilder resolution(final GitLabMergeRequestConflictSide resolution) {
        this.resolution = resolution;
        return this;
    }

    public GitLabMergeRequestConflictSectionResolutionInput build() {
        return new GitLabMergeRequestConflictSectionResolutionInput(sectionId, resolution);
    }
}
