package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder {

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
    private String assigneeUsername;
    private List<String> assigneeUsernames;
    private GitLabAssigneeWildcardId assigneeWildcardId;
    private String reviewerUsername;
    private GitLabReviewerWildcardId reviewerWildcardId;
    private Boolean includeAssigned;

    private GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder() {}

    public static GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder builder() {
        return new GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder();
    }

    public static GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder builder(final GitLabAutocompletedUserAuthoredMergeRequestsFilter from) {
        return new GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder()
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
                .assigneeUsername(from.assigneeUsername())
                .assigneeUsernames(from.assigneeUsernames())
                .assigneeWildcardId(from.assigneeWildcardId())
                .reviewerUsername(from.reviewerUsername())
                .reviewerWildcardId(from.reviewerWildcardId())
                .includeAssigned(from.includeAssigned());
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder approver(final List<String> approver) {
        this.approver = approver;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder approvedBy(final List<String> approvedBy) {
        this.approvedBy = approvedBy;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder releaseTag(final String releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder mergedBy(final String mergedBy) {
        this.mergedBy = mergedBy;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder or(final GitLabUnionedMergeRequestFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder sourceBranches(final List<String> sourceBranches) {
        this.sourceBranches = sourceBranches;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder targetBranches(final List<String> targetBranches) {
        this.targetBranches = targetBranches;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder state(final GitLabMergeRequestState state) {
        this.state = state;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder blobPath(final String blobPath) {
        this.blobPath = blobPath;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder deployedAfter(final Instant deployedAfter) {
        this.deployedAfter = deployedAfter;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder deployedBefore(final Instant deployedBefore) {
        this.deployedBefore = deployedBefore;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder deploymentId(final String deploymentId) {
        this.deploymentId = deploymentId;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder environmentName(final String environmentName) {
        this.environmentName = environmentName;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder ignoredReviewerUsername(final String ignoredReviewerUsername) {
        this.ignoredReviewerUsername = ignoredReviewerUsername;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder mergedAfter(final Instant mergedAfter) {
        this.mergedAfter = mergedAfter;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder mergedBefore(final Instant mergedBefore) {
        this.mergedBefore = mergedBefore;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder milestoneWildcardId(final GitLabMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder reviewState(final GitLabMergeRequestReviewState reviewState) {
        this.reviewState = reviewState;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder reviewStates(final List<GitLabMergeRequestReviewState> reviewStates) {
        this.reviewStates = reviewStates;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder not(final GitLabMergeRequestsResolverNegatedParams not) {
        this.not = not;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder sort(final GitLabMergeRequestSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder assigneeUsername(final String assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder assigneeWildcardId(final GitLabAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder reviewerUsername(final String reviewerUsername) {
        this.reviewerUsername = reviewerUsername;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder reviewerWildcardId(final GitLabReviewerWildcardId reviewerWildcardId) {
        this.reviewerWildcardId = reviewerWildcardId;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder includeAssigned(final Boolean includeAssigned) {
        this.includeAssigned = includeAssigned;
        return this;
    }

    public GitLabAutocompletedUserAuthoredMergeRequestsFilter build() {
        return new GitLabAutocompletedUserAuthoredMergeRequestsFilter(search, in, approver, approvedBy, releaseTag, iids, mergedBy, myReactionEmoji, or, sourceBranches, targetBranches, state, draft, blobPath, closedAfter, closedBefore, createdAfter, createdBefore, deployedAfter, deployedBefore, deploymentId, environmentName, updatedAfter, updatedBefore, ignoredReviewerUsername, labelName, labels, mergedAfter, mergedBefore, milestoneTitle, milestoneWildcardId, reviewState, reviewStates, subscribed, not, sort, groupId, projectPath, projectId, includeArchived, assigneeUsername, assigneeUsernames, assigneeWildcardId, reviewerUsername, reviewerWildcardId, includeAssigned);
    }
}
