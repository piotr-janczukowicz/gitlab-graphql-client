package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDescriptionVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDecisionOptionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDecisionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDecisionState;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemDecisionSelectorImpl implements GitLabWorkItemDecisionSelector {

    private final Cursor cursor;

    GitLabWorkItemDecisionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant archivedAt() {
        return cursor.scalar("archivedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R descriptionVersion(
            final Function<GitLabDescriptionVersionSelector, R> selection) {
        return cursor.object(
                "descriptionVersion", child -> selection.apply(new GitLabDescriptionVersionSelectorImpl(child)));
    }

    @Override
    public @Nullable String discussionId() {
        return cursor.scalar("discussionId", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String noteUrl() {
        return cursor.scalar("noteUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> options(
            final Paging paging, final Function<GitLabWorkItemDecisionOptionSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "options",
                child -> selection.apply(new GitLabWorkItemDecisionOptionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String question() {
        return cursor.scalar("question", LeafType.STRING);
    }

    @Override
    public @Nullable String resolutionRationale() {
        return cursor.scalar("resolutionRationale", LeafType.STRING);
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
    public @Nullable String resolvingNoteId() {
        return cursor.scalar("resolvingNoteId", LeafType.STRING);
    }

    @Override
    public @Nullable String sourceLink() {
        return cursor.scalar("sourceLink", LeafType.STRING);
    }

    @Override
    public GitLabWorkItemDecisionState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitLabWorkItemDecisionState::of, GitLabWorkItemDecisionState.ACTIVE));
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }
}
