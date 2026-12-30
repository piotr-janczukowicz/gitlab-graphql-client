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
class GitLabWorkItemCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitLabWorkItemCreateInputBuilder builder = GitLabWorkItemCreateInputBuilder.builder(
                        ModelCatalogFixtures.workItemCreateInput())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void constructor_shouldRefuseNull_whenWorkItemTypeIdIsNull() {
        final GitLabWorkItemCreateInputBuilder builder = GitLabWorkItemCreateInputBuilder.builder(
                        ModelCatalogFixtures.workItemCreateInput())
                .workItemTypeId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("workItemTypeId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemCreateInput input = GitLabWorkItemCreateInputBuilder.builder()
                .title("x")
                .workItemTypeId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("title", "x"), entry("workItemTypeId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemCreateInput input = GitLabWorkItemCreateInputBuilder.builder()
                .clientMutationId("x")
                .assigneesWidget(GitLabWorkItemWidgetAssigneesInputBuilder.builder()
                        .assigneeIds(List.of("x"))
                        .build())
                .confidential(true)
                .descriptionWidget(
                        GitLabWorkItemWidgetDescriptionInputBuilder.builder().build())
                .milestoneWidget(
                        GitLabWorkItemWidgetMilestoneInputBuilder.builder().build())
                .createSource("x")
                .createdAt(Instant.parse("2024-05-01T10:15:30Z"))
                .crmContactsWidget(GitLabWorkItemWidgetCrmContactsCreateInputBuilder.builder()
                        .contactIds(List.of("x"))
                        .build())
                .description("x")
                .developmentWidget(GitLabWorkItemWidgetDevelopmentCreateInputBuilder.builder()
                        .mergeRequestIds(List.of("x"))
                        .build())
                .discussionsToResolve(GitLabWorkItemResolveDiscussionsInputBuilder.builder()
                        .noteableId("x")
                        .build())
                .escalationStatusWidget(GitLabWorkItemWidgetEscalationStatusInputBuilder.builder()
                        .escalationStatus(GitLabIssueEscalationStatus.TRIGGERED)
                        .build())
                .hierarchyWidget(GitLabWorkItemWidgetHierarchyCreateInputBuilder.builder()
                        .build())
                .labelsWidget(GitLabWorkItemWidgetLabelsCreateInputBuilder.builder()
                        .labelIds(List.of("x"))
                        .build())
                .linkedItemsWidget(GitLabWorkItemWidgetLinkedItemsCreateInputBuilder.builder()
                        .workItemsIds(List.of("x"))
                        .build())
                .namespacePath("x")
                .projectPath("x")
                .severityWidget(GitLabWorkItemWidgetSeverityInputBuilder.builder()
                        .severity(GitLabIssuableSeverity.UNKNOWN)
                        .build())
                .startAndDueDateWidget(GitLabWorkItemWidgetStartAndDueDateUpdateInputBuilder.builder()
                        .build())
                .title("x")
                .workItemTypeId("x")
                .weightWidget(GitLabWorkItemWidgetWeightInputBuilder.builder().build())
                .healthStatusWidget(
                        GitLabWorkItemWidgetHealthStatusInputBuilder.builder().build())
                .iterationWidget(
                        GitLabWorkItemWidgetIterationInputBuilder.builder().build())
                .colorWidget(GitLabWorkItemWidgetColorInputBuilder.builder()
                        .color("x")
                        .build())
                .customFieldsWidget(List.of(GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder.builder()
                        .customFieldId("x")
                        .build()))
                .vulnerabilityId("x")
                .statusWidget(GitLabWorkItemWidgetStatusInputBuilder.builder().build())
                .agentPlanWidget(
                        GitLabWorkItemWidgetAgentPlanInputBuilder.builder().build())
                .escalationPolicyWidget(GitLabWorkItemWidgetEscalationPolicyInputBuilder.builder()
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("assigneesWidget", Map.ofEntries(entry("assigneeIds", List.of("x")))),
                        entry("confidential", true),
                        entry("descriptionWidget", Map.ofEntries()),
                        entry("milestoneWidget", Map.ofEntries()),
                        entry("createSource", "x"),
                        entry("createdAt", "2024-05-01T10:15:30Z"),
                        entry("crmContactsWidget", Map.ofEntries(entry("contactIds", List.of("x")))),
                        entry("description", "x"),
                        entry("developmentWidget", Map.ofEntries(entry("mergeRequestIds", List.of("x")))),
                        entry("discussionsToResolve", Map.ofEntries(entry("noteableId", "x"))),
                        entry("escalationStatusWidget", Map.ofEntries(entry("escalationStatus", "TRIGGERED"))),
                        entry("hierarchyWidget", Map.ofEntries()),
                        entry("labelsWidget", Map.ofEntries(entry("labelIds", List.of("x")))),
                        entry("linkedItemsWidget", Map.ofEntries(entry("workItemsIds", List.of("x")))),
                        entry("namespacePath", "x"),
                        entry("projectPath", "x"),
                        entry("severityWidget", Map.ofEntries(entry("severity", "UNKNOWN"))),
                        entry("startAndDueDateWidget", Map.ofEntries()),
                        entry("title", "x"),
                        entry("workItemTypeId", "x"),
                        entry("weightWidget", Map.ofEntries()),
                        entry("healthStatusWidget", Map.ofEntries()),
                        entry("iterationWidget", Map.ofEntries()),
                        entry("colorWidget", Map.ofEntries(entry("color", "x"))),
                        entry("customFieldsWidget", List.of(Map.ofEntries(entry("customFieldId", "x")))),
                        entry("vulnerabilityId", "x"),
                        entry("statusWidget", Map.ofEntries()),
                        entry("agentPlanWidget", Map.ofEntries()),
                        entry("escalationPolicyWidget", Map.ofEntries()));
    }
}
