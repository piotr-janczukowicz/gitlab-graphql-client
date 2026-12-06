package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBudgetCapUserOverrideInputBuilder {

    private String userId;
    private String username;
    private Double cap;
    private Boolean enabled;
    private Double dailyCap;
    private Boolean dailyEnabled;

    private GitLabBudgetCapUserOverrideInputBuilder() {}

    public static GitLabBudgetCapUserOverrideInputBuilder builder() {
        return new GitLabBudgetCapUserOverrideInputBuilder();
    }

    public static GitLabBudgetCapUserOverrideInputBuilder builder(final GitLabBudgetCapUserOverrideInput from) {
        return new GitLabBudgetCapUserOverrideInputBuilder()
                .userId(from.userId())
                .username(from.username())
                .cap(from.cap())
                .enabled(from.enabled())
                .dailyCap(from.dailyCap())
                .dailyEnabled(from.dailyEnabled());
    }

    public GitLabBudgetCapUserOverrideInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabBudgetCapUserOverrideInputBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabBudgetCapUserOverrideInputBuilder cap(final Double cap) {
        this.cap = cap;
        return this;
    }

    public GitLabBudgetCapUserOverrideInputBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabBudgetCapUserOverrideInputBuilder dailyCap(final Double dailyCap) {
        this.dailyCap = dailyCap;
        return this;
    }

    public GitLabBudgetCapUserOverrideInputBuilder dailyEnabled(final Boolean dailyEnabled) {
        this.dailyEnabled = dailyEnabled;
        return this;
    }

    public GitLabBudgetCapUserOverrideInput build() {
        return new GitLabBudgetCapUserOverrideInput(userId, username, cap, enabled, dailyCap, dailyEnabled);
    }
}
