package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabPipelineJobsFilter(
        @Nullable GitLabCiJobKind jobKind,
        @Nullable Boolean retried,
        @Nullable List<GitLabSecurityReportTypeEnum> securityReportTypes,
        @Nullable List<GitLabCiJobStatus> statuses,
        @Nullable List<String> whenExecuted) {
    public GitLabPipelineJobsFilter {
        securityReportTypes = ListUtils.copy(securityReportTypes);
        statuses = ListUtils.copy(statuses);
        whenExecuted = ListUtils.copy(whenExecuted);
    }
}
