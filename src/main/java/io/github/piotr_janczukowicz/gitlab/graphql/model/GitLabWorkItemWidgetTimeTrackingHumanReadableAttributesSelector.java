package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetTimeTrackingHumanReadableAttributesSelector {

    @Nullable String timeEstimate();

    @Nullable String totalTimeSpent();
}
