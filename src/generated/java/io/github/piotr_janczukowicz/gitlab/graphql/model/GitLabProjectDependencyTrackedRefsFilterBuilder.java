package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDependencyTrackedRefsFilterBuilder {

    private String search;

    private GitLabProjectDependencyTrackedRefsFilterBuilder() {}

    public static GitLabProjectDependencyTrackedRefsFilterBuilder builder() {
        return new GitLabProjectDependencyTrackedRefsFilterBuilder();
    }

    public static GitLabProjectDependencyTrackedRefsFilterBuilder builder(final GitLabProjectDependencyTrackedRefsFilter from) {
        return new GitLabProjectDependencyTrackedRefsFilterBuilder()
                .search(from.search());
    }

    public GitLabProjectDependencyTrackedRefsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectDependencyTrackedRefsFilter build() {
        return new GitLabProjectDependencyTrackedRefsFilter(search);
    }
}
