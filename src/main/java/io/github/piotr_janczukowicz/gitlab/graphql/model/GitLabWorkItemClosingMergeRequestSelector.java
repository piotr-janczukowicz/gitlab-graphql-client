package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemClosingMergeRequestSelector {

    boolean fromMrDescription();

    String id();

    <R extends @Nullable Object> @Nullable R mergeRequest(Function<GitLabMergeRequestSelector, R> selection);
}
