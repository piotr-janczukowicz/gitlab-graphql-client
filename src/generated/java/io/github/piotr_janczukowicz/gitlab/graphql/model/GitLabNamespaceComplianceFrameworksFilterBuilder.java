package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNamespaceComplianceFrameworksFilterBuilder {

    private String id;
    private String search;
    private GitLabComplianceFrameworkSort sort;
    private List<String> ids;

    private GitLabNamespaceComplianceFrameworksFilterBuilder() {}

    public static GitLabNamespaceComplianceFrameworksFilterBuilder builder() {
        return new GitLabNamespaceComplianceFrameworksFilterBuilder();
    }

    public static GitLabNamespaceComplianceFrameworksFilterBuilder builder(final GitLabNamespaceComplianceFrameworksFilter from) {
        return new GitLabNamespaceComplianceFrameworksFilterBuilder()
                .id(from.id())
                .search(from.search())
                .sort(from.sort())
                .ids(from.ids());
    }

    public GitLabNamespaceComplianceFrameworksFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabNamespaceComplianceFrameworksFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabNamespaceComplianceFrameworksFilterBuilder sort(final GitLabComplianceFrameworkSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabNamespaceComplianceFrameworksFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabNamespaceComplianceFrameworksFilter build() {
        return new GitLabNamespaceComplianceFrameworksFilter(id, search, sort, ids);
    }
}
