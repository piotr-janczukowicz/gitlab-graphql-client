package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabWorkItemWidgetStartAndDueDateUpdateInputBuilder {

    private LocalDate dueDate;
    private LocalDate startDate;
    private Boolean isFixed;

    private GitLabWorkItemWidgetStartAndDueDateUpdateInputBuilder() {}

    public static GitLabWorkItemWidgetStartAndDueDateUpdateInputBuilder builder() {
        return new GitLabWorkItemWidgetStartAndDueDateUpdateInputBuilder();
    }

    public static GitLabWorkItemWidgetStartAndDueDateUpdateInputBuilder builder(final GitLabWorkItemWidgetStartAndDueDateUpdateInput from) {
        return new GitLabWorkItemWidgetStartAndDueDateUpdateInputBuilder()
                .dueDate(from.dueDate())
                .startDate(from.startDate())
                .isFixed(from.isFixed());
    }

    public GitLabWorkItemWidgetStartAndDueDateUpdateInputBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabWorkItemWidgetStartAndDueDateUpdateInputBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabWorkItemWidgetStartAndDueDateUpdateInputBuilder isFixed(final Boolean isFixed) {
        this.isFixed = isFixed;
        return this;
    }

    public GitLabWorkItemWidgetStartAndDueDateUpdateInput build() {
        return new GitLabWorkItemWidgetStartAndDueDateUpdateInput(dueDate, startDate, isFixed);
    }
}
