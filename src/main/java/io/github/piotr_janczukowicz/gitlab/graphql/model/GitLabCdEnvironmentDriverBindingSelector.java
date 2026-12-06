package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCdEnvironmentDriverBindingSelector {

    Instant createdAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    GitLabJson driverConfig();

    String driverRef();

    <R extends @Nullable Object> @Nullable R environment(Function<GitLabCdEnvironmentSelector, R> selection);

    String id();

    Instant updatedAt();

    int version();
}
