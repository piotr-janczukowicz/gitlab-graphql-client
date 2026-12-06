package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMavenUpstreamDetailsCacheEntriesFilterBuilder {

    private String search;

    private GitLabMavenUpstreamDetailsCacheEntriesFilterBuilder() {}

    public static GitLabMavenUpstreamDetailsCacheEntriesFilterBuilder builder() {
        return new GitLabMavenUpstreamDetailsCacheEntriesFilterBuilder();
    }

    public static GitLabMavenUpstreamDetailsCacheEntriesFilterBuilder builder(final GitLabMavenUpstreamDetailsCacheEntriesFilter from) {
        return new GitLabMavenUpstreamDetailsCacheEntriesFilterBuilder()
                .search(from.search());
    }

    public GitLabMavenUpstreamDetailsCacheEntriesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMavenUpstreamDetailsCacheEntriesFilter build() {
        return new GitLabMavenUpstreamDetailsCacheEntriesFilter(search);
    }
}
