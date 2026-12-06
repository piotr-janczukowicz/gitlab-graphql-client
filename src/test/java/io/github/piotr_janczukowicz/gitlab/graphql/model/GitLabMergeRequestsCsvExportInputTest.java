package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestsCsvExportInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabMergeRequestsCsvExportInputBuilder builder = GitLabMergeRequestsCsvExportInputBuilder.builder(
                        ModelCatalogFixtures.mergeRequestsCsvExportInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMergeRequestsCsvExportInput input = GitLabMergeRequestsCsvExportInputBuilder.builder()
                .projectPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMergeRequestsCsvExportInput input = GitLabMergeRequestsCsvExportInputBuilder.builder()
                .clientMutationId("x")
                .search("x")
                .in(List.of(GitLabIssuableSearchableField.TITLE))
                .approver(List.of("x"))
                .approvedBy(List.of("x"))
                .releaseTag("x")
                .iids(List.of("x"))
                .mergedBy("x")
                .myReactionEmoji("x")
                .or(GitLabUnionedMergeRequestFilterInputBuilder.builder().build())
                .sourceBranches(List.of("x"))
                .targetBranches(List.of("x"))
                .state(GitLabMergeRequestState.MERGED)
                .draft(true)
                .blobPath("x")
                .closedAfter(Instant.parse("2024-05-01T10:15:30Z"))
                .closedBefore(Instant.parse("2024-05-01T10:15:30Z"))
                .createdAfter(Instant.parse("2024-05-01T10:15:30Z"))
                .createdBefore(Instant.parse("2024-05-01T10:15:30Z"))
                .deployedAfter(Instant.parse("2024-05-01T10:15:30Z"))
                .deployedBefore(Instant.parse("2024-05-01T10:15:30Z"))
                .deploymentId("x")
                .environmentName("x")
                .updatedAfter(Instant.parse("2024-05-01T10:15:30Z"))
                .updatedBefore(Instant.parse("2024-05-01T10:15:30Z"))
                .ignoredReviewerUsername("x")
                .labelName(List.of("x"))
                .labels(List.of("x"))
                .mergedAfter(Instant.parse("2024-05-01T10:15:30Z"))
                .mergedBefore(Instant.parse("2024-05-01T10:15:30Z"))
                .milestoneTitle("x")
                .milestoneWildcardId(GitLabMilestoneWildcardId.NONE)
                .reviewState(GitLabMergeRequestReviewState.UNREVIEWED)
                .reviewStates(List.of(GitLabMergeRequestReviewState.UNREVIEWED))
                .subscribed(GitLabSubscriptionStatus.EXPLICITLY_SUBSCRIBED)
                .not(GitLabMergeRequestsResolverNegatedParamsBuilder.builder().build())
                .assigneeUsername("x")
                .assigneeUsernames(List.of("x"))
                .assigneeWildcardId(GitLabAssigneeWildcardId.NONE)
                .authorUsername("x")
                .reviewerUsername("x")
                .reviewerWildcardId(GitLabReviewerWildcardId.NONE)
                .projectPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("search", "x"),
                        entry("in", List.of("TITLE")),
                        entry("approver", List.of("x")),
                        entry("approvedBy", List.of("x")),
                        entry("releaseTag", "x"),
                        entry("iids", List.of("x")),
                        entry("mergedBy", "x"),
                        entry("myReactionEmoji", "x"),
                        entry("or", Map.ofEntries()),
                        entry("sourceBranches", List.of("x")),
                        entry("targetBranches", List.of("x")),
                        entry("state", "merged"),
                        entry("draft", true),
                        entry("blobPath", "x"),
                        entry("closedAfter", "2024-05-01T10:15:30Z"),
                        entry("closedBefore", "2024-05-01T10:15:30Z"),
                        entry("createdAfter", "2024-05-01T10:15:30Z"),
                        entry("createdBefore", "2024-05-01T10:15:30Z"),
                        entry("deployedAfter", "2024-05-01T10:15:30Z"),
                        entry("deployedBefore", "2024-05-01T10:15:30Z"),
                        entry("deploymentId", "x"),
                        entry("environmentName", "x"),
                        entry("updatedAfter", "2024-05-01T10:15:30Z"),
                        entry("updatedBefore", "2024-05-01T10:15:30Z"),
                        entry("ignoredReviewerUsername", "x"),
                        entry("labelName", List.of("x")),
                        entry("labels", List.of("x")),
                        entry("mergedAfter", "2024-05-01T10:15:30Z"),
                        entry("mergedBefore", "2024-05-01T10:15:30Z"),
                        entry("milestoneTitle", "x"),
                        entry("milestoneWildcardId", "NONE"),
                        entry("reviewState", "UNREVIEWED"),
                        entry("reviewStates", List.of("UNREVIEWED")),
                        entry("subscribed", "EXPLICITLY_SUBSCRIBED"),
                        entry("not", Map.ofEntries()),
                        entry("assigneeUsername", "x"),
                        entry("assigneeUsernames", List.of("x")),
                        entry("assigneeWildcardId", "NONE"),
                        entry("authorUsername", "x"),
                        entry("reviewerUsername", "x"),
                        entry("reviewerWildcardId", "NONE"),
                        entry("projectPath", "x"));
    }
}
