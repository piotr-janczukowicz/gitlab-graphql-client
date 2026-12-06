package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetStartAndDueDateSelector {

    @Nullable LocalDate dueDate();

    <R extends @Nullable Object> @Nullable R dueDateSourcingMilestone(Function<GitLabMilestoneSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dueDateSourcingWorkItem(Function<GitLabWorkItemSelector, R> selection);

    boolean isFixed();

    boolean rollUp();

    @Nullable LocalDate startDate();

    <R extends @Nullable Object> @Nullable R startDateSourcingMilestone(Function<GitLabMilestoneSelector, R> selection);

    <R extends @Nullable Object> @Nullable R startDateSourcingWorkItem(Function<GitLabWorkItemSelector, R> selection);

    @Nullable GitLabWorkItemWidgetType type();
}
