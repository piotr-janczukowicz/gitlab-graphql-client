package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementDomainFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomerRelationsContactSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueAlertManagementAlertsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueAlertManagementAlertsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueCurrentUserTodosFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueCurrentUserTodosFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueLinkedWorkItemsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueLinkedWorkItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueNotesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueReferenceFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueReferenceFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEscalationPolicyTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHealthStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableResourceLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueEscalationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLinkedWorkItemTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMetricImageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuickActionCommandSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTaskCompletionStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemRelatedLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabEpicIssueSelectorImpl implements GitLabEpicIssueSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String PARAM_FILTER = "filter";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabEpicIssueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated(since = "15.6")
    @Override
    public <R extends @Nullable Object> @Nullable R alertManagementAlert(
            final Function<GitLabAlertManagementAlertSelector, R> selection) {
        return cursor.object(
                "alertManagementAlert", child -> selection.apply(new GitLabAlertManagementAlertSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> alertManagementAlerts(
            final Paging paging,
            final GitLabEpicIssueAlertManagementAlertsFilter filter,
            final Function<GitLabAlertManagementAlertSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "alertManagementAlerts",
                child -> selection.apply(new GitLabAlertManagementAlertSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("iid", TYPE_STRING, filter.iid()),
                Argument.of(
                        "statuses", "[AlertManagementStatus!]", filter.statuses(), GitLabAlertManagementStatus::value),
                Argument.of("sort", "AlertManagementAlertSort", filter.sort(), GitLabAlertManagementAlertSort::value),
                Argument.of(
                        "domain",
                        "AlertManagementDomainFilter!",
                        filter.domain(),
                        GitLabAlertManagementDomainFilter::value),
                Argument.of("search", TYPE_STRING, filter.search()),
                Argument.of("assigneeUsername", TYPE_STRING, filter.assigneeUsername()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> alertManagementAlerts(
            final Paging paging, final Function<GitLabAlertManagementAlertSelector, R> selection) {
        return alertManagementAlerts(
                paging,
                GitLabEpicIssueAlertManagementAlertsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> assignees(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "assignees",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> availableQuickActions(
            final Function<GitLabQuickActionCommandSelector, R> selection) {
        return cursor.list(
                "availableQuickActions", child -> selection.apply(new GitLabQuickActionCommandSelectorImpl(child)));
    }

    @Override
    public boolean blocked() {
        return cursor.requiredScalar("blocked", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer blockedByCount() {
        return cursor.scalar("blockedByCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> blockedByIssues(
            final Paging paging, final Function<GitLabIssueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "blockedByIssues",
                child -> selection.apply(new GitLabIssueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public int blockingCount() {
        return cursor.requiredScalar("blockingCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R closedAsDuplicateOf(
            final Function<GitLabIssueSelector, R> selection) {
        return cursor.object("closedAsDuplicateOf", child -> selection.apply(new GitLabIssueSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant closedAt() {
        return cursor.scalar("closedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> commenters(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "commenters",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public boolean confidential() {
        return cursor.requiredScalar("confidential", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String createNoteEmail() {
        return cursor.scalar("createNoteEmail", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> currentUserTodos(
            final Paging paging,
            final GitLabEpicIssueCurrentUserTodosFilter filter,
            final Function<GitLabTodoSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "currentUserTodos",
                child -> selection.apply(new GitLabTodoSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("state", "TodoStateEnum", filter.state(), GitLabTodoStateEnum::value),
                Argument.of("noteId", "NoteID", filter.noteId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> currentUserTodos(
            final Paging paging, final Function<GitLabTodoSelector, R> selection) {
        return currentUserTodos(
                paging, GitLabEpicIssueCurrentUserTodosFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> customerRelationsContacts(
            final Paging paging, final Function<GitLabCustomerRelationsContactSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "customerRelationsContacts",
                child -> selection.apply(new GitLabCustomerRelationsContactSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String descriptionHtml() {
        return cursor.scalar("descriptionHtml", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R designCollection(
            final Function<GitLabDesignCollectionSelector, R> selection) {
        return cursor.object(
                "designCollection", child -> selection.apply(new GitLabDesignCollectionSelectorImpl(child)));
    }

    @Override
    public boolean discussionLocked() {
        return cursor.requiredScalar("discussionLocked", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> discussions(
            final Paging paging, final Function<GitLabDiscussionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "discussions",
                child -> selection.apply(new GitLabDiscussionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public int downvotes() {
        return cursor.requiredScalar("downvotes", LeafType.INT);
    }

    @Override
    public @Nullable Instant dueDate() {
        return cursor.scalar("dueDate", LeafType.INSTANT);
    }

    @Deprecated(since = "16.3")
    @Override
    public boolean emailsDisabled() {
        return cursor.requiredScalar("emailsDisabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean emailsEnabled() {
        return cursor.requiredScalar("emailsEnabled", LeafType.BOOLEAN);
    }

    @Deprecated(since = "17.5")
    @Override
    public <R extends @Nullable Object> @Nullable R epic(final Function<GitLabEpicSelector, R> selection) {
        return cursor.object("epic", child -> selection.apply(new GitLabEpicSelectorImpl(child)));
    }

    @Override
    public String epicIssueId() {
        return cursor.requiredScalar("epicIssueId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R escalationPolicy(
            final Function<GitLabEscalationPolicyTypeSelector, R> selection) {
        return cursor.object(
                "escalationPolicy", child -> selection.apply(new GitLabEscalationPolicyTypeSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabIssueEscalationStatus escalationStatus() {
        return cursor.scalar(
                "escalationStatus",
                LeafType.ofEnum(GitLabIssueEscalationStatus::of, GitLabIssueEscalationStatus.TRIGGERED));
    }

    @Override
    public @Nullable String externalAuthor() {
        return cursor.scalar("externalAuthor", LeafType.STRING);
    }

    @Override
    public boolean hasEpic() {
        return cursor.requiredScalar("hasEpic", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasParent() {
        return cursor.requiredScalar("hasParent", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabHealthStatus healthStatus() {
        return cursor.scalar("healthStatus", LeafType.ofEnum(GitLabHealthStatus::of, GitLabHealthStatus.ON_TRACK));
    }

    @Override
    public @Nullable Boolean hidden() {
        return cursor.scalar("hidden", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String humanTimeEstimate() {
        return cursor.scalar("humanTimeEstimate", LeafType.STRING);
    }

    @Override
    public @Nullable String humanTotalTimeSpent() {
        return cursor.scalar("humanTotalTimeSpent", LeafType.STRING);
    }

    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }

    @Override
    public String iid() {
        return cursor.requiredScalar("iid", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issuableResourceLinks(
            final String incidentId,
            final Paging paging,
            final Function<GitLabIssuableResourceLinkSelector, R> selection) {
        requireNonNull(incidentId, "incidentId");
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "issuableResourceLinks",
                child -> selection.apply(new GitLabIssuableResourceLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("incidentId", "IssueID!", incidentId));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R iteration(final Function<GitLabIterationSelector, R> selection) {
        return cursor.object("iteration", child -> selection.apply(new GitLabIterationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> labels(
            final Paging paging, final Function<GitLabLabelSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "labels",
                child -> selection.apply(new GitLabLabelSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> linkedWorkItems(
            final Paging paging,
            final GitLabEpicIssueLinkedWorkItemsFilter filter,
            final Function<GitLabLinkedWorkItemTypeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "linkedWorkItems",
                child -> selection.apply(new GitLabLinkedWorkItemTypeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        PARAM_FILTER,
                        "WorkItemRelatedLinkType",
                        filter.filter(),
                        GitLabWorkItemRelatedLinkType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> linkedWorkItems(
            final Paging paging, final Function<GitLabLinkedWorkItemTypeSelector, R> selection) {
        return linkedWorkItems(
                paging, GitLabEpicIssueLinkedWorkItemsFilterBuilder.builder().build(), selection);
    }

    @Override
    public int lockVersion() {
        return cursor.requiredScalar("lockVersion", LeafType.INT);
    }

    @Override
    public int mergeRequestsCount() {
        return cursor.requiredScalar("mergeRequestsCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> metricImages(final Function<GitLabMetricImageSelector, R> selection) {
        return cursor.list("metricImages", child -> selection.apply(new GitLabMetricImageSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R milestone(final Function<GitLabMilestoneSelector, R> selection) {
        return cursor.object("milestone", child -> selection.apply(new GitLabMilestoneSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean moved() {
        return cursor.scalar("moved", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R movedTo(final Function<GitLabIssueSelector, R> selection) {
        return cursor.object("movedTo", child -> selection.apply(new GitLabIssueSelectorImpl(child)));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging,
            final GitLabEpicIssueNotesFilter filter,
            final Function<GitLabNoteSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "notes",
                child -> selection.apply(new GitLabNoteSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_FILTER, "NotesFilterType", filter.filter(), GitLabNotesFilterType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging, final Function<GitLabNoteSelector, R> selection) {
        return notes(paging, GitLabEpicIssueNotesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> participants(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "participants",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Integer projectId() {
        return cursor.scalar("projectId", LeafType.INT);
    }

    @Override
    public String reference(final GitLabEpicIssueReferenceFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar("reference", LeafType.STRING, Argument.of("full", "Boolean", filter.full()));
    }

    @Override
    public String reference() {
        return reference(GitLabEpicIssueReferenceFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> Connection<R> relatedMergeRequests(
            final Paging paging, final Function<GitLabMergeRequestSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "relatedMergeRequests",
                child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> relatedVulnerabilities(
            final Paging paging, final Function<GitLabVulnerabilitySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "relatedVulnerabilities",
                child -> selection.apply(new GitLabVulnerabilitySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String relationPath() {
        return cursor.scalar("relationPath", LeafType.STRING);
    }

    @Override
    public @Nullable Integer relativePosition() {
        return cursor.scalar("relativePosition", LeafType.INT);
    }

    @Override
    public @Nullable GitLabIssuableSeverity severity() {
        return cursor.scalar("severity", LeafType.ofEnum(GitLabIssuableSeverity::of, GitLabIssuableSeverity.UNKNOWN));
    }

    @Override
    public @Nullable Instant slaDueAt() {
        return cursor.scalar("slaDueAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant startDate() {
        return cursor.scalar("startDate", LeafType.INSTANT);
    }

    @Override
    public GitLabIssueState state() {
        return cursor.requiredScalar("state", LeafType.ofEnum(GitLabIssueState::of, GitLabIssueState.OPENED));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R status(final Function<GitLabWorkItemStatusSelector, R> selection) {
        return cursor.object("status", child -> selection.apply(new GitLabWorkItemStatusSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean statusPagePublishedIncident() {
        return cursor.scalar("statusPagePublishedIncident", LeafType.BOOLEAN);
    }

    @Override
    public boolean subscribed() {
        return cursor.requiredScalar("subscribed", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R taskCompletionStatus(
            final Function<GitLabTaskCompletionStatusSelector, R> selection) {
        return cursor.requiredObject(
                "taskCompletionStatus", child -> selection.apply(new GitLabTaskCompletionStatusSelectorImpl(child)));
    }

    @Override
    public int timeEstimate() {
        return cursor.requiredScalar("timeEstimate", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> timelogs(
            final Paging paging, final Function<GitLabTimelogSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "timelogs",
                child -> selection.apply(new GitLabTimelogSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }

    @Override
    public @Nullable String titleHtml() {
        return cursor.scalar("titleHtml", LeafType.STRING);
    }

    @Override
    public int totalTimeSpent() {
        return cursor.requiredScalar("totalTimeSpent", LeafType.INT);
    }

    @Override
    public @Nullable GitLabIssueType type() {
        return cursor.scalar("type", LeafType.ofEnum(GitLabIssueType::of, GitLabIssueType.ISSUE));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R updatedBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("updatedBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public int upvotes() {
        return cursor.requiredScalar("upvotes", LeafType.INT);
    }

    @Override
    public int userDiscussionsCount() {
        return cursor.requiredScalar("userDiscussionsCount", LeafType.INT);
    }

    @Override
    public int userNotesCount() {
        return cursor.requiredScalar("userNotesCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(final Function<GitLabIssuePermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabIssuePermissionsSelectorImpl(child)));
    }

    @Override
    public String webPath() {
        return cursor.requiredScalar("webPath", LeafType.STRING);
    }

    @Override
    public String webUrl() {
        return cursor.requiredScalar("webUrl", LeafType.STRING);
    }

    @Override
    public @Nullable Integer weight() {
        return cursor.scalar("weight", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R workItemType(final Function<GitLabWorkItemTypeSelector, R> selection) {
        return cursor.requiredObject(
                "workItemType", child -> selection.apply(new GitLabWorkItemTypeSelectorImpl(child)));
    }
}
