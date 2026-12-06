package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNpmVersionFileSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryNpmVersionFileSelectorImpl implements GitLabArtifactRegistryNpmVersionFileSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryNpmVersionFileSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String fileName() {
        return cursor.requiredScalar("fileName", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String sha256() {
        return cursor.requiredScalar("sha256", LeafType.STRING);
    }

    @Override
    public BigInteger sizeBytes() {
        return cursor.requiredScalar("sizeBytes", LeafType.BIG_INTEGER);
    }
}
