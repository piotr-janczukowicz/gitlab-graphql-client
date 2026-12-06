package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetDefinitionStatusSelectorImpl implements GitLabWorkItemWidgetDefinitionStatusSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetDefinitionStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> allowedStatuses(
            final Function<GitLabWorkItemStatusSelector, R> selection) {
        return cursor.list("allowedStatuses", child -> selection.apply(new GitLabWorkItemStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R defaultClosedStatus(
            final Function<GitLabWorkItemStatusSelector, R> selection) {
        return cursor.object(
                "defaultClosedStatus", child -> selection.apply(new GitLabWorkItemStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R defaultOpenStatus(
            final Function<GitLabWorkItemStatusSelector, R> selection) {
        return cursor.object(
                "defaultOpenStatus", child -> selection.apply(new GitLabWorkItemStatusSelectorImpl(child)));
    }

    @Override
    public GitLabWorkItemWidgetType type() {
        return cursor.requiredScalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
