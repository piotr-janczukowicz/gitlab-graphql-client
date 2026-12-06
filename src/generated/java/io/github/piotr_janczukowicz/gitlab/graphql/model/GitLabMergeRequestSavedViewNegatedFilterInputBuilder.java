package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestSavedViewNegatedFilterInputBuilder {

    private List<String> approvedBy;
    private List<String> assigneeUsernames;
    private String authorUsername;
    private List<String> labelName;
    private String milestoneTitle;
    private String reviewerUsername;
    private List<String> sourceBranches;
    private List<String> targetBranches;

    private GitLabMergeRequestSavedViewNegatedFilterInputBuilder() {}

    public static GitLabMergeRequestSavedViewNegatedFilterInputBuilder builder() {
        return new GitLabMergeRequestSavedViewNegatedFilterInputBuilder();
    }

    public static GitLabMergeRequestSavedViewNegatedFilterInputBuilder builder(final GitLabMergeRequestSavedViewNegatedFilterInput from) {
        return new GitLabMergeRequestSavedViewNegatedFilterInputBuilder()
                .approvedBy(from.approvedBy())
                .assigneeUsernames(from.assigneeUsernames())
                .authorUsername(from.authorUsername())
                .labelName(from.labelName())
                .milestoneTitle(from.milestoneTitle())
                .reviewerUsername(from.reviewerUsername())
                .sourceBranches(from.sourceBranches())
                .targetBranches(from.targetBranches());
    }

    public GitLabMergeRequestSavedViewNegatedFilterInputBuilder approvedBy(final List<String> approvedBy) {
        this.approvedBy = approvedBy;
        return this;
    }

    public GitLabMergeRequestSavedViewNegatedFilterInputBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabMergeRequestSavedViewNegatedFilterInputBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabMergeRequestSavedViewNegatedFilterInputBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabMergeRequestSavedViewNegatedFilterInputBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabMergeRequestSavedViewNegatedFilterInputBuilder reviewerUsername(final String reviewerUsername) {
        this.reviewerUsername = reviewerUsername;
        return this;
    }

    public GitLabMergeRequestSavedViewNegatedFilterInputBuilder sourceBranches(final List<String> sourceBranches) {
        this.sourceBranches = sourceBranches;
        return this;
    }

    public GitLabMergeRequestSavedViewNegatedFilterInputBuilder targetBranches(final List<String> targetBranches) {
        this.targetBranches = targetBranches;
        return this;
    }

    public GitLabMergeRequestSavedViewNegatedFilterInput build() {
        return new GitLabMergeRequestSavedViewNegatedFilterInput(approvedBy, assigneeUsernames, authorUsername, labelName, milestoneTitle, reviewerUsername, sourceBranches, targetBranches);
    }
}
