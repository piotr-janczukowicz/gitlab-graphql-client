package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCdRolloutTransitionSelector {

    Instant createdAt();

    String event();

    GitLabCdRolloutTransitionState fromState();

    String id();

    @Nullable String onBehalfOf();

    String principal();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R principalUser(Function<GitLabUserCoreSelector, R> selection);

    @Nullable String reason();

    @Nullable String resolutionReason();

    GitLabCdRolloutTransitionState toState();

    @Nullable String triggeredBy();
}
