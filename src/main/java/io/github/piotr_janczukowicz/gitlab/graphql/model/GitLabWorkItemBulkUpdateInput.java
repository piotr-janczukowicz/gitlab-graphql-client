package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemBulkUpdateInput(
        @Nullable String clientMutationId,
        @Experimental @Nullable GitLabWorkItemWidgetAssigneesInput assigneesWidget,
        @Experimental @Nullable Boolean confidential,
        List<String> ids,
        @Experimental @Nullable GitLabWorkItemWidgetMilestoneInput milestoneWidget,
        @Experimental @Nullable GitLabWorkItemStateEvent stateEvent,
        @Experimental @Nullable GitLabWorkItemSubscriptionEvent subscriptionEvent,
        String fullPath,
        @Nullable GitLabWorkItemWidgetLabelsUpdateInput labelsWidget,
        @Experimental @Nullable GitLabWorkItemWidgetHierarchyCreateInput hierarchyWidget,
        @Experimental @Nullable GitLabWorkItemWidgetHealthStatusInput healthStatusWidget,
        @Experimental @Nullable GitLabWorkItemWidgetIterationInput iterationWidget,
        @Experimental @Nullable GitLabWorkItemWidgetStatusInput statusWidget) {
    public GitLabWorkItemBulkUpdateInput {
        ids = ListUtils.copyOf(ids, "ids");
        requireNonNull(fullPath, "fullPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("assigneesWidget", assigneesWidget, GitLabWorkItemWidgetAssigneesInput::toVariable)
                .value("confidential", confidential)
                .value("ids", ids)
                .value("milestoneWidget", milestoneWidget, GitLabWorkItemWidgetMilestoneInput::toVariable)
                .value("stateEvent", stateEvent, GitLabWorkItemStateEvent::value)
                .value("subscriptionEvent", subscriptionEvent, GitLabWorkItemSubscriptionEvent::value)
                .value("fullPath", fullPath)
                .value("labelsWidget", labelsWidget, GitLabWorkItemWidgetLabelsUpdateInput::toVariable)
                .value("hierarchyWidget", hierarchyWidget, GitLabWorkItemWidgetHierarchyCreateInput::toVariable)
                .value("healthStatusWidget", healthStatusWidget, GitLabWorkItemWidgetHealthStatusInput::toVariable)
                .value("iterationWidget", iterationWidget, GitLabWorkItemWidgetIterationInput::toVariable)
                .value("statusWidget", statusWidget, GitLabWorkItemWidgetStatusInput::toVariable)
                .build();
    }
}
