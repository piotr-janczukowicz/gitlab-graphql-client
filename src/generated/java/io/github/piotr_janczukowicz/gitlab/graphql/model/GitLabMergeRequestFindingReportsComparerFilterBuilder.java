package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestFindingReportsComparerFilterBuilder {

    private GitLabScanModeEnum scanMode;

    private GitLabMergeRequestFindingReportsComparerFilterBuilder() {}

    public static GitLabMergeRequestFindingReportsComparerFilterBuilder builder() {
        return new GitLabMergeRequestFindingReportsComparerFilterBuilder();
    }

    public static GitLabMergeRequestFindingReportsComparerFilterBuilder builder(final GitLabMergeRequestFindingReportsComparerFilter from) {
        return new GitLabMergeRequestFindingReportsComparerFilterBuilder()
                .scanMode(from.scanMode());
    }

    public GitLabMergeRequestFindingReportsComparerFilterBuilder scanMode(final GitLabScanModeEnum scanMode) {
        this.scanMode = scanMode;
        return this;
    }

    public GitLabMergeRequestFindingReportsComparerFilter build() {
        return new GitLabMergeRequestFindingReportsComparerFilter(scanMode);
    }
}
