package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public record GitLabQueryUsageTrendsMeasurementsFilter(
        @Nullable Instant recordedAfter, @Nullable Instant recordedBefore) {}
