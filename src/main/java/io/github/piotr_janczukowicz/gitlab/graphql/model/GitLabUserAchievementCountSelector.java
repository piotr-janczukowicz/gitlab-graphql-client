package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabUserAchievementCountSelector {

    <R extends @Nullable Object> R achievement(Function<GitLabAchievementSelector, R> selection);

    int count();

    Instant firstAwardedAt();

    <R extends @Nullable Object> @Nullable R latestUserAchievement(
            Function<GitLabUserAchievementSelector, R> selection);
}
