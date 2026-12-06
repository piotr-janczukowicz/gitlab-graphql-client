package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public record GitLabQueryCiQueueingHistoryFilter(
        @Nullable Instant fromTime,
        @Nullable Instant toTime,
        @Nullable GitLabCiRunnerType runnerType) {}
