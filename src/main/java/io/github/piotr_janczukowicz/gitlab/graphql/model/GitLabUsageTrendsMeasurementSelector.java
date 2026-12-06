package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabUsageTrendsMeasurementSelector {

    int count();

    GitLabMeasurementIdentifier identifier();

    @Nullable Instant recordedAt();
}
