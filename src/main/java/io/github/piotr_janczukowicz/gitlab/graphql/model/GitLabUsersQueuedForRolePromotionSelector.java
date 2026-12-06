package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabUsersQueuedForRolePromotionSelector {

    <R extends @Nullable Object> @Nullable R newAccessLevel(Function<GitLabAccessLevelSelector, R> selection);

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
