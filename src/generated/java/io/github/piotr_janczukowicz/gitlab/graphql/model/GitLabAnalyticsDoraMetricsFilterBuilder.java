package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabAnalyticsDoraMetricsFilterBuilder {

    private GitLabAggregationScopeInput descendantsScope;
    private List<String> environmentTier;
    private List<String> environmentId;
    private List<String> environmentIdNot;
    private LocalDate dateFrom;
    private LocalDate dateTo;

    private GitLabAnalyticsDoraMetricsFilterBuilder() {}

    public static GitLabAnalyticsDoraMetricsFilterBuilder builder() {
        return new GitLabAnalyticsDoraMetricsFilterBuilder();
    }

    public static GitLabAnalyticsDoraMetricsFilterBuilder builder(final GitLabAnalyticsDoraMetricsFilter from) {
        return new GitLabAnalyticsDoraMetricsFilterBuilder()
                .descendantsScope(from.descendantsScope())
                .environmentTier(from.environmentTier())
                .environmentId(from.environmentId())
                .environmentIdNot(from.environmentIdNot())
                .dateFrom(from.dateFrom())
                .dateTo(from.dateTo());
    }

    public GitLabAnalyticsDoraMetricsFilterBuilder descendantsScope(final GitLabAggregationScopeInput descendantsScope) {
        this.descendantsScope = descendantsScope;
        return this;
    }

    public GitLabAnalyticsDoraMetricsFilterBuilder environmentTier(final List<String> environmentTier) {
        this.environmentTier = environmentTier;
        return this;
    }

    public GitLabAnalyticsDoraMetricsFilterBuilder environmentId(final List<String> environmentId) {
        this.environmentId = environmentId;
        return this;
    }

    public GitLabAnalyticsDoraMetricsFilterBuilder environmentIdNot(final List<String> environmentIdNot) {
        this.environmentIdNot = environmentIdNot;
        return this;
    }

    public GitLabAnalyticsDoraMetricsFilterBuilder dateFrom(final LocalDate dateFrom) {
        this.dateFrom = dateFrom;
        return this;
    }

    public GitLabAnalyticsDoraMetricsFilterBuilder dateTo(final LocalDate dateTo) {
        this.dateTo = dateTo;
        return this;
    }

    public GitLabAnalyticsDoraMetricsFilter build() {
        return new GitLabAnalyticsDoraMetricsFilter(descendantsScope, environmentTier, environmentId, environmentIdNot, dateFrom, dateTo);
    }
}
