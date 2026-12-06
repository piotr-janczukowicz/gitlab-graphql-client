package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabMergeRequestsCsvExportInput(
        @Nullable String clientMutationId,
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
        @Nullable String assigneeUsername,
        @Nullable List<String> assigneeUsernames,
        @Nullable GitLabAssigneeWildcardId assigneeWildcardId,
        @Nullable String authorUsername,
        @Nullable String reviewerUsername,
        @Nullable GitLabReviewerWildcardId reviewerWildcardId,
        String projectPath) {
    public GitLabMergeRequestsCsvExportInput {
        in = ListUtils.copy(in);
        approver = ListUtils.copy(approver);
        approvedBy = ListUtils.copy(approvedBy);
        iids = ListUtils.copy(iids);
        sourceBranches = ListUtils.copy(sourceBranches);
        targetBranches = ListUtils.copy(targetBranches);
        labelName = ListUtils.copy(labelName);
        labels = ListUtils.copy(labels);
        reviewStates = ListUtils.copy(reviewStates);
        assigneeUsernames = ListUtils.copy(assigneeUsernames);
        requireNonNull(projectPath, "projectPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("search", search)
                .values("in", in, GitLabIssuableSearchableField::value)
                .value("approver", approver)
                .value("approvedBy", approvedBy)
                .value("releaseTag", releaseTag)
                .value("iids", iids)
                .value("mergedBy", mergedBy)
                .value("myReactionEmoji", myReactionEmoji)
                .value("or", or, GitLabUnionedMergeRequestFilterInput::toVariable)
                .value("sourceBranches", sourceBranches)
                .value("targetBranches", targetBranches)
                .value("state", state, GitLabMergeRequestState::value)
                .value("draft", draft)
                .value("blobPath", blobPath)
                .value("closedAfter", closedAfter, Object::toString)
                .value("closedBefore", closedBefore, Object::toString)
                .value("createdAfter", createdAfter, Object::toString)
                .value("createdBefore", createdBefore, Object::toString)
                .value("deployedAfter", deployedAfter, Object::toString)
                .value("deployedBefore", deployedBefore, Object::toString)
                .value("deploymentId", deploymentId)
                .value("environmentName", environmentName)
                .value("updatedAfter", updatedAfter, Object::toString)
                .value("updatedBefore", updatedBefore, Object::toString)
                .value("ignoredReviewerUsername", ignoredReviewerUsername)
                .value("labelName", labelName)
                .value("labels", labels)
                .value("mergedAfter", mergedAfter, Object::toString)
                .value("mergedBefore", mergedBefore, Object::toString)
                .value("milestoneTitle", milestoneTitle)
                .value("milestoneWildcardId", milestoneWildcardId, GitLabMilestoneWildcardId::value)
                .value("reviewState", reviewState, GitLabMergeRequestReviewState::value)
                .values("reviewStates", reviewStates, GitLabMergeRequestReviewState::value)
                .value("subscribed", subscribed, GitLabSubscriptionStatus::value)
                .value("not", not, GitLabMergeRequestsResolverNegatedParams::toVariable)
                .value("assigneeUsername", assigneeUsername)
                .value("assigneeUsernames", assigneeUsernames)
                .value("assigneeWildcardId", assigneeWildcardId, GitLabAssigneeWildcardId::value)
                .value("authorUsername", authorUsername)
                .value("reviewerUsername", reviewerUsername)
                .value("reviewerWildcardId", reviewerWildcardId, GitLabReviewerWildcardId::value)
                .value("projectPath", projectPath)
                .build();
    }
}
