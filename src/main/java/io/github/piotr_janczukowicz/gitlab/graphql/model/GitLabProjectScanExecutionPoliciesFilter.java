package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabProjectScanExecutionPoliciesFilter(
        @Nullable List<GitLabSecurityReportTypeEnum> actionScanTypes,
        @Nullable GitLabSecurityPolicyRelationType relationship,
        @Nullable Boolean includeUnscoped,
        @Nullable Boolean deduplicatePolicies) {
    public GitLabProjectScanExecutionPoliciesFilter {
        actionScanTypes = ListUtils.copy(actionScanTypes);
    }
}
