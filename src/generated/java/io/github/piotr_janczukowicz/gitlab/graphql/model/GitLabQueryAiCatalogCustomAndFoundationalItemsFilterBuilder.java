package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryAiCatalogCustomAndFoundationalItemsFilterBuilder {

    private List<GitLabAiCatalogItemType> itemTypes;
    private String search;
    private GitLabAiCatalogItemsSort sort;

    private GitLabQueryAiCatalogCustomAndFoundationalItemsFilterBuilder() {}

    public static GitLabQueryAiCatalogCustomAndFoundationalItemsFilterBuilder builder() {
        return new GitLabQueryAiCatalogCustomAndFoundationalItemsFilterBuilder();
    }

    public static GitLabQueryAiCatalogCustomAndFoundationalItemsFilterBuilder builder(final GitLabQueryAiCatalogCustomAndFoundationalItemsFilter from) {
        return new GitLabQueryAiCatalogCustomAndFoundationalItemsFilterBuilder()
                .itemTypes(from.itemTypes())
                .search(from.search())
                .sort(from.sort());
    }

    public GitLabQueryAiCatalogCustomAndFoundationalItemsFilterBuilder itemTypes(final List<GitLabAiCatalogItemType> itemTypes) {
        this.itemTypes = itemTypes;
        return this;
    }

    public GitLabQueryAiCatalogCustomAndFoundationalItemsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryAiCatalogCustomAndFoundationalItemsFilterBuilder sort(final GitLabAiCatalogItemsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryAiCatalogCustomAndFoundationalItemsFilter build() {
        return new GitLabQueryAiCatalogCustomAndFoundationalItemsFilter(itemTypes, search, sort);
    }
}
