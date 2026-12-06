package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabProjectIssuesFilter(
        @Nullable String search,
        @Nullable List<GitLabIssuableSearchableField> in,
        @Nullable String assigneeId,
        @Deprecated(since = "13.11") @Nullable String assigneeUsername,
        @Nullable List<String> assigneeUsernames,
        @Nullable GitLabAssigneeWildcardId assigneeWildcardId,
        @Nullable String authorUsername,
        @Nullable Instant closedAfter,
        @Nullable Instant closedBefore,
        @Nullable Boolean confidential,
        @Nullable Instant createdAfter,
        @Nullable Instant createdBefore,
        @Nullable String crmContactId,
        @Nullable String crmOrganizationId,
        @Nullable Instant dueAfter,
        @Nullable Instant dueBefore,
        @Nullable String iid,
        @Nullable List<String> iids,
        @Nullable List<String> labelName,
        @Nullable List<String> milestoneTitle,
        @Nullable GitLabMilestoneWildcardId milestoneWildcardId,
        @Nullable String myReactionEmoji,
        @Nullable GitLabNegatedIssueFilterInput not,
        @Nullable GitLabUnionedIssueFilterInput or,
        @Nullable GitLabSubscriptionStatus subscribed,
        @Nullable List<GitLabIssueType> types,
        @Nullable Instant updatedAfter,
        @Nullable Instant updatedBefore,
        @Nullable List<String> workItemTypeIds,
        @Experimental @Nullable List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField,
        @Nullable String epicId,
        @Nullable GitLabEpicWildcardId epicWildcardId,
        @Nullable Boolean includeSubepics,
        @Nullable List<String> iterationId,
        @Nullable String iterationTitle,
        @Nullable GitLabIterationWildcardId iterationWildcardId,
        @Nullable List<String> iterationCadenceId,
        @Nullable String weight,
        @Nullable GitLabWeightWildcardId weightWildcardId,
        @Nullable GitLabHealthStatusFilter healthStatusFilter,
        @Experimental @Nullable GitLabWorkItemWidgetStatusFilterInput status,
        @Nullable GitLabIssueSort sort,
        @Nullable GitLabIssuableState state,
        @Deprecated(since = "15.4") @Nullable GitLabHealthStatus healthStatus,
        @Nullable List<String> releaseTag,
        @Nullable GitLabReleaseTagWildcardId releaseTagWildcardId) {
    public GitLabProjectIssuesFilter {
        in = ListUtils.copy(in);
        assigneeUsernames = ListUtils.copy(assigneeUsernames);
        iids = ListUtils.copy(iids);
        labelName = ListUtils.copy(labelName);
        milestoneTitle = ListUtils.copy(milestoneTitle);
        types = ListUtils.copy(types);
        workItemTypeIds = ListUtils.copy(workItemTypeIds);
        customField = ListUtils.copy(customField);
        iterationId = ListUtils.copy(iterationId);
        iterationCadenceId = ListUtils.copy(iterationCadenceId);
        releaseTag = ListUtils.copy(releaseTag);
    }
}
