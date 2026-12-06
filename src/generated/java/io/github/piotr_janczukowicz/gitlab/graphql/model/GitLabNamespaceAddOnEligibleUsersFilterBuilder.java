package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceAddOnEligibleUsersFilterBuilder {

    private GitLabSubscriptionsUserSort sort;
    private String search;
    private String filterByAssignedSeat;

    private GitLabNamespaceAddOnEligibleUsersFilterBuilder() {}

    public static GitLabNamespaceAddOnEligibleUsersFilterBuilder builder() {
        return new GitLabNamespaceAddOnEligibleUsersFilterBuilder();
    }

    public static GitLabNamespaceAddOnEligibleUsersFilterBuilder builder(final GitLabNamespaceAddOnEligibleUsersFilter from) {
        return new GitLabNamespaceAddOnEligibleUsersFilterBuilder()
                .sort(from.sort())
                .search(from.search())
                .filterByAssignedSeat(from.filterByAssignedSeat());
    }

    public GitLabNamespaceAddOnEligibleUsersFilterBuilder sort(final GitLabSubscriptionsUserSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabNamespaceAddOnEligibleUsersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabNamespaceAddOnEligibleUsersFilterBuilder filterByAssignedSeat(final String filterByAssignedSeat) {
        this.filterByAssignedSeat = filterByAssignedSeat;
        return this;
    }

    public GitLabNamespaceAddOnEligibleUsersFilter build() {
        return new GitLabNamespaceAddOnEligibleUsersFilter(sort, search, filterByAssignedSeat);
    }
}
