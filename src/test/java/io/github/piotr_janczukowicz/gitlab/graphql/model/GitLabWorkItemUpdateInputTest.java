package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabWorkItemUpdateInputBuilder builder = GitLabWorkItemUpdateInputBuilder.builder(
                        ModelCatalogFixtures.workItemUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemUpdateInput input =
                GitLabWorkItemUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemUpdateInput input = GitLabWorkItemUpdateInputBuilder.builder()
                .clientMutationId("x")
                .assigneesWidget(GitLabWorkItemWidgetAssigneesInputBuilder.builder()
                        .assigneeIds(List.of("x"))
                        .build())
                .confidential(true)
                .descriptionWidget(
                        GitLabWorkItemWidgetDescriptionInputBuilder.builder().build())
                .milestoneWidget(
                        GitLabWorkItemWidgetMilestoneInputBuilder.builder().build())
                .lockVersion(1)
                .awardEmojiWidget(GitLabWorkItemWidgetAwardEmojiUpdateInputBuilder.builder()
                        .action(GitLabWorkItemAwardEmojiUpdateAction.ADD)
                        .name("x")
                        .build())
                .crmContactsWidget(GitLabWorkItemWidgetCrmContactsUpdateInputBuilder.builder()
                        .contactIds(List.of("x"))
                        .build())
                .currentUserTodosWidget(GitLabWorkItemWidgetCurrentUserTodosInputBuilder.builder()
                        .action(GitLabWorkItemTodoUpdateAction.MARK_AS_DONE)
                        .build())
                .escalationStatusWidget(GitLabWorkItemWidgetEscalationStatusInputBuilder.builder()
                        .escalationStatus(GitLabIssueEscalationStatus.TRIGGERED)
                        .build())
                .hierarchyWidget(GitLabWorkItemWidgetHierarchyUpdateInputBuilder.builder()
                        .build())
                .id("x")
                .labelsWidget(
                        GitLabWorkItemWidgetLabelsUpdateInputBuilder.builder().build())
                .moveAfterId("x")
                .moveBeforeId("x")
                .notesWidget(GitLabWorkItemWidgetNotesInputBuilder.builder()
                        .discussionLocked(true)
                        .build())
                .notificationsWidget(GitLabWorkItemWidgetNotificationsUpdateInputBuilder.builder()
                        .subscribed(true)
                        .build())
                .severityWidget(GitLabWorkItemWidgetSeverityInputBuilder.builder()
                        .severity(GitLabIssuableSeverity.UNKNOWN)
                        .build())
                .startAndDueDateWidget(GitLabWorkItemWidgetStartAndDueDateUpdateInputBuilder.builder()
                        .build())
                .stateEvent(GitLabWorkItemStateEvent.REOPEN)
                .timeTrackingWidget(
                        GitLabWorkItemWidgetTimeTrackingInputBuilder.builder().build())
                .title("x")
                .iterationWidget(
                        GitLabWorkItemWidgetIterationInputBuilder.builder().build())
                .weightWidget(GitLabWorkItemWidgetWeightInputBuilder.builder().build())
                .progressWidget(GitLabWorkItemWidgetProgressInputBuilder.builder()
                        .currentValue(1)
                        .build())
                .verificationStatusWidget(GitLabVerificationStatusInputBuilder.builder()
                        .verificationStatus(GitLabTestReportState.PASSED)
                        .build())
                .healthStatusWidget(
                        GitLabWorkItemWidgetHealthStatusInputBuilder.builder().build())
                .colorWidget(GitLabWorkItemWidgetColorInputBuilder.builder()
                        .color("x")
                        .build())
                .customFieldsWidget(List.of(GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder.builder()
                        .customFieldId("x")
                        .build()))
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
                        entry("lockVersion", 1),
                        entry("awardEmojiWidget", Map.ofEntries(entry("action", "ADD"), entry("name", "x"))),
                        entry("crmContactsWidget", Map.ofEntries(entry("contactIds", List.of("x")))),
                        entry("currentUserTodosWidget", Map.ofEntries(entry("action", "MARK_AS_DONE"))),
                        entry("escalationStatusWidget", Map.ofEntries(entry("escalationStatus", "TRIGGERED"))),
                        entry("hierarchyWidget", Map.ofEntries()),
                        entry("id", "x"),
                        entry("labelsWidget", Map.ofEntries()),
                        entry("moveAfterId", "x"),
                        entry("moveBeforeId", "x"),
                        entry("notesWidget", Map.ofEntries(entry("discussionLocked", true))),
                        entry("notificationsWidget", Map.ofEntries(entry("subscribed", true))),
                        entry("severityWidget", Map.ofEntries(entry("severity", "UNKNOWN"))),
                        entry("startAndDueDateWidget", Map.ofEntries()),
                        entry("stateEvent", "REOPEN"),
                        entry("timeTrackingWidget", Map.ofEntries()),
                        entry("title", "x"),
                        entry("iterationWidget", Map.ofEntries()),
                        entry("weightWidget", Map.ofEntries()),
                        entry("progressWidget", Map.ofEntries(entry("currentValue", 1))),
                        entry("verificationStatusWidget", Map.ofEntries(entry("verificationStatus", "PASSED"))),
                        entry("healthStatusWidget", Map.ofEntries()),
                        entry("colorWidget", Map.ofEntries(entry("color", "x"))),
                        entry("customFieldsWidget", List.of(Map.ofEntries(entry("customFieldId", "x")))),
                        entry("statusWidget", Map.ofEntries()),
                        entry("agentPlanWidget", Map.ofEntries()),
                        entry("escalationPolicyWidget", Map.ofEntries()));
    }
}
