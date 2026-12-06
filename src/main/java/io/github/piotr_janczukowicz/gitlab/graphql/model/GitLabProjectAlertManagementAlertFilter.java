package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabProjectAlertManagementAlertFilter(
        @Nullable String iid,
        @Nullable List<GitLabAlertManagementStatus> statuses,
        @Nullable GitLabAlertManagementAlertSort sort,
        @Nullable GitLabAlertManagementDomainFilter domain,
        @Nullable String search,
        @Nullable String assigneeUsername) {
    public GitLabProjectAlertManagementAlertFilter {
        statuses = ListUtils.copy(statuses);
    }
}
