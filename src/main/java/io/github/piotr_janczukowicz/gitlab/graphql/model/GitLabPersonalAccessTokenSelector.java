package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabPersonalAccessTokenSelector {

    boolean active();

    Instant createdAt();

    @Nullable String description();

    @Nullable LocalDate expiresAt();

    boolean granular();

    String id();

    @Nullable Instant lastUsedAt();

    List<String> lastUsedIps();

    String name();

    boolean revoked();

    <R extends @Nullable Object> List<R> scopes(Function<GitLabPersonalAccessTokenScopeSelector, R> selection);

    boolean sudo();
}
