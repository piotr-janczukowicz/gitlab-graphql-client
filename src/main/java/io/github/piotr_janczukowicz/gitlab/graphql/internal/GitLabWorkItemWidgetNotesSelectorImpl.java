package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDiscussionsSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetNotesDiscussionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetNotesDiscussionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetNotesNotesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetNotesNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetNotesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetNotesSelectorImpl implements GitLabWorkItemWidgetNotesSelector {
    private static final String PARAM_FILTER = "filter";

    private final Cursor cursor;

    GitLabWorkItemWidgetNotesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean discussionLocked() {
        return cursor.scalar("discussionLocked", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> discussions(
            final Paging paging,
            final GitLabWorkItemWidgetNotesDiscussionsFilter filter,
            final Function<GitLabDiscussionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "discussions",
                child -> selection.apply(new GitLabDiscussionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(PARAM_FILTER, "NotesFilterType", filter.filter(), GitLabNotesFilterType::value),
                Argument.of("sort", "WorkItemDiscussionsSort", filter.sort(), GitLabWorkItemDiscussionsSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> discussions(
            final Paging paging, final Function<GitLabDiscussionSelector, R> selection) {
        return discussions(
                paging,
                GitLabWorkItemWidgetNotesDiscussionsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging,
            final GitLabWorkItemWidgetNotesNotesFilter filter,
            final Function<GitLabNoteSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "notes",
                child -> selection.apply(new GitLabNoteSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(PARAM_FILTER, "NotesFilterType", filter.filter(), GitLabNotesFilterType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging, final Function<GitLabNoteSelector, R> selection) {
        return notes(
                paging, GitLabWorkItemWidgetNotesNotesFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
