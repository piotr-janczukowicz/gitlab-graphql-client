package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabUserCalloutSelector {

    @Nullable Instant dismissedAt();

    @Nullable GitLabUserCalloutFeatureNameEnum featureName();
}
