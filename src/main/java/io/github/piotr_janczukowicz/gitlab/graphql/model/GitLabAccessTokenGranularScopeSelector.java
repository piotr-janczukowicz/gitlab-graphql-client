package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAccessTokenGranularScopeSelector {

    GitLabAccessTokenGranularScopeAccess access();

    <R extends @Nullable Object> @Nullable R group(Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> @Nullable R namespace(Function<GitLabNamespaceSelector, R> selection);

    <R extends @Nullable Object> List<R> permissions(Function<GitLabAccessTokenPermissionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);
}
