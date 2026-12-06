package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionAssigneesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabWorkItemWidgetDefinitionAssigneesSelectorImpl
        implements GitLabWorkItemWidgetDefinitionAssigneesSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetDefinitionAssigneesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean allowsMultipleAssignees() {
        return cursor.requiredScalar("allowsMultipleAssignees", LeafType.BOOLEAN);
    }

    @Override
    public boolean canInviteMembers() {
        return cursor.requiredScalar("canInviteMembers", LeafType.BOOLEAN);
    }

    @Override
    public GitLabWorkItemWidgetType type() {
        return cursor.requiredScalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
