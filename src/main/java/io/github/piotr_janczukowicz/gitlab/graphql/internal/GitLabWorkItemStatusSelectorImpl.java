package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusCategoryEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemStatusSelectorImpl implements GitLabWorkItemStatusSelector {

    private final Cursor cursor;

    GitLabWorkItemStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabWorkItemStatusCategoryEnum category() {
        return cursor.scalar(
                "category",
                LeafType.ofEnum(GitLabWorkItemStatusCategoryEnum::of, GitLabWorkItemStatusCategoryEnum.TRIAGE));
    }

    @Override
    public @Nullable String color() {
        return cursor.scalar("color", LeafType.STRING);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String iconName() {
        return cursor.scalar("iconName", LeafType.STRING);
    }

    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable Integer position() {
        return cursor.scalar("position", LeafType.INT);
    }
}
