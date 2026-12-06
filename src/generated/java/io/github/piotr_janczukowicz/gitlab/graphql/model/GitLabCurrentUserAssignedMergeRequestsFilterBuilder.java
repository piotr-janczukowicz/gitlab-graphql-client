package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabCurrentUserAssignedMergeRequestsFilterBuilder {

    private String search;
    private List<GitLabIssuableSearchableField> in;
    private List<String> approver;
    private List<String> approvedBy;
    private String releaseTag;
    private List<String> iids;
    private String mergedBy;
    private String myReactionEmoji;
    private GitLabUnionedMergeRequestFilterInput or;
    private List<String> sourceBranches;
    private List<String> targetBranches;
    private GitLabMergeRequestState state;
    private Boolean draft;
    private String blobPath;
    private Instant closedAfter;
    private Instant closedBefore;
    private Instant createdAfter;
    private Instant createdBefore;
    private Instant deployedAfter;
    private Instant deployedBefore;
    private String deploymentId;
    private String environmentName;
    private Instant updatedAfter;
    private Instant updatedBefore;
    private String ignoredReviewerUsername;
    private List<String> labelName;
    private List<String> labels;
    private Instant mergedAfter;
    private Instant mergedBefore;
    private String milestoneTitle;
    private GitLabMilestoneWildcardId milestoneWildcardId;
    private GitLabMergeRequestReviewState reviewState;
    private List<GitLabMergeRequestReviewState> reviewStates;
    private GitLabSubscriptionStatus subscribed;
    private GitLabMergeRequestsResolverNegatedParams not;
    private GitLabMergeRequestSort sort;
    private String groupId;
    private String projectPath;
    private String projectId;
    private Boolean includeArchived;
    private String authorUsername;
    private String reviewerUsername;
    private GitLabReviewerWildcardId reviewerWildcardId;

    private GitLabCurrentUserAssignedMergeRequestsFilterBuilder() {}

    public static GitLabCurrentUserAssignedMergeRequestsFilterBuilder builder() {
        return new GitLabCurrentUserAssignedMergeRequestsFilterBuilder();
    }

    public static GitLabCurrentUserAssignedMergeRequestsFilterBuilder builder(final GitLabCurrentUserAssignedMergeRequestsFilter from) {
        return new GitLabCurrentUserAssignedMergeRequestsFilterBuilder()
                .search(from.search())
                .in(from.in())
                .approver(from.approver())
                .approvedBy(from.approvedBy())
                .releaseTag(from.releaseTag())
                .iids(from.iids())
                .mergedBy(from.mergedBy())
                .myReactionEmoji(from.myReactionEmoji())
                .or(from.or())
                .sourceBranches(from.sourceBranches())
                .targetBranches(from.targetBranches())
                .state(from.state())
                .draft(from.draft())
                .blobPath(from.blobPath())
                .closedAfter(from.closedAfter())
                .closedBefore(from.closedBefore())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .deployedAfter(from.deployedAfter())
                .deployedBefore(from.deployedBefore())
                .deploymentId(from.deploymentId())
                .environmentName(from.environmentName())
                .updatedAfter(from.updatedAfter())
                .updatedBefore(from.updatedBefore())
                .ignoredReviewerUsername(from.ignoredReviewerUsername())
                .labelName(from.labelName())
                .labels(from.labels())
                .mergedAfter(from.mergedAfter())
                .mergedBefore(from.mergedBefore())
                .milestoneTitle(from.milestoneTitle())
                .milestoneWildcardId(from.milestoneWildcardId())
                .reviewState(from.reviewState())
                .reviewStates(from.reviewStates())
                .subscribed(from.subscribed())
                .not(from.not())
                .sort(from.sort())
                .groupId(from.groupId())
                .projectPath(from.projectPath())
                .projectId(from.projectId())
                .includeArchived(from.includeArchived())
                .authorUsername(from.authorUsername())
                .reviewerUsername(from.reviewerUsername())
                .reviewerWildcardId(from.reviewerWildcardId());
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder approver(final List<String> approver) {
        this.approver = approver;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder approvedBy(final List<String> approvedBy) {
        this.approvedBy = approvedBy;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder releaseTag(final String releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder mergedBy(final String mergedBy) {
        this.mergedBy = mergedBy;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder or(final GitLabUnionedMergeRequestFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder sourceBranches(final List<String> sourceBranches) {
        this.sourceBranches = sourceBranches;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder targetBranches(final List<String> targetBranches) {
        this.targetBranches = targetBranches;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder state(final GitLabMergeRequestState state) {
        this.state = state;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder blobPath(final String blobPath) {
        this.blobPath = blobPath;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder deployedAfter(final Instant deployedAfter) {
        this.deployedAfter = deployedAfter;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder deployedBefore(final Instant deployedBefore) {
        this.deployedBefore = deployedBefore;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder deploymentId(final String deploymentId) {
        this.deploymentId = deploymentId;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder environmentName(final String environmentName) {
        this.environmentName = environmentName;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder ignoredReviewerUsername(final String ignoredReviewerUsername) {
        this.ignoredReviewerUsername = ignoredReviewerUsername;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder mergedAfter(final Instant mergedAfter) {
        this.mergedAfter = mergedAfter;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder mergedBefore(final Instant mergedBefore) {
        this.mergedBefore = mergedBefore;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder milestoneWildcardId(final GitLabMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder reviewState(final GitLabMergeRequestReviewState reviewState) {
        this.reviewState = reviewState;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder reviewStates(final List<GitLabMergeRequestReviewState> reviewStates) {
        this.reviewStates = reviewStates;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder not(final GitLabMergeRequestsResolverNegatedParams not) {
        this.not = not;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder sort(final GitLabMergeRequestSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder reviewerUsername(final String reviewerUsername) {
        this.reviewerUsername = reviewerUsername;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilterBuilder reviewerWildcardId(final GitLabReviewerWildcardId reviewerWildcardId) {
        this.reviewerWildcardId = reviewerWildcardId;
        return this;
    }

    public GitLabCurrentUserAssignedMergeRequestsFilter build() {
        return new GitLabCurrentUserAssignedMergeRequestsFilter(search, in, approver, approvedBy, releaseTag, iids, mergedBy, myReactionEmoji, or, sourceBranches, targetBranches, state, draft, blobPath, closedAfter, closedBefore, createdAfter, createdBefore, deployedAfter, deployedBefore, deploymentId, environmentName, updatedAfter, updatedBefore, ignoredReviewerUsername, labelName, labels, mergedAfter, mergedBefore, milestoneTitle, milestoneWildcardId, reviewState, reviewStates, subscribed, not, sort, groupId, projectPath, projectId, includeArchived, authorUsername, reviewerUsername, reviewerWildcardId);
    }
}
