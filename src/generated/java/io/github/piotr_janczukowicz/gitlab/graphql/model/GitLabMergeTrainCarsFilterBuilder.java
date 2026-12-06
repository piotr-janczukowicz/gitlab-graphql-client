package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeTrainCarsFilterBuilder {

    private GitLabMergeTrainStatus activityStatus;

    private GitLabMergeTrainCarsFilterBuilder() {}

    public static GitLabMergeTrainCarsFilterBuilder builder() {
        return new GitLabMergeTrainCarsFilterBuilder();
    }

    public static GitLabMergeTrainCarsFilterBuilder builder(final GitLabMergeTrainCarsFilter from) {
        return new GitLabMergeTrainCarsFilterBuilder()
                .activityStatus(from.activityStatus());
    }

    public GitLabMergeTrainCarsFilterBuilder activityStatus(final GitLabMergeTrainStatus activityStatus) {
        this.activityStatus = activityStatus;
        return this;
    }

    public GitLabMergeTrainCarsFilter build() {
        return new GitLabMergeTrainCarsFilter(activityStatus);
    }
}
