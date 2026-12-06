package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPushEventPayloadSelector {

    String action();

    <R extends @Nullable Object> R commit(Function<GitLabPushEventCommitSelector, R> selection);

    <R extends @Nullable Object> R ref(Function<GitLabPushEventRefSelector, R> selection);
}
