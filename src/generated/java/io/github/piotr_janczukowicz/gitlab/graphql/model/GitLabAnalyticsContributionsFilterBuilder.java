package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabAnalyticsContributionsFilterBuilder {

    private GitLabAggregationScopeInput descendantsScope;
    private List<String> authorId;
    private List<String> authorIdNot;
    private Instant createdAtFrom;
    private Instant createdAtTo;

    private GitLabAnalyticsContributionsFilterBuilder() {}

    public static GitLabAnalyticsContributionsFilterBuilder builder() {
        return new GitLabAnalyticsContributionsFilterBuilder();
    }

    public static GitLabAnalyticsContributionsFilterBuilder builder(final GitLabAnalyticsContributionsFilter from) {
        return new GitLabAnalyticsContributionsFilterBuilder()
                .descendantsScope(from.descendantsScope())
                .authorId(from.authorId())
                .authorIdNot(from.authorIdNot())
                .createdAtFrom(from.createdAtFrom())
                .createdAtTo(from.createdAtTo());
    }

    public GitLabAnalyticsContributionsFilterBuilder descendantsScope(final GitLabAggregationScopeInput descendantsScope) {
        this.descendantsScope = descendantsScope;
        return this;
    }

    public GitLabAnalyticsContributionsFilterBuilder authorId(final List<String> authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabAnalyticsContributionsFilterBuilder authorIdNot(final List<String> authorIdNot) {
        this.authorIdNot = authorIdNot;
        return this;
    }

    public GitLabAnalyticsContributionsFilterBuilder createdAtFrom(final Instant createdAtFrom) {
        this.createdAtFrom = createdAtFrom;
        return this;
    }

    public GitLabAnalyticsContributionsFilterBuilder createdAtTo(final Instant createdAtTo) {
        this.createdAtTo = createdAtTo;
        return this;
    }

    public GitLabAnalyticsContributionsFilter build() {
        return new GitLabAnalyticsContributionsFilter(descendantsScope, authorId, authorIdNot, createdAtFrom, createdAtTo);
    }
}
