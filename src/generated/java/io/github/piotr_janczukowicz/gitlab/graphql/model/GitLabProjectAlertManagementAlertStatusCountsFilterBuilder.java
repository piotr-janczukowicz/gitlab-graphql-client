package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectAlertManagementAlertStatusCountsFilterBuilder {

    private String search;
    private String assigneeUsername;

    private GitLabProjectAlertManagementAlertStatusCountsFilterBuilder() {}

    public static GitLabProjectAlertManagementAlertStatusCountsFilterBuilder builder() {
        return new GitLabProjectAlertManagementAlertStatusCountsFilterBuilder();
    }

    public static GitLabProjectAlertManagementAlertStatusCountsFilterBuilder builder(final GitLabProjectAlertManagementAlertStatusCountsFilter from) {
        return new GitLabProjectAlertManagementAlertStatusCountsFilterBuilder()
                .search(from.search())
                .assigneeUsername(from.assigneeUsername());
    }

    public GitLabProjectAlertManagementAlertStatusCountsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectAlertManagementAlertStatusCountsFilterBuilder assigneeUsername(final String assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabProjectAlertManagementAlertStatusCountsFilter build() {
        return new GitLabProjectAlertManagementAlertStatusCountsFilter(search, assigneeUsername);
    }
}
