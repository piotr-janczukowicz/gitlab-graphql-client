package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicFilters;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicListEpicsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicListEpicsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicListMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicListSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabEpicListSelectorImpl implements GitLabEpicListSelector {

    private final Cursor cursor;

    GitLabEpicListSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean collapsed() {
        return cursor.scalar("collapsed", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> epics(
            final Paging paging,
            final GitLabEpicListEpicsFilter filter,
            final Function<GitLabEpicSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "epics",
                child -> selection.apply(new GitLabEpicSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("filters", "EpicFilters", filter.filters(), GitLabEpicFilters::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> epics(
            final Paging paging, final Function<GitLabEpicSelector, R> selection) {
        return epics(paging, GitLabEpicListEpicsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R label(final Function<GitLabLabelSelector, R> selection) {
        return cursor.object("label", child -> selection.apply(new GitLabLabelSelectorImpl(child)));
    }

    @Override
    public String listType() {
        return cursor.requiredScalar("listType", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R metadata(
            final Function<GitLabEpicListMetadataSelector, R> selection) {
        return cursor.object("metadata", child -> selection.apply(new GitLabEpicListMetadataSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer position() {
        return cursor.scalar("position", LeafType.INT);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }
}
