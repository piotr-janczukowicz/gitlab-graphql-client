package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestDiffStatsFilterBuilder {

    private String path;

    private GitLabMergeRequestDiffStatsFilterBuilder() {}

    public static GitLabMergeRequestDiffStatsFilterBuilder builder() {
        return new GitLabMergeRequestDiffStatsFilterBuilder();
    }

    public static GitLabMergeRequestDiffStatsFilterBuilder builder(final GitLabMergeRequestDiffStatsFilter from) {
        return new GitLabMergeRequestDiffStatsFilterBuilder()
                .path(from.path());
    }

    public GitLabMergeRequestDiffStatsFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabMergeRequestDiffStatsFilter build() {
        return new GitLabMergeRequestDiffStatsFilter(path);
    }
}
