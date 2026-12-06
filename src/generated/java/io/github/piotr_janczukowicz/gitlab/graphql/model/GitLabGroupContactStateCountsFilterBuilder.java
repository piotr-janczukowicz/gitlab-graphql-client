package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupContactStateCountsFilterBuilder {

    private String search;
    private GitLabCustomerRelationsContactState state;

    private GitLabGroupContactStateCountsFilterBuilder() {}

    public static GitLabGroupContactStateCountsFilterBuilder builder() {
        return new GitLabGroupContactStateCountsFilterBuilder();
    }

    public static GitLabGroupContactStateCountsFilterBuilder builder(final GitLabGroupContactStateCountsFilter from) {
        return new GitLabGroupContactStateCountsFilterBuilder()
                .search(from.search())
                .state(from.state());
    }

    public GitLabGroupContactStateCountsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupContactStateCountsFilterBuilder state(final GitLabCustomerRelationsContactState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupContactStateCountsFilter build() {
        return new GitLabGroupContactStateCountsFilter(search, state);
    }
}
