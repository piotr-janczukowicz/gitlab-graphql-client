package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupComplianceFrameworksFilterBuilder {

    private String id;
    private String search;
    private GitLabComplianceFrameworkSort sort;
    private List<String> ids;

    private GitLabGroupComplianceFrameworksFilterBuilder() {}

    public static GitLabGroupComplianceFrameworksFilterBuilder builder() {
        return new GitLabGroupComplianceFrameworksFilterBuilder();
    }

    public static GitLabGroupComplianceFrameworksFilterBuilder builder(final GitLabGroupComplianceFrameworksFilter from) {
        return new GitLabGroupComplianceFrameworksFilterBuilder()
                .id(from.id())
                .search(from.search())
                .sort(from.sort())
                .ids(from.ids());
    }

    public GitLabGroupComplianceFrameworksFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabGroupComplianceFrameworksFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupComplianceFrameworksFilterBuilder sort(final GitLabComplianceFrameworkSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupComplianceFrameworksFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGroupComplianceFrameworksFilter build() {
        return new GitLabGroupComplianceFrameworksFilter(id, search, sort, ids);
    }
}
