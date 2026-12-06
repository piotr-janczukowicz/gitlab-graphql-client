package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretRotationInfoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGroupSecretSelectorImpl implements GitLabGroupSecretSelector {

    private final Cursor cursor;

    GitLabGroupSecretSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String environment() {
        return cursor.scalar("environment", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R group(final Function<GitLabGroupSelector, R> selection) {
        return cursor.requiredObject("group", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer metadataVersion() {
        return cursor.scalar("metadataVersion", LeafType.INT);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public boolean isProtected() {
        return cursor.requiredScalar("protected", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R rotationInfo(
            final Function<GitLabSecretRotationInfoSelector, R> selection) {
        return cursor.object("rotationInfo", child -> selection.apply(new GitLabSecretRotationInfoSelectorImpl(child)));
    }

    @Override
    public GitLabSecretStatus status() {
        return cursor.requiredScalar("status", LeafType.ofEnum(GitLabSecretStatus::of, GitLabSecretStatus.COMPLETED));
    }
}
