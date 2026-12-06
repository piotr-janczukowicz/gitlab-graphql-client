package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabMemberInterfaceSelector {

    <R extends @Nullable Object> @Nullable R accessLevel(Function<GitLabAccessLevelSelector, R> selection);

    @Nullable Instant createdAt();

    <R extends @Nullable Object> @Nullable R createdBy(Function<GitLabUserCoreSelector, R> selection);

    @Nullable Instant expiresAt();

    String id();

    <R extends @Nullable Object> @Nullable R mergeRequestInteraction(
            String id, Function<GitLabUserMergeRequestInteractionSelector, R> selection);

    @Nullable Instant updatedAt();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
