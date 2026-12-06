package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectReleasesFilterBuilder {

    private GitLabReleaseSort sort;

    private GitLabProjectReleasesFilterBuilder() {}

    public static GitLabProjectReleasesFilterBuilder builder() {
        return new GitLabProjectReleasesFilterBuilder();
    }

    public static GitLabProjectReleasesFilterBuilder builder(final GitLabProjectReleasesFilter from) {
        return new GitLabProjectReleasesFilterBuilder()
                .sort(from.sort());
    }

    public GitLabProjectReleasesFilterBuilder sort(final GitLabReleaseSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectReleasesFilter build() {
        return new GitLabProjectReleasesFilter(sort);
    }
}
