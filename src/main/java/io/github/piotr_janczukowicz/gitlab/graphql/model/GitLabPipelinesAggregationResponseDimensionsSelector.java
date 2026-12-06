package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabPipelinesAggregationResponseDimensionsSelector {

    @Nullable LocalDate finishedAt(GitLabPipelinesAggregationResponseDimensionsFinishedAtFilter filter);

    @Nullable LocalDate finishedAt();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    @Nullable String ref();

    @Nullable String source();

    @Nullable LocalDate startedAt(GitLabPipelinesAggregationResponseDimensionsStartedAtFilter filter);

    @Nullable LocalDate startedAt();

    @Nullable String status();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
