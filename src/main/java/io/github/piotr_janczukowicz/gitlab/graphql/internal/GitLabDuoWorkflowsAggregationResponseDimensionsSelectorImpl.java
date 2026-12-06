package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsModelMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowsAggregationResponseDimensionsSelectorImpl
        implements GitLabDuoWorkflowsAggregationResponseDimensionsSelector {
    private static final String PARAM_FILTER = "filter";

    private final Cursor cursor;

    GitLabDuoWorkflowsAggregationResponseDimensionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable LocalDate createdAt(final GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "createdAt",
                LeafType.LOCAL_DATE,
                Argument.of("granularity", "String", filter.granularity()),
                Argument.of("origin", "Time", filter.origin()));
    }

    @Override
    public @Nullable LocalDate createdAt() {
        return createdAt(GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable String dropReason() {
        return cursor.scalar("dropReason", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(
            final GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilter filter,
            final Function<GitLabGroupSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "group",
                child -> selection.apply(new GitLabGroupSelectorImpl(child)),
                Argument.of("depth", "Int", filter.depth()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(final Function<GitLabGroupSelector, R> selection) {
        return group(
                GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R model(
            final Function<GitLabDuoWorkflowsModelMetadataSelector, R> selection) {
        return cursor.object("model", child -> selection.apply(new GitLabDuoWorkflowsModelMetadataSelectorImpl(child)));
    }

    @Override
    public @Nullable String modelUsed() {
        return cursor.scalar("modelUsed", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable String sourceType() {
        return cursor.scalar("sourceType", LeafType.STRING);
    }

    @Override
    public @Nullable String status() {
        return cursor.scalar("status", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable String userTier(final GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar("userTier", LeafType.STRING, Argument.of("thresholds", "[Int!]", filter.thresholds()));
    }

    @Override
    public @Nullable String userTier() {
        return userTier(GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable String workflowDefinition() {
        return cursor.scalar("workflowDefinition", LeafType.STRING);
    }
}
