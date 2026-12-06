package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrganizationOrganizationUsersFilterBuilder {

    private String search;

    private GitLabOrganizationOrganizationUsersFilterBuilder() {}

    public static GitLabOrganizationOrganizationUsersFilterBuilder builder() {
        return new GitLabOrganizationOrganizationUsersFilterBuilder();
    }

    public static GitLabOrganizationOrganizationUsersFilterBuilder builder(final GitLabOrganizationOrganizationUsersFilter from) {
        return new GitLabOrganizationOrganizationUsersFilterBuilder()
                .search(from.search());
    }

    public GitLabOrganizationOrganizationUsersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabOrganizationOrganizationUsersFilter build() {
        return new GitLabOrganizationOrganizationUsersFilter(search);
    }
}
