package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDuoUsageEventsAggregationResponseSelector {

    <R extends @Nullable Object> @Nullable R dimensions(
            Function<GitLabDuoUsageEventsAggregationResponseDimensionsSelector, R> selection);

    @Nullable Integer featuresCount();

    @Nullable Integer previousPeriodUsersCount();

    @Nullable Integer returningUsersCount();

    @Nullable Integer totalCount(GitLabDuoUsageEventsAggregationResponseTotalCountFilter filter);

    @Nullable Integer totalCount();

    @Nullable Integer usersCount();
}
