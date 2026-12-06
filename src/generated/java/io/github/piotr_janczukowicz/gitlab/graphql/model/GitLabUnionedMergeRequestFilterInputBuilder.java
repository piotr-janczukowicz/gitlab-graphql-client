package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUnionedMergeRequestFilterInputBuilder {

    private GitLabReviewerWildcardId reviewerWildcard;
    private String onlyReviewerUsername;
    private List<String> assigneeUsernames;
    private List<GitLabMergeRequestReviewState> reviewStates;

    private GitLabUnionedMergeRequestFilterInputBuilder() {}

    public static GitLabUnionedMergeRequestFilterInputBuilder builder() {
        return new GitLabUnionedMergeRequestFilterInputBuilder();
    }

    public static GitLabUnionedMergeRequestFilterInputBuilder builder(final GitLabUnionedMergeRequestFilterInput from) {
        return new GitLabUnionedMergeRequestFilterInputBuilder()
                .reviewerWildcard(from.reviewerWildcard())
                .onlyReviewerUsername(from.onlyReviewerUsername())
                .assigneeUsernames(from.assigneeUsernames())
                .reviewStates(from.reviewStates());
    }

    public GitLabUnionedMergeRequestFilterInputBuilder reviewerWildcard(final GitLabReviewerWildcardId reviewerWildcard) {
        this.reviewerWildcard = reviewerWildcard;
        return this;
    }

    public GitLabUnionedMergeRequestFilterInputBuilder onlyReviewerUsername(final String onlyReviewerUsername) {
        this.onlyReviewerUsername = onlyReviewerUsername;
        return this;
    }

    public GitLabUnionedMergeRequestFilterInputBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabUnionedMergeRequestFilterInputBuilder reviewStates(final List<GitLabMergeRequestReviewState> reviewStates) {
        this.reviewStates = reviewStates;
        return this;
    }

    public GitLabUnionedMergeRequestFilterInput build() {
        return new GitLabUnionedMergeRequestFilterInput(reviewerWildcard, onlyReviewerUsername, assigneeUsernames, reviewStates);
    }
}
