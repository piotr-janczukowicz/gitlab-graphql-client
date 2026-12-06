package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetProgressSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetProgressSelectorImpl implements GitLabWorkItemWidgetProgressSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetProgressSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer currentValue() {
        return cursor.scalar("currentValue", LeafType.INT);
    }

    @Override
    public @Nullable Integer endValue() {
        return cursor.scalar("endValue", LeafType.INT);
    }

    @Override
    public @Nullable Integer progress() {
        return cursor.scalar("progress", LeafType.INT);
    }

    @Override
    public @Nullable Integer startValue() {
        return cursor.scalar("startValue", LeafType.INT);
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }
}
