package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDesignCollectionDesignFilterBuilder {

    private String id;
    private String filename;

    private GitLabDesignCollectionDesignFilterBuilder() {}

    public static GitLabDesignCollectionDesignFilterBuilder builder() {
        return new GitLabDesignCollectionDesignFilterBuilder();
    }

    public static GitLabDesignCollectionDesignFilterBuilder builder(final GitLabDesignCollectionDesignFilter from) {
        return new GitLabDesignCollectionDesignFilterBuilder()
                .id(from.id())
                .filename(from.filename());
    }

    public GitLabDesignCollectionDesignFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDesignCollectionDesignFilterBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitLabDesignCollectionDesignFilter build() {
        return new GitLabDesignCollectionDesignFilter(id, filename);
    }
}
