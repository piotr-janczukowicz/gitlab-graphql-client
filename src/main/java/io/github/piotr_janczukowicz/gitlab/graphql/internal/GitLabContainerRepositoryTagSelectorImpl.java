package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerProtectionAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryReferrerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryTagPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryTagSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContainerRepositoryTagSelectorImpl implements GitLabContainerRepositoryTagSelector {

    private final Cursor cursor;

    GitLabContainerRepositoryTagSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String digest() {
        return cursor.scalar("digest", LeafType.STRING);
    }

    @Override
    public String location() {
        return cursor.requiredScalar("location", LeafType.STRING);
    }

    @Override
    public @Nullable String mediaType() {
        return cursor.scalar("mediaType", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R protection(
            final Function<GitLabContainerProtectionAccessLevelSelector, R> selection) {
        return cursor.object(
                "protection", child -> selection.apply(new GitLabContainerProtectionAccessLevelSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant publishedAt() {
        return cursor.scalar("publishedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> List<R> referrers(
            final Function<GitLabContainerRepositoryReferrerSelector, R> selection) {
        return cursor.list(
                "referrers", child -> selection.apply(new GitLabContainerRepositoryReferrerSelectorImpl(child)));
    }

    @Override
    public @Nullable String revision() {
        return cursor.scalar("revision", LeafType.STRING);
    }

    @Override
    public @Nullable String shortRevision() {
        return cursor.scalar("shortRevision", LeafType.STRING);
    }

    @Override
    public @Nullable BigInteger totalSize() {
        return cursor.scalar("totalSize", LeafType.BIG_INTEGER);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabContainerRepositoryTagPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabContainerRepositoryTagPermissionsSelectorImpl(child)));
    }
}
