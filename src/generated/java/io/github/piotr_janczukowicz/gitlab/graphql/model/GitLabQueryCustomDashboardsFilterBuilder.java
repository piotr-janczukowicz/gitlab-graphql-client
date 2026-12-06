package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryCustomDashboardsFilterBuilder {

    private String organizationId;
    private String namespaceId;
    private String createdById;
    private String search;
    private GitLabCustomDashboardScope scope;

    private GitLabQueryCustomDashboardsFilterBuilder() {}

    public static GitLabQueryCustomDashboardsFilterBuilder builder() {
        return new GitLabQueryCustomDashboardsFilterBuilder();
    }

    public static GitLabQueryCustomDashboardsFilterBuilder builder(final GitLabQueryCustomDashboardsFilter from) {
        return new GitLabQueryCustomDashboardsFilterBuilder()
                .organizationId(from.organizationId())
                .namespaceId(from.namespaceId())
                .createdById(from.createdById())
                .search(from.search())
                .scope(from.scope());
    }

    public GitLabQueryCustomDashboardsFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabQueryCustomDashboardsFilterBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabQueryCustomDashboardsFilterBuilder createdById(final String createdById) {
        this.createdById = createdById;
        return this;
    }

    public GitLabQueryCustomDashboardsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryCustomDashboardsFilterBuilder scope(final GitLabCustomDashboardScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabQueryCustomDashboardsFilter build() {
        return new GitLabQueryCustomDashboardsFilter(organizationId, namespaceId, createdById, search, scope);
    }
}
