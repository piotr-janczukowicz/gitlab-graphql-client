package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRepositoryTagsFilterBuilder {

    private String search;
    private GitLabTagSort sort;

    private GitLabRepositoryTagsFilterBuilder() {}

    public static GitLabRepositoryTagsFilterBuilder builder() {
        return new GitLabRepositoryTagsFilterBuilder();
    }

    public static GitLabRepositoryTagsFilterBuilder builder(final GitLabRepositoryTagsFilter from) {
        return new GitLabRepositoryTagsFilterBuilder()
                .search(from.search())
                .sort(from.sort());
    }

    public GitLabRepositoryTagsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabRepositoryTagsFilterBuilder sort(final GitLabTagSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabRepositoryTagsFilter build() {
        return new GitLabRepositoryTagsFilter(search, sort);
    }
}
