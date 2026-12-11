package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabAccessLevelGroupSelector {

    @Nullable String avatarUrl();

    String id();

    String name();

    <R extends @Nullable Object> @Nullable R parent(Function<GitLabAccessLevelGroupSelector, R> selection);

    String webPath();

    String webUrl();
}
