package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiCatalogBundledResourceVersionsFilterBuilder {

    private String name;
    private String search;

    private GitLabCiCatalogBundledResourceVersionsFilterBuilder() {}

    public static GitLabCiCatalogBundledResourceVersionsFilterBuilder builder() {
        return new GitLabCiCatalogBundledResourceVersionsFilterBuilder();
    }

    public static GitLabCiCatalogBundledResourceVersionsFilterBuilder builder(final GitLabCiCatalogBundledResourceVersionsFilter from) {
        return new GitLabCiCatalogBundledResourceVersionsFilterBuilder()
                .name(from.name())
                .search(from.search());
    }

    public GitLabCiCatalogBundledResourceVersionsFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiCatalogBundledResourceVersionsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabCiCatalogBundledResourceVersionsFilter build() {
        return new GitLabCiCatalogBundledResourceVersionsFilter(name, search);
    }
}
