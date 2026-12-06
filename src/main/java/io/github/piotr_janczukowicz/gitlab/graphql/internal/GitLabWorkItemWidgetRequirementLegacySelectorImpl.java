package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetRequirementLegacySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetRequirementLegacySelectorImpl implements GitLabWorkItemWidgetRequirementLegacySelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetRequirementLegacySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated(since = "15.9")
    @Override
    public @Nullable Integer legacyIid() {
        return cursor.scalar("legacyIid", LeafType.INT);
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
