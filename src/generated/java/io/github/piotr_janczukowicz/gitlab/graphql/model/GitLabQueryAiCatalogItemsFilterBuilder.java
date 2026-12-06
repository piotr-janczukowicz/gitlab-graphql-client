package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryAiCatalogItemsFilterBuilder {

    private GitLabAiCatalogItemType itemType;
    private List<GitLabAiCatalogItemType> itemTypes;
    private String search;
    private GitLabAiCatalogItemsSort sort;

    private GitLabQueryAiCatalogItemsFilterBuilder() {}

    public static GitLabQueryAiCatalogItemsFilterBuilder builder() {
        return new GitLabQueryAiCatalogItemsFilterBuilder();
    }

    public static GitLabQueryAiCatalogItemsFilterBuilder builder(final GitLabQueryAiCatalogItemsFilter from) {
        return new GitLabQueryAiCatalogItemsFilterBuilder()
                .itemType(from.itemType())
                .itemTypes(from.itemTypes())
                .search(from.search())
                .sort(from.sort());
    }

    public GitLabQueryAiCatalogItemsFilterBuilder itemType(final GitLabAiCatalogItemType itemType) {
        this.itemType = itemType;
        return this;
    }

    public GitLabQueryAiCatalogItemsFilterBuilder itemTypes(final List<GitLabAiCatalogItemType> itemTypes) {
        this.itemTypes = itemTypes;
        return this;
    }

    public GitLabQueryAiCatalogItemsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryAiCatalogItemsFilterBuilder sort(final GitLabAiCatalogItemsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryAiCatalogItemsFilter build() {
        return new GitLabQueryAiCatalogItemsFilter(itemType, itemTypes, search, sort);
    }
}
