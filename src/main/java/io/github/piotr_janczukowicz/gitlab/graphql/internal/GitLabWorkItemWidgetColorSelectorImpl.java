package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetColorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetColorSelectorImpl implements GitLabWorkItemWidgetColorSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetColorSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String color() {
        return cursor.scalar("color", LeafType.STRING);
    }

    @Override
    public @Nullable String textColor() {
        return cursor.scalar("textColor", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
