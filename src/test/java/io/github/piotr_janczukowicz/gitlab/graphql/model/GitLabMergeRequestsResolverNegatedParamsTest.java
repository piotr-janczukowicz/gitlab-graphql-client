package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestsResolverNegatedParamsTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMergeRequestsResolverNegatedParams input =
                GitLabMergeRequestsResolverNegatedParamsBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMergeRequestsResolverNegatedParams input = GitLabMergeRequestsResolverNegatedParamsBuilder.builder()
                .approvedBy(List.of("x"))
                .assigneeUsernames(List.of("x"))
                .authorUsername("x")
                .labelName(List.of("x"))
                .labels(List.of("x"))
                .milestoneTitle("x")
                .myReactionEmoji("x")
                .onlyReviewer(true)
                .releaseTag("x")
                .reviewStates(List.of(GitLabMergeRequestReviewState.UNREVIEWED))
                .reviewerUsername("x")
                .sourceBranches(List.of("x"))
                .targetBranches(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("approvedBy", List.of("x")),
                        entry("assigneeUsernames", List.of("x")),
                        entry("authorUsername", "x"),
                        entry("labelName", List.of("x")),
                        entry("labels", List.of("x")),
                        entry("milestoneTitle", "x"),
                        entry("myReactionEmoji", "x"),
                        entry("onlyReviewer", true),
                        entry("releaseTag", "x"),
                        entry("reviewStates", List.of("UNREVIEWED")),
                        entry("reviewerUsername", "x"),
                        entry("sourceBranches", List.of("x")),
                        entry("targetBranches", List.of("x")));
    }
}
