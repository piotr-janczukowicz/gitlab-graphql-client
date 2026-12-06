package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserCoreOrganizationsFilterBuilder {

    private String search;
    private Boolean excludeDefault;
    private GitLabOrganizationState state;
    private Boolean soloOwned;

    private GitLabUserCoreOrganizationsFilterBuilder() {}

    public static GitLabUserCoreOrganizationsFilterBuilder builder() {
        return new GitLabUserCoreOrganizationsFilterBuilder();
    }

    public static GitLabUserCoreOrganizationsFilterBuilder builder(final GitLabUserCoreOrganizationsFilter from) {
        return new GitLabUserCoreOrganizationsFilterBuilder()
                .search(from.search())
                .excludeDefault(from.excludeDefault())
                .state(from.state())
                .soloOwned(from.soloOwned());
    }

    public GitLabUserCoreOrganizationsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabUserCoreOrganizationsFilterBuilder excludeDefault(final Boolean excludeDefault) {
        this.excludeDefault = excludeDefault;
        return this;
    }

    public GitLabUserCoreOrganizationsFilterBuilder state(final GitLabOrganizationState state) {
        this.state = state;
        return this;
    }

    public GitLabUserCoreOrganizationsFilterBuilder soloOwned(final Boolean soloOwned) {
        this.soloOwned = soloOwned;
        return this;
    }

    public GitLabUserCoreOrganizationsFilter build() {
        return new GitLabUserCoreOrganizationsFilter(search, excludeDefault, state, soloOwned);
    }
}
