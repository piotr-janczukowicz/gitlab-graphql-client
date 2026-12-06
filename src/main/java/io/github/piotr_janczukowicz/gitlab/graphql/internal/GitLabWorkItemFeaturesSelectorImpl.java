package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemFeaturesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetAgentPlanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetAiSessionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetAssigneesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetAwardEmojiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetColorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCrmContactsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCurrentUserTodosSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCustomFieldsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDecisionLogSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDescriptionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDesignsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDevelopmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetEmailParticipantsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetErrorTrackingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetEscalationPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetEscalationStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetHealthStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetHierarchySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetIterationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetLabelsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetLinkedItemsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetLinkedResourcesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetNotesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetNotificationsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetParticipantsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetProgressSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetRequesterSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetRequirementLegacySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetSeveritySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetStartAndDueDateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetTestReportsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetTimeTrackingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetVerificationStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetVulnerabilitiesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetWeightSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemFeaturesSelectorImpl implements GitLabWorkItemFeaturesSelector {

    private final Cursor cursor;

    GitLabWorkItemFeaturesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R agentPlan(
            final Function<GitLabWorkItemWidgetAgentPlanSelector, R> selection) {
        return cursor.object(
                "agentPlan", child -> selection.apply(new GitLabWorkItemWidgetAgentPlanSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiSession(
            final Function<GitLabWorkItemWidgetAiSessionSelector, R> selection) {
        return cursor.object(
                "aiSession", child -> selection.apply(new GitLabWorkItemWidgetAiSessionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R assignees(
            final Function<GitLabWorkItemWidgetAssigneesSelector, R> selection) {
        return cursor.object(
                "assignees", child -> selection.apply(new GitLabWorkItemWidgetAssigneesSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R awardEmoji(
            final Function<GitLabWorkItemWidgetAwardEmojiSelector, R> selection) {
        return cursor.object(
                "awardEmoji", child -> selection.apply(new GitLabWorkItemWidgetAwardEmojiSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R color(
            final Function<GitLabWorkItemWidgetColorSelector, R> selection) {
        return cursor.object("color", child -> selection.apply(new GitLabWorkItemWidgetColorSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R crmContacts(
            final Function<GitLabWorkItemWidgetCrmContactsSelector, R> selection) {
        return cursor.object(
                "crmContacts", child -> selection.apply(new GitLabWorkItemWidgetCrmContactsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R currentUserTodos(
            final Function<GitLabWorkItemWidgetCurrentUserTodosSelector, R> selection) {
        return cursor.object(
                "currentUserTodos",
                child -> selection.apply(new GitLabWorkItemWidgetCurrentUserTodosSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R customFields(
            final Function<GitLabWorkItemWidgetCustomFieldsSelector, R> selection) {
        return cursor.object(
                "customFields", child -> selection.apply(new GitLabWorkItemWidgetCustomFieldsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R decisionLog(
            final Function<GitLabWorkItemWidgetDecisionLogSelector, R> selection) {
        return cursor.object(
                "decisionLog", child -> selection.apply(new GitLabWorkItemWidgetDecisionLogSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R description(
            final Function<GitLabWorkItemWidgetDescriptionSelector, R> selection) {
        return cursor.object(
                "description", child -> selection.apply(new GitLabWorkItemWidgetDescriptionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R designs(
            final Function<GitLabWorkItemWidgetDesignsSelector, R> selection) {
        return cursor.object("designs", child -> selection.apply(new GitLabWorkItemWidgetDesignsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R development(
            final Function<GitLabWorkItemWidgetDevelopmentSelector, R> selection) {
        return cursor.object(
                "development", child -> selection.apply(new GitLabWorkItemWidgetDevelopmentSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R emailParticipants(
            final Function<GitLabWorkItemWidgetEmailParticipantsSelector, R> selection) {
        return cursor.object(
                "emailParticipants",
                child -> selection.apply(new GitLabWorkItemWidgetEmailParticipantsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R errorTracking(
            final Function<GitLabWorkItemWidgetErrorTrackingSelector, R> selection) {
        return cursor.object(
                "errorTracking", child -> selection.apply(new GitLabWorkItemWidgetErrorTrackingSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R escalationPolicy(
            final Function<GitLabWorkItemWidgetEscalationPolicySelector, R> selection) {
        return cursor.object(
                "escalationPolicy",
                child -> selection.apply(new GitLabWorkItemWidgetEscalationPolicySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R escalationStatus(
            final Function<GitLabWorkItemWidgetEscalationStatusSelector, R> selection) {
        return cursor.object(
                "escalationStatus",
                child -> selection.apply(new GitLabWorkItemWidgetEscalationStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R healthStatus(
            final Function<GitLabWorkItemWidgetHealthStatusSelector, R> selection) {
        return cursor.object(
                "healthStatus", child -> selection.apply(new GitLabWorkItemWidgetHealthStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R hierarchy(
            final Function<GitLabWorkItemWidgetHierarchySelector, R> selection) {
        return cursor.object(
                "hierarchy", child -> selection.apply(new GitLabWorkItemWidgetHierarchySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R iteration(
            final Function<GitLabWorkItemWidgetIterationSelector, R> selection) {
        return cursor.object(
                "iteration", child -> selection.apply(new GitLabWorkItemWidgetIterationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R labels(
            final Function<GitLabWorkItemWidgetLabelsSelector, R> selection) {
        return cursor.object("labels", child -> selection.apply(new GitLabWorkItemWidgetLabelsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R linkedItems(
            final Function<GitLabWorkItemWidgetLinkedItemsSelector, R> selection) {
        return cursor.object(
                "linkedItems", child -> selection.apply(new GitLabWorkItemWidgetLinkedItemsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R linkedResources(
            final Function<GitLabWorkItemWidgetLinkedResourcesSelector, R> selection) {
        return cursor.object(
                "linkedResources",
                child -> selection.apply(new GitLabWorkItemWidgetLinkedResourcesSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R milestone(
            final Function<GitLabWorkItemWidgetMilestoneSelector, R> selection) {
        return cursor.object(
                "milestone", child -> selection.apply(new GitLabWorkItemWidgetMilestoneSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R notes(
            final Function<GitLabWorkItemWidgetNotesSelector, R> selection) {
        return cursor.object("notes", child -> selection.apply(new GitLabWorkItemWidgetNotesSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R notifications(
            final Function<GitLabWorkItemWidgetNotificationsSelector, R> selection) {
        return cursor.object(
                "notifications", child -> selection.apply(new GitLabWorkItemWidgetNotificationsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R participants(
            final Function<GitLabWorkItemWidgetParticipantsSelector, R> selection) {
        return cursor.object(
                "participants", child -> selection.apply(new GitLabWorkItemWidgetParticipantsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R progress(
            final Function<GitLabWorkItemWidgetProgressSelector, R> selection) {
        return cursor.object("progress", child -> selection.apply(new GitLabWorkItemWidgetProgressSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R requester(
            final Function<GitLabWorkItemWidgetRequesterSelector, R> selection) {
        return cursor.object(
                "requester", child -> selection.apply(new GitLabWorkItemWidgetRequesterSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R requirementLegacy(
            final Function<GitLabWorkItemWidgetRequirementLegacySelector, R> selection) {
        return cursor.object(
                "requirementLegacy",
                child -> selection.apply(new GitLabWorkItemWidgetRequirementLegacySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R severity(
            final Function<GitLabWorkItemWidgetSeveritySelector, R> selection) {
        return cursor.object("severity", child -> selection.apply(new GitLabWorkItemWidgetSeveritySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R startAndDueDate(
            final Function<GitLabWorkItemWidgetStartAndDueDateSelector, R> selection) {
        return cursor.object(
                "startAndDueDate",
                child -> selection.apply(new GitLabWorkItemWidgetStartAndDueDateSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R status(
            final Function<GitLabWorkItemWidgetStatusSelector, R> selection) {
        return cursor.object("status", child -> selection.apply(new GitLabWorkItemWidgetStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R testReports(
            final Function<GitLabWorkItemWidgetTestReportsSelector, R> selection) {
        return cursor.object(
                "testReports", child -> selection.apply(new GitLabWorkItemWidgetTestReportsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R timeTracking(
            final Function<GitLabWorkItemWidgetTimeTrackingSelector, R> selection) {
        return cursor.object(
                "timeTracking", child -> selection.apply(new GitLabWorkItemWidgetTimeTrackingSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R verificationStatus(
            final Function<GitLabWorkItemWidgetVerificationStatusSelector, R> selection) {
        return cursor.object(
                "verificationStatus",
                child -> selection.apply(new GitLabWorkItemWidgetVerificationStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R vulnerabilities(
            final Function<GitLabWorkItemWidgetVulnerabilitiesSelector, R> selection) {
        return cursor.object(
                "vulnerabilities",
                child -> selection.apply(new GitLabWorkItemWidgetVulnerabilitiesSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R weight(
            final Function<GitLabWorkItemWidgetWeightSelector, R> selection) {
        return cursor.object("weight", child -> selection.apply(new GitLabWorkItemWidgetWeightSelectorImpl(child)));
    }
}
