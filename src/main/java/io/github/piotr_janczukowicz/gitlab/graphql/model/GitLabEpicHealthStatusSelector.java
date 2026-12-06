package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabEpicHealthStatusSelector {

    @Nullable Integer issuesAtRisk();

    @Nullable Integer issuesNeedingAttention();

    @Nullable Integer issuesOnTrack();
}
