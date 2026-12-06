package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestDiscussionsWithActivityFilterBuilder {

    private GitLabNotesFilterType filter;
    private GitLabWorkItemDiscussionsSort sort;

    private GitLabMergeRequestDiscussionsWithActivityFilterBuilder() {}

    public static GitLabMergeRequestDiscussionsWithActivityFilterBuilder builder() {
        return new GitLabMergeRequestDiscussionsWithActivityFilterBuilder();
    }

    public static GitLabMergeRequestDiscussionsWithActivityFilterBuilder builder(final GitLabMergeRequestDiscussionsWithActivityFilter from) {
        return new GitLabMergeRequestDiscussionsWithActivityFilterBuilder()
                .filter(from.filter())
                .sort(from.sort());
    }

    public GitLabMergeRequestDiscussionsWithActivityFilterBuilder filter(final GitLabNotesFilterType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabMergeRequestDiscussionsWithActivityFilterBuilder sort(final GitLabWorkItemDiscussionsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestDiscussionsWithActivityFilter build() {
        return new GitLabMergeRequestDiscussionsWithActivityFilter(filter, sort);
    }
}
