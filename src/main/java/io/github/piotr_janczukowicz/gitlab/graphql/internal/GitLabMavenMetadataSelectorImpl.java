package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabMavenMetadataSelectorImpl implements GitLabMavenMetadataSelector {

    private final Cursor cursor;

    GitLabMavenMetadataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String appGroup() {
        return cursor.requiredScalar("appGroup", LeafType.STRING);
    }

    @Override
    public String appName() {
        return cursor.requiredScalar("appName", LeafType.STRING);
    }

    @Override
    public @Nullable String appVersion() {
        return cursor.scalar("appVersion", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
