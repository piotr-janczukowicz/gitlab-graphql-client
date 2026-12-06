package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabAnalyticsDeploymentsFilterBuilder {

    private GitLabAggregationScopeInput descendantsScope;
    private List<String> status;
    private List<String> statusNot;
    private List<String> environmentId;
    private List<String> environmentIdNot;
    private List<String> ref;
    private List<String> refNot;
    private List<String> userId;
    private List<String> userIdNot;
    private Instant createdAtFrom;
    private Instant createdAtTo;
    private Instant finishedAtFrom;
    private Instant finishedAtTo;

    private GitLabAnalyticsDeploymentsFilterBuilder() {}

    public static GitLabAnalyticsDeploymentsFilterBuilder builder() {
        return new GitLabAnalyticsDeploymentsFilterBuilder();
    }

    public static GitLabAnalyticsDeploymentsFilterBuilder builder(final GitLabAnalyticsDeploymentsFilter from) {
        return new GitLabAnalyticsDeploymentsFilterBuilder()
                .descendantsScope(from.descendantsScope())
                .status(from.status())
                .statusNot(from.statusNot())
                .environmentId(from.environmentId())
                .environmentIdNot(from.environmentIdNot())
                .ref(from.ref())
                .refNot(from.refNot())
                .userId(from.userId())
                .userIdNot(from.userIdNot())
                .createdAtFrom(from.createdAtFrom())
                .createdAtTo(from.createdAtTo())
                .finishedAtFrom(from.finishedAtFrom())
                .finishedAtTo(from.finishedAtTo());
    }

    public GitLabAnalyticsDeploymentsFilterBuilder descendantsScope(final GitLabAggregationScopeInput descendantsScope) {
        this.descendantsScope = descendantsScope;
        return this;
    }

    public GitLabAnalyticsDeploymentsFilterBuilder status(final List<String> status) {
        this.status = status;
        return this;
    }

    public GitLabAnalyticsDeploymentsFilterBuilder statusNot(final List<String> statusNot) {
        this.statusNot = statusNot;
        return this;
    }

    public GitLabAnalyticsDeploymentsFilterBuilder environmentId(final List<String> environmentId) {
        this.environmentId = environmentId;
        return this;
    }

    public GitLabAnalyticsDeploymentsFilterBuilder environmentIdNot(final List<String> environmentIdNot) {
        this.environmentIdNot = environmentIdNot;
        return this;
    }

    public GitLabAnalyticsDeploymentsFilterBuilder ref(final List<String> ref) {
        this.ref = ref;
        return this;
    }

    public GitLabAnalyticsDeploymentsFilterBuilder refNot(final List<String> refNot) {
        this.refNot = refNot;
        return this;
    }

    public GitLabAnalyticsDeploymentsFilterBuilder userId(final List<String> userId) {
        this.userId = userId;
        return this;
    }

    public GitLabAnalyticsDeploymentsFilterBuilder userIdNot(final List<String> userIdNot) {
        this.userIdNot = userIdNot;
        return this;
    }

    public GitLabAnalyticsDeploymentsFilterBuilder createdAtFrom(final Instant createdAtFrom) {
        this.createdAtFrom = createdAtFrom;
        return this;
    }

    public GitLabAnalyticsDeploymentsFilterBuilder createdAtTo(final Instant createdAtTo) {
        this.createdAtTo = createdAtTo;
        return this;
    }

    public GitLabAnalyticsDeploymentsFilterBuilder finishedAtFrom(final Instant finishedAtFrom) {
        this.finishedAtFrom = finishedAtFrom;
        return this;
    }

    public GitLabAnalyticsDeploymentsFilterBuilder finishedAtTo(final Instant finishedAtTo) {
        this.finishedAtTo = finishedAtTo;
        return this;
    }

    public GitLabAnalyticsDeploymentsFilter build() {
        return new GitLabAnalyticsDeploymentsFilter(descendantsScope, status, statusNot, environmentId, environmentIdNot, ref, refNot, userId, userIdNot, createdAtFrom, createdAtTo, finishedAtFrom, finishedAtTo);
    }
}
