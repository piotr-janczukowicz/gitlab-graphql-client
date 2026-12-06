package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAgentPlatformSessionsAggregationResponseDimensionsSelector {

    @Nullable LocalDate createdEventAt(GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilter filter);

    @Nullable LocalDate createdEventAt();

    @Nullable String flowType();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
