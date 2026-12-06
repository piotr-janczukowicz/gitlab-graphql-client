package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectAiCatalogItemsFilterBuilder {

    private List<GitLabAiCatalogItemType> itemTypes;
    private Boolean enabled;
    private Boolean allAvailable;
    private String search;
    private GitLabAiCatalogItemsSort sort;

    private GitLabProjectAiCatalogItemsFilterBuilder() {}

    public static GitLabProjectAiCatalogItemsFilterBuilder builder() {
        return new GitLabProjectAiCatalogItemsFilterBuilder();
    }

    public static GitLabProjectAiCatalogItemsFilterBuilder builder(final GitLabProjectAiCatalogItemsFilter from) {
        return new GitLabProjectAiCatalogItemsFilterBuilder()
                .itemTypes(from.itemTypes())
                .enabled(from.enabled())
                .allAvailable(from.allAvailable())
                .search(from.search())
                .sort(from.sort());
    }

    public GitLabProjectAiCatalogItemsFilterBuilder itemTypes(final List<GitLabAiCatalogItemType> itemTypes) {
        this.itemTypes = itemTypes;
        return this;
    }

    public GitLabProjectAiCatalogItemsFilterBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabProjectAiCatalogItemsFilterBuilder allAvailable(final Boolean allAvailable) {
        this.allAvailable = allAvailable;
        return this;
    }

    public GitLabProjectAiCatalogItemsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectAiCatalogItemsFilterBuilder sort(final GitLabAiCatalogItemsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectAiCatalogItemsFilter build() {
        return new GitLabProjectAiCatalogItemsFilter(itemTypes, enabled, allAvailable, search, sort);
    }
}
