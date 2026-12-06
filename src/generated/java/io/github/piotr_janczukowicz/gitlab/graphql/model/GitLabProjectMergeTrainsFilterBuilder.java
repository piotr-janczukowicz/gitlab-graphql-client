package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectMergeTrainsFilterBuilder {

    private GitLabMergeTrainStatus status;
    private List<String> targetBranches;

    private GitLabProjectMergeTrainsFilterBuilder() {}

    public static GitLabProjectMergeTrainsFilterBuilder builder() {
        return new GitLabProjectMergeTrainsFilterBuilder();
    }

    public static GitLabProjectMergeTrainsFilterBuilder builder(final GitLabProjectMergeTrainsFilter from) {
        return new GitLabProjectMergeTrainsFilterBuilder()
                .status(from.status())
                .targetBranches(from.targetBranches());
    }

    public GitLabProjectMergeTrainsFilterBuilder status(final GitLabMergeTrainStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectMergeTrainsFilterBuilder targetBranches(final List<String> targetBranches) {
        this.targetBranches = targetBranches;
        return this;
    }

    public GitLabProjectMergeTrainsFilter build() {
        return new GitLabProjectMergeTrainsFilter(status, targetBranches);
    }
}
