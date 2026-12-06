package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilter(
        @Nullable Integer addGroupId,
        @Nullable List<String> addUserEmails,
        @Nullable List<Integer> addUserIds,
        @Nullable Integer memberRoleId) {
    public GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilter {
        addUserEmails = ListUtils.copy(addUserEmails);
        addUserIds = ListUtils.copy(addUserIds);
    }
}
