package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContributionsAggregationResponseDimensionsCreatedAtFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContributionsAggregationResponseDimensionsCreatedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContributionsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContributionsAggregationResponseDimensionsSelectorImpl
        implements GitLabContributionsAggregationResponseDimensionsSelector {

    private final Cursor cursor;

    GitLabContributionsAggregationResponseDimensionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable LocalDate createdAt(final GitLabContributionsAggregationResponseDimensionsCreatedAtFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "createdAt",
                LeafType.LOCAL_DATE,
                Argument.of("granularity", "String", filter.granularity()),
                Argument.of("origin", "Time", filter.origin()));
    }

    @Override
    public @Nullable LocalDate createdAt() {
        return createdAt(GitLabContributionsAggregationResponseDimensionsCreatedAtFilterBuilder.builder()
                .build());
    }
}
