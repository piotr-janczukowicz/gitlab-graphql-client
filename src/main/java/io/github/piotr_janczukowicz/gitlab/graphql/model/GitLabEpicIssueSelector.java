package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabEpicIssueSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "15.6")
    <R extends @Nullable Object> @Nullable R alertManagementAlert(
            Function<GitLabAlertManagementAlertSelector, R> selection);

    <R extends @Nullable Object> Connection<R> alertManagementAlerts(
            Paging paging,
            GitLabEpicIssueAlertManagementAlertsFilter filter,
            Function<GitLabAlertManagementAlertSelector, R> selection);

    <R extends @Nullable Object> Connection<R> alertManagementAlerts(
            Paging paging, Function<GitLabAlertManagementAlertSelector, R> selection);

    <R extends @Nullable Object> Connection<R> assignees(Paging paging, Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> R author(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> List<R> availableQuickActions(Function<GitLabQuickActionCommandSelector, R> selection);

    boolean blocked();

    @Nullable Integer blockedByCount();

    <R extends @Nullable Object> Connection<R> blockedByIssues(
            Paging paging, Function<GitLabIssueSelector, R> selection);

    int blockingCount();

    <R extends @Nullable Object> @Nullable R closedAsDuplicateOf(Function<GitLabIssueSelector, R> selection);

    @Nullable Instant closedAt();

    <R extends @Nullable Object> Connection<R> commenters(Paging paging, Function<GitLabUserCoreSelector, R> selection);

    boolean confidential();

    @Nullable String createNoteEmail();

    Instant createdAt();

    <R extends @Nullable Object> Connection<R> currentUserTodos(
            Paging paging, GitLabEpicIssueCurrentUserTodosFilter filter, Function<GitLabTodoSelector, R> selection);

    <R extends @Nullable Object> Connection<R> currentUserTodos(
            Paging paging, Function<GitLabTodoSelector, R> selection);

    <R extends @Nullable Object> Connection<R> customerRelationsContacts(
            Paging paging, Function<GitLabCustomerRelationsContactSelector, R> selection);

    @Nullable String description();

    @Nullable String descriptionHtml();

    <R extends @Nullable Object> @Nullable R designCollection(Function<GitLabDesignCollectionSelector, R> selection);

    boolean discussionLocked();

    <R extends @Nullable Object> Connection<R> discussions(
            Paging paging, Function<GitLabDiscussionSelector, R> selection);

    int downvotes();

    @Nullable Instant dueDate();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.3")
    boolean emailsDisabled();

    boolean emailsEnabled();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R epic(Function<GitLabEpicSelector, R> selection);

    String epicIssueId();

    <R extends @Nullable Object> @Nullable R escalationPolicy(
            Function<GitLabEscalationPolicyTypeSelector, R> selection);

    @Nullable GitLabIssueEscalationStatus escalationStatus();

    @Nullable String externalAuthor();

    boolean hasEpic();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean hasParent();

    @Nullable GitLabHealthStatus healthStatus();

    @Nullable Boolean hidden();

    @Nullable String humanTimeEstimate();

    @Nullable String humanTotalTimeSpent();

    @Nullable String id();

    String iid();

    <R extends @Nullable Object> Connection<R> issuableResourceLinks(
            String incidentId, Paging paging, Function<GitLabIssuableResourceLinkSelector, R> selection);

    <R extends @Nullable Object> @Nullable R iteration(Function<GitLabIterationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> labels(Paging paging, Function<GitLabLabelSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> linkedWorkItems(
            Paging paging,
            GitLabEpicIssueLinkedWorkItemsFilter filter,
            Function<GitLabLinkedWorkItemTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> linkedWorkItems(
            Paging paging, Function<GitLabLinkedWorkItemTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int lockVersion();

    int mergeRequestsCount();

    <R extends @Nullable Object> List<R> metricImages(Function<GitLabMetricImageSelector, R> selection);

    <R extends @Nullable Object> @Nullable R milestone(Function<GitLabMilestoneSelector, R> selection);

    @Nullable Boolean moved();

    <R extends @Nullable Object> @Nullable R movedTo(Function<GitLabIssueSelector, R> selection);

    @Nullable String name();

    <R extends @Nullable Object> Connection<R> notes(
            Paging paging, GitLabEpicIssueNotesFilter filter, Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> Connection<R> notes(Paging paging, Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> Connection<R> participants(
            Paging paging, Function<GitLabUserCoreSelector, R> selection);

    @Nullable Integer projectId();

    String reference(GitLabEpicIssueReferenceFilter filter);

    String reference();

    <R extends @Nullable Object> Connection<R> relatedMergeRequests(
            Paging paging, Function<GitLabMergeRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> relatedVulnerabilities(
            Paging paging, Function<GitLabVulnerabilitySelector, R> selection);

    @Nullable String relationPath();

    @Nullable Integer relativePosition();

    @Nullable GitLabIssuableSeverity severity();

    @Nullable Instant slaDueAt();

    @Nullable Instant startDate();

    GitLabIssueState state();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R status(Function<GitLabWorkItemStatusSelector, R> selection);

    @Nullable Boolean statusPagePublishedIncident();

    boolean subscribed();

    <R extends @Nullable Object> R taskCompletionStatus(Function<GitLabTaskCompletionStatusSelector, R> selection);

    int timeEstimate();

    <R extends @Nullable Object> Connection<R> timelogs(Paging paging, Function<GitLabTimelogSelector, R> selection);

    String title();

    @Nullable String titleHtml();

    int totalTimeSpent();

    @Nullable GitLabIssueType type();

    Instant updatedAt();

    <R extends @Nullable Object> @Nullable R updatedBy(Function<GitLabUserCoreSelector, R> selection);

    int upvotes();

    int userDiscussionsCount();

    int userNotesCount();

    <R extends @Nullable Object> R userPermissions(Function<GitLabIssuePermissionsSelector, R> selection);

    String webPath();

    String webUrl();

    @Nullable Integer weight();

    <R extends @Nullable Object> R workItemType(Function<GitLabWorkItemTypeSelector, R> selection);
}
