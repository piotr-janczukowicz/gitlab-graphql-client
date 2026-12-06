package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCdVersionSetRolloutsFilterBuilder {

    private List<GitLabCdRolloutStatus> statuses;
    private String search;

    private GitLabCdVersionSetRolloutsFilterBuilder() {}

    public static GitLabCdVersionSetRolloutsFilterBuilder builder() {
        return new GitLabCdVersionSetRolloutsFilterBuilder();
    }

    public static GitLabCdVersionSetRolloutsFilterBuilder builder(final GitLabCdVersionSetRolloutsFilter from) {
        return new GitLabCdVersionSetRolloutsFilterBuilder()
                .statuses(from.statuses())
                .search(from.search());
    }

    public GitLabCdVersionSetRolloutsFilterBuilder statuses(final List<GitLabCdRolloutStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabCdVersionSetRolloutsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabCdVersionSetRolloutsFilter build() {
        return new GitLabCdVersionSetRolloutsFilter(statuses, search);
    }
}
