package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDetailedStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabStatusActionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDetailedStatusSelectorImpl implements GitLabDetailedStatusSelector {

    private final Cursor cursor;

    GitLabDetailedStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R action(final Function<GitLabStatusActionSelector, R> selection) {
        return cursor.object("action", child -> selection.apply(new GitLabStatusActionSelectorImpl(child)));
    }

    @Override
    public @Nullable String deploymentDetailsPath() {
        return cursor.scalar("deploymentDetailsPath", LeafType.STRING);
    }

    @Override
    public @Nullable String detailsPath() {
        return cursor.scalar("detailsPath", LeafType.STRING);
    }

    @Override
    public @Nullable String favicon() {
        return cursor.scalar("favicon", LeafType.STRING);
    }

    @Deprecated(since = "16.4")
    @Override
    public @Nullable String group() {
        return cursor.scalar("group", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean hasDetails() {
        return cursor.scalar("hasDetails", LeafType.BOOLEAN);
    }

    @Deprecated(since = "16.4")
    @Override
    public @Nullable String icon() {
        return cursor.scalar("icon", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String label() {
        return cursor.scalar("label", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Deprecated(since = "16.4")
    @Override
    public @Nullable String text() {
        return cursor.scalar("text", LeafType.STRING);
    }

    @Override
    public @Nullable String tooltip() {
        return cursor.scalar("tooltip", LeafType.STRING);
    }
}
