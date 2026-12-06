package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceSavedViewsFilterBuilder {

    private String id;
    private String search;
    private Boolean subscribedOnly;
    private GitLabWorkItemsSavedViewsSort sort;

    private GitLabNamespaceSavedViewsFilterBuilder() {}

    public static GitLabNamespaceSavedViewsFilterBuilder builder() {
        return new GitLabNamespaceSavedViewsFilterBuilder();
    }

    public static GitLabNamespaceSavedViewsFilterBuilder builder(final GitLabNamespaceSavedViewsFilter from) {
        return new GitLabNamespaceSavedViewsFilterBuilder()
                .id(from.id())
                .search(from.search())
                .subscribedOnly(from.subscribedOnly())
                .sort(from.sort());
    }

    public GitLabNamespaceSavedViewsFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabNamespaceSavedViewsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabNamespaceSavedViewsFilterBuilder subscribedOnly(final Boolean subscribedOnly) {
        this.subscribedOnly = subscribedOnly;
        return this;
    }

    public GitLabNamespaceSavedViewsFilterBuilder sort(final GitLabWorkItemsSavedViewsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabNamespaceSavedViewsFilter build() {
        return new GitLabNamespaceSavedViewsFilter(id, search, subscribedOnly, sort);
    }
}
