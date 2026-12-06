package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeTrainCarSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeTrainCarsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeTrainCarsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeTrainSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeTrainStatus;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMergeTrainSelectorImpl implements GitLabMergeTrainSelector {

    private final Cursor cursor;

    GitLabMergeTrainSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> cars(
            final Paging paging,
            final GitLabMergeTrainCarsFilter filter,
            final Function<GitLabMergeTrainCarSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "cars",
                child -> selection.apply(new GitLabMergeTrainCarSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "activityStatus", "MergeTrainStatus!", filter.activityStatus(), GitLabMergeTrainStatus::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> cars(
            final Paging paging, final Function<GitLabMergeTrainCarSelector, R> selection) {
        return cars(paging, GitLabMergeTrainCarsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String targetBranch() {
        return cursor.requiredScalar("targetBranch", LeafType.STRING);
    }
}
