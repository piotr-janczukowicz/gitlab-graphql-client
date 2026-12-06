package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabQueryAiCatalogConfiguredItemsFilter(
        @Nullable String groupId,
        @Nullable Boolean includeInherited,
        @Experimental @Nullable Boolean includeFoundationalConsumers,
        @Nullable String itemId,
        @Nullable String projectId,
        @Nullable String configurableForProjectId,
        @Nullable String foundationalFlowReference,
        @Nullable GitLabAiCatalogItemType itemType,
        @Nullable List<GitLabAiCatalogItemType> itemTypes,
        @Nullable GitLabAiCatalogConfiguredItemsSort sort) {
    public GitLabQueryAiCatalogConfiguredItemsFilter {
        itemTypes = ListUtils.copy(itemTypes);
    }
}
