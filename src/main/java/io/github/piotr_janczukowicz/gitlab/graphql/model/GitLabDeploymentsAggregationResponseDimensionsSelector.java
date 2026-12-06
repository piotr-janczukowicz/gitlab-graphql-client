package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDeploymentsAggregationResponseDimensionsSelector {

    @Nullable LocalDate createdAt(GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilter filter);

    @Nullable LocalDate createdAt();

    <R extends @Nullable Object> @Nullable R environment(Function<GitLabEnvironmentSelector, R> selection);

    @Nullable LocalDate finishedAt(GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilter filter);

    @Nullable LocalDate finishedAt();

    @Nullable String ref();

    @Nullable String status();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
