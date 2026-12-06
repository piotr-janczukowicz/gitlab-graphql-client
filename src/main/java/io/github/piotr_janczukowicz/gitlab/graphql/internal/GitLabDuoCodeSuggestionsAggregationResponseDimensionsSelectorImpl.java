package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelectorImpl
        implements GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelector {

    private final Cursor cursor;

    GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String ideName() {
        return cursor.scalar("ideName", LeafType.STRING);
    }

    @Override
    public @Nullable String language() {
        return cursor.scalar("language", LeafType.STRING);
    }

    @Override
    public @Nullable LocalDate timestamp(
            final GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "timestamp",
                LeafType.LOCAL_DATE,
                Argument.of("granularity", "String", filter.granularity()),
                Argument.of("origin", "Time", filter.origin()));
    }

    @Override
    public @Nullable LocalDate timestamp() {
        return timestamp(GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilterBuilder.builder()
                .build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
