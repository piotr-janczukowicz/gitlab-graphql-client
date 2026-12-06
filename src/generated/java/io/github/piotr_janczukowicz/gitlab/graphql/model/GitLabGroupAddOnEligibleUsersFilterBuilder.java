package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupAddOnEligibleUsersFilterBuilder {

    private GitLabSubscriptionsUserSort sort;
    private String search;
    private String filterByAssignedSeat;

    private GitLabGroupAddOnEligibleUsersFilterBuilder() {}

    public static GitLabGroupAddOnEligibleUsersFilterBuilder builder() {
        return new GitLabGroupAddOnEligibleUsersFilterBuilder();
    }

    public static GitLabGroupAddOnEligibleUsersFilterBuilder builder(final GitLabGroupAddOnEligibleUsersFilter from) {
        return new GitLabGroupAddOnEligibleUsersFilterBuilder()
                .sort(from.sort())
                .search(from.search())
                .filterByAssignedSeat(from.filterByAssignedSeat());
    }

    public GitLabGroupAddOnEligibleUsersFilterBuilder sort(final GitLabSubscriptionsUserSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupAddOnEligibleUsersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupAddOnEligibleUsersFilterBuilder filterByAssignedSeat(final String filterByAssignedSeat) {
        this.filterByAssignedSeat = filterByAssignedSeat;
        return this;
    }

    public GitLabGroupAddOnEligibleUsersFilter build() {
        return new GitLabGroupAddOnEligibleUsersFilter(sort, search, filterByAssignedSeat);
    }
}
