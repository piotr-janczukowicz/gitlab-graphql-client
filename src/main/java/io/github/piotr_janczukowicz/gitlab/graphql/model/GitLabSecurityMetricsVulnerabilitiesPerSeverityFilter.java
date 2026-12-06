package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSecurityMetricsVulnerabilitiesPerSeverityFilter(
        @Experimental @Nullable LocalDate startDate,
        @Experimental @Nullable LocalDate endDate) {}
