package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder {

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
    private String assigneeUsername;
    private List<String> assigneeUsernames;
    private GitLabAssigneeWildcardId assigneeWildcardId;

    private GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder() {}

    public static GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder builder() {
        return new GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder();
    }

    public static GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder builder(final GitLabAutocompletedUserReviewRequestedMergeRequestsFilter from) {
        return new GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder()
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
                .assigneeUsername(from.assigneeUsername())
                .assigneeUsernames(from.assigneeUsernames())
                .assigneeWildcardId(from.assigneeWildcardId());
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder approver(final List<String> approver) {
        this.approver = approver;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder approvedBy(final List<String> approvedBy) {
        this.approvedBy = approvedBy;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder releaseTag(final String releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder mergedBy(final String mergedBy) {
        this.mergedBy = mergedBy;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder or(final GitLabUnionedMergeRequestFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder sourceBranches(final List<String> sourceBranches) {
        this.sourceBranches = sourceBranches;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder targetBranches(final List<String> targetBranches) {
        this.targetBranches = targetBranches;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder state(final GitLabMergeRequestState state) {
        this.state = state;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder blobPath(final String blobPath) {
        this.blobPath = blobPath;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder deployedAfter(final Instant deployedAfter) {
        this.deployedAfter = deployedAfter;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder deployedBefore(final Instant deployedBefore) {
        this.deployedBefore = deployedBefore;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder deploymentId(final String deploymentId) {
        this.deploymentId = deploymentId;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder environmentName(final String environmentName) {
        this.environmentName = environmentName;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder ignoredReviewerUsername(final String ignoredReviewerUsername) {
        this.ignoredReviewerUsername = ignoredReviewerUsername;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder mergedAfter(final Instant mergedAfter) {
        this.mergedAfter = mergedAfter;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder mergedBefore(final Instant mergedBefore) {
        this.mergedBefore = mergedBefore;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder milestoneWildcardId(final GitLabMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder reviewState(final GitLabMergeRequestReviewState reviewState) {
        this.reviewState = reviewState;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder reviewStates(final List<GitLabMergeRequestReviewState> reviewStates) {
        this.reviewStates = reviewStates;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder not(final GitLabMergeRequestsResolverNegatedParams not) {
        this.not = not;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder sort(final GitLabMergeRequestSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder assigneeUsername(final String assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder assigneeWildcardId(final GitLabAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabAutocompletedUserReviewRequestedMergeRequestsFilter build() {
        return new GitLabAutocompletedUserReviewRequestedMergeRequestsFilter(search, in, approver, approvedBy, releaseTag, iids, mergedBy, myReactionEmoji, or, sourceBranches, targetBranches, state, draft, blobPath, closedAfter, closedBefore, createdAfter, createdBefore, deployedAfter, deployedBefore, deploymentId, environmentName, updatedAfter, updatedBefore, ignoredReviewerUsername, labelName, labels, mergedAfter, mergedBefore, milestoneTitle, milestoneWildcardId, reviewState, reviewStates, subscribed, not, sort, groupId, projectPath, projectId, includeArchived, authorUsername, assigneeUsername, assigneeUsernames, assigneeWildcardId);
    }
}
