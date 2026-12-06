package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilter(
        @Nullable String granularity, @Nullable Instant origin) {}
