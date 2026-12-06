package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiCatalogResourceVersionsFilterBuilder {

    private String name;
    private String search;

    private GitLabCiCatalogResourceVersionsFilterBuilder() {}

    public static GitLabCiCatalogResourceVersionsFilterBuilder builder() {
        return new GitLabCiCatalogResourceVersionsFilterBuilder();
    }

    public static GitLabCiCatalogResourceVersionsFilterBuilder builder(final GitLabCiCatalogResourceVersionsFilter from) {
        return new GitLabCiCatalogResourceVersionsFilterBuilder()
                .name(from.name())
                .search(from.search());
    }

    public GitLabCiCatalogResourceVersionsFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiCatalogResourceVersionsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabCiCatalogResourceVersionsFilter build() {
        return new GitLabCiCatalogResourceVersionsFilter(name, search);
    }
}
