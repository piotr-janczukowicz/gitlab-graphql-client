package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicBoardListsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicBoardListsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicBoardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicFilters;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicListSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabEpicBoardSelectorImpl implements GitLabEpicBoardSelector {

    private final Cursor cursor;

    GitLabEpicBoardSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean displayColors() {
        return cursor.scalar("displayColors", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean hideBacklogList() {
        return cursor.scalar("hideBacklogList", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean hideClosedList() {
        return cursor.scalar("hideClosedList", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> labels(
            final Paging paging, final Function<GitLabLabelSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "labels",
                child -> selection.apply(new GitLabLabelSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> lists(
            final Paging paging,
            final GitLabEpicBoardListsFilter filter,
            final Function<GitLabEpicListSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "lists",
                child -> selection.apply(new GitLabEpicListSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("id", "BoardsEpicListID", filter.id()),
                Argument.of("epicFilters", "EpicFilters", filter.epicFilters(), GitLabEpicFilters::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> lists(
            final Paging paging, final Function<GitLabEpicListSelector, R> selection) {
        return lists(paging, GitLabEpicBoardListsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public String webPath() {
        return cursor.requiredScalar("webPath", LeafType.STRING);
    }

    @Override
    public String webUrl() {
        return cursor.requiredScalar("webUrl", LeafType.STRING);
    }
}
