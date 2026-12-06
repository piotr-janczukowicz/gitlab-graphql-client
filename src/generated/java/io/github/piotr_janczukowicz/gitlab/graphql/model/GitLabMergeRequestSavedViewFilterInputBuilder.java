package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabMergeRequestSavedViewFilterInputBuilder {

    private List<String> approvedBy;
    private List<String> assigneeUsernames;
    private String authorUsername;
    private Boolean draft;
    private List<String> labelName;
    private Instant mergedAfter;
    private Instant mergedBefore;
    private String milestoneTitle;
    private GitLabMergeRequestSavedViewNegatedFilterInput not;
    private String reviewerUsername;
    private GitLabMergeRequestSort sort;
    private List<String> sourceBranches;
    private GitLabMergeRequestState state;
    private List<String> targetBranches;

    private GitLabMergeRequestSavedViewFilterInputBuilder() {}

    public static GitLabMergeRequestSavedViewFilterInputBuilder builder() {
        return new GitLabMergeRequestSavedViewFilterInputBuilder();
    }

    public static GitLabMergeRequestSavedViewFilterInputBuilder builder(final GitLabMergeRequestSavedViewFilterInput from) {
        return new GitLabMergeRequestSavedViewFilterInputBuilder()
                .approvedBy(from.approvedBy())
                .assigneeUsernames(from.assigneeUsernames())
                .authorUsername(from.authorUsername())
                .draft(from.draft())
                .labelName(from.labelName())
                .mergedAfter(from.mergedAfter())
                .mergedBefore(from.mergedBefore())
                .milestoneTitle(from.milestoneTitle())
                .not(from.not())
                .reviewerUsername(from.reviewerUsername())
                .sort(from.sort())
                .sourceBranches(from.sourceBranches())
                .state(from.state())
                .targetBranches(from.targetBranches());
    }

    public GitLabMergeRequestSavedViewFilterInputBuilder approvedBy(final List<String> approvedBy) {
        this.approvedBy = approvedBy;
        return this;
    }

    public GitLabMergeRequestSavedViewFilterInputBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabMergeRequestSavedViewFilterInputBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabMergeRequestSavedViewFilterInputBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitLabMergeRequestSavedViewFilterInputBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabMergeRequestSavedViewFilterInputBuilder mergedAfter(final Instant mergedAfter) {
        this.mergedAfter = mergedAfter;
        return this;
    }

    public GitLabMergeRequestSavedViewFilterInputBuilder mergedBefore(final Instant mergedBefore) {
        this.mergedBefore = mergedBefore;
        return this;
    }

    public GitLabMergeRequestSavedViewFilterInputBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabMergeRequestSavedViewFilterInputBuilder not(final GitLabMergeRequestSavedViewNegatedFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabMergeRequestSavedViewFilterInputBuilder reviewerUsername(final String reviewerUsername) {
        this.reviewerUsername = reviewerUsername;
        return this;
    }

    public GitLabMergeRequestSavedViewFilterInputBuilder sort(final GitLabMergeRequestSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestSavedViewFilterInputBuilder sourceBranches(final List<String> sourceBranches) {
        this.sourceBranches = sourceBranches;
        return this;
    }

    public GitLabMergeRequestSavedViewFilterInputBuilder state(final GitLabMergeRequestState state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestSavedViewFilterInputBuilder targetBranches(final List<String> targetBranches) {
        this.targetBranches = targetBranches;
        return this;
    }

    public GitLabMergeRequestSavedViewFilterInput build() {
        return new GitLabMergeRequestSavedViewFilterInput(approvedBy, assigneeUsernames, authorUsername, draft, labelName, mergedAfter, mergedBefore, milestoneTitle, not, reviewerUsername, sort, sourceBranches, state, targetBranches);
    }
}
