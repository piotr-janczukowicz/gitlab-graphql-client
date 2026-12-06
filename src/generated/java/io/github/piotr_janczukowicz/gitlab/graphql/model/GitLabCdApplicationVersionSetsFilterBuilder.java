package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCdApplicationVersionSetsFilterBuilder {

    private String search;
    private List<GitLabCdVersionSetStatus> statuses;

    private GitLabCdApplicationVersionSetsFilterBuilder() {}

    public static GitLabCdApplicationVersionSetsFilterBuilder builder() {
        return new GitLabCdApplicationVersionSetsFilterBuilder();
    }

    public static GitLabCdApplicationVersionSetsFilterBuilder builder(final GitLabCdApplicationVersionSetsFilter from) {
        return new GitLabCdApplicationVersionSetsFilterBuilder()
                .search(from.search())
                .statuses(from.statuses());
    }

    public GitLabCdApplicationVersionSetsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabCdApplicationVersionSetsFilterBuilder statuses(final List<GitLabCdVersionSetStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabCdApplicationVersionSetsFilter build() {
        return new GitLabCdApplicationVersionSetsFilter(search, statuses);
    }
}
