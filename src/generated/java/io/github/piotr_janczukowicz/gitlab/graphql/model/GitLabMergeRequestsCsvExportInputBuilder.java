package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabMergeRequestsCsvExportInputBuilder {

    private String clientMutationId;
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
    private String assigneeUsername;
    private List<String> assigneeUsernames;
    private GitLabAssigneeWildcardId assigneeWildcardId;
    private String authorUsername;
    private String reviewerUsername;
    private GitLabReviewerWildcardId reviewerWildcardId;
    private String projectPath;

    private GitLabMergeRequestsCsvExportInputBuilder() {}

    public static GitLabMergeRequestsCsvExportInputBuilder builder() {
        return new GitLabMergeRequestsCsvExportInputBuilder();
    }

    public static GitLabMergeRequestsCsvExportInputBuilder builder(final GitLabMergeRequestsCsvExportInput from) {
        return new GitLabMergeRequestsCsvExportInputBuilder()
                .clientMutationId(from.clientMutationId())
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
                .assigneeUsername(from.assigneeUsername())
                .assigneeUsernames(from.assigneeUsernames())
                .assigneeWildcardId(from.assigneeWildcardId())
                .authorUsername(from.authorUsername())
                .reviewerUsername(from.reviewerUsername())
                .reviewerWildcardId(from.reviewerWildcardId())
                .projectPath(from.projectPath());
    }

    public GitLabMergeRequestsCsvExportInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder approver(final List<String> approver) {
        this.approver = approver;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder approvedBy(final List<String> approvedBy) {
        this.approvedBy = approvedBy;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder releaseTag(final String releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder mergedBy(final String mergedBy) {
        this.mergedBy = mergedBy;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder or(final GitLabUnionedMergeRequestFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder sourceBranches(final List<String> sourceBranches) {
        this.sourceBranches = sourceBranches;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder targetBranches(final List<String> targetBranches) {
        this.targetBranches = targetBranches;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder state(final GitLabMergeRequestState state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder blobPath(final String blobPath) {
        this.blobPath = blobPath;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder deployedAfter(final Instant deployedAfter) {
        this.deployedAfter = deployedAfter;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder deployedBefore(final Instant deployedBefore) {
        this.deployedBefore = deployedBefore;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder deploymentId(final String deploymentId) {
        this.deploymentId = deploymentId;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder environmentName(final String environmentName) {
        this.environmentName = environmentName;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder ignoredReviewerUsername(final String ignoredReviewerUsername) {
        this.ignoredReviewerUsername = ignoredReviewerUsername;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder mergedAfter(final Instant mergedAfter) {
        this.mergedAfter = mergedAfter;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder mergedBefore(final Instant mergedBefore) {
        this.mergedBefore = mergedBefore;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder milestoneWildcardId(final GitLabMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder reviewState(final GitLabMergeRequestReviewState reviewState) {
        this.reviewState = reviewState;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder reviewStates(final List<GitLabMergeRequestReviewState> reviewStates) {
        this.reviewStates = reviewStates;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder not(final GitLabMergeRequestsResolverNegatedParams not) {
        this.not = not;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder assigneeUsername(final String assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder assigneeWildcardId(final GitLabAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder reviewerUsername(final String reviewerUsername) {
        this.reviewerUsername = reviewerUsername;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder reviewerWildcardId(final GitLabReviewerWildcardId reviewerWildcardId) {
        this.reviewerWildcardId = reviewerWildcardId;
        return this;
    }

    public GitLabMergeRequestsCsvExportInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestsCsvExportInput build() {
        return new GitLabMergeRequestsCsvExportInput(clientMutationId, search, in, approver, approvedBy, releaseTag, iids, mergedBy, myReactionEmoji, or, sourceBranches, targetBranches, state, draft, blobPath, closedAfter, closedBefore, createdAfter, createdBefore, deployedAfter, deployedBefore, deploymentId, environmentName, updatedAfter, updatedBefore, ignoredReviewerUsername, labelName, labels, mergedAfter, mergedBefore, milestoneTitle, milestoneWildcardId, reviewState, reviewStates, subscribed, not, assigneeUsername, assigneeUsernames, assigneeWildcardId, authorUsername, reviewerUsername, reviewerWildcardId, projectPath);
    }
}
