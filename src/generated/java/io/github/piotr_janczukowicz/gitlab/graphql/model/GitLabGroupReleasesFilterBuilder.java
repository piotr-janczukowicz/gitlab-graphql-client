package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupReleasesFilterBuilder {

    private GitLabGroupReleaseSort sort;

    private GitLabGroupReleasesFilterBuilder() {}

    public static GitLabGroupReleasesFilterBuilder builder() {
        return new GitLabGroupReleasesFilterBuilder();
    }

    public static GitLabGroupReleasesFilterBuilder builder(final GitLabGroupReleasesFilter from) {
        return new GitLabGroupReleasesFilterBuilder()
                .sort(from.sort());
    }

    public GitLabGroupReleasesFilterBuilder sort(final GitLabGroupReleaseSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupReleasesFilter build() {
        return new GitLabGroupReleasesFilter(sort);
    }
}
