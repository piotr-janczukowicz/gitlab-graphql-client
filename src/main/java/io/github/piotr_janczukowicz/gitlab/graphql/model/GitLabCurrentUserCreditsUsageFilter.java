package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCurrentUserCreditsUsageFilter(
        @Nullable LocalDate startDate,
        @Nullable LocalDate endDate,
        @Nullable List<String> flowTypes) {
    public GitLabCurrentUserCreditsUsageFilter {
        flowTypes = ListUtils.copy(flowTypes);
    }
}
