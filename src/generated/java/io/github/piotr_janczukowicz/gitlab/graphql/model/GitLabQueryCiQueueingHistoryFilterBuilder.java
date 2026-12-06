package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabQueryCiQueueingHistoryFilterBuilder {

    private Instant fromTime;
    private Instant toTime;
    private GitLabCiRunnerType runnerType;

    private GitLabQueryCiQueueingHistoryFilterBuilder() {}

    public static GitLabQueryCiQueueingHistoryFilterBuilder builder() {
        return new GitLabQueryCiQueueingHistoryFilterBuilder();
    }

    public static GitLabQueryCiQueueingHistoryFilterBuilder builder(final GitLabQueryCiQueueingHistoryFilter from) {
        return new GitLabQueryCiQueueingHistoryFilterBuilder()
                .fromTime(from.fromTime())
                .toTime(from.toTime())
                .runnerType(from.runnerType());
    }

    public GitLabQueryCiQueueingHistoryFilterBuilder fromTime(final Instant fromTime) {
        this.fromTime = fromTime;
        return this;
    }

    public GitLabQueryCiQueueingHistoryFilterBuilder toTime(final Instant toTime) {
        this.toTime = toTime;
        return this;
    }

    public GitLabQueryCiQueueingHistoryFilterBuilder runnerType(final GitLabCiRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitLabQueryCiQueueingHistoryFilter build() {
        return new GitLabQueryCiQueueingHistoryFilter(fromTime, toTime, runnerType);
    }
}
