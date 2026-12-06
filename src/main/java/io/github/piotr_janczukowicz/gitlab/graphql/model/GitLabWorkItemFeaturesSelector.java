package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabWorkItemFeaturesSelector {

    <R extends @Nullable Object> @Nullable R agentPlan(Function<GitLabWorkItemWidgetAgentPlanSelector, R> selection);

    <R extends @Nullable Object> @Nullable R aiSession(Function<GitLabWorkItemWidgetAiSessionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R assignees(Function<GitLabWorkItemWidgetAssigneesSelector, R> selection);

    <R extends @Nullable Object> @Nullable R awardEmoji(Function<GitLabWorkItemWidgetAwardEmojiSelector, R> selection);

    <R extends @Nullable Object> @Nullable R color(Function<GitLabWorkItemWidgetColorSelector, R> selection);

    <R extends @Nullable Object> @Nullable R crmContacts(
            Function<GitLabWorkItemWidgetCrmContactsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R currentUserTodos(
            Function<GitLabWorkItemWidgetCurrentUserTodosSelector, R> selection);

    <R extends @Nullable Object> @Nullable R customFields(
            Function<GitLabWorkItemWidgetCustomFieldsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R decisionLog(
            Function<GitLabWorkItemWidgetDecisionLogSelector, R> selection);

    <R extends @Nullable Object> @Nullable R description(
            Function<GitLabWorkItemWidgetDescriptionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R designs(Function<GitLabWorkItemWidgetDesignsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R development(
            Function<GitLabWorkItemWidgetDevelopmentSelector, R> selection);

    <R extends @Nullable Object> @Nullable R emailParticipants(
            Function<GitLabWorkItemWidgetEmailParticipantsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R errorTracking(
            Function<GitLabWorkItemWidgetErrorTrackingSelector, R> selection);

    <R extends @Nullable Object> @Nullable R escalationPolicy(
            Function<GitLabWorkItemWidgetEscalationPolicySelector, R> selection);

    <R extends @Nullable Object> @Nullable R escalationStatus(
            Function<GitLabWorkItemWidgetEscalationStatusSelector, R> selection);

    <R extends @Nullable Object> @Nullable R healthStatus(
            Function<GitLabWorkItemWidgetHealthStatusSelector, R> selection);

    <R extends @Nullable Object> @Nullable R hierarchy(Function<GitLabWorkItemWidgetHierarchySelector, R> selection);

    <R extends @Nullable Object> @Nullable R iteration(Function<GitLabWorkItemWidgetIterationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R labels(Function<GitLabWorkItemWidgetLabelsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R linkedItems(
            Function<GitLabWorkItemWidgetLinkedItemsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R linkedResources(
            Function<GitLabWorkItemWidgetLinkedResourcesSelector, R> selection);

    <R extends @Nullable Object> @Nullable R milestone(Function<GitLabWorkItemWidgetMilestoneSelector, R> selection);

    <R extends @Nullable Object> @Nullable R notes(Function<GitLabWorkItemWidgetNotesSelector, R> selection);

    <R extends @Nullable Object> @Nullable R notifications(
            Function<GitLabWorkItemWidgetNotificationsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R participants(
            Function<GitLabWorkItemWidgetParticipantsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R progress(Function<GitLabWorkItemWidgetProgressSelector, R> selection);

    <R extends @Nullable Object> @Nullable R requester(Function<GitLabWorkItemWidgetRequesterSelector, R> selection);

    <R extends @Nullable Object> @Nullable R requirementLegacy(
            Function<GitLabWorkItemWidgetRequirementLegacySelector, R> selection);

    <R extends @Nullable Object> @Nullable R severity(Function<GitLabWorkItemWidgetSeveritySelector, R> selection);

    <R extends @Nullable Object> @Nullable R startAndDueDate(
            Function<GitLabWorkItemWidgetStartAndDueDateSelector, R> selection);

    <R extends @Nullable Object> @Nullable R status(Function<GitLabWorkItemWidgetStatusSelector, R> selection);

    <R extends @Nullable Object> @Nullable R testReports(
            Function<GitLabWorkItemWidgetTestReportsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R timeTracking(
            Function<GitLabWorkItemWidgetTimeTrackingSelector, R> selection);

    <R extends @Nullable Object> @Nullable R verificationStatus(
            Function<GitLabWorkItemWidgetVerificationStatusSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilities(
            Function<GitLabWorkItemWidgetVulnerabilitiesSelector, R> selection);

    <R extends @Nullable Object> @Nullable R weight(Function<GitLabWorkItemWidgetWeightSelector, R> selection);
}
