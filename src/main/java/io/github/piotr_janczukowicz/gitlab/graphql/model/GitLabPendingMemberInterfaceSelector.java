package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabPendingMemberInterfaceSelector {

    <R extends @Nullable Object> @Nullable R accessLevel(Function<GitLabAccessLevelSelector, R> selection);

    @Nullable Boolean approved();

    @Nullable String avatarUrl();

    @Nullable Instant createdAt();

    <R extends @Nullable Object> @Nullable R createdBy(Function<GitLabUserCoreSelector, R> selection);

    @Nullable String email();

    @Nullable Instant expiresAt();

    String id();

    @Nullable Boolean invited();

    <R extends @Nullable Object> @Nullable R mergeRequestInteraction(
            String id, Function<GitLabUserMergeRequestInteractionSelector, R> selection);

    @Nullable String name();

    @Nullable Instant updatedAt();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);

    @Nullable String username();

    @Nullable String webUrl();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
