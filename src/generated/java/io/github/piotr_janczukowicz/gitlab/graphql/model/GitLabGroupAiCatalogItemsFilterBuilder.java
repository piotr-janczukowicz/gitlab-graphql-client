package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupAiCatalogItemsFilterBuilder {

    private List<GitLabAiCatalogItemType> itemTypes;
    private List<GitLabAiCatalogGroupItemEnabledBy> enabledBy;
    private Boolean excludeFoundational;
    private String search;
    private GitLabAiCatalogItemsSort sort;

    private GitLabGroupAiCatalogItemsFilterBuilder() {}

    public static GitLabGroupAiCatalogItemsFilterBuilder builder() {
        return new GitLabGroupAiCatalogItemsFilterBuilder();
    }

    public static GitLabGroupAiCatalogItemsFilterBuilder builder(final GitLabGroupAiCatalogItemsFilter from) {
        return new GitLabGroupAiCatalogItemsFilterBuilder()
                .itemTypes(from.itemTypes())
                .enabledBy(from.enabledBy())
                .excludeFoundational(from.excludeFoundational())
                .search(from.search())
                .sort(from.sort());
    }

    public GitLabGroupAiCatalogItemsFilterBuilder itemTypes(final List<GitLabAiCatalogItemType> itemTypes) {
        this.itemTypes = itemTypes;
        return this;
    }

    public GitLabGroupAiCatalogItemsFilterBuilder enabledBy(final List<GitLabAiCatalogGroupItemEnabledBy> enabledBy) {
        this.enabledBy = enabledBy;
        return this;
    }

    public GitLabGroupAiCatalogItemsFilterBuilder excludeFoundational(final Boolean excludeFoundational) {
        this.excludeFoundational = excludeFoundational;
        return this;
    }

    public GitLabGroupAiCatalogItemsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupAiCatalogItemsFilterBuilder sort(final GitLabAiCatalogItemsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupAiCatalogItemsFilter build() {
        return new GitLabGroupAiCatalogItemsFilter(itemTypes, enabledBy, excludeFoundational, search, sort);
    }
}
