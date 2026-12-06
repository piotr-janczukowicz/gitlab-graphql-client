package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPendingMemberInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserMergeRequestInteractionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPendingMemberInterfaceSelectorImpl implements GitLabPendingMemberInterfaceSelector {
    private static final String PARAM_ID = "id";

    private final Cursor cursor;

    GitLabPendingMemberInterfaceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R accessLevel(
            final Function<GitLabAccessLevelSelector, R> selection) {
        return cursor.object("accessLevel", child -> selection.apply(new GitLabAccessLevelSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean approved() {
        return cursor.scalar("approved", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String avatarUrl() {
        return cursor.scalar("avatarUrl", LeafType.STRING);
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R createdBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("createdBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable String email() {
        return cursor.scalar("email", LeafType.STRING);
    }

    @Override
    public @Nullable Instant expiresAt() {
        return cursor.scalar("expiresAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar(PARAM_ID, LeafType.STRING);
    }

    @Override
    public @Nullable Boolean invited() {
        return cursor.scalar("invited", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeRequestInteraction(
            final String id, final Function<GitLabUserMergeRequestInteractionSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "mergeRequestInteraction",
                child -> selection.apply(new GitLabUserMergeRequestInteractionSelectorImpl(child)),
                Argument.of(PARAM_ID, "MergeRequestID!", id));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable String username() {
        return cursor.scalar("username", LeafType.STRING);
    }

    @Override
    public @Nullable String webUrl() {
        return cursor.scalar("webUrl", LeafType.STRING);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitLabPendingMemberInterfaceSelector.class, type, selection);
    }
}
