package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestsResolverNegatedParamsBuilder {

    private List<String> approvedBy;
    private List<String> assigneeUsernames;
    private String authorUsername;
    private List<String> labelName;
    private List<String> labels;
    private String milestoneTitle;
    private String myReactionEmoji;
    private Boolean onlyReviewer;
    private String releaseTag;
    private List<GitLabMergeRequestReviewState> reviewStates;
    private String reviewerUsername;
    private List<String> sourceBranches;
    private List<String> targetBranches;

    private GitLabMergeRequestsResolverNegatedParamsBuilder() {}

    public static GitLabMergeRequestsResolverNegatedParamsBuilder builder() {
        return new GitLabMergeRequestsResolverNegatedParamsBuilder();
    }

    public static GitLabMergeRequestsResolverNegatedParamsBuilder builder(final GitLabMergeRequestsResolverNegatedParams from) {
        return new GitLabMergeRequestsResolverNegatedParamsBuilder()
                .approvedBy(from.approvedBy())
                .assigneeUsernames(from.assigneeUsernames())
                .authorUsername(from.authorUsername())
                .labelName(from.labelName())
                .labels(from.labels())
                .milestoneTitle(from.milestoneTitle())
                .myReactionEmoji(from.myReactionEmoji())
                .onlyReviewer(from.onlyReviewer())
                .releaseTag(from.releaseTag())
                .reviewStates(from.reviewStates())
                .reviewerUsername(from.reviewerUsername())
                .sourceBranches(from.sourceBranches())
                .targetBranches(from.targetBranches());
    }

    public GitLabMergeRequestsResolverNegatedParamsBuilder approvedBy(final List<String> approvedBy) {
        this.approvedBy = approvedBy;
        return this;
    }

    public GitLabMergeRequestsResolverNegatedParamsBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabMergeRequestsResolverNegatedParamsBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabMergeRequestsResolverNegatedParamsBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabMergeRequestsResolverNegatedParamsBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabMergeRequestsResolverNegatedParamsBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabMergeRequestsResolverNegatedParamsBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabMergeRequestsResolverNegatedParamsBuilder onlyReviewer(final Boolean onlyReviewer) {
        this.onlyReviewer = onlyReviewer;
        return this;
    }

    public GitLabMergeRequestsResolverNegatedParamsBuilder releaseTag(final String releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabMergeRequestsResolverNegatedParamsBuilder reviewStates(final List<GitLabMergeRequestReviewState> reviewStates) {
        this.reviewStates = reviewStates;
        return this;
    }

    public GitLabMergeRequestsResolverNegatedParamsBuilder reviewerUsername(final String reviewerUsername) {
        this.reviewerUsername = reviewerUsername;
        return this;
    }

    public GitLabMergeRequestsResolverNegatedParamsBuilder sourceBranches(final List<String> sourceBranches) {
        this.sourceBranches = sourceBranches;
        return this;
    }

    public GitLabMergeRequestsResolverNegatedParamsBuilder targetBranches(final List<String> targetBranches) {
        this.targetBranches = targetBranches;
        return this;
    }

    public GitLabMergeRequestsResolverNegatedParams build() {
        return new GitLabMergeRequestsResolverNegatedParams(approvedBy, assigneeUsernames, authorUsername, labelName, labels, milestoneTitle, myReactionEmoji, onlyReviewer, releaseTag, reviewStates, reviewerUsername, sourceBranches, targetBranches);
    }
}
