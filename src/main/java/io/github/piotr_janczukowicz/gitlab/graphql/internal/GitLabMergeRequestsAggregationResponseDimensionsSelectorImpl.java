package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseDimensionsGroupFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseDimensionsGroupFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestsAggregationResponseDimensionsSelectorImpl
        implements GitLabMergeRequestsAggregationResponseDimensionsSelector {
    private static final String PARAM_FILTER = "filter";

    private final Cursor cursor;

    GitLabMergeRequestsAggregationResponseDimensionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable LocalDate createdAt(final GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "createdAt",
                LeafType.LOCAL_DATE,
                Argument.of("granularity", "String", filter.granularity()),
                Argument.of("origin", "Time", filter.origin()));
    }

    @Override
    public @Nullable LocalDate createdAt() {
        return createdAt(GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable Boolean createdByDuo() {
        return cursor.scalar("createdByDuo", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(
            final GitLabMergeRequestsAggregationResponseDimensionsGroupFilter filter,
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
                GitLabMergeRequestsAggregationResponseDimensionsGroupFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable LocalDate metricMergedAt(
            final GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "metricMergedAt",
                LeafType.LOCAL_DATE,
                Argument.of("granularity", "String", filter.granularity()),
                Argument.of("origin", "Time", filter.origin()));
    }

    @Override
    public @Nullable LocalDate metricMergedAt() {
        return metricMergedAt(GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilterBuilder.builder()
                .build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable String stateId() {
        return cursor.scalar("stateId", LeafType.STRING);
    }

    @Override
    public @Nullable String targetBranch() {
        return cursor.scalar("targetBranch", LeafType.STRING);
    }
}
