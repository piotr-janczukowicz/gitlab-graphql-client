package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemBulkUpdateInputBuilder {

    private String clientMutationId;
    private GitLabWorkItemWidgetAssigneesInput assigneesWidget;
    private Boolean confidential;
    private List<String> ids;
    private GitLabWorkItemWidgetMilestoneInput milestoneWidget;
    private GitLabWorkItemStateEvent stateEvent;
    private GitLabWorkItemSubscriptionEvent subscriptionEvent;
    private String fullPath;
    private GitLabWorkItemWidgetLabelsUpdateInput labelsWidget;
    private GitLabWorkItemWidgetHierarchyCreateInput hierarchyWidget;
    private GitLabWorkItemWidgetHealthStatusInput healthStatusWidget;
    private GitLabWorkItemWidgetIterationInput iterationWidget;
    private GitLabWorkItemWidgetStatusInput statusWidget;

    private GitLabWorkItemBulkUpdateInputBuilder() {}

    public static GitLabWorkItemBulkUpdateInputBuilder builder() {
        return new GitLabWorkItemBulkUpdateInputBuilder();
    }

    public static GitLabWorkItemBulkUpdateInputBuilder builder(final GitLabWorkItemBulkUpdateInput from) {
        return new GitLabWorkItemBulkUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .assigneesWidget(from.assigneesWidget())
                .confidential(from.confidential())
                .ids(from.ids())
                .milestoneWidget(from.milestoneWidget())
                .stateEvent(from.stateEvent())
                .subscriptionEvent(from.subscriptionEvent())
                .fullPath(from.fullPath())
                .labelsWidget(from.labelsWidget())
                .hierarchyWidget(from.hierarchyWidget())
                .healthStatusWidget(from.healthStatusWidget())
                .iterationWidget(from.iterationWidget())
                .statusWidget(from.statusWidget());
    }

    public GitLabWorkItemBulkUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemBulkUpdateInputBuilder assigneesWidget(final GitLabWorkItemWidgetAssigneesInput assigneesWidget) {
        this.assigneesWidget = assigneesWidget;
        return this;
    }

    public GitLabWorkItemBulkUpdateInputBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabWorkItemBulkUpdateInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabWorkItemBulkUpdateInputBuilder milestoneWidget(final GitLabWorkItemWidgetMilestoneInput milestoneWidget) {
        this.milestoneWidget = milestoneWidget;
        return this;
    }

    public GitLabWorkItemBulkUpdateInputBuilder stateEvent(final GitLabWorkItemStateEvent stateEvent) {
        this.stateEvent = stateEvent;
        return this;
    }

    public GitLabWorkItemBulkUpdateInputBuilder subscriptionEvent(final GitLabWorkItemSubscriptionEvent subscriptionEvent) {
        this.subscriptionEvent = subscriptionEvent;
        return this;
    }

    public GitLabWorkItemBulkUpdateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabWorkItemBulkUpdateInputBuilder labelsWidget(final GitLabWorkItemWidgetLabelsUpdateInput labelsWidget) {
        this.labelsWidget = labelsWidget;
        return this;
    }

    public GitLabWorkItemBulkUpdateInputBuilder hierarchyWidget(final GitLabWorkItemWidgetHierarchyCreateInput hierarchyWidget) {
        this.hierarchyWidget = hierarchyWidget;
        return this;
    }

    public GitLabWorkItemBulkUpdateInputBuilder healthStatusWidget(final GitLabWorkItemWidgetHealthStatusInput healthStatusWidget) {
        this.healthStatusWidget = healthStatusWidget;
        return this;
    }

    public GitLabWorkItemBulkUpdateInputBuilder iterationWidget(final GitLabWorkItemWidgetIterationInput iterationWidget) {
        this.iterationWidget = iterationWidget;
        return this;
    }

    public GitLabWorkItemBulkUpdateInputBuilder statusWidget(final GitLabWorkItemWidgetStatusInput statusWidget) {
        this.statusWidget = statusWidget;
        return this;
    }

    public GitLabWorkItemBulkUpdateInput build() {
        return new GitLabWorkItemBulkUpdateInput(clientMutationId, assigneesWidget, confidential, ids, milestoneWidget, stateEvent, subscriptionEvent, fullPath, labelsWidget, hierarchyWidget, healthStatusWidget, iterationWidget, statusWidget);
    }
}
