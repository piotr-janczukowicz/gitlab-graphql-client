package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

public record GitLabQueryCiDedicatedHostedRunnerUsageFilter(
        @Nullable LocalDate billingMonth,
        @Nullable Integer year,
        @Nullable GitLabGroupingEnum grouping,
        @Nullable String runnerId) {}
