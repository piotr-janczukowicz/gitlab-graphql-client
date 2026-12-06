package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryCiCatalogResourceFilterBuilder {

    private String id;
    private String fullPath;

    private GitLabQueryCiCatalogResourceFilterBuilder() {}

    public static GitLabQueryCiCatalogResourceFilterBuilder builder() {
        return new GitLabQueryCiCatalogResourceFilterBuilder();
    }

    public static GitLabQueryCiCatalogResourceFilterBuilder builder(final GitLabQueryCiCatalogResourceFilter from) {
        return new GitLabQueryCiCatalogResourceFilterBuilder()
                .id(from.id())
                .fullPath(from.fullPath());
    }

    public GitLabQueryCiCatalogResourceFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabQueryCiCatalogResourceFilterBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabQueryCiCatalogResourceFilter build() {
        return new GitLabQueryCiCatalogResourceFilter(id, fullPath);
    }
}
