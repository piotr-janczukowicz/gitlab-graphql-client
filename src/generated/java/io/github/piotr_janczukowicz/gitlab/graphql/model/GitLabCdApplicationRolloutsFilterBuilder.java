package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCdApplicationRolloutsFilterBuilder {

    private List<GitLabCdRolloutStatus> statuses;
    private String search;

    private GitLabCdApplicationRolloutsFilterBuilder() {}

    public static GitLabCdApplicationRolloutsFilterBuilder builder() {
        return new GitLabCdApplicationRolloutsFilterBuilder();
    }

    public static GitLabCdApplicationRolloutsFilterBuilder builder(final GitLabCdApplicationRolloutsFilter from) {
        return new GitLabCdApplicationRolloutsFilterBuilder()
                .statuses(from.statuses())
                .search(from.search());
    }

    public GitLabCdApplicationRolloutsFilterBuilder statuses(final List<GitLabCdRolloutStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabCdApplicationRolloutsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabCdApplicationRolloutsFilter build() {
        return new GitLabCdApplicationRolloutsFilter(statuses, search);
    }
}
