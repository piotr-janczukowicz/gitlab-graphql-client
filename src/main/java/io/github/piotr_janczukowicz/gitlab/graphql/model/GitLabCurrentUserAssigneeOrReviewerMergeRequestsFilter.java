package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabCurrentUserAssigneeOrReviewerMergeRequestsFilter(
        @Nullable String search,
        @Nullable List<GitLabIssuableSearchableField> in,
        @Nullable List<String> approver,
        @Nullable List<String> approvedBy,
        @Nullable String releaseTag,
        @Nullable List<String> iids,
        @Nullable String mergedBy,
        @Nullable String myReactionEmoji,
        @Nullable GitLabUnionedMergeRequestFilterInput or,
        @Nullable List<String> sourceBranches,
        @Nullable List<String> targetBranches,
        @Nullable GitLabMergeRequestState state,
        @Nullable Boolean draft,
        @Experimental @Nullable String blobPath,
        @Nullable Instant closedAfter,
        @Nullable Instant closedBefore,
        @Nullable Instant createdAfter,
        @Nullable Instant createdBefore,
        @Nullable Instant deployedAfter,
        @Nullable Instant deployedBefore,
        @Nullable String deploymentId,
        @Nullable String environmentName,
        @Nullable Instant updatedAfter,
        @Nullable Instant updatedBefore,
        @Experimental @Nullable String ignoredReviewerUsername,
        @Nullable List<String> labelName,
        @Deprecated(since = "17.1") @Nullable List<String> labels,
        @Nullable Instant mergedAfter,
        @Nullable Instant mergedBefore,
        @Nullable String milestoneTitle,
        @Nullable GitLabMilestoneWildcardId milestoneWildcardId,
        @Nullable GitLabMergeRequestReviewState reviewState,
        @Nullable List<GitLabMergeRequestReviewState> reviewStates,
        @Nullable GitLabSubscriptionStatus subscribed,
        @Experimental @Nullable GitLabMergeRequestsResolverNegatedParams not,
        @Nullable GitLabMergeRequestSort sort,
        @Nullable String groupId,
        @Nullable String projectPath,
        @Nullable String projectId,
        @Nullable Boolean includeArchived,
        @Nullable List<GitLabMergeRequestReviewState> assignedReviewStates,
        @Nullable List<GitLabMergeRequestReviewState> reviewerReviewStates) {
    public GitLabCurrentUserAssigneeOrReviewerMergeRequestsFilter {
        in = ListUtils.copy(in);
        approver = ListUtils.copy(approver);
        approvedBy = ListUtils.copy(approvedBy);
        iids = ListUtils.copy(iids);
        sourceBranches = ListUtils.copy(sourceBranches);
        targetBranches = ListUtils.copy(targetBranches);
        labelName = ListUtils.copy(labelName);
        labels = ListUtils.copy(labels);
        reviewStates = ListUtils.copy(reviewStates);
        assignedReviewStates = ListUtils.copy(assignedReviewStates);
        reviewerReviewStates = ListUtils.copy(reviewerReviewStates);
    }
}
