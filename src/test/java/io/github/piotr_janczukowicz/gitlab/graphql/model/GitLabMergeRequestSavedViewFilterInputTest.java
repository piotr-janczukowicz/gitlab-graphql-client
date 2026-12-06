package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestSavedViewFilterInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMergeRequestSavedViewFilterInput input =
                GitLabMergeRequestSavedViewFilterInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMergeRequestSavedViewFilterInput input = GitLabMergeRequestSavedViewFilterInputBuilder.builder()
                .approvedBy(List.of("x"))
                .assigneeUsernames(List.of("x"))
                .authorUsername("x")
                .draft(true)
                .labelName(List.of("x"))
                .mergedAfter(Instant.parse("2024-05-01T10:15:30Z"))
                .mergedBefore(Instant.parse("2024-05-01T10:15:30Z"))
                .milestoneTitle("x")
                .not(GitLabMergeRequestSavedViewNegatedFilterInputBuilder.builder()
                        .build())
                .reviewerUsername("x")
                .sort(GitLabMergeRequestSort.MERGED_AT_ASC)
                .sourceBranches(List.of("x"))
                .state(GitLabMergeRequestState.MERGED)
                .targetBranches(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("approvedBy", List.of("x")),
                        entry("assigneeUsernames", List.of("x")),
                        entry("authorUsername", "x"),
                        entry("draft", true),
                        entry("labelName", List.of("x")),
                        entry("mergedAfter", "2024-05-01T10:15:30Z"),
                        entry("mergedBefore", "2024-05-01T10:15:30Z"),
                        entry("milestoneTitle", "x"),
                        entry("not", Map.ofEntries()),
                        entry("reviewerUsername", "x"),
                        entry("sort", "MERGED_AT_ASC"),
                        entry("sourceBranches", List.of("x")),
                        entry("state", "merged"),
                        entry("targetBranches", List.of("x")));
    }
}
