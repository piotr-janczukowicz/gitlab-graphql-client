package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestDiffsFilterBuilder {

    private Boolean expanded;
    private String path;

    private GitLabMergeRequestDiffsFilterBuilder() {}

    public static GitLabMergeRequestDiffsFilterBuilder builder() {
        return new GitLabMergeRequestDiffsFilterBuilder();
    }

    public static GitLabMergeRequestDiffsFilterBuilder builder(final GitLabMergeRequestDiffsFilter from) {
        return new GitLabMergeRequestDiffsFilterBuilder()
                .expanded(from.expanded())
                .path(from.path());
    }

    public GitLabMergeRequestDiffsFilterBuilder expanded(final Boolean expanded) {
        this.expanded = expanded;
        return this;
    }

    public GitLabMergeRequestDiffsFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabMergeRequestDiffsFilter build() {
        return new GitLabMergeRequestDiffsFilter(expanded, path);
    }
}
