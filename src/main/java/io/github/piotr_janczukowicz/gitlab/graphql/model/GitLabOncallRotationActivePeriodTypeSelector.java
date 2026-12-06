package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabOncallRotationActivePeriodTypeSelector {

    @Nullable String endTime();

    @Nullable String startTime();
}
