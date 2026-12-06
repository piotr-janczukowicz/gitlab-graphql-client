package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCurrentUserOrganizationsFilterBuilder {

    private String search;
    private Boolean excludeDefault;
    private GitLabOrganizationState state;
    private Boolean soloOwned;

    private GitLabCurrentUserOrganizationsFilterBuilder() {}

    public static GitLabCurrentUserOrganizationsFilterBuilder builder() {
        return new GitLabCurrentUserOrganizationsFilterBuilder();
    }

    public static GitLabCurrentUserOrganizationsFilterBuilder builder(final GitLabCurrentUserOrganizationsFilter from) {
        return new GitLabCurrentUserOrganizationsFilterBuilder()
                .search(from.search())
                .excludeDefault(from.excludeDefault())
                .state(from.state())
                .soloOwned(from.soloOwned());
    }

    public GitLabCurrentUserOrganizationsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabCurrentUserOrganizationsFilterBuilder excludeDefault(final Boolean excludeDefault) {
        this.excludeDefault = excludeDefault;
        return this;
    }

    public GitLabCurrentUserOrganizationsFilterBuilder state(final GitLabOrganizationState state) {
        this.state = state;
        return this;
    }

    public GitLabCurrentUserOrganizationsFilterBuilder soloOwned(final Boolean soloOwned) {
        this.soloOwned = soloOwned;
        return this;
    }

    public GitLabCurrentUserOrganizationsFilter build() {
        return new GitLabCurrentUserOrganizationsFilter(search, excludeDefault, state, soloOwned);
    }
}
