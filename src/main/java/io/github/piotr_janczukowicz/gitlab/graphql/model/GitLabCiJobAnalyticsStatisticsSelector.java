package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCiJobAnalyticsStatisticsSelector {

    @Nullable BigInteger count(GitLabCiJobAnalyticsStatisticsCountFilter filter);

    @Nullable BigInteger count();

    <R extends @Nullable Object> @Nullable R durationStatistics(
            Function<GitLabCiDurationStatisticsSelector, R> selection);

    @Nullable Double rate(GitLabCiJobAnalyticsStatisticsRateFilter filter);

    @Nullable Double rate();
}
