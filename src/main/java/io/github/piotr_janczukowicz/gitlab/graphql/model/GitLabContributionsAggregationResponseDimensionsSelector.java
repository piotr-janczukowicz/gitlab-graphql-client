package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabContributionsAggregationResponseDimensionsSelector {

    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    @Nullable LocalDate createdAt(GitLabContributionsAggregationResponseDimensionsCreatedAtFilter filter);

    @Nullable LocalDate createdAt();
}
