package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabGroupStatsSelector {

    <R extends @Nullable Object> @Nullable R releaseStats(Function<GitLabGroupReleaseStatsSelector, R> selection);
}
