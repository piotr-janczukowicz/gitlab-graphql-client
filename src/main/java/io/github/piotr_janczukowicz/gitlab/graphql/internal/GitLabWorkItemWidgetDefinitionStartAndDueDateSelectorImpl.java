package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionStartAndDueDateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetDefinitionStartAndDueDateSelectorImpl
        implements GitLabWorkItemWidgetDefinitionStartAndDueDateSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetDefinitionStartAndDueDateSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean canRollUp() {
        return cursor.scalar("canRollUp", LeafType.BOOLEAN);
    }

    @Override
    public GitLabWorkItemWidgetType type() {
        return cursor.requiredScalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
