package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabAnalyticsPipelinesFilterBuilder {

    private GitLabAggregationScopeInput descendantsScope;
    private List<String> status;
    private List<String> statusNot;
    private List<String> source;
    private List<String> sourceNot;
    private List<String> ref;
    private List<String> refNot;
    private List<String> userId;
    private List<String> userIdNot;
    private Instant startedAtFrom;
    private Instant startedAtTo;
    private Instant finishedAtFrom;
    private Instant finishedAtTo;

    private GitLabAnalyticsPipelinesFilterBuilder() {}

    public static GitLabAnalyticsPipelinesFilterBuilder builder() {
        return new GitLabAnalyticsPipelinesFilterBuilder();
    }

    public static GitLabAnalyticsPipelinesFilterBuilder builder(final GitLabAnalyticsPipelinesFilter from) {
        return new GitLabAnalyticsPipelinesFilterBuilder()
                .descendantsScope(from.descendantsScope())
                .status(from.status())
                .statusNot(from.statusNot())
                .source(from.source())
                .sourceNot(from.sourceNot())
                .ref(from.ref())
                .refNot(from.refNot())
                .userId(from.userId())
                .userIdNot(from.userIdNot())
                .startedAtFrom(from.startedAtFrom())
                .startedAtTo(from.startedAtTo())
                .finishedAtFrom(from.finishedAtFrom())
                .finishedAtTo(from.finishedAtTo());
    }

    public GitLabAnalyticsPipelinesFilterBuilder descendantsScope(final GitLabAggregationScopeInput descendantsScope) {
        this.descendantsScope = descendantsScope;
        return this;
    }

    public GitLabAnalyticsPipelinesFilterBuilder status(final List<String> status) {
        this.status = status;
        return this;
    }

    public GitLabAnalyticsPipelinesFilterBuilder statusNot(final List<String> statusNot) {
        this.statusNot = statusNot;
        return this;
    }

    public GitLabAnalyticsPipelinesFilterBuilder source(final List<String> source) {
        this.source = source;
        return this;
    }

    public GitLabAnalyticsPipelinesFilterBuilder sourceNot(final List<String> sourceNot) {
        this.sourceNot = sourceNot;
        return this;
    }

    public GitLabAnalyticsPipelinesFilterBuilder ref(final List<String> ref) {
        this.ref = ref;
        return this;
    }

    public GitLabAnalyticsPipelinesFilterBuilder refNot(final List<String> refNot) {
        this.refNot = refNot;
        return this;
    }

    public GitLabAnalyticsPipelinesFilterBuilder userId(final List<String> userId) {
        this.userId = userId;
        return this;
    }

    public GitLabAnalyticsPipelinesFilterBuilder userIdNot(final List<String> userIdNot) {
        this.userIdNot = userIdNot;
        return this;
    }

    public GitLabAnalyticsPipelinesFilterBuilder startedAtFrom(final Instant startedAtFrom) {
        this.startedAtFrom = startedAtFrom;
        return this;
    }

    public GitLabAnalyticsPipelinesFilterBuilder startedAtTo(final Instant startedAtTo) {
        this.startedAtTo = startedAtTo;
        return this;
    }

    public GitLabAnalyticsPipelinesFilterBuilder finishedAtFrom(final Instant finishedAtFrom) {
        this.finishedAtFrom = finishedAtFrom;
        return this;
    }

    public GitLabAnalyticsPipelinesFilterBuilder finishedAtTo(final Instant finishedAtTo) {
        this.finishedAtTo = finishedAtTo;
        return this;
    }

    public GitLabAnalyticsPipelinesFilter build() {
        return new GitLabAnalyticsPipelinesFilter(descendantsScope, status, statusNot, source, sourceNot, ref, refNot, userId, userIdNot, startedAtFrom, startedAtTo, finishedAtFrom, finishedAtTo);
    }
}
