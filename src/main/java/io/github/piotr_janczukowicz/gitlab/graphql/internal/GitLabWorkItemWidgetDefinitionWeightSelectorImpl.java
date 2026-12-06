package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionWeightSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabWorkItemWidgetDefinitionWeightSelectorImpl implements GitLabWorkItemWidgetDefinitionWeightSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetDefinitionWeightSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated(since = "18.11")
    @Override
    public boolean editable() {
        return cursor.requiredScalar("editable", LeafType.BOOLEAN);
    }

    @Deprecated(since = "18.11")
    @Override
    public boolean rollUp() {
        return cursor.requiredScalar("rollUp", LeafType.BOOLEAN);
    }

    @Override
    public GitLabWorkItemWidgetType type() {
        return cursor.requiredScalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
