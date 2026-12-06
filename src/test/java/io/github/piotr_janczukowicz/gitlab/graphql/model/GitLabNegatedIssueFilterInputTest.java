package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNegatedIssueFilterInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabNegatedIssueFilterInput input =
                GitLabNegatedIssueFilterInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabNegatedIssueFilterInput input = GitLabNegatedIssueFilterInputBuilder.builder()
                .assigneeId("x")
                .assigneeUsernames(List.of("x"))
                .authorUsername(List.of("x"))
                .iids(List.of("x"))
                .labelName(List.of("x"))
                .milestoneTitle(List.of("x"))
                .milestoneWildcardId(GitLabNegatedMilestoneWildcardId.STARTED)
                .myReactionEmoji("x")
                .releaseTag(List.of("x"))
                .types(List.of(GitLabIssueType.ISSUE))
                .epicId("x")
                .weight("x")
                .iterationId(List.of("x"))
                .iterationWildcardId(GitLabIterationWildcardId.NONE)
                .healthStatusFilter(List.of(GitLabHealthStatus.ON_TRACK))
                .customField(List.of(GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder()
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("assigneeId", "x"),
                        entry("assigneeUsernames", List.of("x")),
                        entry("authorUsername", List.of("x")),
                        entry("iids", List.of("x")),
                        entry("labelName", List.of("x")),
                        entry("milestoneTitle", List.of("x")),
                        entry("milestoneWildcardId", "STARTED"),
                        entry("myReactionEmoji", "x"),
                        entry("releaseTag", List.of("x")),
                        entry("types", List.of("ISSUE")),
                        entry("epicId", "x"),
                        entry("weight", "x"),
                        entry("iterationId", List.of("x")),
                        entry("iterationWildcardId", "NONE"),
                        entry("healthStatusFilter", List.of("onTrack")),
                        entry("customField", List.of(Map.ofEntries())));
    }
}
