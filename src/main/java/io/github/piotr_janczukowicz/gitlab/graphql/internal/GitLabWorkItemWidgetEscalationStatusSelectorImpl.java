package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueEscalationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetEscalationStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetEscalationStatusSelectorImpl implements GitLabWorkItemWidgetEscalationStatusSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetEscalationStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabIssueEscalationStatus escalationStatus() {
        return cursor.scalar(
                "escalationStatus",
                LeafType.ofEnum(GitLabIssueEscalationStatus::of, GitLabIssueEscalationStatus.TRIGGERED));
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
