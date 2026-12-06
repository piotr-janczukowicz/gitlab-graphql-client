package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssueReferenceFilterBuilder {

    private Boolean full;

    private GitLabIssueReferenceFilterBuilder() {}

    public static GitLabIssueReferenceFilterBuilder builder() {
        return new GitLabIssueReferenceFilterBuilder();
    }

    public static GitLabIssueReferenceFilterBuilder builder(final GitLabIssueReferenceFilter from) {
        return new GitLabIssueReferenceFilterBuilder()
                .full(from.full());
    }

    public GitLabIssueReferenceFilterBuilder full(final Boolean full) {
        this.full = full;
        return this;
    }

    public GitLabIssueReferenceFilter build() {
        return new GitLabIssueReferenceFilter(full);
    }
}
