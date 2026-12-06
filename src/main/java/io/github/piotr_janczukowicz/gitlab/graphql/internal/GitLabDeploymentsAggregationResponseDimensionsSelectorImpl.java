package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDeploymentsAggregationResponseDimensionsSelectorImpl
        implements GitLabDeploymentsAggregationResponseDimensionsSelector {

    private final Cursor cursor;

    GitLabDeploymentsAggregationResponseDimensionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable LocalDate createdAt(final GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "createdAt",
                LeafType.LOCAL_DATE,
                Argument.of("granularity", "String", filter.granularity()),
                Argument.of("origin", "Time", filter.origin()));
    }

    @Override
    public @Nullable LocalDate createdAt() {
        return createdAt(GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilterBuilder.builder()
                .build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R environment(
            final Function<GitLabEnvironmentSelector, R> selection) {
        return cursor.object("environment", child -> selection.apply(new GitLabEnvironmentSelectorImpl(child)));
    }

    @Override
    public @Nullable LocalDate finishedAt(final GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "finishedAt",
                LeafType.LOCAL_DATE,
                Argument.of("granularity", "String", filter.granularity()),
                Argument.of("origin", "Time", filter.origin()));
    }

    @Override
    public @Nullable LocalDate finishedAt() {
        return finishedAt(GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable String ref() {
        return cursor.scalar("ref", LeafType.STRING);
    }

    @Override
    public @Nullable String status() {
        return cursor.scalar("status", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
