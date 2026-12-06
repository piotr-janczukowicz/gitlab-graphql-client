package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDesignVersionsFilterBuilder {

    private String earlierOrEqualToSha;
    private String earlierOrEqualToId;

    private GitLabDesignVersionsFilterBuilder() {}

    public static GitLabDesignVersionsFilterBuilder builder() {
        return new GitLabDesignVersionsFilterBuilder();
    }

    public static GitLabDesignVersionsFilterBuilder builder(final GitLabDesignVersionsFilter from) {
        return new GitLabDesignVersionsFilterBuilder()
                .earlierOrEqualToSha(from.earlierOrEqualToSha())
                .earlierOrEqualToId(from.earlierOrEqualToId());
    }

    public GitLabDesignVersionsFilterBuilder earlierOrEqualToSha(final String earlierOrEqualToSha) {
        this.earlierOrEqualToSha = earlierOrEqualToSha;
        return this;
    }

    public GitLabDesignVersionsFilterBuilder earlierOrEqualToId(final String earlierOrEqualToId) {
        this.earlierOrEqualToId = earlierOrEqualToId;
        return this;
    }

    public GitLabDesignVersionsFilter build() {
        return new GitLabDesignVersionsFilter(earlierOrEqualToSha, earlierOrEqualToId);
    }
}
