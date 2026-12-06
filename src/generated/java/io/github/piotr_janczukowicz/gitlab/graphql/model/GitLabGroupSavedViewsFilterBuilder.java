package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSavedViewsFilterBuilder {

    private String id;
    private String search;
    private Boolean subscribedOnly;
    private GitLabWorkItemsSavedViewsSort sort;

    private GitLabGroupSavedViewsFilterBuilder() {}

    public static GitLabGroupSavedViewsFilterBuilder builder() {
        return new GitLabGroupSavedViewsFilterBuilder();
    }

    public static GitLabGroupSavedViewsFilterBuilder builder(final GitLabGroupSavedViewsFilter from) {
        return new GitLabGroupSavedViewsFilterBuilder()
                .id(from.id())
                .search(from.search())
                .subscribedOnly(from.subscribedOnly())
                .sort(from.sort());
    }

    public GitLabGroupSavedViewsFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabGroupSavedViewsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupSavedViewsFilterBuilder subscribedOnly(final Boolean subscribedOnly) {
        this.subscribedOnly = subscribedOnly;
        return this;
    }

    public GitLabGroupSavedViewsFilterBuilder sort(final GitLabWorkItemsSavedViewsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupSavedViewsFilter build() {
        return new GitLabGroupSavedViewsFilter(id, search, subscribedOnly, sort);
    }
}
