package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabMlCandidateMetricSelector {

    String id();

    @Nullable String name();

    int step();

    double value();
}
