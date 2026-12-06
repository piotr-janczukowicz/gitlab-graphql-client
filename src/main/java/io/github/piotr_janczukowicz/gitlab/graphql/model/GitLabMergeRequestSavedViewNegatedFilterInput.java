package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabMergeRequestSavedViewNegatedFilterInput(
        @Nullable List<String> approvedBy,
        @Nullable List<String> assigneeUsernames,
        @Nullable String authorUsername,
        @Nullable List<String> labelName,
        @Nullable String milestoneTitle,
        @Nullable String reviewerUsername,
        @Nullable List<String> sourceBranches,
        @Nullable List<String> targetBranches) {
    public GitLabMergeRequestSavedViewNegatedFilterInput {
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
                .value("labelName", labelName)
                .value("milestoneTitle", milestoneTitle)
                .value("reviewerUsername", reviewerUsername)
                .value("sourceBranches", sourceBranches)
                .value("targetBranches", targetBranches)
                .build();
    }
}
