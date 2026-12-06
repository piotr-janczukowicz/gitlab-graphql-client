package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQuerySelfManagedAddOnEligibleUsersFilterBuilder {

    private String search;
    private GitLabSubscriptionsUserSort sort;
    private String filterByAssignedSeat;

    private GitLabQuerySelfManagedAddOnEligibleUsersFilterBuilder() {}

    public static GitLabQuerySelfManagedAddOnEligibleUsersFilterBuilder builder() {
        return new GitLabQuerySelfManagedAddOnEligibleUsersFilterBuilder();
    }

    public static GitLabQuerySelfManagedAddOnEligibleUsersFilterBuilder builder(final GitLabQuerySelfManagedAddOnEligibleUsersFilter from) {
        return new GitLabQuerySelfManagedAddOnEligibleUsersFilterBuilder()
                .search(from.search())
                .sort(from.sort())
                .filterByAssignedSeat(from.filterByAssignedSeat());
    }

    public GitLabQuerySelfManagedAddOnEligibleUsersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQuerySelfManagedAddOnEligibleUsersFilterBuilder sort(final GitLabSubscriptionsUserSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQuerySelfManagedAddOnEligibleUsersFilterBuilder filterByAssignedSeat(final String filterByAssignedSeat) {
        this.filterByAssignedSeat = filterByAssignedSeat;
        return this;
    }

    public GitLabQuerySelfManagedAddOnEligibleUsersFilter build() {
        return new GitLabQuerySelfManagedAddOnEligibleUsersFilter(search, sort, filterByAssignedSeat);
    }
}
