package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupContactsFilterBuilder {

    private GitLabContactSort sort;
    private String search;
    private GitLabCustomerRelationsContactState state;
    private List<String> ids;

    private GitLabGroupContactsFilterBuilder() {}

    public static GitLabGroupContactsFilterBuilder builder() {
        return new GitLabGroupContactsFilterBuilder();
    }

    public static GitLabGroupContactsFilterBuilder builder(final GitLabGroupContactsFilter from) {
        return new GitLabGroupContactsFilterBuilder()
                .sort(from.sort())
                .search(from.search())
                .state(from.state())
                .ids(from.ids());
    }

    public GitLabGroupContactsFilterBuilder sort(final GitLabContactSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupContactsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupContactsFilterBuilder state(final GitLabCustomerRelationsContactState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupContactsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGroupContactsFilter build() {
        return new GitLabGroupContactsFilter(sort, search, state, ids);
    }
}
