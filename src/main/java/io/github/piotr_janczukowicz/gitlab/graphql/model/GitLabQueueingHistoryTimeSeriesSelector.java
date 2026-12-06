package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabQueueingHistoryTimeSeriesSelector {

    @Nullable Double p50();

    @Nullable Double p75();

    @Nullable Double p90();

    @Nullable Double p95();

    @Nullable Double p99();

    Instant time();
}
