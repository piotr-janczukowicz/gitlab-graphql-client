package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCdVersionSelector {

    <R extends @Nullable Object> @Nullable R artifactSource(Function<GitLabCdArtifactSourceSelector, R> selection);

    Instant createdAt();

    @Nullable String digest();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> environments(
            Paging paging, Function<GitLabCdEnvironmentSelector, R> selection);

    String id();

    String name();

    @Nullable String reference();

    Instant updatedAt();

    boolean verified();
}
