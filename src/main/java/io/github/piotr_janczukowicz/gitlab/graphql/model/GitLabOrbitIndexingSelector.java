package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabOrbitIndexingSelector {

    <R extends @Nullable Object> List<R> areas(Function<GitLabOrbitIndexingAreaSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Instant lastCompletedAt();

    <R extends @Nullable Object> @Nullable R projects(Function<GitLabOrbitIndexingProjectsSelector, R> selection);

    @Nullable GitLabOrbitIndexingState state();
}
