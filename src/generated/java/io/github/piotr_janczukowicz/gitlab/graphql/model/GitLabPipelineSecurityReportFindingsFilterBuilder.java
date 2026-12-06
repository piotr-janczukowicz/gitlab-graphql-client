package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPipelineSecurityReportFindingsFilterBuilder {

    private List<String> reportType;
    private List<String> severity;
    private List<String> scanner;
    private List<GitLabVulnerabilityState> state;
    private GitLabPipelineSecurityReportFindingSort sort;

    private GitLabPipelineSecurityReportFindingsFilterBuilder() {}

    public static GitLabPipelineSecurityReportFindingsFilterBuilder builder() {
        return new GitLabPipelineSecurityReportFindingsFilterBuilder();
    }

    public static GitLabPipelineSecurityReportFindingsFilterBuilder builder(final GitLabPipelineSecurityReportFindingsFilter from) {
        return new GitLabPipelineSecurityReportFindingsFilterBuilder()
                .reportType(from.reportType())
                .severity(from.severity())
                .scanner(from.scanner())
                .state(from.state())
                .sort(from.sort());
    }

    public GitLabPipelineSecurityReportFindingsFilterBuilder reportType(final List<String> reportType) {
        this.reportType = reportType;
        return this;
    }

    public GitLabPipelineSecurityReportFindingsFilterBuilder severity(final List<String> severity) {
        this.severity = severity;
        return this;
    }

    public GitLabPipelineSecurityReportFindingsFilterBuilder scanner(final List<String> scanner) {
        this.scanner = scanner;
        return this;
    }

    public GitLabPipelineSecurityReportFindingsFilterBuilder state(final List<GitLabVulnerabilityState> state) {
        this.state = state;
        return this;
    }

    public GitLabPipelineSecurityReportFindingsFilterBuilder sort(final GitLabPipelineSecurityReportFindingSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabPipelineSecurityReportFindingsFilter build() {
        return new GitLabPipelineSecurityReportFindingsFilter(reportType, severity, scanner, state, sort);
    }
}
