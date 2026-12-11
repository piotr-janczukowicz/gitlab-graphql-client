package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryCiCatalogBundledResourcesFilterBuilder {

    private String search;
    private GitLabCiCatalogBundledResourceSort sort;

    private GitLabQueryCiCatalogBundledResourcesFilterBuilder() {}

    public static GitLabQueryCiCatalogBundledResourcesFilterBuilder builder() {
        return new GitLabQueryCiCatalogBundledResourcesFilterBuilder();
    }

    public static GitLabQueryCiCatalogBundledResourcesFilterBuilder builder(final GitLabQueryCiCatalogBundledResourcesFilter from) {
        return new GitLabQueryCiCatalogBundledResourcesFilterBuilder()
                .search(from.search())
                .sort(from.sort());
    }

    public GitLabQueryCiCatalogBundledResourcesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryCiCatalogBundledResourcesFilterBuilder sort(final GitLabCiCatalogBundledResourceSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryCiCatalogBundledResourcesFilter build() {
        return new GitLabQueryCiCatalogBundledResourcesFilter(search, sort);
    }
}
