package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAutocompletedUserOrganizationsFilterBuilder {

    private String search;
    private Boolean excludeDefault;
    private GitLabOrganizationState state;
    private Boolean soloOwned;

    private GitLabAutocompletedUserOrganizationsFilterBuilder() {}

    public static GitLabAutocompletedUserOrganizationsFilterBuilder builder() {
        return new GitLabAutocompletedUserOrganizationsFilterBuilder();
    }

    public static GitLabAutocompletedUserOrganizationsFilterBuilder builder(final GitLabAutocompletedUserOrganizationsFilter from) {
        return new GitLabAutocompletedUserOrganizationsFilterBuilder()
                .search(from.search())
                .excludeDefault(from.excludeDefault())
                .state(from.state())
                .soloOwned(from.soloOwned());
    }

    public GitLabAutocompletedUserOrganizationsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabAutocompletedUserOrganizationsFilterBuilder excludeDefault(final Boolean excludeDefault) {
        this.excludeDefault = excludeDefault;
        return this;
    }

    public GitLabAutocompletedUserOrganizationsFilterBuilder state(final GitLabOrganizationState state) {
        this.state = state;
        return this;
    }

    public GitLabAutocompletedUserOrganizationsFilterBuilder soloOwned(final Boolean soloOwned) {
        this.soloOwned = soloOwned;
        return this;
    }

    public GitLabAutocompletedUserOrganizationsFilter build() {
        return new GitLabAutocompletedUserOrganizationsFilter(search, excludeDefault, state, soloOwned);
    }
}
