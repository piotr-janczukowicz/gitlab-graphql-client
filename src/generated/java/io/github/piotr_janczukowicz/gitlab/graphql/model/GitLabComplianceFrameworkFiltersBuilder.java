package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabComplianceFrameworkFiltersBuilder {

    private String id;
    private List<String> ids;
    private GitLabNegatedComplianceFrameworkFilters not;
    private GitLabComplianceFrameworkPresenceFilter presenceFilter;

    private GitLabComplianceFrameworkFiltersBuilder() {}

    public static GitLabComplianceFrameworkFiltersBuilder builder() {
        return new GitLabComplianceFrameworkFiltersBuilder();
    }

    public static GitLabComplianceFrameworkFiltersBuilder builder(final GitLabComplianceFrameworkFilters from) {
        return new GitLabComplianceFrameworkFiltersBuilder()
                .id(from.id())
                .ids(from.ids())
                .not(from.not())
                .presenceFilter(from.presenceFilter());
    }

    public GitLabComplianceFrameworkFiltersBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabComplianceFrameworkFiltersBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabComplianceFrameworkFiltersBuilder not(final GitLabNegatedComplianceFrameworkFilters not) {
        this.not = not;
        return this;
    }

    public GitLabComplianceFrameworkFiltersBuilder presenceFilter(final GitLabComplianceFrameworkPresenceFilter presenceFilter) {
        this.presenceFilter = presenceFilter;
        return this;
    }

    public GitLabComplianceFrameworkFilters build() {
        return new GitLabComplianceFrameworkFilters(id, ids, not, presenceFilter);
    }
}
