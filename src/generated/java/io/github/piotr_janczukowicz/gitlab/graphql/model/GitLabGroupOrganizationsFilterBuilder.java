package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupOrganizationsFilterBuilder {

    private GitLabOrganizationSort sort;
    private String search;
    private GitLabCustomerRelationsOrganizationState state;
    private List<String> ids;

    private GitLabGroupOrganizationsFilterBuilder() {}

    public static GitLabGroupOrganizationsFilterBuilder builder() {
        return new GitLabGroupOrganizationsFilterBuilder();
    }

    public static GitLabGroupOrganizationsFilterBuilder builder(final GitLabGroupOrganizationsFilter from) {
        return new GitLabGroupOrganizationsFilterBuilder()
                .sort(from.sort())
                .search(from.search())
                .state(from.state())
                .ids(from.ids());
    }

    public GitLabGroupOrganizationsFilterBuilder sort(final GitLabOrganizationSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupOrganizationsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupOrganizationsFilterBuilder state(final GitLabCustomerRelationsOrganizationState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupOrganizationsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGroupOrganizationsFilter build() {
        return new GitLabGroupOrganizationsFilter(sort, search, state, ids);
    }
}
