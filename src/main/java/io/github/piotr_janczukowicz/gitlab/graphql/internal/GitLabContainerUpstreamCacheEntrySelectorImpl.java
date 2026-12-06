package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerUpstreamCacheEntrySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabContainerUpstreamCacheEntrySelectorImpl implements GitLabContainerUpstreamCacheEntrySelector {

    private final Cursor cursor;

    GitLabContainerUpstreamCacheEntrySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String contentType() {
        return cursor.requiredScalar("contentType", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant downloadedAt() {
        return cursor.scalar("downloadedAt", LeafType.INSTANT);
    }

    @Override
    public int downloadsCount() {
        return cursor.requiredScalar("downloadsCount", LeafType.INT);
    }

    @Override
    public @Nullable String fileMd5() {
        return cursor.scalar("fileMd5", LeafType.STRING);
    }

    @Override
    public String fileSha1() {
        return cursor.requiredScalar("fileSha1", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String relativePath() {
        return cursor.requiredScalar("relativePath", LeafType.STRING);
    }

    @Override
    public BigInteger size() {
        return cursor.requiredScalar("size", LeafType.BIG_INTEGER);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant upstreamCheckedAt() {
        return cursor.scalar("upstreamCheckedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String upstreamEtag() {
        return cursor.scalar("upstreamEtag", LeafType.STRING);
    }
}
