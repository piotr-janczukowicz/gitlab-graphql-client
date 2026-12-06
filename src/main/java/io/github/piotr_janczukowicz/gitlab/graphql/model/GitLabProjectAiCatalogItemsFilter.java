package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProjectAiCatalogItemsFilter(
        @Nullable List<GitLabAiCatalogItemType> itemTypes,
        @Nullable Boolean enabled,
        @Nullable Boolean allAvailable,
        @Nullable String search,
        @Nullable GitLabAiCatalogItemsSort sort) {
    public GitLabProjectAiCatalogItemsFilter {
        itemTypes = ListUtils.copy(itemTypes);
    }
}
