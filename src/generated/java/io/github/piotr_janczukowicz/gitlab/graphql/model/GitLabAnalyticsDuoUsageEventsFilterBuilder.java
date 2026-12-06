package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabAnalyticsDuoUsageEventsFilterBuilder {

    private GitLabAggregationScopeInput descendantsScope;
    private List<String> userId;
    private List<String> userIdNot;
    private List<String> groupId;
    private List<String> event;
    private List<String> eventNot;
    private List<String> feature;
    private List<String> featureNot;
    private List<String> flowType;
    private List<String> flowTypeNot;
    private Instant timestampFrom;
    private Instant timestampTo;

    private GitLabAnalyticsDuoUsageEventsFilterBuilder() {}

    public static GitLabAnalyticsDuoUsageEventsFilterBuilder builder() {
        return new GitLabAnalyticsDuoUsageEventsFilterBuilder();
    }

    public static GitLabAnalyticsDuoUsageEventsFilterBuilder builder(final GitLabAnalyticsDuoUsageEventsFilter from) {
        return new GitLabAnalyticsDuoUsageEventsFilterBuilder()
                .descendantsScope(from.descendantsScope())
                .userId(from.userId())
                .userIdNot(from.userIdNot())
                .groupId(from.groupId())
                .event(from.event())
                .eventNot(from.eventNot())
                .feature(from.feature())
                .featureNot(from.featureNot())
                .flowType(from.flowType())
                .flowTypeNot(from.flowTypeNot())
                .timestampFrom(from.timestampFrom())
                .timestampTo(from.timestampTo());
    }

    public GitLabAnalyticsDuoUsageEventsFilterBuilder descendantsScope(final GitLabAggregationScopeInput descendantsScope) {
        this.descendantsScope = descendantsScope;
        return this;
    }

    public GitLabAnalyticsDuoUsageEventsFilterBuilder userId(final List<String> userId) {
        this.userId = userId;
        return this;
    }

    public GitLabAnalyticsDuoUsageEventsFilterBuilder userIdNot(final List<String> userIdNot) {
        this.userIdNot = userIdNot;
        return this;
    }

    public GitLabAnalyticsDuoUsageEventsFilterBuilder groupId(final List<String> groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAnalyticsDuoUsageEventsFilterBuilder event(final List<String> event) {
        this.event = event;
        return this;
    }

    public GitLabAnalyticsDuoUsageEventsFilterBuilder eventNot(final List<String> eventNot) {
        this.eventNot = eventNot;
        return this;
    }

    public GitLabAnalyticsDuoUsageEventsFilterBuilder feature(final List<String> feature) {
        this.feature = feature;
        return this;
    }

    public GitLabAnalyticsDuoUsageEventsFilterBuilder featureNot(final List<String> featureNot) {
        this.featureNot = featureNot;
        return this;
    }

    public GitLabAnalyticsDuoUsageEventsFilterBuilder flowType(final List<String> flowType) {
        this.flowType = flowType;
        return this;
    }

    public GitLabAnalyticsDuoUsageEventsFilterBuilder flowTypeNot(final List<String> flowTypeNot) {
        this.flowTypeNot = flowTypeNot;
        return this;
    }

    public GitLabAnalyticsDuoUsageEventsFilterBuilder timestampFrom(final Instant timestampFrom) {
        this.timestampFrom = timestampFrom;
        return this;
    }

    public GitLabAnalyticsDuoUsageEventsFilterBuilder timestampTo(final Instant timestampTo) {
        this.timestampTo = timestampTo;
        return this;
    }

    public GitLabAnalyticsDuoUsageEventsFilter build() {
        return new GitLabAnalyticsDuoUsageEventsFilter(descendantsScope, userId, userIdNot, groupId, event, eventNot, feature, featureNot, flowType, flowTypeNot, timestampFrom, timestampTo);
    }
}
