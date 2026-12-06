package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabDastSiteValidationSelector {

    String id();

    @Nullable String normalizedTargetUrl();

    GitLabDastSiteProfileValidationStatusEnum status();

    @Nullable Instant validationStartedAt();
}
