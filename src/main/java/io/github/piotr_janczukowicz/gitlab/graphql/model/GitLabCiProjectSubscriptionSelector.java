package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCiProjectSubscriptionSelector {

    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> @Nullable R downstreamProject(
            Function<GitLabCiSubscriptionsProjectDetailsSelector, R> selection);

    @Nullable String id();

    <R extends @Nullable Object> @Nullable R upstreamProject(
            Function<GitLabCiSubscriptionsProjectDetailsSelector, R> selection);
}
