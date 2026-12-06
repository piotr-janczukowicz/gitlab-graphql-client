package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupOrganizationStateCountsFilterBuilder {

    private String search;
    private GitLabCustomerRelationsOrganizationState state;

    private GitLabGroupOrganizationStateCountsFilterBuilder() {}

    public static GitLabGroupOrganizationStateCountsFilterBuilder builder() {
        return new GitLabGroupOrganizationStateCountsFilterBuilder();
    }

    public static GitLabGroupOrganizationStateCountsFilterBuilder builder(final GitLabGroupOrganizationStateCountsFilter from) {
        return new GitLabGroupOrganizationStateCountsFilterBuilder()
                .search(from.search())
                .state(from.state());
    }

    public GitLabGroupOrganizationStateCountsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupOrganizationStateCountsFilterBuilder state(final GitLabCustomerRelationsOrganizationState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupOrganizationStateCountsFilter build() {
        return new GitLabGroupOrganizationStateCountsFilter(search, state);
    }
}
