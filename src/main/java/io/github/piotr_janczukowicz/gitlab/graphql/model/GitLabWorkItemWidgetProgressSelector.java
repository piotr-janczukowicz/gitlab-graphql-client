package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetProgressSelector {

    @Nullable Integer currentValue();

    @Nullable Integer endValue();

    @Nullable Integer progress();

    @Nullable Integer startValue();

    @Nullable GitLabWorkItemWidgetType type();

    @Nullable Instant updatedAt();
}
