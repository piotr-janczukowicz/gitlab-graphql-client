package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAddOnUserOrganizationsFilterBuilder {

    private String search;
    private Boolean excludeDefault;
    private GitLabOrganizationState state;
    private Boolean soloOwned;

    private GitLabAddOnUserOrganizationsFilterBuilder() {}

    public static GitLabAddOnUserOrganizationsFilterBuilder builder() {
        return new GitLabAddOnUserOrganizationsFilterBuilder();
    }

    public static GitLabAddOnUserOrganizationsFilterBuilder builder(final GitLabAddOnUserOrganizationsFilter from) {
        return new GitLabAddOnUserOrganizationsFilterBuilder()
                .search(from.search())
                .excludeDefault(from.excludeDefault())
                .state(from.state())
                .soloOwned(from.soloOwned());
    }

    public GitLabAddOnUserOrganizationsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabAddOnUserOrganizationsFilterBuilder excludeDefault(final Boolean excludeDefault) {
        this.excludeDefault = excludeDefault;
        return this;
    }

    public GitLabAddOnUserOrganizationsFilterBuilder state(final GitLabOrganizationState state) {
        this.state = state;
        return this;
    }

    public GitLabAddOnUserOrganizationsFilterBuilder soloOwned(final Boolean soloOwned) {
        this.soloOwned = soloOwned;
        return this;
    }

    public GitLabAddOnUserOrganizationsFilter build() {
        return new GitLabAddOnUserOrganizationsFilter(search, excludeDefault, state, soloOwned);
    }
}
