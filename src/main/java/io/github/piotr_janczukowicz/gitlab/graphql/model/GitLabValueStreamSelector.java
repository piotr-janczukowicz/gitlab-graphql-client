package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabValueStreamSelector {

    String id();

    String name();

    <R extends @Nullable Object> R namespace(Function<GitLabNamespaceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> List<R> stages(
            GitLabValueStreamStagesFilter filter, Function<GitLabValueStreamStageSelector, R> selection);

    <R extends @Nullable Object> List<R> stages(Function<GitLabValueStreamStageSelector, R> selection);
}
