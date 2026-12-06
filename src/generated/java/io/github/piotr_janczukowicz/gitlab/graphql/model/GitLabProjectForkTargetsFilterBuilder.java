package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectForkTargetsFilterBuilder {

    private String search;

    private GitLabProjectForkTargetsFilterBuilder() {}

    public static GitLabProjectForkTargetsFilterBuilder builder() {
        return new GitLabProjectForkTargetsFilterBuilder();
    }

    public static GitLabProjectForkTargetsFilterBuilder builder(final GitLabProjectForkTargetsFilter from) {
        return new GitLabProjectForkTargetsFilterBuilder()
                .search(from.search());
    }

    public GitLabProjectForkTargetsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectForkTargetsFilter build() {
        return new GitLabProjectForkTargetsFilter(search);
    }
}
