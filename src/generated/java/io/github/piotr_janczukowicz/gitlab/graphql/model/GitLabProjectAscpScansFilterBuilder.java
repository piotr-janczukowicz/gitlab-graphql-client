package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectAscpScansFilterBuilder {

    private GitLabAscpScanType scanType;

    private GitLabProjectAscpScansFilterBuilder() {}

    public static GitLabProjectAscpScansFilterBuilder builder() {
        return new GitLabProjectAscpScansFilterBuilder();
    }

    public static GitLabProjectAscpScansFilterBuilder builder(final GitLabProjectAscpScansFilter from) {
        return new GitLabProjectAscpScansFilterBuilder()
                .scanType(from.scanType());
    }

    public GitLabProjectAscpScansFilterBuilder scanType(final GitLabAscpScanType scanType) {
        this.scanType = scanType;
        return this;
    }

    public GitLabProjectAscpScansFilter build() {
        return new GitLabProjectAscpScansFilter(scanType);
    }
}
