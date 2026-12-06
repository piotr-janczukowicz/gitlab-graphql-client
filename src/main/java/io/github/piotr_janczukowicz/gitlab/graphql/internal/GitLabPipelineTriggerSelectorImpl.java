package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineTriggerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPipelineTriggerSelectorImpl implements GitLabPipelineTriggerSelector {

    private final Cursor cursor;

    GitLabPipelineTriggerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean canAccessProject() {
        return cursor.requiredScalar("canAccessProject", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable Instant expiresAt() {
        return cursor.scalar("expiresAt", LeafType.INSTANT);
    }

    @Override
    public boolean hasTokenExposed() {
        return cursor.requiredScalar("hasTokenExposed", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Instant lastUsed() {
        return cursor.scalar("lastUsed", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R owner(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("owner", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public String token() {
        return cursor.requiredScalar("token", LeafType.STRING);
    }
}
