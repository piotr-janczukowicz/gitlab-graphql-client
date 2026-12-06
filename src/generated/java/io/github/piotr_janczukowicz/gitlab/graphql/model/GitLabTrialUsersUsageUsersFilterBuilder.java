package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTrialUsersUsageUsersFilterBuilder {

    private String username;

    private GitLabTrialUsersUsageUsersFilterBuilder() {}

    public static GitLabTrialUsersUsageUsersFilterBuilder builder() {
        return new GitLabTrialUsersUsageUsersFilterBuilder();
    }

    public static GitLabTrialUsersUsageUsersFilterBuilder builder(final GitLabTrialUsersUsageUsersFilter from) {
        return new GitLabTrialUsersUsageUsersFilterBuilder()
                .username(from.username());
    }

    public GitLabTrialUsersUsageUsersFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabTrialUsersUsageUsersFilter build() {
        return new GitLabTrialUsersUsageUsersFilter(username);
    }
}
