package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabAnalyzerProjectStatusTypeSelector {

    GitLabAnalyzerTypeForStatus analyzerType();

    @Nullable String buildId();

    Instant lastCall();

    int projectId();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabAnalyzerSourceEnum source();

    GitLabAnalyzerStatusEnum status();

    Instant updatedAt();
}
