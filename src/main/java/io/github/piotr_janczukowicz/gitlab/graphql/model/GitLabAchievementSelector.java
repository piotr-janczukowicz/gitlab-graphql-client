package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabAchievementSelector {

    @Nullable String avatarUrl();

    Instant createdAt();

    @Nullable String description();

    String id();

    String name();

    <R extends @Nullable Object> @Nullable R namespace(Function<GitLabNamespaceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> uniqueUsers(
            Paging paging, Function<GitLabUserCoreSelector, R> selection);

    Instant updatedAt();

    <R extends @Nullable Object> Connection<R> userAchievements(
            Paging paging, Function<GitLabUserAchievementSelector, R> selection);
}
