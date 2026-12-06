package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestReferenceFilterBuilder {

    private Boolean full;

    private GitLabMergeRequestReferenceFilterBuilder() {}

    public static GitLabMergeRequestReferenceFilterBuilder builder() {
        return new GitLabMergeRequestReferenceFilterBuilder();
    }

    public static GitLabMergeRequestReferenceFilterBuilder builder(final GitLabMergeRequestReferenceFilter from) {
        return new GitLabMergeRequestReferenceFilterBuilder()
                .full(from.full());
    }

    public GitLabMergeRequestReferenceFilterBuilder full(final Boolean full) {
        this.full = full;
        return this;
    }

    public GitLabMergeRequestReferenceFilter build() {
        return new GitLabMergeRequestReferenceFilter(full);
    }
}
