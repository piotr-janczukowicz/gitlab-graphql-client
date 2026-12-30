package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabGroupAiCatalogItemsFilter(
        @Nullable List<GitLabAiCatalogItemType> itemTypes,
        @Nullable List<GitLabAiCatalogGroupItemEnabledBy> enabledBy,
        @Nullable Boolean excludeFoundational,
        @Nullable String search,
        @Nullable GitLabAiCatalogItemsSort sort) {
    public GitLabGroupAiCatalogItemsFilter {
        itemTypes = ListUtils.copy(itemTypes);
        enabledBy = ListUtils.copy(enabledBy);
    }
}
