package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabMergeRequestSavedViewFilterInput(
        @Nullable List<String> approvedBy,
        @Nullable List<String> assigneeUsernames,
        @Nullable String authorUsername,
        @Nullable Boolean draft,
        @Nullable List<String> labelName,
        @Nullable Instant mergedAfter,
        @Nullable Instant mergedBefore,
        @Nullable String milestoneTitle,
        @Nullable GitLabMergeRequestSavedViewNegatedFilterInput not,
        @Nullable String reviewerUsername,
        @Nullable GitLabMergeRequestSort sort,
        @Nullable List<String> sourceBranches,
        @Nullable GitLabMergeRequestState state,
        @Nullable List<String> targetBranches) {
    public GitLabMergeRequestSavedViewFilterInput {
        approvedBy = ListUtils.copy(approvedBy);
        assigneeUsernames = ListUtils.copy(assigneeUsernames);
        labelName = ListUtils.copy(labelName);
        sourceBranches = ListUtils.copy(sourceBranches);
        targetBranches = ListUtils.copy(targetBranches);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("approvedBy", approvedBy)
                .value("assigneeUsernames", assigneeUsernames)
                .value("authorUsername", authorUsername)
                .value("draft", draft)
                .value("labelName", labelName)
                .value("mergedAfter", mergedAfter, Object::toString)
                .value("mergedBefore", mergedBefore, Object::toString)
                .value("milestoneTitle", milestoneTitle)
                .value("not", not, GitLabMergeRequestSavedViewNegatedFilterInput::toVariable)
                .value("reviewerUsername", reviewerUsername)
                .value("sort", sort, GitLabMergeRequestSort::value)
                .value("sourceBranches", sourceBranches)
                .value("state", state, GitLabMergeRequestState::value)
                .value("targetBranches", targetBranches)
                .build();
    }
}
