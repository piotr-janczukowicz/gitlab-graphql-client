package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabQueryAiCatalogItemsFilter(
        @Nullable GitLabAiCatalogItemType itemType,
        @Nullable List<GitLabAiCatalogItemType> itemTypes,
        @Nullable String search,
        @Nullable GitLabAiCatalogItemsSort sort) {
    public GitLabQueryAiCatalogItemsFilter {
        itemTypes = ListUtils.copy(itemTypes);
    }
}
