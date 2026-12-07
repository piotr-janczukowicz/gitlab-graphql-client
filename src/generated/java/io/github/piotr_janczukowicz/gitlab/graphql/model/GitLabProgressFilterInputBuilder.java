package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProgressFilterInputBuilder {

    private Integer greaterThanOrEqualTo;
    private Integer lessThanOrEqualTo;

    private GitLabProgressFilterInputBuilder() {}

    public static GitLabProgressFilterInputBuilder builder() {
        return new GitLabProgressFilterInputBuilder();
    }

    public static GitLabProgressFilterInputBuilder builder(final GitLabProgressFilterInput from) {
        return new GitLabProgressFilterInputBuilder()
                .greaterThanOrEqualTo(from.greaterThanOrEqualTo())
                .lessThanOrEqualTo(from.lessThanOrEqualTo());
    }

    public GitLabProgressFilterInputBuilder greaterThanOrEqualTo(final Integer greaterThanOrEqualTo) {
        this.greaterThanOrEqualTo = greaterThanOrEqualTo;
        return this;
    }

    public GitLabProgressFilterInputBuilder lessThanOrEqualTo(final Integer lessThanOrEqualTo) {
        this.lessThanOrEqualTo = lessThanOrEqualTo;
        return this;
    }

    public GitLabProgressFilterInput build() {
        return new GitLabProgressFilterInput(greaterThanOrEqualTo, lessThanOrEqualTo);
    }
}
