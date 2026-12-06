package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryImageManifestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryImagePlatformSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContainerRepositoryImageManifestSelectorImpl
        implements GitLabContainerRepositoryImageManifestSelector {

    private final Cursor cursor;

    GitLabContainerRepositoryImageManifestSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String digest() {
        return cursor.scalar("digest", LeafType.STRING);
    }

    @Override
    public @Nullable String mediaType() {
        return cursor.scalar("mediaType", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R platform(
            final Function<GitLabContainerRepositoryImagePlatformSelector, R> selection) {
        return cursor.object(
                "platform", child -> selection.apply(new GitLabContainerRepositoryImagePlatformSelectorImpl(child)));
    }

    @Override
    public @Nullable BigInteger size() {
        return cursor.scalar("size", LeafType.BIG_INTEGER);
    }
}
