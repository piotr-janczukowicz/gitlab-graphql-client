package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilter(
        @Nullable List<String> assigneeUsernames,
        @Nullable String authorUsername,
        @Nullable String milestoneTitle,
        @Nullable List<String> labelNames,
        @Nullable List<String> projectIds) {
    public GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilter {
        assigneeUsernames = ListUtils.copy(assigneeUsernames);
        labelNames = ListUtils.copy(labelNames);
        projectIds = ListUtils.copy(projectIds);
    }
}
