package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabSubscriptionHistorySelector {

    @Nullable GitLabSubscriptionHistoryChangeType changeType();

    @Nullable Instant createdAt();

    @Nullable Instant endDate();

    @Nullable Integer maxSeatsUsed();

    @Nullable Integer seats();

    @Nullable Integer seatsInUse();

    @Nullable Instant startDate();
}
