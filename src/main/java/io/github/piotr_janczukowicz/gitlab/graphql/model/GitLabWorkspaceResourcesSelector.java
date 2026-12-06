package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabWorkspaceResourcesSelector {

    <R extends @Nullable Object> @Nullable R limits(Function<GitLabResourceQuotasSelector, R> selection);

    <R extends @Nullable Object> @Nullable R requests(Function<GitLabResourceQuotasSelector, R> selection);
}
