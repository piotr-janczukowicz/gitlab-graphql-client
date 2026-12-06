package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCdArtifactSourceSelector {

    Instant createdAt();

    String id();

    @Nullable String name();

    <R extends @Nullable Object> @Nullable R service(Function<GitLabCdServiceSelector, R> selection);

    @Nullable GitLabJson sourceConfig();

    @Nullable String sourceRef();

    Instant updatedAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> versions(Paging paging, Function<GitLabCdVersionSelector, R> selection);
}
