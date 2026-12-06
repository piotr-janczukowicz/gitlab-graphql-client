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
class GitLabWorkItemSavedViewFilterInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemSavedViewFilterInput input =
                GitLabWorkItemSavedViewFilterInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemSavedViewFilterInput input = GitLabWorkItemSavedViewFilterInputBuilder.builder()
                .assigneeUsernames(List.of("x"))
                .assigneeWildcardId(GitLabAssigneeWildcardId.NONE)
                .authorUsername("x")
                .closedAfter(Instant.parse("2024-05-01T10:15:30Z"))
                .closedBefore(Instant.parse("2024-05-01T10:15:30Z"))
                .confidential(true)
                .createdAfter(Instant.parse("2024-05-01T10:15:30Z"))
                .createdBefore(Instant.parse("2024-05-01T10:15:30Z"))
                .crmContactId("x")
                .crmOrganizationId("x")
                .dueAfter(Instant.parse("2024-05-01T10:15:30Z"))
                .dueBefore(Instant.parse("2024-05-01T10:15:30Z"))
                .excludeGroupWorkItems(true)
                .excludeProjects(true)
                .fullPath("x")
                .hierarchyFilters(GitLabHierarchyFilterInputBuilder.builder().build())
                .iid("x")
                .in(List.of(GitLabIssuableSearchableField.TITLE))
                .includeDescendantWorkItems(true)
                .includeDescendants(true)
                .labelName(List.of("x"))
                .milestoneTitle(List.of("x"))
                .milestoneWildcardId(GitLabMilestoneWildcardId.NONE)
                .myReactionEmoji("x")
                .not(GitLabWorkItemSavedViewNegatedFilterInputBuilder.builder().build())
                .or(GitLabWorkItemSavedViewUnionedFilterInputBuilder.builder().build())
                .relativeDateFilters(
                        GitLabWorkItemRelativeDateFiltersInputBuilder.builder().build())
                .releaseTag(List.of("x"))
                .releaseTagWildcardId(GitLabReleaseTagWildcardId.NONE)
                .search("x")
                .state(GitLabIssuableState.OPENED)
                .subscribed(GitLabSubscriptionStatus.EXPLICITLY_SUBSCRIBED)
                .types(List.of(GitLabIssueType.ISSUE))
                .updatedAfter(Instant.parse("2024-05-01T10:15:30Z"))
                .updatedBefore(Instant.parse("2024-05-01T10:15:30Z"))
                .workItemTypeIds(List.of("x"))
                .customField(List.of(GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder()
                        .build()))
                .healthStatusFilter(GitLabHealthStatusFilter.NONE)
                .iterationId(List.of("x"))
                .iterationWildcardId(GitLabIterationWildcardId.NONE)
                .status(GitLabWorkItemWidgetStatusFilterInputBuilder.builder().build())
                .weight("x")
                .weightWildcardId(GitLabWeightWildcardId.NONE)
                .iterationCadenceId(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("assigneeUsernames", List.of("x")),
                        entry("assigneeWildcardId", "NONE"),
                        entry("authorUsername", "x"),
                        entry("closedAfter", "2024-05-01T10:15:30Z"),
                        entry("closedBefore", "2024-05-01T10:15:30Z"),
                        entry("confidential", true),
                        entry("createdAfter", "2024-05-01T10:15:30Z"),
                        entry("createdBefore", "2024-05-01T10:15:30Z"),
                        entry("crmContactId", "x"),
                        entry("crmOrganizationId", "x"),
                        entry("dueAfter", "2024-05-01T10:15:30Z"),
                        entry("dueBefore", "2024-05-01T10:15:30Z"),
                        entry("excludeGroupWorkItems", true),
                        entry("excludeProjects", true),
                        entry("fullPath", "x"),
                        entry("hierarchyFilters", Map.ofEntries()),
                        entry("iid", "x"),
                        entry("in", List.of("TITLE")),
                        entry("includeDescendantWorkItems", true),
                        entry("includeDescendants", true),
                        entry("labelName", List.of("x")),
                        entry("milestoneTitle", List.of("x")),
                        entry("milestoneWildcardId", "NONE"),
                        entry("myReactionEmoji", "x"),
                        entry("not", Map.ofEntries()),
                        entry("or", Map.ofEntries()),
                        entry("relativeDateFilters", Map.ofEntries()),
                        entry("releaseTag", List.of("x")),
                        entry("releaseTagWildcardId", "NONE"),
                        entry("search", "x"),
                        entry("state", "opened"),
                        entry("subscribed", "EXPLICITLY_SUBSCRIBED"),
                        entry("types", List.of("ISSUE")),
                        entry("updatedAfter", "2024-05-01T10:15:30Z"),
                        entry("updatedBefore", "2024-05-01T10:15:30Z"),
                        entry("workItemTypeIds", List.of("x")),
                        entry("customField", List.of(Map.ofEntries())),
                        entry("healthStatusFilter", "NONE"),
                        entry("iterationId", List.of("x")),
                        entry("iterationWildcardId", "NONE"),
                        entry("status", Map.ofEntries()),
                        entry("weight", "x"),
                        entry("weightWildcardId", "NONE"),
                        entry("iterationCadenceId", List.of("x")));
    }
}
