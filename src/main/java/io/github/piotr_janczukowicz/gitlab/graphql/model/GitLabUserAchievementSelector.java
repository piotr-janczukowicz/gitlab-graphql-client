package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabUserAchievementSelector {

    <R extends @Nullable Object> R achievement(Function<GitLabAchievementSelector, R> selection);

    @Nullable String awardMessage();

    @Nullable String awardMessageHtml();

    <R extends @Nullable Object> R awardedByUser(Function<GitLabUserCoreSelector, R> selection);

    Instant createdAt();

    String id();

    @Nullable Integer priority();

    @Nullable Instant revokedAt();

    <R extends @Nullable Object> @Nullable R revokedByUser(Function<GitLabUserCoreSelector, R> selection);

    boolean showOnProfile();

    Instant updatedAt();

    <R extends @Nullable Object> R user(Function<GitLabUserCoreSelector, R> selection);
}
