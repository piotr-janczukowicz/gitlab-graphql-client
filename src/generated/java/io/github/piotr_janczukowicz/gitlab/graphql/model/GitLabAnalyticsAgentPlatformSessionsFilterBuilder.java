package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabAnalyticsAgentPlatformSessionsFilterBuilder {

    private GitLabAggregationScopeInput descendantsScope;
    private List<String> userId;
    private List<String> userIdNot;
    private List<String> flowType;
    private List<String> flowTypeNot;
    private List<String> projectId;
    private List<String> projectIdNot;
    private Instant createdEventAtFrom;
    private Instant createdEventAtTo;

    private GitLabAnalyticsAgentPlatformSessionsFilterBuilder() {}

    public static GitLabAnalyticsAgentPlatformSessionsFilterBuilder builder() {
        return new GitLabAnalyticsAgentPlatformSessionsFilterBuilder();
    }

    public static GitLabAnalyticsAgentPlatformSessionsFilterBuilder builder(final GitLabAnalyticsAgentPlatformSessionsFilter from) {
        return new GitLabAnalyticsAgentPlatformSessionsFilterBuilder()
                .descendantsScope(from.descendantsScope())
                .userId(from.userId())
                .userIdNot(from.userIdNot())
                .flowType(from.flowType())
                .flowTypeNot(from.flowTypeNot())
                .projectId(from.projectId())
                .projectIdNot(from.projectIdNot())
                .createdEventAtFrom(from.createdEventAtFrom())
                .createdEventAtTo(from.createdEventAtTo());
    }

    public GitLabAnalyticsAgentPlatformSessionsFilterBuilder descendantsScope(final GitLabAggregationScopeInput descendantsScope) {
        this.descendantsScope = descendantsScope;
        return this;
    }

    public GitLabAnalyticsAgentPlatformSessionsFilterBuilder userId(final List<String> userId) {
        this.userId = userId;
        return this;
    }

    public GitLabAnalyticsAgentPlatformSessionsFilterBuilder userIdNot(final List<String> userIdNot) {
        this.userIdNot = userIdNot;
        return this;
    }

    public GitLabAnalyticsAgentPlatformSessionsFilterBuilder flowType(final List<String> flowType) {
        this.flowType = flowType;
        return this;
    }

    public GitLabAnalyticsAgentPlatformSessionsFilterBuilder flowTypeNot(final List<String> flowTypeNot) {
        this.flowTypeNot = flowTypeNot;
        return this;
    }

    public GitLabAnalyticsAgentPlatformSessionsFilterBuilder projectId(final List<String> projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAnalyticsAgentPlatformSessionsFilterBuilder projectIdNot(final List<String> projectIdNot) {
        this.projectIdNot = projectIdNot;
        return this;
    }

    public GitLabAnalyticsAgentPlatformSessionsFilterBuilder createdEventAtFrom(final Instant createdEventAtFrom) {
        this.createdEventAtFrom = createdEventAtFrom;
        return this;
    }

    public GitLabAnalyticsAgentPlatformSessionsFilterBuilder createdEventAtTo(final Instant createdEventAtTo) {
        this.createdEventAtTo = createdEventAtTo;
        return this;
    }

    public GitLabAnalyticsAgentPlatformSessionsFilter build() {
        return new GitLabAnalyticsAgentPlatformSessionsFilter(descendantsScope, userId, userIdNot, flowType, flowTypeNot, projectId, projectIdNot, createdEventAtFrom, createdEventAtTo);
    }
}
