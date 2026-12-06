package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCdServiceSelector {

    <R extends @Nullable Object> R application(Function<GitLabCdApplicationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> artifactSources(
            Paging paging, Function<GitLabCdArtifactSourceSelector, R> selection);

    Instant createdAt();

    @Nullable String description();

    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Instant lastDeployedAt();

    String name();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> serviceEnvironmentHealths(
            Paging paging, Function<GitLabCdServiceEnvironmentHealthSelector, R> selection);

    Instant updatedAt();
}
