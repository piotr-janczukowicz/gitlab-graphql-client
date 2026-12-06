package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabAnalyticsMergeRequestsFilterBuilder {

    private GitLabAggregationScopeInput descendantsScope;
    private List<String> targetBranch;
    private List<String> targetBranchNot;
    private List<String> stateId;
    private List<String> stateIdNot;
    private List<String> authorId;
    private List<String> authorIdNot;
    private List<Boolean> createdByDuo;
    private List<Boolean> authorHuman;
    private Instant createdAtFrom;
    private Instant createdAtTo;
    private Instant metricMergedAtFrom;
    private Instant metricMergedAtTo;

    private GitLabAnalyticsMergeRequestsFilterBuilder() {}

    public static GitLabAnalyticsMergeRequestsFilterBuilder builder() {
        return new GitLabAnalyticsMergeRequestsFilterBuilder();
    }

    public static GitLabAnalyticsMergeRequestsFilterBuilder builder(final GitLabAnalyticsMergeRequestsFilter from) {
        return new GitLabAnalyticsMergeRequestsFilterBuilder()
                .descendantsScope(from.descendantsScope())
                .targetBranch(from.targetBranch())
                .targetBranchNot(from.targetBranchNot())
                .stateId(from.stateId())
                .stateIdNot(from.stateIdNot())
                .authorId(from.authorId())
                .authorIdNot(from.authorIdNot())
                .createdByDuo(from.createdByDuo())
                .authorHuman(from.authorHuman())
                .createdAtFrom(from.createdAtFrom())
                .createdAtTo(from.createdAtTo())
                .metricMergedAtFrom(from.metricMergedAtFrom())
                .metricMergedAtTo(from.metricMergedAtTo());
    }

    public GitLabAnalyticsMergeRequestsFilterBuilder descendantsScope(final GitLabAggregationScopeInput descendantsScope) {
        this.descendantsScope = descendantsScope;
        return this;
    }

    public GitLabAnalyticsMergeRequestsFilterBuilder targetBranch(final List<String> targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabAnalyticsMergeRequestsFilterBuilder targetBranchNot(final List<String> targetBranchNot) {
        this.targetBranchNot = targetBranchNot;
        return this;
    }

    public GitLabAnalyticsMergeRequestsFilterBuilder stateId(final List<String> stateId) {
        this.stateId = stateId;
        return this;
    }

    public GitLabAnalyticsMergeRequestsFilterBuilder stateIdNot(final List<String> stateIdNot) {
        this.stateIdNot = stateIdNot;
        return this;
    }

    public GitLabAnalyticsMergeRequestsFilterBuilder authorId(final List<String> authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabAnalyticsMergeRequestsFilterBuilder authorIdNot(final List<String> authorIdNot) {
        this.authorIdNot = authorIdNot;
        return this;
    }

    public GitLabAnalyticsMergeRequestsFilterBuilder createdByDuo(final List<Boolean> createdByDuo) {
        this.createdByDuo = createdByDuo;
        return this;
    }

    public GitLabAnalyticsMergeRequestsFilterBuilder authorHuman(final List<Boolean> authorHuman) {
        this.authorHuman = authorHuman;
        return this;
    }

    public GitLabAnalyticsMergeRequestsFilterBuilder createdAtFrom(final Instant createdAtFrom) {
        this.createdAtFrom = createdAtFrom;
        return this;
    }

    public GitLabAnalyticsMergeRequestsFilterBuilder createdAtTo(final Instant createdAtTo) {
        this.createdAtTo = createdAtTo;
        return this;
    }

    public GitLabAnalyticsMergeRequestsFilterBuilder metricMergedAtFrom(final Instant metricMergedAtFrom) {
        this.metricMergedAtFrom = metricMergedAtFrom;
        return this;
    }

    public GitLabAnalyticsMergeRequestsFilterBuilder metricMergedAtTo(final Instant metricMergedAtTo) {
        this.metricMergedAtTo = metricMergedAtTo;
        return this;
    }

    public GitLabAnalyticsMergeRequestsFilter build() {
        return new GitLabAnalyticsMergeRequestsFilter(descendantsScope, targetBranch, targetBranchNot, stateId, stateIdNot, authorId, authorIdNot, createdByDuo, authorHuman, createdAtFrom, createdAtTo, metricMergedAtFrom, metricMergedAtTo);
    }
}
