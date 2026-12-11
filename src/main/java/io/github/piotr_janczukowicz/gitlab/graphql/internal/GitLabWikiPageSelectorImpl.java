package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAwardEmojiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWikiPageNotesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWikiPageNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWikiPagePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWikiPageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWikiPageVersionSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWikiPageSelectorImpl implements GitLabWikiPageSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabWikiPageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> awardEmoji(
            final Paging paging, final Function<GitLabAwardEmojiSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "awardEmoji",
                child -> selection.apply(new GitLabAwardEmojiSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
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
    public @Nullable String content() {
        return cursor.scalar("content", LeafType.STRING);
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
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lastVersion(
            final Function<GitLabWikiPageVersionSelector, R> selection) {
        return cursor.object("lastVersion", child -> selection.apply(new GitLabWikiPageVersionSelectorImpl(child)));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging,
            final GitLabWikiPageNotesFilter filter,
            final Function<GitLabNoteSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "notes",
                child -> selection.apply(new GitLabNoteSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("filter", "NotesFilterType", filter.filter(), GitLabNotesFilterType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging, final Function<GitLabNoteSelector, R> selection) {
        return notes(paging, GitLabWikiPageNotesFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String slug() {
        return cursor.scalar("slug", LeafType.STRING);
    }

    @Override
    public boolean subscribed() {
        return cursor.requiredScalar("subscribed", LeafType.BOOLEAN);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }

    @Override
    public int userNotesCount() {
        return cursor.requiredScalar("userNotesCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabWikiPagePermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabWikiPagePermissionsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging, final Function<GitLabWikiPageVersionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "versions",
                child -> selection.apply(new GitLabWikiPageVersionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String webUrl() {
        return cursor.scalar("webUrl", LeafType.STRING);
    }
}
