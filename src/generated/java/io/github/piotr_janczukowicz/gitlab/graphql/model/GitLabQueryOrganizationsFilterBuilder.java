package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryOrganizationsFilterBuilder {

    private String search;
    private Boolean excludeDefault;
    private GitLabOrganizationState state;

    private GitLabQueryOrganizationsFilterBuilder() {}

    public static GitLabQueryOrganizationsFilterBuilder builder() {
        return new GitLabQueryOrganizationsFilterBuilder();
    }

    public static GitLabQueryOrganizationsFilterBuilder builder(final GitLabQueryOrganizationsFilter from) {
        return new GitLabQueryOrganizationsFilterBuilder()
                .search(from.search())
                .excludeDefault(from.excludeDefault())
                .state(from.state());
    }

    public GitLabQueryOrganizationsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryOrganizationsFilterBuilder excludeDefault(final Boolean excludeDefault) {
        this.excludeDefault = excludeDefault;
        return this;
    }

    public GitLabQueryOrganizationsFilterBuilder state(final GitLabOrganizationState state) {
        this.state = state;
        return this;
    }

    public GitLabQueryOrganizationsFilter build() {
        return new GitLabQueryOrganizationsFilter(search, excludeDefault, state);
    }
}
