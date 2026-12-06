package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabDoraMetricSelector {

    @Nullable Double changeFailureRate();

    @Nullable String date();

    @Nullable Double deploymentFrequency();

    @Nullable Double leadTimeForChanges();

    @Nullable Double timeToRestoreService();
}
