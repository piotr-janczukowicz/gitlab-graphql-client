package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemUpdateInputBuilder {

    private String clientMutationId;
    private GitLabWorkItemWidgetAssigneesInput assigneesWidget;
    private Boolean confidential;
    private GitLabWorkItemWidgetDescriptionInput descriptionWidget;
    private GitLabWorkItemWidgetMilestoneInput milestoneWidget;
    private Integer lockVersion;
    private GitLabWorkItemWidgetAwardEmojiUpdateInput awardEmojiWidget;
    private GitLabWorkItemWidgetCrmContactsUpdateInput crmContactsWidget;
    private GitLabWorkItemWidgetCurrentUserTodosInput currentUserTodosWidget;
    private GitLabWorkItemWidgetEscalationStatusInput escalationStatusWidget;
    private GitLabWorkItemWidgetHierarchyUpdateInput hierarchyWidget;
    private String id;
    private GitLabWorkItemWidgetLabelsUpdateInput labelsWidget;
    private String moveAfterId;
    private String moveBeforeId;
    private GitLabWorkItemWidgetNotesInput notesWidget;
    private GitLabWorkItemWidgetNotificationsUpdateInput notificationsWidget;
    private GitLabWorkItemWidgetSeverityInput severityWidget;
    private GitLabWorkItemWidgetStartAndDueDateUpdateInput startAndDueDateWidget;
    private GitLabWorkItemStateEvent stateEvent;
    private GitLabWorkItemWidgetTimeTrackingInput timeTrackingWidget;
    private String title;
    private GitLabWorkItemWidgetIterationInput iterationWidget;
    private GitLabWorkItemWidgetWeightInput weightWidget;
    private GitLabWorkItemWidgetProgressInput progressWidget;
    private GitLabVerificationStatusInput verificationStatusWidget;
    private GitLabWorkItemWidgetHealthStatusInput healthStatusWidget;
    private GitLabWorkItemWidgetColorInput colorWidget;
    private List<GitLabWorkItemWidgetCustomFieldValueInputType> customFieldsWidget;
    private GitLabWorkItemWidgetStatusInput statusWidget;
    private GitLabWorkItemWidgetAgentPlanInput agentPlanWidget;
    private GitLabWorkItemWidgetEscalationPolicyInput escalationPolicyWidget;

    private GitLabWorkItemUpdateInputBuilder() {}

    public static GitLabWorkItemUpdateInputBuilder builder() {
        return new GitLabWorkItemUpdateInputBuilder();
    }

    public static GitLabWorkItemUpdateInputBuilder builder(final GitLabWorkItemUpdateInput from) {
        return new GitLabWorkItemUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .assigneesWidget(from.assigneesWidget())
                .confidential(from.confidential())
                .descriptionWidget(from.descriptionWidget())
                .milestoneWidget(from.milestoneWidget())
                .lockVersion(from.lockVersion())
                .awardEmojiWidget(from.awardEmojiWidget())
                .crmContactsWidget(from.crmContactsWidget())
                .currentUserTodosWidget(from.currentUserTodosWidget())
                .escalationStatusWidget(from.escalationStatusWidget())
                .hierarchyWidget(from.hierarchyWidget())
                .id(from.id())
                .labelsWidget(from.labelsWidget())
                .moveAfterId(from.moveAfterId())
                .moveBeforeId(from.moveBeforeId())
                .notesWidget(from.notesWidget())
                .notificationsWidget(from.notificationsWidget())
                .severityWidget(from.severityWidget())
                .startAndDueDateWidget(from.startAndDueDateWidget())
                .stateEvent(from.stateEvent())
                .timeTrackingWidget(from.timeTrackingWidget())
                .title(from.title())
                .iterationWidget(from.iterationWidget())
                .weightWidget(from.weightWidget())
                .progressWidget(from.progressWidget())
                .verificationStatusWidget(from.verificationStatusWidget())
                .healthStatusWidget(from.healthStatusWidget())
                .colorWidget(from.colorWidget())
                .customFieldsWidget(from.customFieldsWidget())
                .statusWidget(from.statusWidget())
                .agentPlanWidget(from.agentPlanWidget())
                .escalationPolicyWidget(from.escalationPolicyWidget());
    }

    public GitLabWorkItemUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder assigneesWidget(final GitLabWorkItemWidgetAssigneesInput assigneesWidget) {
        this.assigneesWidget = assigneesWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder descriptionWidget(final GitLabWorkItemWidgetDescriptionInput descriptionWidget) {
        this.descriptionWidget = descriptionWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder milestoneWidget(final GitLabWorkItemWidgetMilestoneInput milestoneWidget) {
        this.milestoneWidget = milestoneWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder lockVersion(final Integer lockVersion) {
        this.lockVersion = lockVersion;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder awardEmojiWidget(final GitLabWorkItemWidgetAwardEmojiUpdateInput awardEmojiWidget) {
        this.awardEmojiWidget = awardEmojiWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder crmContactsWidget(final GitLabWorkItemWidgetCrmContactsUpdateInput crmContactsWidget) {
        this.crmContactsWidget = crmContactsWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder currentUserTodosWidget(final GitLabWorkItemWidgetCurrentUserTodosInput currentUserTodosWidget) {
        this.currentUserTodosWidget = currentUserTodosWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder escalationStatusWidget(final GitLabWorkItemWidgetEscalationStatusInput escalationStatusWidget) {
        this.escalationStatusWidget = escalationStatusWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder hierarchyWidget(final GitLabWorkItemWidgetHierarchyUpdateInput hierarchyWidget) {
        this.hierarchyWidget = hierarchyWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder labelsWidget(final GitLabWorkItemWidgetLabelsUpdateInput labelsWidget) {
        this.labelsWidget = labelsWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder moveAfterId(final String moveAfterId) {
        this.moveAfterId = moveAfterId;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder moveBeforeId(final String moveBeforeId) {
        this.moveBeforeId = moveBeforeId;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder notesWidget(final GitLabWorkItemWidgetNotesInput notesWidget) {
        this.notesWidget = notesWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder notificationsWidget(final GitLabWorkItemWidgetNotificationsUpdateInput notificationsWidget) {
        this.notificationsWidget = notificationsWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder severityWidget(final GitLabWorkItemWidgetSeverityInput severityWidget) {
        this.severityWidget = severityWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder startAndDueDateWidget(final GitLabWorkItemWidgetStartAndDueDateUpdateInput startAndDueDateWidget) {
        this.startAndDueDateWidget = startAndDueDateWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder stateEvent(final GitLabWorkItemStateEvent stateEvent) {
        this.stateEvent = stateEvent;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder timeTrackingWidget(final GitLabWorkItemWidgetTimeTrackingInput timeTrackingWidget) {
        this.timeTrackingWidget = timeTrackingWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder iterationWidget(final GitLabWorkItemWidgetIterationInput iterationWidget) {
        this.iterationWidget = iterationWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder weightWidget(final GitLabWorkItemWidgetWeightInput weightWidget) {
        this.weightWidget = weightWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder progressWidget(final GitLabWorkItemWidgetProgressInput progressWidget) {
        this.progressWidget = progressWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder verificationStatusWidget(final GitLabVerificationStatusInput verificationStatusWidget) {
        this.verificationStatusWidget = verificationStatusWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder healthStatusWidget(final GitLabWorkItemWidgetHealthStatusInput healthStatusWidget) {
        this.healthStatusWidget = healthStatusWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder colorWidget(final GitLabWorkItemWidgetColorInput colorWidget) {
        this.colorWidget = colorWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder customFieldsWidget(final List<GitLabWorkItemWidgetCustomFieldValueInputType> customFieldsWidget) {
        this.customFieldsWidget = customFieldsWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder statusWidget(final GitLabWorkItemWidgetStatusInput statusWidget) {
        this.statusWidget = statusWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder agentPlanWidget(final GitLabWorkItemWidgetAgentPlanInput agentPlanWidget) {
        this.agentPlanWidget = agentPlanWidget;
        return this;
    }

    public GitLabWorkItemUpdateInputBuilder escalationPolicyWidget(final GitLabWorkItemWidgetEscalationPolicyInput escalationPolicyWidget) {
        this.escalationPolicyWidget = escalationPolicyWidget;
        return this;
    }

    public GitLabWorkItemUpdateInput build() {
        return new GitLabWorkItemUpdateInput(clientMutationId, assigneesWidget, confidential, descriptionWidget, milestoneWidget, lockVersion, awardEmojiWidget, crmContactsWidget, currentUserTodosWidget, escalationStatusWidget, hierarchyWidget, id, labelsWidget, moveAfterId, moveBeforeId, notesWidget, notificationsWidget, severityWidget, startAndDueDateWidget, stateEvent, timeTrackingWidget, title, iterationWidget, weightWidget, progressWidget, verificationStatusWidget, healthStatusWidget, colorWidget, customFieldsWidget, statusWidget, agentPlanWidget, escalationPolicyWidget);
    }
}
