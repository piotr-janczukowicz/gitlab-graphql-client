package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder {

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

    private GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder() {}

    public static GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder builder() {
        return new GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder();
    }

    public static GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder builder(final GitLabCurrentUserReviewRequestedMergeRequestsFilter from) {
        return new GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder()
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

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder approver(final List<String> approver) {
        this.approver = approver;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder approvedBy(final List<String> approvedBy) {
        this.approvedBy = approvedBy;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder releaseTag(final String releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder mergedBy(final String mergedBy) {
        this.mergedBy = mergedBy;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder or(final GitLabUnionedMergeRequestFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder sourceBranches(final List<String> sourceBranches) {
        this.sourceBranches = sourceBranches;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder targetBranches(final List<String> targetBranches) {
        this.targetBranches = targetBranches;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder state(final GitLabMergeRequestState state) {
        this.state = state;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder blobPath(final String blobPath) {
        this.blobPath = blobPath;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder deployedAfter(final Instant deployedAfter) {
        this.deployedAfter = deployedAfter;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder deployedBefore(final Instant deployedBefore) {
        this.deployedBefore = deployedBefore;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder deploymentId(final String deploymentId) {
        this.deploymentId = deploymentId;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder environmentName(final String environmentName) {
        this.environmentName = environmentName;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder ignoredReviewerUsername(final String ignoredReviewerUsername) {
        this.ignoredReviewerUsername = ignoredReviewerUsername;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder mergedAfter(final Instant mergedAfter) {
        this.mergedAfter = mergedAfter;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder mergedBefore(final Instant mergedBefore) {
        this.mergedBefore = mergedBefore;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder milestoneWildcardId(final GitLabMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder reviewState(final GitLabMergeRequestReviewState reviewState) {
        this.reviewState = reviewState;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder reviewStates(final List<GitLabMergeRequestReviewState> reviewStates) {
        this.reviewStates = reviewStates;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder not(final GitLabMergeRequestsResolverNegatedParams not) {
        this.not = not;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder sort(final GitLabMergeRequestSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder assigneeUsername(final String assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder assigneeWildcardId(final GitLabAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabCurrentUserReviewRequestedMergeRequestsFilter build() {
        return new GitLabCurrentUserReviewRequestedMergeRequestsFilter(search, in, approver, approvedBy, releaseTag, iids, mergedBy, myReactionEmoji, or, sourceBranches, targetBranches, state, draft, blobPath, closedAfter, closedBefore, createdAfter, createdBefore, deployedAfter, deployedBefore, deploymentId, environmentName, updatedAfter, updatedBefore, ignoredReviewerUsername, labelName, labels, mergedAfter, mergedBefore, milestoneTitle, milestoneWildcardId, reviewState, reviewStates, subscribed, not, sort, groupId, projectPath, projectId, includeArchived, authorUsername, assigneeUsername, assigneeUsernames, assigneeWildcardId);
    }
}
