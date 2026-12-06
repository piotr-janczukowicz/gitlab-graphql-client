package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffLineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteableTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDiscussionSelectorImpl implements GitLabDiscussionSelector {

    private final Cursor cursor;

    GitLabDiscussionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R noteable(final Function<GitLabNoteableTypeSelector, R> selection) {
        return cursor.object("noteable", child -> selection.apply(new GitLabNoteableTypeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging, final Function<GitLabNoteSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "notes",
                child -> selection.apply(new GitLabNoteSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String replyId() {
        return cursor.requiredScalar("replyId", LeafType.STRING);
    }

    @Override
    public boolean resolvable() {
        return cursor.requiredScalar("resolvable", LeafType.BOOLEAN);
    }

    @Override
    public boolean resolved() {
        return cursor.requiredScalar("resolved", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant resolvedAt() {
        return cursor.scalar("resolvedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R resolvedBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("resolvedBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> truncatedDiffLines(
            final Function<GitLabDiffLineSelector, R> selection) {
        return cursor.list("truncatedDiffLines", child -> selection.apply(new GitLabDiffLineSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabDiscussionPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabDiscussionPermissionsSelectorImpl(child)));
    }
}
