package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemUpdateInput(
        @Nullable String clientMutationId,
        @Nullable GitLabWorkItemWidgetAssigneesInput assigneesWidget,
        @Nullable Boolean confidential,
        @Nullable GitLabWorkItemWidgetDescriptionInput descriptionWidget,
        @Nullable GitLabWorkItemWidgetMilestoneInput milestoneWidget,
        @Experimental @Nullable Integer lockVersion,
        @Nullable GitLabWorkItemWidgetAwardEmojiUpdateInput awardEmojiWidget,
        @Nullable GitLabWorkItemWidgetCrmContactsUpdateInput crmContactsWidget,
        @Nullable GitLabWorkItemWidgetCurrentUserTodosInput currentUserTodosWidget,
        @Experimental @Nullable GitLabWorkItemWidgetEscalationStatusInput escalationStatusWidget,
        @Nullable GitLabWorkItemWidgetHierarchyUpdateInput hierarchyWidget,
        String id,
        @Nullable GitLabWorkItemWidgetLabelsUpdateInput labelsWidget,
        @Experimental @Nullable String moveAfterId,
        @Experimental @Nullable String moveBeforeId,
        @Nullable GitLabWorkItemWidgetNotesInput notesWidget,
        @Nullable GitLabWorkItemWidgetNotificationsUpdateInput notificationsWidget,
        @Experimental @Nullable GitLabWorkItemWidgetSeverityInput severityWidget,
        @Nullable GitLabWorkItemWidgetStartAndDueDateUpdateInput startAndDueDateWidget,
        @Nullable GitLabWorkItemStateEvent stateEvent,
        @Nullable GitLabWorkItemWidgetTimeTrackingInput timeTrackingWidget,
        @Nullable String title,
        @Nullable GitLabWorkItemWidgetIterationInput iterationWidget,
        @Nullable GitLabWorkItemWidgetWeightInput weightWidget,
        @Nullable GitLabWorkItemWidgetProgressInput progressWidget,
        @Nullable GitLabVerificationStatusInput verificationStatusWidget,
        @Nullable GitLabWorkItemWidgetHealthStatusInput healthStatusWidget,
        @Nullable GitLabWorkItemWidgetColorInput colorWidget,
        @Experimental @Nullable List<GitLabWorkItemWidgetCustomFieldValueInputType> customFieldsWidget,
        @Experimental @Nullable GitLabWorkItemWidgetStatusInput statusWidget,
        @Experimental @Nullable GitLabWorkItemWidgetAgentPlanInput agentPlanWidget,
        @Experimental @Nullable GitLabWorkItemWidgetEscalationPolicyInput escalationPolicyWidget) {
    public GitLabWorkItemUpdateInput {
        requireNonNull(id, "id");
        customFieldsWidget = ListUtils.copy(customFieldsWidget);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("assigneesWidget", assigneesWidget, GitLabWorkItemWidgetAssigneesInput::toVariable)
                .value("confidential", confidential)
                .value("descriptionWidget", descriptionWidget, GitLabWorkItemWidgetDescriptionInput::toVariable)
                .value("milestoneWidget", milestoneWidget, GitLabWorkItemWidgetMilestoneInput::toVariable)
                .value("lockVersion", lockVersion)
                .value("awardEmojiWidget", awardEmojiWidget, GitLabWorkItemWidgetAwardEmojiUpdateInput::toVariable)
                .value("crmContactsWidget", crmContactsWidget, GitLabWorkItemWidgetCrmContactsUpdateInput::toVariable)
                .value(
                        "currentUserTodosWidget",
                        currentUserTodosWidget,
                        GitLabWorkItemWidgetCurrentUserTodosInput::toVariable)
                .value(
                        "escalationStatusWidget",
                        escalationStatusWidget,
                        GitLabWorkItemWidgetEscalationStatusInput::toVariable)
                .value("hierarchyWidget", hierarchyWidget, GitLabWorkItemWidgetHierarchyUpdateInput::toVariable)
                .value("id", id)
                .value("labelsWidget", labelsWidget, GitLabWorkItemWidgetLabelsUpdateInput::toVariable)
                .value("moveAfterId", moveAfterId)
                .value("moveBeforeId", moveBeforeId)
                .value("notesWidget", notesWidget, GitLabWorkItemWidgetNotesInput::toVariable)
                .value(
                        "notificationsWidget",
                        notificationsWidget,
                        GitLabWorkItemWidgetNotificationsUpdateInput::toVariable)
                .value("severityWidget", severityWidget, GitLabWorkItemWidgetSeverityInput::toVariable)
                .value(
                        "startAndDueDateWidget",
                        startAndDueDateWidget,
                        GitLabWorkItemWidgetStartAndDueDateUpdateInput::toVariable)
                .value("stateEvent", stateEvent, GitLabWorkItemStateEvent::value)
                .value("timeTrackingWidget", timeTrackingWidget, GitLabWorkItemWidgetTimeTrackingInput::toVariable)
                .value("title", title)
                .value("iterationWidget", iterationWidget, GitLabWorkItemWidgetIterationInput::toVariable)
                .value("weightWidget", weightWidget, GitLabWorkItemWidgetWeightInput::toVariable)
                .value("progressWidget", progressWidget, GitLabWorkItemWidgetProgressInput::toVariable)
                .value("verificationStatusWidget", verificationStatusWidget, GitLabVerificationStatusInput::toVariable)
                .value("healthStatusWidget", healthStatusWidget, GitLabWorkItemWidgetHealthStatusInput::toVariable)
                .value("colorWidget", colorWidget, GitLabWorkItemWidgetColorInput::toVariable)
                .values(
                        "customFieldsWidget",
                        customFieldsWidget,
                        GitLabWorkItemWidgetCustomFieldValueInputType::toVariable)
                .value("statusWidget", statusWidget, GitLabWorkItemWidgetStatusInput::toVariable)
                .value("agentPlanWidget", agentPlanWidget, GitLabWorkItemWidgetAgentPlanInput::toVariable)
                .value(
                        "escalationPolicyWidget",
                        escalationPolicyWidget,
                        GitLabWorkItemWidgetEscalationPolicyInput::toVariable)
                .build();
    }
}
