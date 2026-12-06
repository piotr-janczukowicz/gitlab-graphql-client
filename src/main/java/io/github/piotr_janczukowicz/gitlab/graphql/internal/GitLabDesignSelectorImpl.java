package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCurrentUserTodosFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCurrentUserTodosFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignNotesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionEvent;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffRefsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDesignSelectorImpl implements GitLabDesignSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_FILTER = "filter";

    private final Cursor cursor;

    GitLabDesignSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> commenters(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "commenters",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> currentUserTodos(
            final Paging paging,
            final GitLabDesignCurrentUserTodosFilter filter,
            final Function<GitLabTodoSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "currentUserTodos",
                child -> selection.apply(new GitLabTodoSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("state", "TodoStateEnum", filter.state(), GitLabTodoStateEnum::value),
                Argument.of("noteId", "NoteID", filter.noteId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> currentUserTodos(
            final Paging paging, final Function<GitLabTodoSelector, R> selection) {
        return currentUserTodos(
                paging, GitLabDesignCurrentUserTodosFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String descriptionHtml() {
        return cursor.scalar("descriptionHtml", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R diffRefs(final Function<GitLabDiffRefsSelector, R> selection) {
        return cursor.requiredObject("diffRefs", child -> selection.apply(new GitLabDiffRefsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> discussions(
            final Paging paging, final Function<GitLabDiscussionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "discussions",
                child -> selection.apply(new GitLabDiscussionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public GitLabDesignVersionEvent event() {
        return cursor.requiredScalar(
                "event", LeafType.ofEnum(GitLabDesignVersionEvent::of, GitLabDesignVersionEvent.NONE));
    }

    @Override
    public String filename() {
        return cursor.requiredScalar("filename", LeafType.STRING);
    }

    @Override
    public String fullPath() {
        return cursor.requiredScalar("fullPath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String image() {
        return cursor.requiredScalar("image", LeafType.STRING);
    }

    @Override
    public @Nullable String imageV432x230() {
        return cursor.scalar("imageV432x230", LeafType.STRING);
    }

    @Override
    public boolean imported() {
        return cursor.requiredScalar("imported", LeafType.BOOLEAN);
    }

    @Override
    public GitLabImportSource importedFrom() {
        return cursor.requiredScalar("importedFrom", LeafType.ofEnum(GitLabImportSource::of, GitLabImportSource.NONE));
    }

    @Override
    public <R extends @Nullable Object> R issue(final Function<GitLabIssueSelector, R> selection) {
        return cursor.requiredObject("issue", child -> selection.apply(new GitLabIssueSelectorImpl(child)));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging,
            final GitLabDesignNotesFilter filter,
            final Function<GitLabNoteSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "notes",
                child -> selection.apply(new GitLabNoteSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_FILTER, "NotesFilterType", filter.filter(), GitLabNotesFilterType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging, final Function<GitLabNoteSelector, R> selection) {
        return notes(paging, GitLabDesignNotesFilterBuilder.builder().build(), selection);
    }

    @Override
    public int notesCount() {
        return cursor.requiredScalar("notesCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging,
            final GitLabDesignVersionsFilter filter,
            final Function<GitLabDesignVersionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "versions",
                child -> selection.apply(new GitLabDesignVersionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("earlierOrEqualToSha", TYPE_STRING, filter.earlierOrEqualToSha()),
                Argument.of("earlierOrEqualToId", "DesignManagementVersionID", filter.earlierOrEqualToId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging, final Function<GitLabDesignVersionSelector, R> selection) {
        return versions(paging, GitLabDesignVersionsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String webUrl() {
        return cursor.requiredScalar("webUrl", LeafType.STRING);
    }
}
