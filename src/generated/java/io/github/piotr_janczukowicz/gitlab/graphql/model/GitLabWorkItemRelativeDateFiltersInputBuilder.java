package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemRelativeDateFiltersInputBuilder {

    private GitLabWorkItemRelativeDateInput createdAfter;
    private GitLabWorkItemRelativeDateInput createdBefore;
    private GitLabWorkItemRelativeDateInput updatedAfter;
    private GitLabWorkItemRelativeDateInput updatedBefore;
    private GitLabWorkItemRelativeDateInput closedAfter;
    private GitLabWorkItemRelativeDateInput closedBefore;
    private GitLabWorkItemRelativeDateInput dueAfter;
    private GitLabWorkItemRelativeDateInput dueBefore;

    private GitLabWorkItemRelativeDateFiltersInputBuilder() {}

    public static GitLabWorkItemRelativeDateFiltersInputBuilder builder() {
        return new GitLabWorkItemRelativeDateFiltersInputBuilder();
    }

    public static GitLabWorkItemRelativeDateFiltersInputBuilder builder(final GitLabWorkItemRelativeDateFiltersInput from) {
        return new GitLabWorkItemRelativeDateFiltersInputBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .updatedAfter(from.updatedAfter())
                .updatedBefore(from.updatedBefore())
                .closedAfter(from.closedAfter())
                .closedBefore(from.closedBefore())
                .dueAfter(from.dueAfter())
                .dueBefore(from.dueBefore());
    }

    public GitLabWorkItemRelativeDateFiltersInputBuilder createdAfter(final GitLabWorkItemRelativeDateInput createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabWorkItemRelativeDateFiltersInputBuilder createdBefore(final GitLabWorkItemRelativeDateInput createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabWorkItemRelativeDateFiltersInputBuilder updatedAfter(final GitLabWorkItemRelativeDateInput updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabWorkItemRelativeDateFiltersInputBuilder updatedBefore(final GitLabWorkItemRelativeDateInput updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabWorkItemRelativeDateFiltersInputBuilder closedAfter(final GitLabWorkItemRelativeDateInput closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabWorkItemRelativeDateFiltersInputBuilder closedBefore(final GitLabWorkItemRelativeDateInput closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabWorkItemRelativeDateFiltersInputBuilder dueAfter(final GitLabWorkItemRelativeDateInput dueAfter) {
        this.dueAfter = dueAfter;
        return this;
    }

    public GitLabWorkItemRelativeDateFiltersInputBuilder dueBefore(final GitLabWorkItemRelativeDateInput dueBefore) {
        this.dueBefore = dueBefore;
        return this;
    }

    public GitLabWorkItemRelativeDateFiltersInput build() {
        return new GitLabWorkItemRelativeDateFiltersInput(createdAfter, createdBefore, updatedAfter, updatedBefore, closedAfter, closedBefore, dueAfter, dueBefore);
    }
}
