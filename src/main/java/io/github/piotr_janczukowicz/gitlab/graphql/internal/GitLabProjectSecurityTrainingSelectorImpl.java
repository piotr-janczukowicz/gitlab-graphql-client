package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecurityTrainingSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabProjectSecurityTrainingSelectorImpl implements GitLabProjectSecurityTrainingSelector {

    private final Cursor cursor;

    GitLabProjectSecurityTrainingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isEnabled() {
        return cursor.requiredScalar("isEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean isPrimary() {
        return cursor.requiredScalar("isPrimary", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String logoUrl() {
        return cursor.scalar("logoUrl", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
