package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilter(
        @Nullable List<String> assigneeUsernames,
        @Nullable String authorUsername,
        @Nullable String milestoneTitle,
        @Nullable List<String> labelNames) {
    public GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilter {
        assigneeUsernames = ListUtils.copy(assigneeUsernames);
        labelNames = ListUtils.copy(labelNames);
    }
}
