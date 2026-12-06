package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabAnalyticsDuoToolCallsFilterBuilder {

    private GitLabAggregationScopeInput descendantsScope;
    private List<String> toolName;
    private List<String> toolNameNot;
    private List<String> event;
    private List<String> toolAccess;
    private List<String> toolAccessNot;
    private List<String> flowType;
    private List<String> flowTypeNot;
    private List<String> userId;
    private List<String> userIdNot;
    private List<String> groupId;
    private Instant timestampFrom;
    private Instant timestampTo;

    private GitLabAnalyticsDuoToolCallsFilterBuilder() {}

    public static GitLabAnalyticsDuoToolCallsFilterBuilder builder() {
        return new GitLabAnalyticsDuoToolCallsFilterBuilder();
    }

    public static GitLabAnalyticsDuoToolCallsFilterBuilder builder(final GitLabAnalyticsDuoToolCallsFilter from) {
        return new GitLabAnalyticsDuoToolCallsFilterBuilder()
                .descendantsScope(from.descendantsScope())
                .toolName(from.toolName())
                .toolNameNot(from.toolNameNot())
                .event(from.event())
                .toolAccess(from.toolAccess())
                .toolAccessNot(from.toolAccessNot())
                .flowType(from.flowType())
                .flowTypeNot(from.flowTypeNot())
                .userId(from.userId())
                .userIdNot(from.userIdNot())
                .groupId(from.groupId())
                .timestampFrom(from.timestampFrom())
                .timestampTo(from.timestampTo());
    }

    public GitLabAnalyticsDuoToolCallsFilterBuilder descendantsScope(final GitLabAggregationScopeInput descendantsScope) {
        this.descendantsScope = descendantsScope;
        return this;
    }

    public GitLabAnalyticsDuoToolCallsFilterBuilder toolName(final List<String> toolName) {
        this.toolName = toolName;
        return this;
    }

    public GitLabAnalyticsDuoToolCallsFilterBuilder toolNameNot(final List<String> toolNameNot) {
        this.toolNameNot = toolNameNot;
        return this;
    }

    public GitLabAnalyticsDuoToolCallsFilterBuilder event(final List<String> event) {
        this.event = event;
        return this;
    }

    public GitLabAnalyticsDuoToolCallsFilterBuilder toolAccess(final List<String> toolAccess) {
        this.toolAccess = toolAccess;
        return this;
    }

    public GitLabAnalyticsDuoToolCallsFilterBuilder toolAccessNot(final List<String> toolAccessNot) {
        this.toolAccessNot = toolAccessNot;
        return this;
    }

    public GitLabAnalyticsDuoToolCallsFilterBuilder flowType(final List<String> flowType) {
        this.flowType = flowType;
        return this;
    }

    public GitLabAnalyticsDuoToolCallsFilterBuilder flowTypeNot(final List<String> flowTypeNot) {
        this.flowTypeNot = flowTypeNot;
        return this;
    }

    public GitLabAnalyticsDuoToolCallsFilterBuilder userId(final List<String> userId) {
        this.userId = userId;
        return this;
    }

    public GitLabAnalyticsDuoToolCallsFilterBuilder userIdNot(final List<String> userIdNot) {
        this.userIdNot = userIdNot;
        return this;
    }

    public GitLabAnalyticsDuoToolCallsFilterBuilder groupId(final List<String> groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAnalyticsDuoToolCallsFilterBuilder timestampFrom(final Instant timestampFrom) {
        this.timestampFrom = timestampFrom;
        return this;
    }

    public GitLabAnalyticsDuoToolCallsFilterBuilder timestampTo(final Instant timestampTo) {
        this.timestampTo = timestampTo;
        return this;
    }

    public GitLabAnalyticsDuoToolCallsFilter build() {
        return new GitLabAnalyticsDuoToolCallsFilter(descendantsScope, toolName, toolNameNot, event, toolAccess, toolAccessNot, flowType, flowTypeNot, userId, userIdNot, groupId, timestampFrom, timestampTo);
    }
}
