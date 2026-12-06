package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNegatedComplianceFrameworkFiltersBuilder {

    private String id;
    private List<String> ids;

    private GitLabNegatedComplianceFrameworkFiltersBuilder() {}

    public static GitLabNegatedComplianceFrameworkFiltersBuilder builder() {
        return new GitLabNegatedComplianceFrameworkFiltersBuilder();
    }

    public static GitLabNegatedComplianceFrameworkFiltersBuilder builder(final GitLabNegatedComplianceFrameworkFilters from) {
        return new GitLabNegatedComplianceFrameworkFiltersBuilder()
                .id(from.id())
                .ids(from.ids());
    }

    public GitLabNegatedComplianceFrameworkFiltersBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabNegatedComplianceFrameworkFiltersBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabNegatedComplianceFrameworkFilters build() {
        return new GitLabNegatedComplianceFrameworkFilters(id, ids);
    }
}
