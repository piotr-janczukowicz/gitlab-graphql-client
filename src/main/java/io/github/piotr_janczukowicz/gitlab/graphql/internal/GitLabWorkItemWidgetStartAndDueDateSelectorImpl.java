package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetStartAndDueDateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetStartAndDueDateSelectorImpl implements GitLabWorkItemWidgetStartAndDueDateSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetStartAndDueDateSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable LocalDate dueDate() {
        return cursor.scalar("dueDate", LeafType.LOCAL_DATE);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dueDateSourcingMilestone(
            final Function<GitLabMilestoneSelector, R> selection) {
        return cursor.object(
                "dueDateSourcingMilestone", child -> selection.apply(new GitLabMilestoneSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dueDateSourcingWorkItem(
            final Function<GitLabWorkItemSelector, R> selection) {
        return cursor.object(
                "dueDateSourcingWorkItem", child -> selection.apply(new GitLabWorkItemSelectorImpl(child)));
    }

    @Override
    public boolean isFixed() {
        return cursor.requiredScalar("isFixed", LeafType.BOOLEAN);
    }

    @Override
    public boolean rollUp() {
        return cursor.requiredScalar("rollUp", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable LocalDate startDate() {
        return cursor.scalar("startDate", LeafType.LOCAL_DATE);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R startDateSourcingMilestone(
            final Function<GitLabMilestoneSelector, R> selection) {
        return cursor.object(
                "startDateSourcingMilestone", child -> selection.apply(new GitLabMilestoneSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R startDateSourcingWorkItem(
            final Function<GitLabWorkItemSelector, R> selection) {
        return cursor.object(
                "startDateSourcingWorkItem", child -> selection.apply(new GitLabWorkItemSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
