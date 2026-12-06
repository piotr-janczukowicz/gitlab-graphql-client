package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiAgentIdentitySelector {

    GitLabAiExternalAgentType agentType();

    Instant createdAt();

    String id();

    @Nullable Instant lastSyncedAt();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    @Nullable Instant revokedAt();

    int sessionCount();

    GitLabAiAgentIdentityStatus status();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
