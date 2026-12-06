package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabGroupComplianceFrameworksFilter(
        @Nullable String id,
        @Nullable String search,
        @Nullable GitLabComplianceFrameworkSort sort,
        @Nullable List<String> ids) {
    public GitLabGroupComplianceFrameworksFilter {
        ids = ListUtils.copy(ids);
    }
}
