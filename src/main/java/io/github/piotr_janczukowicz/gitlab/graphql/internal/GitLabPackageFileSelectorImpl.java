package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageFileMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageFileSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPackageFileSelectorImpl implements GitLabPackageFileSelector {

    private final Cursor cursor;

    GitLabPackageFileSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String downloadPath() {
        return cursor.requiredScalar("downloadPath", LeafType.STRING);
    }

    @Override
    public @Nullable String fileMd5() {
        return cursor.scalar("fileMd5", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R fileMetadata(
            final Function<GitLabPackageFileMetadataSelector, R> selection) {
        return cursor.object(
                "fileMetadata", child -> selection.apply(new GitLabPackageFileMetadataSelectorImpl(child)));
    }

    @Override
    public String fileName() {
        return cursor.requiredScalar("fileName", LeafType.STRING);
    }

    @Override
    public @Nullable String fileSha1() {
        return cursor.scalar("fileSha1", LeafType.STRING);
    }

    @Override
    public @Nullable String fileSha256() {
        return cursor.scalar("fileSha256", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String size() {
        return cursor.requiredScalar("size", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
