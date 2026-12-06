package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemRelativeDateInputBuilder {

    private Integer amount;
    private GitLabWorkItemRelativeDateUnit unit;

    private GitLabWorkItemRelativeDateInputBuilder() {}

    public static GitLabWorkItemRelativeDateInputBuilder builder() {
        return new GitLabWorkItemRelativeDateInputBuilder();
    }

    public static GitLabWorkItemRelativeDateInputBuilder builder(final GitLabWorkItemRelativeDateInput from) {
        return new GitLabWorkItemRelativeDateInputBuilder()
                .amount(from.amount())
                .unit(from.unit());
    }

    public GitLabWorkItemRelativeDateInputBuilder amount(final Integer amount) {
        this.amount = amount;
        return this;
    }

    public GitLabWorkItemRelativeDateInputBuilder unit(final GitLabWorkItemRelativeDateUnit unit) {
        this.unit = unit;
        return this;
    }

    public GitLabWorkItemRelativeDateInput build() {
        return new GitLabWorkItemRelativeDateInput(amount, unit);
    }
}
