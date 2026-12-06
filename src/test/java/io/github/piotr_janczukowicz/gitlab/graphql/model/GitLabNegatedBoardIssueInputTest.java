package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNegatedBoardIssueInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabNegatedBoardIssueInput input =
                GitLabNegatedBoardIssueInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabNegatedBoardIssueInput input = GitLabNegatedBoardIssueInputBuilder.builder()
                .labelName(List.of("x"))
                .authorUsername("x")
                .myReactionEmoji("x")
                .iids(List.of("x"))
                .milestoneTitle("x")
                .assigneeUsername(List.of("x"))
                .releaseTag("x")
                .types(List.of(GitLabIssueType.ISSUE))
                .workItemTypeIds(List.of("x"))
                .milestoneWildcardId(GitLabMilestoneWildcardId.NONE)
                .epicId("x")
                .iterationTitle("x")
                .weight("x")
                .iterationId(List.of("x"))
                .authorUsernames(List.of("x"))
                .iterationWildcardId(GitLabNegatedIterationWildcardId.CURRENT)
                .healthStatusFilter(GitLabHealthStatus.ON_TRACK)
                .customField(List.of(GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder()
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("labelName", List.of("x")),
                        entry("authorUsername", "x"),
                        entry("myReactionEmoji", "x"),
                        entry("iids", List.of("x")),
                        entry("milestoneTitle", "x"),
                        entry("assigneeUsername", List.of("x")),
                        entry("releaseTag", "x"),
                        entry("types", List.of("ISSUE")),
                        entry("workItemTypeIds", List.of("x")),
                        entry("milestoneWildcardId", "NONE"),
                        entry("epicId", "x"),
                        entry("iterationTitle", "x"),
                        entry("weight", "x"),
                        entry("iterationId", List.of("x")),
                        entry("authorUsernames", List.of("x")),
                        entry("iterationWildcardId", "CURRENT"),
                        entry("healthStatusFilter", "onTrack"),
                        entry("customField", List.of(Map.ofEntries())));
    }
}
