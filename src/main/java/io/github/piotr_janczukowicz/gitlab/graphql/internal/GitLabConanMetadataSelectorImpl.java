package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabConanMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;

final class GitLabConanMetadataSelectorImpl implements GitLabConanMetadataSelector {

    private final Cursor cursor;

    GitLabConanMetadataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public String packageChannel() {
        return cursor.requiredScalar("packageChannel", LeafType.STRING);
    }

    @Override
    public String packageUsername() {
        return cursor.requiredScalar("packageUsername", LeafType.STRING);
    }

    @Override
    public String recipe() {
        return cursor.requiredScalar("recipe", LeafType.STRING);
    }

    @Override
    public String recipePath() {
        return cursor.requiredScalar("recipePath", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
