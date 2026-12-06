package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabScanProfileProjectStatusSelector {

    @Nullable String buildId();

    int consecutiveFailureCount();

    int consecutiveSuccessCount();

    @Nullable Instant lastScanAt();

    <R extends @Nullable Object> R scanProfile(Function<GitLabScanProfileTypeSelector, R> selection);

    GitLabScanProfileStatus status();
}
