package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMilestoneReportFilterBuilder {

    private String fullPath;

    private GitLabMilestoneReportFilterBuilder() {}

    public static GitLabMilestoneReportFilterBuilder builder() {
        return new GitLabMilestoneReportFilterBuilder();
    }

    public static GitLabMilestoneReportFilterBuilder builder(final GitLabMilestoneReportFilter from) {
        return new GitLabMilestoneReportFilterBuilder()
                .fullPath(from.fullPath());
    }

    public GitLabMilestoneReportFilterBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabMilestoneReportFilter build() {
        return new GitLabMilestoneReportFilter(fullPath);
    }
}
