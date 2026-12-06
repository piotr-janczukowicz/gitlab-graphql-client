package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryImageManifestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryImagePlatformSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryTagDetailsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContainerRepositoryTagDetailsSelectorImpl implements GitLabContainerRepositoryTagDetailsSelector {

    private final Cursor cursor;

    GitLabContainerRepositoryTagDetailsSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> List<R> manifests(
            final Function<GitLabContainerRepositoryImageManifestSelector, R> selection) {
        return cursor.list(
                "manifests", child -> selection.apply(new GitLabContainerRepositoryImageManifestSelectorImpl(child)));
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
    public <R extends @Nullable Object> @Nullable R platform(
            final Function<GitLabContainerRepositoryImagePlatformSelector, R> selection) {
        return cursor.object(
                "platform", child -> selection.apply(new GitLabContainerRepositoryImagePlatformSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant publishedAt() {
        return cursor.scalar("publishedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable BigInteger totalSize() {
        return cursor.scalar("totalSize", LeafType.BIG_INTEGER);
    }
}
