package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabDoraPerformanceScoreCountSelector {

    @Nullable Integer highProjectsCount();

    @Nullable Integer lowProjectsCount();

    @Nullable Integer mediumProjectsCount();

    String metricName();

    @Nullable Integer noDataProjectsCount();
}
