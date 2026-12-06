package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabQuerySubscriptionUsageFilter(
        @Nullable String namespacePath,
        @Experimental @Nullable String organizationId,
        @Nullable LocalDate startDate,
        @Nullable LocalDate endDate,
        @Nullable List<String> flowTypes) {
    public GitLabQuerySubscriptionUsageFilter {
        flowTypes = ListUtils.copy(flowTypes);
    }
}
