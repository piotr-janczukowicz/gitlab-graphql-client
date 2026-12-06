package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabPipelineTriggerSelector {

    boolean canAccessProject();

    @Nullable String description();

    @Nullable Instant expiresAt();

    boolean hasTokenExposed();

    String id();

    @Nullable Instant lastUsed();

    <R extends @Nullable Object> R owner(Function<GitLabUserCoreSelector, R> selection);

    String token();
}
