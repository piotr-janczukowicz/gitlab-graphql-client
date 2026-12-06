package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiRunnerJobsFilterBuilder {

    private List<GitLabCiJobStatus> statuses;

    private GitLabCiRunnerJobsFilterBuilder() {}

    public static GitLabCiRunnerJobsFilterBuilder builder() {
        return new GitLabCiRunnerJobsFilterBuilder();
    }

    public static GitLabCiRunnerJobsFilterBuilder builder(final GitLabCiRunnerJobsFilter from) {
        return new GitLabCiRunnerJobsFilterBuilder()
                .statuses(from.statuses());
    }

    public GitLabCiRunnerJobsFilterBuilder statuses(final List<GitLabCiJobStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabCiRunnerJobsFilter build() {
        return new GitLabCiRunnerJobsFilter(statuses);
    }
}
