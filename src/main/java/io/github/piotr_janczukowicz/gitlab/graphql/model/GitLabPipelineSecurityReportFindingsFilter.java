package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabPipelineSecurityReportFindingsFilter(
        @Nullable List<String> reportType,
        @Nullable List<String> severity,
        @Nullable List<String> scanner,
        @Nullable List<GitLabVulnerabilityState> state,
        @Nullable GitLabPipelineSecurityReportFindingSort sort) {
    public GitLabPipelineSecurityReportFindingsFilter {
        reportType = ListUtils.copy(reportType);
        severity = ListUtils.copy(severity);
        scanner = ListUtils.copy(scanner);
        state = ListUtils.copy(state);
    }
}
