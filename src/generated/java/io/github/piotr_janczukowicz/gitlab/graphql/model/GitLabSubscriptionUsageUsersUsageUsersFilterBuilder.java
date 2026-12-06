package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSubscriptionUsageUsersUsageUsersFilterBuilder {

    private String searchQuery;
    private GitLabSubscriptionUsageUserSort sort;
    private String username;

    private GitLabSubscriptionUsageUsersUsageUsersFilterBuilder() {}

    public static GitLabSubscriptionUsageUsersUsageUsersFilterBuilder builder() {
        return new GitLabSubscriptionUsageUsersUsageUsersFilterBuilder();
    }

    public static GitLabSubscriptionUsageUsersUsageUsersFilterBuilder builder(final GitLabSubscriptionUsageUsersUsageUsersFilter from) {
        return new GitLabSubscriptionUsageUsersUsageUsersFilterBuilder()
                .searchQuery(from.searchQuery())
                .sort(from.sort())
                .username(from.username());
    }

    public GitLabSubscriptionUsageUsersUsageUsersFilterBuilder searchQuery(final String searchQuery) {
        this.searchQuery = searchQuery;
        return this;
    }

    public GitLabSubscriptionUsageUsersUsageUsersFilterBuilder sort(final GitLabSubscriptionUsageUserSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabSubscriptionUsageUsersUsageUsersFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabSubscriptionUsageUsersUsageUsersFilter build() {
        return new GitLabSubscriptionUsageUsersUsageUsersFilter(searchQuery, sort, username);
    }
}
