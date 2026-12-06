package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCiCatalogResourceProjectComponentUsagesFilter(
        @Nullable String versionId,
        @Nullable List<String> versionIds,
        @Nullable String componentName,
        @Nullable GitLabCiCatalogResourceProjectUsageSort sort) {
    public GitLabCiCatalogResourceProjectComponentUsagesFilter {
        versionIds = ListUtils.copy(versionIds);
    }
}
