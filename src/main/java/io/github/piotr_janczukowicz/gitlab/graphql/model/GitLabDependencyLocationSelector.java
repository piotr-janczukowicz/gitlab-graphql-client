package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDependencyLocationSelector {

    boolean hasDependencyPaths();

    <R extends @Nullable Object> @Nullable R location(Function<GitLabLocationSelector, R> selection);

    String occurrenceId();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);
}
