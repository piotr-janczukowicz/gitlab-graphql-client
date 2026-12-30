package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProjectAiCatalogItemsFilter(
        @Nullable List<GitLabAiCatalogItemType> itemTypes,
        @Deprecated(since = "19.7") @Nullable Boolean enabled,
        @Nullable List<GitLabAiCatalogProjectItemEnabledBy> enabledBy,
        @Deprecated(since = "19.7") @Nullable Boolean allAvailable,
        @Nullable Boolean managed,
        @Nullable Boolean excludeFoundational,
        @Nullable String search,
        @Nullable GitLabAiCatalogItemsSort sort) {
    public GitLabProjectAiCatalogItemsFilter {
        itemTypes = ListUtils.copy(itemTypes);
        enabledBy = ListUtils.copy(enabledBy);
    }
}
