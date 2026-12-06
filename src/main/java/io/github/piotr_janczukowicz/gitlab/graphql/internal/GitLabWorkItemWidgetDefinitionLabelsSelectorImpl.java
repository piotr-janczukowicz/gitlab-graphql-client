package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionLabelsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabWorkItemWidgetDefinitionLabelsSelectorImpl implements GitLabWorkItemWidgetDefinitionLabelsSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetDefinitionLabelsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean allowsScopedLabels() {
        return cursor.requiredScalar("allowsScopedLabels", LeafType.BOOLEAN);
    }

    @Override
    public GitLabWorkItemWidgetType type() {
        return cursor.requiredScalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
