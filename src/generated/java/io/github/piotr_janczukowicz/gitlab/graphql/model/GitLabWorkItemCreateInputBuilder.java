package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabWorkItemCreateInputBuilder {

    private String clientMutationId;
    private GitLabWorkItemWidgetAssigneesInput assigneesWidget;
    private Boolean confidential;
    private GitLabWorkItemWidgetDescriptionInput descriptionWidget;
    private GitLabWorkItemWidgetMilestoneInput milestoneWidget;
    private String createSource;
    private Instant createdAt;
    private GitLabWorkItemWidgetCrmContactsCreateInput crmContactsWidget;
    private String description;
    private GitLabWorkItemWidgetDevelopmentCreateInput developmentWidget;
    private GitLabWorkItemResolveDiscussionsInput discussionsToResolve;
    private GitLabWorkItemWidgetEscalationStatusInput escalationStatusWidget;
    private GitLabWorkItemWidgetHierarchyCreateInput hierarchyWidget;
    private GitLabWorkItemWidgetLabelsCreateInput labelsWidget;
    private GitLabWorkItemWidgetLinkedItemsCreateInput linkedItemsWidget;
    private String namespacePath;
    private String projectPath;
    private GitLabWorkItemWidgetSeverityInput severityWidget;
    private GitLabWorkItemWidgetStartAndDueDateUpdateInput startAndDueDateWidget;
    private String title;
    private String workItemTypeId;
    private GitLabWorkItemWidgetWeightInput weightWidget;
    private GitLabWorkItemWidgetHealthStatusInput healthStatusWidget;
    private GitLabWorkItemWidgetIterationInput iterationWidget;
    private GitLabWorkItemWidgetColorInput colorWidget;
    private List<GitLabWorkItemWidgetCustomFieldValueInputType> customFieldsWidget;
    private String vulnerabilityId;
    private GitLabWorkItemWidgetStatusInput statusWidget;
    private GitLabWorkItemWidgetAgentPlanInput agentPlanWidget;
    private GitLabWorkItemWidgetEscalationPolicyInput escalationPolicyWidget;

    private GitLabWorkItemCreateInputBuilder() {}

    public static GitLabWorkItemCreateInputBuilder builder() {
        return new GitLabWorkItemCreateInputBuilder();
    }

    public static GitLabWorkItemCreateInputBuilder builder(final GitLabWorkItemCreateInput from) {
        return new GitLabWorkItemCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .assigneesWidget(from.assigneesWidget())
                .confidential(from.confidential())
                .descriptionWidget(from.descriptionWidget())
                .milestoneWidget(from.milestoneWidget())
                .createSource(from.createSource())
                .createdAt(from.createdAt())
                .crmContactsWidget(from.crmContactsWidget())
                .description(from.description())
                .developmentWidget(from.developmentWidget())
                .discussionsToResolve(from.discussionsToResolve())
                .escalationStatusWidget(from.escalationStatusWidget())
                .hierarchyWidget(from.hierarchyWidget())
                .labelsWidget(from.labelsWidget())
                .linkedItemsWidget(from.linkedItemsWidget())
                .namespacePath(from.namespacePath())
                .projectPath(from.projectPath())
                .severityWidget(from.severityWidget())
                .startAndDueDateWidget(from.startAndDueDateWidget())
                .title(from.title())
                .workItemTypeId(from.workItemTypeId())
                .weightWidget(from.weightWidget())
                .healthStatusWidget(from.healthStatusWidget())
                .iterationWidget(from.iterationWidget())
                .colorWidget(from.colorWidget())
                .customFieldsWidget(from.customFieldsWidget())
                .vulnerabilityId(from.vulnerabilityId())
                .statusWidget(from.statusWidget())
                .agentPlanWidget(from.agentPlanWidget())
                .escalationPolicyWidget(from.escalationPolicyWidget());
    }

    public GitLabWorkItemCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder assigneesWidget(final GitLabWorkItemWidgetAssigneesInput assigneesWidget) {
        this.assigneesWidget = assigneesWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder descriptionWidget(final GitLabWorkItemWidgetDescriptionInput descriptionWidget) {
        this.descriptionWidget = descriptionWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder milestoneWidget(final GitLabWorkItemWidgetMilestoneInput milestoneWidget) {
        this.milestoneWidget = milestoneWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder createSource(final String createSource) {
        this.createSource = createSource;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder crmContactsWidget(final GitLabWorkItemWidgetCrmContactsCreateInput crmContactsWidget) {
        this.crmContactsWidget = crmContactsWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder developmentWidget(final GitLabWorkItemWidgetDevelopmentCreateInput developmentWidget) {
        this.developmentWidget = developmentWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder discussionsToResolve(final GitLabWorkItemResolveDiscussionsInput discussionsToResolve) {
        this.discussionsToResolve = discussionsToResolve;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder escalationStatusWidget(final GitLabWorkItemWidgetEscalationStatusInput escalationStatusWidget) {
        this.escalationStatusWidget = escalationStatusWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder hierarchyWidget(final GitLabWorkItemWidgetHierarchyCreateInput hierarchyWidget) {
        this.hierarchyWidget = hierarchyWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder labelsWidget(final GitLabWorkItemWidgetLabelsCreateInput labelsWidget) {
        this.labelsWidget = labelsWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder linkedItemsWidget(final GitLabWorkItemWidgetLinkedItemsCreateInput linkedItemsWidget) {
        this.linkedItemsWidget = linkedItemsWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder severityWidget(final GitLabWorkItemWidgetSeverityInput severityWidget) {
        this.severityWidget = severityWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder startAndDueDateWidget(final GitLabWorkItemWidgetStartAndDueDateUpdateInput startAndDueDateWidget) {
        this.startAndDueDateWidget = startAndDueDateWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder workItemTypeId(final String workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder weightWidget(final GitLabWorkItemWidgetWeightInput weightWidget) {
        this.weightWidget = weightWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder healthStatusWidget(final GitLabWorkItemWidgetHealthStatusInput healthStatusWidget) {
        this.healthStatusWidget = healthStatusWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder iterationWidget(final GitLabWorkItemWidgetIterationInput iterationWidget) {
        this.iterationWidget = iterationWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder colorWidget(final GitLabWorkItemWidgetColorInput colorWidget) {
        this.colorWidget = colorWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder customFieldsWidget(final List<GitLabWorkItemWidgetCustomFieldValueInputType> customFieldsWidget) {
        this.customFieldsWidget = customFieldsWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder vulnerabilityId(final String vulnerabilityId) {
        this.vulnerabilityId = vulnerabilityId;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder statusWidget(final GitLabWorkItemWidgetStatusInput statusWidget) {
        this.statusWidget = statusWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder agentPlanWidget(final GitLabWorkItemWidgetAgentPlanInput agentPlanWidget) {
        this.agentPlanWidget = agentPlanWidget;
        return this;
    }

    public GitLabWorkItemCreateInputBuilder escalationPolicyWidget(final GitLabWorkItemWidgetEscalationPolicyInput escalationPolicyWidget) {
        this.escalationPolicyWidget = escalationPolicyWidget;
        return this;
    }

    public GitLabWorkItemCreateInput build() {
        return new GitLabWorkItemCreateInput(clientMutationId, assigneesWidget, confidential, descriptionWidget, milestoneWidget, createSource, createdAt, crmContactsWidget, description, developmentWidget, discussionsToResolve, escalationStatusWidget, hierarchyWidget, labelsWidget, linkedItemsWidget, namespacePath, projectPath, severityWidget, startAndDueDateWidget, title, workItemTypeId, weightWidget, healthStatusWidget, iterationWidget, colorWidget, customFieldsWidget, vulnerabilityId, statusWidget, agentPlanWidget, escalationPolicyWidget);
    }
}
