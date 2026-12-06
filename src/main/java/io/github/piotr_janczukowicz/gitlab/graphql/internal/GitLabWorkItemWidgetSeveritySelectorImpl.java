package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetSeveritySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetSeveritySelectorImpl implements GitLabWorkItemWidgetSeveritySelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetSeveritySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabIssuableSeverity severity() {
        return cursor.scalar("severity", LeafType.ofEnum(GitLabIssuableSeverity::of, GitLabIssuableSeverity.UNKNOWN));
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
