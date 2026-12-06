package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabDoraMetricsFilter(
        @Nullable LocalDate startDate,
        @Nullable LocalDate endDate,
        @Nullable GitLabDoraMetricBucketingInterval interval,
        @Nullable List<GitLabDeploymentTier> environmentTiers) {
    public GitLabDoraMetricsFilter {
        environmentTiers = ListUtils.copy(environmentTiers);
    }
}
