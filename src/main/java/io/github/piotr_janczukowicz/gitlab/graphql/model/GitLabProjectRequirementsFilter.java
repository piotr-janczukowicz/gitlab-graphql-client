package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabProjectRequirementsFilter(
        @Nullable GitLabSort sort,
        @Nullable GitLabRequirementState state,
        @Nullable String search,
        @Nullable List<String> authorUsername,
        @Deprecated(since = "15.8") @Nullable String iid,
        @Deprecated(since = "15.8") @Nullable List<String> iids,
        @Nullable String workItemIid,
        @Nullable List<String> workItemIids,
        @Nullable GitLabRequirementStatusFilter lastTestReportState) {
    public GitLabProjectRequirementsFilter {
        authorUsername = ListUtils.copy(authorUsername);
        iids = ListUtils.copy(iids);
        workItemIids = ListUtils.copy(workItemIids);
    }
}
