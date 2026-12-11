package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabQueryCiCatalogResourcesFilter(
        @Nullable GitLabCiCatalogResourceScope scope,
        @Nullable String search,
        @Nullable GitLabCiCatalogResourceSort sort,
        @Nullable GitLabCiCatalogResourceVerificationLevel verificationLevel,
        @Nullable GitLabCiCatalogResourceVerificationLevel excludeVerificationLevel,
        @Nullable List<String> topics,
        @Nullable GitLabAccessLevelEnum minAccessLevel,
        @Nullable List<String> groupIds) {
    public GitLabQueryCiCatalogResourcesFilter {
        topics = ListUtils.copy(topics);
        groupIds = ListUtils.copy(groupIds);
    }
}
