package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDesignCollectionVersionFilterBuilder {

    private String id;
    private String sha;

    private GitLabDesignCollectionVersionFilterBuilder() {}

    public static GitLabDesignCollectionVersionFilterBuilder builder() {
        return new GitLabDesignCollectionVersionFilterBuilder();
    }

    public static GitLabDesignCollectionVersionFilterBuilder builder(final GitLabDesignCollectionVersionFilter from) {
        return new GitLabDesignCollectionVersionFilterBuilder()
                .id(from.id())
                .sha(from.sha());
    }

    public GitLabDesignCollectionVersionFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDesignCollectionVersionFilterBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabDesignCollectionVersionFilter build() {
        return new GitLabDesignCollectionVersionFilter(id, sha);
    }
}
