package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPagesDeploymentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPagesDeploymentSelectorImpl implements GitLabPagesDeploymentSelector {

    private final Cursor cursor;

    GitLabPagesDeploymentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean active() {
        return cursor.requiredScalar("active", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String ciBuildId() {
        return cursor.scalar("ciBuildId", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant deletedAt() {
        return cursor.scalar("deletedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant expiresAt() {
        return cursor.scalar("expiresAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer fileCount() {
        return cursor.scalar("fileCount", LeafType.INT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String pathPrefix() {
        return cursor.scalar("pathPrefix", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable String rootDirectory() {
        return cursor.scalar("rootDirectory", LeafType.STRING);
    }

    @Override
    public @Nullable BigInteger size() {
        return cursor.scalar("size", LeafType.BIG_INTEGER);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
