package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitLabMetricsDashboardAnnotationSelector {

    @Nullable String description();

    @Nullable Instant endingAt();

    String id();

    @Nullable String panelId();

    @Nullable Instant startingAt();
}
