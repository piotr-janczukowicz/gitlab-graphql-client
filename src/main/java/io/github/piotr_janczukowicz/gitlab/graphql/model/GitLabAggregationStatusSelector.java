package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabAggregationStatusSelector {

    boolean enabled();

    @Nullable Instant estimatedNextUpdateAt();

    @Nullable Instant lastUpdateAt();
}
