package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabMilestoneStatsSelector {

    @Nullable Integer closedIssuesCount();

    @Nullable Integer totalIssuesCount();
}
