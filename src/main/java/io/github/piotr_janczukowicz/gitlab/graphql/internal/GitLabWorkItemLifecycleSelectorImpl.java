package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemLifecycleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemLifecycleSelectorImpl implements GitLabWorkItemLifecycleSelector {

    private final Cursor cursor;

    GitLabWorkItemLifecycleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R defaultClosedStatus(
            final Function<GitLabWorkItemStatusSelector, R> selection) {
        return cursor.object(
                "defaultClosedStatus", child -> selection.apply(new GitLabWorkItemStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R defaultDuplicateStatus(
            final Function<GitLabWorkItemStatusSelector, R> selection) {
        return cursor.object(
                "defaultDuplicateStatus", child -> selection.apply(new GitLabWorkItemStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R defaultOpenStatus(
            final Function<GitLabWorkItemStatusSelector, R> selection) {
        return cursor.object(
                "defaultOpenStatus", child -> selection.apply(new GitLabWorkItemStatusSelectorImpl(child)));
    }

    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> statusCounts(
            final Function<GitLabWorkItemStatusCountSelector, R> selection) {
        return cursor.list("statusCounts", child -> selection.apply(new GitLabWorkItemStatusCountSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> statuses(final Function<GitLabWorkItemStatusSelector, R> selection) {
        return cursor.list("statuses", child -> selection.apply(new GitLabWorkItemStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> workItemTypes(final Function<GitLabWorkItemTypeSelector, R> selection) {
        return cursor.list("workItemTypes", child -> selection.apply(new GitLabWorkItemTypeSelectorImpl(child)));
    }
}
