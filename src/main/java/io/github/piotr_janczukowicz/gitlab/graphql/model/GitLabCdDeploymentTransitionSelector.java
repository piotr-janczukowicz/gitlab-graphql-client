package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCdDeploymentTransitionSelector {

    Instant createdAt();

    String event();

    GitLabCdDeploymentTransitionState fromState();

    String id();

    @Nullable String onBehalfOf();

    String principal();

    @Nullable String reason();

    GitLabCdDeploymentTransitionState toState();

    @Nullable String triggeredBy();
}
