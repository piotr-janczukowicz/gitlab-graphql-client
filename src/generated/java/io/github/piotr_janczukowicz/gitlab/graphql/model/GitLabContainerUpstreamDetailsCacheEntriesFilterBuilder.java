package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerUpstreamDetailsCacheEntriesFilterBuilder {

    private String search;

    private GitLabContainerUpstreamDetailsCacheEntriesFilterBuilder() {}

    public static GitLabContainerUpstreamDetailsCacheEntriesFilterBuilder builder() {
        return new GitLabContainerUpstreamDetailsCacheEntriesFilterBuilder();
    }

    public static GitLabContainerUpstreamDetailsCacheEntriesFilterBuilder builder(final GitLabContainerUpstreamDetailsCacheEntriesFilter from) {
        return new GitLabContainerUpstreamDetailsCacheEntriesFilterBuilder()
                .search(from.search());
    }

    public GitLabContainerUpstreamDetailsCacheEntriesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabContainerUpstreamDetailsCacheEntriesFilter build() {
        return new GitLabContainerUpstreamDetailsCacheEntriesFilter(search);
    }
}
