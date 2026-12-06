package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabLabelSelectorImpl implements GitLabLabelSelector {

    private final Cursor cursor;

    GitLabLabelSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean archived() {
        return cursor.requiredScalar("archived", LeafType.BOOLEAN);
    }

    @Override
    public String color() {
        return cursor.requiredScalar("color", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String descriptionHtml() {
        return cursor.scalar("descriptionHtml", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean lockOnMerge() {
        return cursor.requiredScalar("lockOnMerge", LeafType.BOOLEAN);
    }

    @Override
    public String textColor() {
        return cursor.requiredScalar("textColor", LeafType.STRING);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
