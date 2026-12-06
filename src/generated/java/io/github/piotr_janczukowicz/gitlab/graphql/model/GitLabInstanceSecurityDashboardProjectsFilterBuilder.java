package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceSecurityDashboardProjectsFilterBuilder {

    private String search;

    private GitLabInstanceSecurityDashboardProjectsFilterBuilder() {}

    public static GitLabInstanceSecurityDashboardProjectsFilterBuilder builder() {
        return new GitLabInstanceSecurityDashboardProjectsFilterBuilder();
    }

    public static GitLabInstanceSecurityDashboardProjectsFilterBuilder builder(final GitLabInstanceSecurityDashboardProjectsFilter from) {
        return new GitLabInstanceSecurityDashboardProjectsFilterBuilder()
                .search(from.search());
    }

    public GitLabInstanceSecurityDashboardProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabInstanceSecurityDashboardProjectsFilter build() {
        return new GitLabInstanceSecurityDashboardProjectsFilter(search);
    }
}
