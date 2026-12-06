package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerRepositoryDetailsTagsFilterBuilder {

    private GitLabContainerRepositoryTagSort sort;
    private String name;
    private Boolean referrers;
    private String referrerType;

    private GitLabContainerRepositoryDetailsTagsFilterBuilder() {}

    public static GitLabContainerRepositoryDetailsTagsFilterBuilder builder() {
        return new GitLabContainerRepositoryDetailsTagsFilterBuilder();
    }

    public static GitLabContainerRepositoryDetailsTagsFilterBuilder builder(final GitLabContainerRepositoryDetailsTagsFilter from) {
        return new GitLabContainerRepositoryDetailsTagsFilterBuilder()
                .sort(from.sort())
                .name(from.name())
                .referrers(from.referrers())
                .referrerType(from.referrerType());
    }

    public GitLabContainerRepositoryDetailsTagsFilterBuilder sort(final GitLabContainerRepositoryTagSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabContainerRepositoryDetailsTagsFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabContainerRepositoryDetailsTagsFilterBuilder referrers(final Boolean referrers) {
        this.referrers = referrers;
        return this;
    }

    public GitLabContainerRepositoryDetailsTagsFilterBuilder referrerType(final String referrerType) {
        this.referrerType = referrerType;
        return this;
    }

    public GitLabContainerRepositoryDetailsTagsFilter build() {
        return new GitLabContainerRepositoryDetailsTagsFilter(sort, name, referrers, referrerType);
    }
}
