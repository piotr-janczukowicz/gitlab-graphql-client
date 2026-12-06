package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

public record GitLabQueryRunnerUsageByProjectFilter(
        @Nullable GitLabCiRunnerType runnerType,
        @Nullable String fullPath,
        @Nullable LocalDate fromDate,
        @Nullable LocalDate toDate,
        @Nullable Integer projectsLimit) {}
