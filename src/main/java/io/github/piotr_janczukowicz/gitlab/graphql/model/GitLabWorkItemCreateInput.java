package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemCreateInput(
        @Nullable String clientMutationId,
        @Nullable GitLabWorkItemWidgetAssigneesInput assigneesWidget,
        @Nullable Boolean confidential,
        @Nullable GitLabWorkItemWidgetDescriptionInput descriptionWidget,
        @Nullable GitLabWorkItemWidgetMilestoneInput milestoneWidget,
        @Nullable String createSource,
        @Nullable Instant createdAt,
        @Nullable GitLabWorkItemWidgetCrmContactsCreateInput crmContactsWidget,
        @Deprecated(since = "16.9") @Nullable String description,
        @Nullable GitLabWorkItemWidgetDevelopmentCreateInput developmentWidget,
        @Nullable GitLabWorkItemResolveDiscussionsInput discussionsToResolve,
        @Experimental @Nullable GitLabWorkItemWidgetEscalationStatusInput escalationStatusWidget,
        @Nullable GitLabWorkItemWidgetHierarchyCreateInput hierarchyWidget,
        @Nullable GitLabWorkItemWidgetLabelsCreateInput labelsWidget,
        @Nullable GitLabWorkItemWidgetLinkedItemsCreateInput linkedItemsWidget,
        @Nullable String namespacePath,
        @Deprecated(since = "15.10") @Nullable String projectPath,
        @Experimental @Nullable GitLabWorkItemWidgetSeverityInput severityWidget,
        @Nullable GitLabWorkItemWidgetStartAndDueDateUpdateInput startAndDueDateWidget,
        String title,
        String workItemTypeId,
        @Nullable GitLabWorkItemWidgetWeightInput weightWidget,
        @Nullable GitLabWorkItemWidgetHealthStatusInput healthStatusWidget,
        @Nullable GitLabWorkItemWidgetIterationInput iterationWidget,
        @Nullable GitLabWorkItemWidgetColorInput colorWidget,
        @Experimental @Nullable List<GitLabWorkItemWidgetCustomFieldValueInputType> customFieldsWidget,
        @Experimental @Nullable String vulnerabilityId,
        @Experimental @Nullable GitLabWorkItemWidgetStatusInput statusWidget,
        @Experimental @Nullable GitLabWorkItemWidgetAgentPlanInput agentPlanWidget,
        @Experimental @Nullable GitLabWorkItemWidgetEscalationPolicyInput escalationPolicyWidget) {
    public GitLabWorkItemCreateInput {
        requireNonNull(title, "title");
        requireNonNull(workItemTypeId, "workItemTypeId");
        customFieldsWidget = ListUtils.copy(customFieldsWidget);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("assigneesWidget", assigneesWidget, GitLabWorkItemWidgetAssigneesInput::toVariable)
                .value("confidential", confidential)
                .value("descriptionWidget", descriptionWidget, GitLabWorkItemWidgetDescriptionInput::toVariable)
                .value("milestoneWidget", milestoneWidget, GitLabWorkItemWidgetMilestoneInput::toVariable)
                .value("createSource", createSource)
                .value("createdAt", createdAt, Object::toString)
                .value("crmContactsWidget", crmContactsWidget, GitLabWorkItemWidgetCrmContactsCreateInput::toVariable)
                .value("description", description)
                .value("developmentWidget", developmentWidget, GitLabWorkItemWidgetDevelopmentCreateInput::toVariable)
                .value("discussionsToResolve", discussionsToResolve, GitLabWorkItemResolveDiscussionsInput::toVariable)
                .value(
                        "escalationStatusWidget",
                        escalationStatusWidget,
                        GitLabWorkItemWidgetEscalationStatusInput::toVariable)
                .value("hierarchyWidget", hierarchyWidget, GitLabWorkItemWidgetHierarchyCreateInput::toVariable)
                .value("labelsWidget", labelsWidget, GitLabWorkItemWidgetLabelsCreateInput::toVariable)
                .value("linkedItemsWidget", linkedItemsWidget, GitLabWorkItemWidgetLinkedItemsCreateInput::toVariable)
                .value("namespacePath", namespacePath)
                .value("projectPath", projectPath)
                .value("severityWidget", severityWidget, GitLabWorkItemWidgetSeverityInput::toVariable)
                .value(
                        "startAndDueDateWidget",
                        startAndDueDateWidget,
                        GitLabWorkItemWidgetStartAndDueDateUpdateInput::toVariable)
                .value("title", title)
                .value("workItemTypeId", workItemTypeId)
                .value("weightWidget", weightWidget, GitLabWorkItemWidgetWeightInput::toVariable)
                .value("healthStatusWidget", healthStatusWidget, GitLabWorkItemWidgetHealthStatusInput::toVariable)
                .value("iterationWidget", iterationWidget, GitLabWorkItemWidgetIterationInput::toVariable)
                .value("colorWidget", colorWidget, GitLabWorkItemWidgetColorInput::toVariable)
                .values(
                        "customFieldsWidget",
                        customFieldsWidget,
                        GitLabWorkItemWidgetCustomFieldValueInputType::toVariable)
                .value("vulnerabilityId", vulnerabilityId)
                .value("statusWidget", statusWidget, GitLabWorkItemWidgetStatusInput::toVariable)
                .value("agentPlanWidget", agentPlanWidget, GitLabWorkItemWidgetAgentPlanInput::toVariable)
                .value(
                        "escalationPolicyWidget",
                        escalationPolicyWidget,
                        GitLabWorkItemWidgetEscalationPolicyInput::toVariable)
                .build();
    }
}
