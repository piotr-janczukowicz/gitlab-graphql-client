package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAggregationOrderBuilder {

    private GitLabSortDirectionEnum direction;
    private String identifier;
    private GitLabJson parameters;

    private GitLabAggregationOrderBuilder() {}

    public static GitLabAggregationOrderBuilder builder() {
        return new GitLabAggregationOrderBuilder();
    }

    public static GitLabAggregationOrderBuilder builder(final GitLabAggregationOrder from) {
        return new GitLabAggregationOrderBuilder()
                .direction(from.direction())
                .identifier(from.identifier())
                .parameters(from.parameters());
    }

    public GitLabAggregationOrderBuilder direction(final GitLabSortDirectionEnum direction) {
        this.direction = direction;
        return this;
    }

    public GitLabAggregationOrderBuilder identifier(final String identifier) {
        this.identifier = identifier;
        return this;
    }

    public GitLabAggregationOrderBuilder parameters(final GitLabJson parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitLabAggregationOrder build() {
        return new GitLabAggregationOrder(direction, identifier, parameters);
    }
}
