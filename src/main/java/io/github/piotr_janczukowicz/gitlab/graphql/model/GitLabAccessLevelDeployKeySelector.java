package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabAccessLevelDeployKeySelector {

    @Nullable LocalDate expiresAt();

    String id();

    String title();

    <R extends @Nullable Object> R user(Function<GitLabAccessLevelUserSelector, R> selection);
}
