package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIterationReportFilterBuilder {

    private String fullPath;

    private GitLabIterationReportFilterBuilder() {}

    public static GitLabIterationReportFilterBuilder builder() {
        return new GitLabIterationReportFilterBuilder();
    }

    public static GitLabIterationReportFilterBuilder builder(final GitLabIterationReportFilter from) {
        return new GitLabIterationReportFilterBuilder()
                .fullPath(from.fullPath());
    }

    public GitLabIterationReportFilterBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabIterationReportFilter build() {
        return new GitLabIterationReportFilter(fullPath);
    }
}
