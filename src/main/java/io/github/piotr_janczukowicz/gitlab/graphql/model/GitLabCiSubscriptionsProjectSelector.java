package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiSubscriptionsProjectSelector {

    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> @Nullable R downstreamProject(Function<GitLabProjectSelector, R> selection);

    @Nullable String id();

    <R extends @Nullable Object> @Nullable R upstreamProject(Function<GitLabProjectSelector, R> selection);
}
