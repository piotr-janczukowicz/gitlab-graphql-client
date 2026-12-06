package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCommitReferencesContainingTagsFilterBuilder {

    private Boolean excludeTipped;
    private Integer limit;

    private GitLabCommitReferencesContainingTagsFilterBuilder() {}

    public static GitLabCommitReferencesContainingTagsFilterBuilder builder() {
        return new GitLabCommitReferencesContainingTagsFilterBuilder();
    }

    public static GitLabCommitReferencesContainingTagsFilterBuilder builder(final GitLabCommitReferencesContainingTagsFilter from) {
        return new GitLabCommitReferencesContainingTagsFilterBuilder()
                .excludeTipped(from.excludeTipped())
                .limit(from.limit());
    }

    public GitLabCommitReferencesContainingTagsFilterBuilder excludeTipped(final Boolean excludeTipped) {
        this.excludeTipped = excludeTipped;
        return this;
    }

    public GitLabCommitReferencesContainingTagsFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitLabCommitReferencesContainingTagsFilter build() {
        return new GitLabCommitReferencesContainingTagsFilter(excludeTipped, limit);
    }
}
