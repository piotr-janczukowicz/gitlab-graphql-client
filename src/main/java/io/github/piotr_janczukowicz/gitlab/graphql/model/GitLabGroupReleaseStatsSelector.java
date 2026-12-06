package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabGroupReleaseStatsSelector {

    @Nullable Integer releasesCount();

    @Nullable Integer releasesPercentage();
}
