package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobArtifactSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJobArtifactFileType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabCiJobArtifactSelectorImpl implements GitLabCiJobArtifactSelector {

    private final Cursor cursor;

    GitLabCiJobArtifactSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String downloadPath() {
        return cursor.scalar("downloadPath", LeafType.STRING);
    }

    @Override
    public @Nullable Instant expireAt() {
        return cursor.scalar("expireAt", LeafType.INSTANT);
    }

    @Override
    public boolean expired() {
        return cursor.requiredScalar("expired", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabJobArtifactFileType fileType() {
        return cursor.scalar(
                "fileType", LeafType.ofEnum(GitLabJobArtifactFileType::of, GitLabJobArtifactFileType.ARCHIVE));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public BigInteger size() {
        return cursor.requiredScalar("size", LeafType.BIG_INTEGER);
    }
}
