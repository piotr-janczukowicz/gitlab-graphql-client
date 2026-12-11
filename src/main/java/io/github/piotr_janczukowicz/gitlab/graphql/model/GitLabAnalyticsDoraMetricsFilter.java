package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAnalyticsDoraMetricsFilter(
        @Nullable GitLabAggregationScopeInput descendantsScope,
        @Nullable List<String> environmentTier,
        @Nullable List<String> environmentId,
        @Nullable List<String> environmentIdNot,
        @Nullable LocalDate dateFrom,
        @Nullable LocalDate dateTo) {
    public GitLabAnalyticsDoraMetricsFilter {
        environmentTier = ListUtils.copy(environmentTier);
        environmentId = ListUtils.copy(environmentId);
        environmentIdNot = ListUtils.copy(environmentIdNot);
    }
}
