package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBoardIssueInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabBoardIssueInput input =
                GitLabBoardIssueInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabBoardIssueInput input = GitLabBoardIssueInputBuilder.builder()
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
                .not(GitLabNegatedBoardIssueInputBuilder.builder().build())
                .or(GitLabUnionedIssueFilterInputBuilder.builder().build())
                .search("x")
                .assigneeWildcardId(GitLabAssigneeWildcardId.NONE)
                .confidential(true)
                .epicWildcardId(GitLabEpicWildcardId.NONE)
                .includeSubepics(true)
                .iterationWildcardId(GitLabIterationWildcardId.NONE)
                .iterationCadenceId(List.of("x"))
                .weightWildcardId(GitLabWeightWildcardId.NONE)
                .healthStatusFilter(GitLabHealthStatusFilter.NONE)
                .customField(List.of(GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder()
                        .build()))
                .status(GitLabWorkItemWidgetStatusFilterInputBuilder.builder().build())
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
                        entry("not", Map.ofEntries()),
                        entry("or", Map.ofEntries()),
                        entry("search", "x"),
                        entry("assigneeWildcardId", "NONE"),
                        entry("confidential", true),
                        entry("epicWildcardId", "NONE"),
                        entry("includeSubepics", true),
                        entry("iterationWildcardId", "NONE"),
                        entry("iterationCadenceId", List.of("x")),
                        entry("weightWildcardId", "NONE"),
                        entry("healthStatusFilter", "NONE"),
                        entry("customField", List.of(Map.ofEntries())),
                        entry("status", Map.ofEntries()));
    }
}
