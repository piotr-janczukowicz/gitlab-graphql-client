package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryJobsFilterBuilder {

    private List<GitLabCiJobStatus> statuses;
    private List<GitLabCiRunnerType> runnerTypes;
    private String compatibleRunnerId;
    private GitLabCiJobFailureReason failureReason;

    private GitLabQueryJobsFilterBuilder() {}

    public static GitLabQueryJobsFilterBuilder builder() {
        return new GitLabQueryJobsFilterBuilder();
    }

    public static GitLabQueryJobsFilterBuilder builder(final GitLabQueryJobsFilter from) {
        return new GitLabQueryJobsFilterBuilder()
                .statuses(from.statuses())
                .runnerTypes(from.runnerTypes())
                .compatibleRunnerId(from.compatibleRunnerId())
                .failureReason(from.failureReason());
    }

    public GitLabQueryJobsFilterBuilder statuses(final List<GitLabCiJobStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabQueryJobsFilterBuilder runnerTypes(final List<GitLabCiRunnerType> runnerTypes) {
        this.runnerTypes = runnerTypes;
        return this;
    }

    public GitLabQueryJobsFilterBuilder compatibleRunnerId(final String compatibleRunnerId) {
        this.compatibleRunnerId = compatibleRunnerId;
        return this;
    }

    public GitLabQueryJobsFilterBuilder failureReason(final GitLabCiJobFailureReason failureReason) {
        this.failureReason = failureReason;
        return this;
    }

    public GitLabQueryJobsFilter build() {
        return new GitLabQueryJobsFilter(statuses, runnerTypes, compatibleRunnerId, failureReason);
    }
}
