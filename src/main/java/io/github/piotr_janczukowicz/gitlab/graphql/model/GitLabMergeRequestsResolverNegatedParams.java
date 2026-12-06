package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabMergeRequestsResolverNegatedParams(
        @Nullable List<String> approvedBy,
        @Nullable List<String> assigneeUsernames,
        @Nullable String authorUsername,
        @Nullable List<String> labelName,
        @Deprecated(since = "17.7") @Nullable List<String> labels,
        @Nullable String milestoneTitle,
        @Nullable String myReactionEmoji,
        @Experimental @Nullable Boolean onlyReviewer,
        @Nullable String releaseTag,
        @Experimental @Nullable List<GitLabMergeRequestReviewState> reviewStates,
        @Nullable String reviewerUsername,
        @Nullable List<String> sourceBranches,
        @Nullable List<String> targetBranches) {
    public GitLabMergeRequestsResolverNegatedParams {
        approvedBy = ListUtils.copy(approvedBy);
        assigneeUsernames = ListUtils.copy(assigneeUsernames);
        labelName = ListUtils.copy(labelName);
        labels = ListUtils.copy(labels);
        reviewStates = ListUtils.copy(reviewStates);
        sourceBranches = ListUtils.copy(sourceBranches);
        targetBranches = ListUtils.copy(targetBranches);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("approvedBy", approvedBy)
                .value("assigneeUsernames", assigneeUsernames)
                .value("authorUsername", authorUsername)
                .value("labelName", labelName)
                .value("labels", labels)
                .value("milestoneTitle", milestoneTitle)
                .value("myReactionEmoji", myReactionEmoji)
                .value("onlyReviewer", onlyReviewer)
                .value("releaseTag", releaseTag)
                .values("reviewStates", reviewStates, GitLabMergeRequestReviewState::value)
                .value("reviewerUsername", reviewerUsername)
                .value("sourceBranches", sourceBranches)
                .value("targetBranches", targetBranches)
                .build();
    }
}
