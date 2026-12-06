package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPipelineJobsFilterBuilder {

    private GitLabCiJobKind jobKind;
    private Boolean retried;
    private List<GitLabSecurityReportTypeEnum> securityReportTypes;
    private List<GitLabCiJobStatus> statuses;
    private List<String> whenExecuted;

    private GitLabPipelineJobsFilterBuilder() {}

    public static GitLabPipelineJobsFilterBuilder builder() {
        return new GitLabPipelineJobsFilterBuilder();
    }

    public static GitLabPipelineJobsFilterBuilder builder(final GitLabPipelineJobsFilter from) {
        return new GitLabPipelineJobsFilterBuilder()
                .jobKind(from.jobKind())
                .retried(from.retried())
                .securityReportTypes(from.securityReportTypes())
                .statuses(from.statuses())
                .whenExecuted(from.whenExecuted());
    }

    public GitLabPipelineJobsFilterBuilder jobKind(final GitLabCiJobKind jobKind) {
        this.jobKind = jobKind;
        return this;
    }

    public GitLabPipelineJobsFilterBuilder retried(final Boolean retried) {
        this.retried = retried;
        return this;
    }

    public GitLabPipelineJobsFilterBuilder securityReportTypes(final List<GitLabSecurityReportTypeEnum> securityReportTypes) {
        this.securityReportTypes = securityReportTypes;
        return this;
    }

    public GitLabPipelineJobsFilterBuilder statuses(final List<GitLabCiJobStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabPipelineJobsFilterBuilder whenExecuted(final List<String> whenExecuted) {
        this.whenExecuted = whenExecuted;
        return this;
    }

    public GitLabPipelineJobsFilter build() {
        return new GitLabPipelineJobsFilter(jobKind, retried, securityReportTypes, statuses, whenExecuted);
    }
}
