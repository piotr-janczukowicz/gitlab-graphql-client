package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDesignCollectionVersionsFilterBuilder {

    private String earlierOrEqualToSha;
    private String earlierOrEqualToId;

    private GitLabDesignCollectionVersionsFilterBuilder() {}

    public static GitLabDesignCollectionVersionsFilterBuilder builder() {
        return new GitLabDesignCollectionVersionsFilterBuilder();
    }

    public static GitLabDesignCollectionVersionsFilterBuilder builder(final GitLabDesignCollectionVersionsFilter from) {
        return new GitLabDesignCollectionVersionsFilterBuilder()
                .earlierOrEqualToSha(from.earlierOrEqualToSha())
                .earlierOrEqualToId(from.earlierOrEqualToId());
    }

    public GitLabDesignCollectionVersionsFilterBuilder earlierOrEqualToSha(final String earlierOrEqualToSha) {
        this.earlierOrEqualToSha = earlierOrEqualToSha;
        return this;
    }

    public GitLabDesignCollectionVersionsFilterBuilder earlierOrEqualToId(final String earlierOrEqualToId) {
        this.earlierOrEqualToId = earlierOrEqualToId;
        return this;
    }

    public GitLabDesignCollectionVersionsFilter build() {
        return new GitLabDesignCollectionVersionsFilter(earlierOrEqualToSha, earlierOrEqualToId);
    }
}
