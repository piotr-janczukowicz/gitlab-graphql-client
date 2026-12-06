package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrganizationCdApplicationsFilterBuilder {

    private String search;
    private GitLabCdApplicationStatus status;

    private GitLabOrganizationCdApplicationsFilterBuilder() {}

    public static GitLabOrganizationCdApplicationsFilterBuilder builder() {
        return new GitLabOrganizationCdApplicationsFilterBuilder();
    }

    public static GitLabOrganizationCdApplicationsFilterBuilder builder(final GitLabOrganizationCdApplicationsFilter from) {
        return new GitLabOrganizationCdApplicationsFilterBuilder()
                .search(from.search())
                .status(from.status());
    }

    public GitLabOrganizationCdApplicationsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabOrganizationCdApplicationsFilterBuilder status(final GitLabCdApplicationStatus status) {
        this.status = status;
        return this;
    }

    public GitLabOrganizationCdApplicationsFilter build() {
        return new GitLabOrganizationCdApplicationsFilter(search, status);
    }
}
