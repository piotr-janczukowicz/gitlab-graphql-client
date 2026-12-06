package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrganizationCdEnvironmentsFilterBuilder {

    private GitLabCdEnvironmentTier tier;
    private String search;
    private String applicationId;
    private GitLabCdEnvironmentStatus status;

    private GitLabOrganizationCdEnvironmentsFilterBuilder() {}

    public static GitLabOrganizationCdEnvironmentsFilterBuilder builder() {
        return new GitLabOrganizationCdEnvironmentsFilterBuilder();
    }

    public static GitLabOrganizationCdEnvironmentsFilterBuilder builder(final GitLabOrganizationCdEnvironmentsFilter from) {
        return new GitLabOrganizationCdEnvironmentsFilterBuilder()
                .tier(from.tier())
                .search(from.search())
                .applicationId(from.applicationId())
                .status(from.status());
    }

    public GitLabOrganizationCdEnvironmentsFilterBuilder tier(final GitLabCdEnvironmentTier tier) {
        this.tier = tier;
        return this;
    }

    public GitLabOrganizationCdEnvironmentsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabOrganizationCdEnvironmentsFilterBuilder applicationId(final String applicationId) {
        this.applicationId = applicationId;
        return this;
    }

    public GitLabOrganizationCdEnvironmentsFilterBuilder status(final GitLabCdEnvironmentStatus status) {
        this.status = status;
        return this;
    }

    public GitLabOrganizationCdEnvironmentsFilter build() {
        return new GitLabOrganizationCdEnvironmentsFilter(tier, search, applicationId, status);
    }
}
