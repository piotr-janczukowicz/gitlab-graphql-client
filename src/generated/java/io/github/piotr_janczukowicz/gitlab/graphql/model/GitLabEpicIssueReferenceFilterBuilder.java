package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicIssueReferenceFilterBuilder {

    private Boolean full;

    private GitLabEpicIssueReferenceFilterBuilder() {}

    public static GitLabEpicIssueReferenceFilterBuilder builder() {
        return new GitLabEpicIssueReferenceFilterBuilder();
    }

    public static GitLabEpicIssueReferenceFilterBuilder builder(final GitLabEpicIssueReferenceFilter from) {
        return new GitLabEpicIssueReferenceFilterBuilder()
                .full(from.full());
    }

    public GitLabEpicIssueReferenceFilterBuilder full(final Boolean full) {
        this.full = full;
        return this;
    }

    public GitLabEpicIssueReferenceFilter build() {
        return new GitLabEpicIssueReferenceFilter(full);
    }
}
