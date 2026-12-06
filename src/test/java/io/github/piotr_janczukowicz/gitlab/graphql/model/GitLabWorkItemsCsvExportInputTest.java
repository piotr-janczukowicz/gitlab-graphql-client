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
class GitLabWorkItemsCsvExportInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabWorkItemsCsvExportInputBuilder builder = GitLabWorkItemsCsvExportInputBuilder.builder(
                        ModelCatalogFixtures.workItemsCsvExportInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemsCsvExportInput input =
                GitLabWorkItemsCsvExportInputBuilder.builder().projectPath("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemsCsvExportInput input = GitLabWorkItemsCsvExportInputBuilder.builder()
                .clientMutationId("x")
                .search("x")
                .in(List.of(GitLabIssuableSearchableField.TITLE))
                .ids(List.of("x"))
                .authorUsername("x")
                .confidential(true)
                .assigneeUsernames(List.of("x"))
                .assigneeWildcardId(GitLabAssigneeWildcardId.NONE)
                .labelName(List.of("x"))
                .milestoneTitle(List.of("x"))
                .milestoneWildcardId(GitLabMilestoneWildcardId.NONE)
                .myReactionEmoji("x")
                .iids(List.of("x"))
                .state(GitLabIssuableState.OPENED)
                .types(List.of(GitLabIssueType.ISSUE))
                .workItemTypeIds(List.of("x"))
                .createdBefore(Instant.parse("2024-05-01T10:15:30Z"))
                .createdAfter(Instant.parse("2024-05-01T10:15:30Z"))
                .updatedBefore(Instant.parse("2024-05-01T10:15:30Z"))
                .updatedAfter(Instant.parse("2024-05-01T10:15:30Z"))
                .dueBefore(Instant.parse("2024-05-01T10:15:30Z"))
                .dueAfter(Instant.parse("2024-05-01T10:15:30Z"))
                .closedBefore(Instant.parse("2024-05-01T10:15:30Z"))
                .closedAfter(Instant.parse("2024-05-01T10:15:30Z"))
                .relativeDateFilters(
                        GitLabWorkItemRelativeDateFiltersInputBuilder.builder().build())
                .subscribed(GitLabSubscriptionStatus.EXPLICITLY_SUBSCRIBED)
                .not(GitLabNegatedWorkItemFilterInputBuilder.builder().build())
                .or(GitLabUnionedWorkItemFilterInputBuilder.builder().build())
                .hierarchyFilters(GitLabHierarchyFilterInputBuilder.builder().build())
                .parentIds(List.of("x"))
                .parentWildcardId(GitLabWorkItemParentWildcardId.NONE)
                .includeDescendantWorkItems(true)
                .releaseTag(List.of("x"))
                .releaseTagWildcardId(GitLabReleaseTagWildcardId.NONE)
                .crmContactId("x")
                .crmOrganizationId("x")
                .projectPath("x")
                .selectedFields(List.of(GitLabAvailableExportFields.ASSIGNEE))
                .healthStatusFilter(GitLabHealthStatusFilter.NONE)
                .iterationId(List.of("x"))
                .iterationWildcardId(GitLabIterationWildcardId.NONE)
                .iterationCadenceId(List.of("x"))
                .weight("x")
                .weightWildcardId(GitLabWeightWildcardId.NONE)
                .status(GitLabWorkItemWidgetStatusFilterInputBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("search", "x"),
                        entry("in", List.of("TITLE")),
                        entry("ids", List.of("x")),
                        entry("authorUsername", "x"),
                        entry("confidential", true),
                        entry("assigneeUsernames", List.of("x")),
                        entry("assigneeWildcardId", "NONE"),
                        entry("labelName", List.of("x")),
                        entry("milestoneTitle", List.of("x")),
                        entry("milestoneWildcardId", "NONE"),
                        entry("myReactionEmoji", "x"),
                        entry("iids", List.of("x")),
                        entry("state", "opened"),
                        entry("types", List.of("ISSUE")),
                        entry("workItemTypeIds", List.of("x")),
                        entry("createdBefore", "2024-05-01T10:15:30Z"),
                        entry("createdAfter", "2024-05-01T10:15:30Z"),
                        entry("updatedBefore", "2024-05-01T10:15:30Z"),
                        entry("updatedAfter", "2024-05-01T10:15:30Z"),
                        entry("dueBefore", "2024-05-01T10:15:30Z"),
                        entry("dueAfter", "2024-05-01T10:15:30Z"),
                        entry("closedBefore", "2024-05-01T10:15:30Z"),
                        entry("closedAfter", "2024-05-01T10:15:30Z"),
                        entry("relativeDateFilters", Map.ofEntries()),
                        entry("subscribed", "EXPLICITLY_SUBSCRIBED"),
                        entry("not", Map.ofEntries()),
                        entry("or", Map.ofEntries()),
                        entry("hierarchyFilters", Map.ofEntries()),
                        entry("parentIds", List.of("x")),
                        entry("parentWildcardId", "NONE"),
                        entry("includeDescendantWorkItems", true),
                        entry("releaseTag", List.of("x")),
                        entry("releaseTagWildcardId", "NONE"),
                        entry("crmContactId", "x"),
                        entry("crmOrganizationId", "x"),
                        entry("projectPath", "x"),
                        entry("selectedFields", List.of("ASSIGNEE")),
                        entry("healthStatusFilter", "NONE"),
                        entry("iterationId", List.of("x")),
                        entry("iterationWildcardId", "NONE"),
                        entry("iterationCadenceId", List.of("x")),
                        entry("weight", "x"),
                        entry("weightWildcardId", "NONE"),
                        entry("status", Map.ofEntries()));
    }
}
