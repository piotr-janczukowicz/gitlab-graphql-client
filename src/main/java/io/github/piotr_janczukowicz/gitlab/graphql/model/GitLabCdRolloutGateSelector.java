package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCdRolloutGateSelector {

    String id();

    @Nullable String name();

    @Nullable String reason();

    @Nullable String resolutionReason();

    @Nullable Instant resolvedAt();

    <R extends @Nullable Object> @Nullable R resolvedBy(Function<GitLabUserCoreSelector, R> selection);

    GitLabCdRolloutGateState state();

    <R extends @Nullable Object> @Nullable R step(Function<GitLabCdRolloutStepSelector, R> selection);
}
