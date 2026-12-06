package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabMergeRequestResourceLabelEventSelector {

    GitLabResourceLabelEventAction action();

    Instant createdAt();

    String id();

    <R extends @Nullable Object> @Nullable R label(Function<GitLabLabelSelector, R> selection);

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
