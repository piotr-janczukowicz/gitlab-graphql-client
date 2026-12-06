package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabTagSelector {

    <R extends @Nullable Object> @Nullable R commit(Function<GitLabCommitSelector, R> selection);

    @Nullable String message();

    String name();
}
