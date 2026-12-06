package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemSavedViewNegatedFilterInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemSavedViewNegatedFilterInput input =
                GitLabWorkItemSavedViewNegatedFilterInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemSavedViewNegatedFilterInput input =
                GitLabWorkItemSavedViewNegatedFilterInputBuilder.builder()
                        .assigneeUsernames(List.of("x"))
                        .authorUsername(List.of("x"))
                        .labelName(List.of("x"))
                        .milestoneTitle(List.of("x"))
                        .milestoneWildcardId(GitLabNegatedMilestoneWildcardId.STARTED)
                        .myReactionEmoji("x")
                        .parentIds(List.of("x"))
                        .releaseTag(List.of("x"))
                        .types(List.of(GitLabIssueType.ISSUE))
                        .workItemTypeIds(List.of("x"))
                        .healthStatusFilter(List.of(GitLabHealthStatus.ON_TRACK))
                        .weight("x")
                        .iterationId(List.of("x"))
                        .iterationWildcardId(GitLabIterationWildcardId.NONE)
                        .customField(List.of(GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder()
                                .build()))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("assigneeUsernames", List.of("x")),
                        entry("authorUsername", List.of("x")),
                        entry("labelName", List.of("x")),
                        entry("milestoneTitle", List.of("x")),
                        entry("milestoneWildcardId", "STARTED"),
                        entry("myReactionEmoji", "x"),
                        entry("parentIds", List.of("x")),
                        entry("releaseTag", List.of("x")),
                        entry("types", List.of("ISSUE")),
                        entry("workItemTypeIds", List.of("x")),
                        entry("healthStatusFilter", List.of("onTrack")),
                        entry("weight", "x"),
                        entry("iterationId", List.of("x")),
                        entry("iterationWildcardId", "NONE"),
                        entry("customField", List.of(Map.ofEntries())));
    }
}
