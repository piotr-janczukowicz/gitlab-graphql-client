package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupCiQueueingHistoryFilterBuilder {

    private Instant fromTime;
    private Instant toTime;

    private GitLabGroupCiQueueingHistoryFilterBuilder() {}

    public static GitLabGroupCiQueueingHistoryFilterBuilder builder() {
        return new GitLabGroupCiQueueingHistoryFilterBuilder();
    }

    public static GitLabGroupCiQueueingHistoryFilterBuilder builder(final GitLabGroupCiQueueingHistoryFilter from) {
        return new GitLabGroupCiQueueingHistoryFilterBuilder()
                .fromTime(from.fromTime())
                .toTime(from.toTime());
    }

    public GitLabGroupCiQueueingHistoryFilterBuilder fromTime(final Instant fromTime) {
        this.fromTime = fromTime;
        return this;
    }

    public GitLabGroupCiQueueingHistoryFilterBuilder toTime(final Instant toTime) {
        this.toTime = toTime;
        return this;
    }

    public GitLabGroupCiQueueingHistoryFilter build() {
        return new GitLabGroupCiQueueingHistoryFilter(fromTime, toTime);
    }
}
