package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUnionedMergeRequestFilterInput(
        @Experimental @Nullable GitLabReviewerWildcardId reviewerWildcard,
        @Experimental @Nullable String onlyReviewerUsername,
        @Nullable List<String> assigneeUsernames,
        @Experimental @Nullable List<GitLabMergeRequestReviewState> reviewStates) {
    public GitLabUnionedMergeRequestFilterInput {
        assigneeUsernames = ListUtils.copy(assigneeUsernames);
        reviewStates = ListUtils.copy(reviewStates);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("reviewerWildcard", reviewerWildcard, GitLabReviewerWildcardId::value)
                .value("onlyReviewerUsername", onlyReviewerUsername)
                .value("assigneeUsernames", assigneeUsernames)
                .values("reviewStates", reviewStates, GitLabMergeRequestReviewState::value)
                .build();
    }
}
