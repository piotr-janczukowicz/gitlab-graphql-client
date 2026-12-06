package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDuoWorkflowsAggregationResponseDimensionsSelector {

    @Nullable LocalDate createdAt(GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilter filter);

    @Nullable LocalDate createdAt();

    @Nullable String dropReason();

    <R extends @Nullable Object> @Nullable R group(
            GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilter filter,
            Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> @Nullable R group(Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> @Nullable R model(Function<GitLabDuoWorkflowsModelMetadataSelector, R> selection);

    @Nullable String modelUsed();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    @Nullable String sourceType();

    @Nullable String status();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);

    @Nullable String userTier(GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilter filter);

    @Nullable String userTier();

    @Nullable String workflowDefinition();
}
