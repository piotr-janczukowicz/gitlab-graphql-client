package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabAchievementsUpdatePayloadSelector {

    <R extends @Nullable Object> @Nullable R achievement(Function<GitLabAchievementSelector, R> selection);

    @Nullable String clientMutationId();

    List<String> errors();
}
