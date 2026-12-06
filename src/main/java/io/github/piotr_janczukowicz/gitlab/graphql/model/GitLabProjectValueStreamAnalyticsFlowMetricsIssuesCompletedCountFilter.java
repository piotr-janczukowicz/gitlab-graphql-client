package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter(
        @Nullable List<String> assigneeUsernames,
        @Nullable String authorUsername,
        @Nullable String milestoneTitle,
        @Nullable List<String> labelNames,
        @Nullable String epicId,
        @Nullable String iterationId,
        @Nullable Integer weight,
        @Nullable String myReactionEmoji,
        @Nullable GitLabNegatedValueStreamAnalyticsIssuableFilterInput not) {
    public GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter {
        assigneeUsernames = ListUtils.copy(assigneeUsernames);
        labelNames = ListUtils.copy(labelNames);
    }
}
