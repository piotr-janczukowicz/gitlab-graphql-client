package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiSuggestedReviewerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAwardEmojiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBlockingMergeRequestsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiPipelineCreationRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComparableSecurityReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDetailedMergeStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffRefsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffStatsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffStatsSummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentPresenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowMergeRequestLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowMergeRequestLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFindingReportsComparerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestApprovalStateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestAssigneeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestAuthorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestConflictSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestConflictStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestCurrentUserTodosFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestCurrentUserTodosFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestDiffSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestDiffStatsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestDiffStatsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestDiffsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestDiffsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestDiscussionsWithActivityFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestDiscussionsWithActivityFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestDuoWorkflowLinksFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestDuoWorkflowLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestFindingReportsComparerFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestFindingReportsComparerFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestLinkedWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestLinkedWorkItemsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestLinkedWorkItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestMergeSourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestMergeabilityCheckSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestNotesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestPipelinesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestPipelinesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestReferenceFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestReferenceFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestResourceLabelEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestResourceLabelEventsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestResourceLabelEventsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestReviewerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskAssessmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestWorkItemLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestWorkItemRelationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestWorkItemRelationsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestWorkItemRelationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeTrainCarSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineScopeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineStatusEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyApprovalSettingsOverrideSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyBypassStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolationDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuickActionCommandSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRefType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanModeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSuggestedReviewersTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTaskCompletionStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDiscussionsSort;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestSelectorImpl implements GitLabMergeRequestSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_FILTER = "filter";

    private final Cursor cursor;

    GitLabMergeRequestSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R agentPresence(
            final Function<GitLabDuoWorkflowAgentPresenceSelector, R> selection) {
        return cursor.object(
                "agentPresence", child -> selection.apply(new GitLabDuoWorkflowAgentPresenceSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiSuggestedReviewers(
            final Paging paging, final Function<GitLabAiSuggestedReviewerSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "aiSuggestedReviewers",
                child -> selection.apply(new GitLabAiSuggestedReviewerSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Boolean allowCollaboration() {
        return cursor.scalar("allowCollaboration", LeafType.BOOLEAN);
    }

    @Override
    public boolean allowsMultipleAssignees() {
        return cursor.requiredScalar("allowsMultipleAssignees", LeafType.BOOLEAN);
    }

    @Override
    public boolean allowsMultipleReviewers() {
        return cursor.requiredScalar("allowsMultipleReviewers", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R approvalState(
            final Function<GitLabMergeRequestApprovalStateSelector, R> selection) {
        return cursor.requiredObject(
                "approvalState", child -> selection.apply(new GitLabMergeRequestApprovalStateSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer approvalsLeft() {
        return cursor.scalar("approvalsLeft", LeafType.INT);
    }

    @Override
    public @Nullable Integer approvalsRequired() {
        return cursor.scalar("approvalsRequired", LeafType.INT);
    }

    @Override
    public boolean approved() {
        return cursor.requiredScalar("approved", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> approvedBy(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "approvedBy",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> assignees(
            final Paging paging, final Function<GitLabMergeRequestAssigneeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "assignees",
                child -> selection.apply(new GitLabMergeRequestAssigneeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(
            final Function<GitLabMergeRequestAuthorSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitLabMergeRequestAuthorSelectorImpl(child)));
    }

    @Override
    public boolean autoMergeEnabled() {
        return cursor.requiredScalar("autoMergeEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String autoMergeStrategy() {
        return cursor.scalar("autoMergeStrategy", LeafType.STRING);
    }

    @Override
    public List<String> availableAutoMergeStrategies() {
        return cursor.scalarList("availableAutoMergeStrategies", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> availableQuickActions(
            final Function<GitLabQuickActionCommandSelector, R> selection) {
        return cursor.list(
                "availableQuickActions", child -> selection.apply(new GitLabQuickActionCommandSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> awardEmoji(
            final Paging paging, final Function<GitLabAwardEmojiSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "awardEmoji",
                child -> selection.apply(new GitLabAwardEmojiSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R blockingMergeRequests(
            final Function<GitLabBlockingMergeRequestsSelector, R> selection) {
        return cursor.object(
                "blockingMergeRequests", child -> selection.apply(new GitLabBlockingMergeRequestsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> changeRequesters(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "changeRequesters",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Instant closedAt() {
        return cursor.scalar("closedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R codequalityReportsComparer(
            final Function<GitLabCodequalityReportsComparerSelector, R> selection) {
        return cursor.object(
                "codequalityReportsComparer",
                child -> selection.apply(new GitLabCodequalityReportsComparerSelectorImpl(child)));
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
    public @Nullable Integer commitCount() {
        return cursor.scalar("commitCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> commits(
            final Paging paging, final Function<GitLabCommitSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "commits",
                child -> selection.apply(new GitLabCommitSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> commitsWithoutMergeCommits(
            final Paging paging, final Function<GitLabCommitSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "commitsWithoutMergeCommits",
                child -> selection.apply(new GitLabCommitSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> committers(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "committers",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> conflictFiles(
            final Paging paging, final Function<GitLabMergeRequestConflictSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "conflictFiles",
                child -> selection.apply(new GitLabMergeRequestConflictSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable GitLabMergeRequestConflictStatus conflictStatus() {
        return cursor.scalar(
                "conflictStatus",
                LeafType.ofEnum(GitLabMergeRequestConflictStatus::of, GitLabMergeRequestConflictStatus.HAS_CONFLICTS));
    }

    @Override
    public boolean conflicts() {
        return cursor.requiredScalar("conflicts", LeafType.BOOLEAN);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> currentUserTodos(
            final Paging paging,
            final GitLabMergeRequestCurrentUserTodosFilter filter,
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
                paging,
                GitLabMergeRequestCurrentUserTodosFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable String defaultMergeCommitMessage() {
        return cursor.scalar("defaultMergeCommitMessage", LeafType.STRING);
    }

    @Override
    public @Nullable String defaultSquashCommitMessage() {
        return cursor.scalar("defaultSquashCommitMessage", LeafType.STRING);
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
    public @Nullable GitLabDetailedMergeStatus detailedMergeStatus() {
        return cursor.scalar(
                "detailedMergeStatus",
                LeafType.ofEnum(GitLabDetailedMergeStatus::of, GitLabDetailedMergeStatus.UNCHECKED));
    }

    @Override
    public @Nullable String diffHeadSha() {
        return cursor.scalar("diffHeadSha", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R diffRefs(final Function<GitLabDiffRefsSelector, R> selection) {
        return cursor.object("diffRefs", child -> selection.apply(new GitLabDiffRefsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> diffStats(
            final GitLabMergeRequestDiffStatsFilter filter, final Function<GitLabDiffStatsSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.list(
                "diffStats",
                child -> selection.apply(new GitLabDiffStatsSelectorImpl(child)),
                Argument.of("path", TYPE_STRING, filter.path()));
    }

    @Override
    public <R extends @Nullable Object> List<R> diffStats(final Function<GitLabDiffStatsSelector, R> selection) {
        return diffStats(GitLabMergeRequestDiffStatsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R diffStatsSummary(
            final Function<GitLabDiffStatsSummarySelector, R> selection) {
        return cursor.object(
                "diffStatsSummary", child -> selection.apply(new GitLabDiffStatsSummarySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> diffs(
            final Paging paging,
            final GitLabMergeRequestDiffsFilter filter,
            final Function<GitLabDiffSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "diffs",
                child -> selection.apply(new GitLabDiffSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("expanded", "Boolean", filter.expanded()),
                Argument.of("path", TYPE_STRING, filter.path()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> diffs(
            final Paging paging, final Function<GitLabDiffSelector, R> selection) {
        return diffs(paging, GitLabMergeRequestDiffsFilterBuilder.builder().build(), selection);
    }

    @Override
    public boolean diffsOverflow() {
        return cursor.requiredScalar("diffsOverflow", LeafType.BOOLEAN);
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
    public <R extends @Nullable Object> Connection<R> discussionsWithActivity(
            final Paging paging,
            final GitLabMergeRequestDiscussionsWithActivityFilter filter,
            final Function<GitLabDiscussionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "discussionsWithActivity",
                child -> selection.apply(new GitLabDiscussionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_FILTER, "NotesFilterType", filter.filter(), GitLabNotesFilterType::value),
                Argument.of("sort", "WorkItemDiscussionsSort", filter.sort(), GitLabWorkItemDiscussionsSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> discussionsWithActivity(
            final Paging paging, final Function<GitLabDiscussionSelector, R> selection) {
        return discussionsWithActivity(
                paging,
                GitLabMergeRequestDiscussionsWithActivityFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public boolean divergedFromTargetBranch() {
        return cursor.requiredScalar("divergedFromTargetBranch", LeafType.BOOLEAN);
    }

    @Override
    public int downvotes() {
        return cursor.requiredScalar("downvotes", LeafType.INT);
    }

    @Override
    public boolean draft() {
        return cursor.requiredScalar("draft", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean duoDependencyBumpBreakingChangesAvailable() {
        return cursor.scalar("duoDependencyBumpBreakingChangesAvailable", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> duoWorkflowLinks(
            final Paging paging,
            final GitLabMergeRequestDuoWorkflowLinksFilter filter,
            final Function<GitLabDuoWorkflowMergeRequestLinkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "duoWorkflowLinks",
                child -> selection.apply(new GitLabDuoWorkflowMergeRequestLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "linkType",
                        "DuoWorkflowMergeRequestLinkType",
                        filter.linkType(),
                        GitLabDuoWorkflowMergeRequestLinkType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> duoWorkflowLinks(
            final Paging paging, final Function<GitLabDuoWorkflowMergeRequestLinkSelector, R> selection) {
        return duoWorkflowLinks(
                paging,
                GitLabMergeRequestDuoWorkflowLinksFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> duoWorkflows(
            final Paging paging, final Function<GitLabDuoWorkflowSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "duoWorkflows",
                child -> selection.apply(new GitLabDuoWorkflowSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R findingReportsComparer(
            final GitLabComparableSecurityReportType reportType,
            final GitLabMergeRequestFindingReportsComparerFilter filter,
            final Function<GitLabFindingReportsComparerSelector, R> selection) {
        requireNonNull(reportType, "reportType");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "findingReportsComparer",
                child -> selection.apply(new GitLabFindingReportsComparerSelectorImpl(child)),
                Argument.of(
                        "reportType",
                        "ComparableSecurityReportType!",
                        reportType,
                        GitLabComparableSecurityReportType::value),
                Argument.of("scanMode", "ScanModeEnum", filter.scanMode(), GitLabScanModeEnum::value));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R findingReportsComparer(
            final GitLabComparableSecurityReportType reportType,
            final Function<GitLabFindingReportsComparerSelector, R> selection) {
        return findingReportsComparer(
                reportType,
                GitLabMergeRequestFindingReportsComparerFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable Boolean forceRemoveSourceBranch() {
        return cursor.scalar("forceRemoveSourceBranch", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer groupedApprovalsLeft() {
        return cursor.scalar("groupedApprovalsLeft", LeafType.INT);
    }

    @Override
    public @Nullable Integer groupedApprovalsRequired() {
        return cursor.scalar("groupedApprovalsRequired", LeafType.INT);
    }

    @Override
    public boolean hasCi() {
        return cursor.requiredScalar("hasCi", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasSecurityReports() {
        return cursor.requiredScalar("hasSecurityReports", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R headPipeline(final Function<GitLabPipelineSelector, R> selection) {
        return cursor.object("headPipeline", child -> selection.apply(new GitLabPipelineSelectorImpl(child)));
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
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String iid() {
        return cursor.requiredScalar("iid", LeafType.STRING);
    }

    @Override
    public @Nullable String inProgressMergeCommitSha() {
        return cursor.scalar("inProgressMergeCommitSha", LeafType.STRING);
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

    @Deprecated(since = "19.2")
    @Override
    public <R extends @Nullable Object> List<R> linkedWorkItems(
            final GitLabMergeRequestLinkedWorkItemsFilter filter,
            final Function<GitLabMergeRequestLinkedWorkItemSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.list(
                "linkedWorkItems",
                child -> selection.apply(new GitLabMergeRequestLinkedWorkItemSelectorImpl(child)),
                Argument.of(
                        "types",
                        "[MergeRequestWorkItemLinkType!]",
                        filter.types(),
                        GitLabMergeRequestWorkItemLinkType::value));
    }

    @Deprecated(since = "19.2")
    @Override
    public <R extends @Nullable Object> List<R> linkedWorkItems(
            final Function<GitLabMergeRequestLinkedWorkItemSelector, R> selection) {
        return linkedWorkItems(
                GitLabMergeRequestLinkedWorkItemsFilterBuilder.builder().build(), selection);
    }

    @Override
    public int lockVersion() {
        return cursor.requiredScalar("lockVersion", LeafType.INT);
    }

    @Override
    public @Nullable Instant mergeAfter() {
        return cursor.scalar("mergeAfter", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant mergeBefore() {
        return cursor.scalar("mergeBefore", LeafType.INSTANT);
    }

    @Override
    public @Nullable String mergeCommitSha() {
        return cursor.scalar("mergeCommitSha", LeafType.STRING);
    }

    @Override
    public @Nullable String mergeError() {
        return cursor.scalar("mergeError", LeafType.STRING);
    }

    @Override
    public boolean mergeOngoing() {
        return cursor.requiredScalar("mergeOngoing", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergePipeline(final Function<GitLabPipelineSelector, R> selection) {
        return cursor.object("mergePipeline", child -> selection.apply(new GitLabPipelineSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> mergeRequestDiffs(
            final Paging paging, final Function<GitLabMergeRequestDiffSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "mergeRequestDiffs",
                child -> selection.apply(new GitLabMergeRequestDiffSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeSource(
            final Function<GitLabMergeRequestMergeSourceSelector, R> selection) {
        return cursor.object(
                "mergeSource", child -> selection.apply(new GitLabMergeRequestMergeSourceSelectorImpl(child)));
    }

    @Deprecated(since = "14.0")
    @Override
    public @Nullable String mergeStatus() {
        return cursor.scalar("mergeStatus", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabMergeStatus mergeStatusEnum() {
        return cursor.scalar("mergeStatusEnum", LeafType.ofEnum(GitLabMergeStatus::of, GitLabMergeStatus.UNCHECKED));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeTrainCar(
            final Function<GitLabMergeTrainCarSelector, R> selection) {
        return cursor.object("mergeTrainCar", child -> selection.apply(new GitLabMergeTrainCarSelectorImpl(child)));
    }

    @Deprecated(since = "17.4")
    @Override
    public @Nullable Integer mergeTrainIndex() {
        return cursor.scalar("mergeTrainIndex", LeafType.INT);
    }

    @Deprecated(since = "17.4")
    @Override
    public @Nullable Integer mergeTrainsCount() {
        return cursor.scalar("mergeTrainsCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeUser(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("mergeUser", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Deprecated(since = "17.11")
    @Override
    public @Nullable Boolean mergeWhenPipelineSucceeds() {
        return cursor.scalar("mergeWhenPipelineSucceeds", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> mergeabilityChecks(
            final Function<GitLabMergeRequestMergeabilityCheckSelector, R> selection) {
        return cursor.requiredList(
                "mergeabilityChecks",
                child -> selection.apply(new GitLabMergeRequestMergeabilityCheckSelectorImpl(child)));
    }

    @Override
    public boolean mergeable() {
        return cursor.requiredScalar("mergeable", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean mergeableDiscussionsState() {
        return cursor.scalar("mergeableDiscussionsState", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant mergedAt() {
        return cursor.scalar("mergedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R milestone(final Function<GitLabMilestoneSelector, R> selection) {
        return cursor.object("milestone", child -> selection.apply(new GitLabMilestoneSelectorImpl(child)));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging,
            final GitLabMergeRequestNotesFilter filter,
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
        return notes(paging, GitLabMergeRequestNotesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> participants(
            final Paging paging, final Function<GitLabMergeRequestParticipantSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "participants",
                child -> selection.apply(new GitLabMergeRequestParticipantSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> List<R> pipelineCreationRequests(
            final Function<GitLabCiPipelineCreationRequestSelector, R> selection) {
        return cursor.requiredList(
                "pipelineCreationRequests",
                child -> selection.apply(new GitLabCiPipelineCreationRequestSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pipelines(
            final Paging paging,
            final GitLabMergeRequestPipelinesFilter filter,
            final Function<GitLabPipelineSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "pipelines",
                child -> selection.apply(new GitLabPipelineSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("status", "PipelineStatusEnum", filter.status(), GitLabPipelineStatusEnum::value),
                Argument.of("scope", "PipelineScopeEnum", filter.scope(), GitLabPipelineScopeEnum::value),
                Argument.of("ref", TYPE_STRING, filter.ref()),
                Argument.of("refType", "RefType", filter.refType(), GitLabRefType::value),
                Argument.of("sha", TYPE_STRING, filter.sha()),
                Argument.of("source", TYPE_STRING, filter.source()),
                Argument.of("ids", "[ID!]", filter.ids()),
                Argument.of("updatedAfter", "Time", filter.updatedAfter()),
                Argument.of("updatedBefore", "Time", filter.updatedBefore()),
                Argument.of("username", TYPE_STRING, filter.username()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pipelines(
            final Paging paging, final Function<GitLabPipelineSelector, R> selection) {
        return pipelines(
                paging, GitLabMergeRequestPipelinesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> policiesOverridingApprovalSettings(
            final Function<GitLabPolicyApprovalSettingsOverrideSelector, R> selection) {
        return cursor.list(
                "policiesOverridingApprovalSettings",
                child -> selection.apply(new GitLabPolicyApprovalSettingsOverrideSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> policyBypassStatuses(
            final Function<GitLabPolicyBypassStatusSelector, R> selection) {
        return cursor.list(
                "policyBypassStatuses", child -> selection.apply(new GitLabPolicyBypassStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R policyViolations(
            final Function<GitLabPolicyViolationDetailsSelector, R> selection) {
        return cursor.object(
                "policyViolations", child -> selection.apply(new GitLabPolicyViolationDetailsSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant preparedAt() {
        return cursor.scalar("preparedAt", LeafType.INSTANT);
    }

    @Override
    public boolean preparing() {
        return cursor.requiredScalar("preparing", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public int projectId() {
        return cursor.requiredScalar("projectId", LeafType.INT);
    }

    @Override
    public @Nullable String rebaseCommitSha() {
        return cursor.scalar("rebaseCommitSha", LeafType.STRING);
    }

    @Override
    public boolean rebaseInProgress() {
        return cursor.requiredScalar("rebaseInProgress", LeafType.BOOLEAN);
    }

    @Override
    public String reference(final GitLabMergeRequestReferenceFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar("reference", LeafType.STRING, Argument.of("full", "Boolean", filter.full()));
    }

    @Override
    public String reference() {
        return reference(GitLabMergeRequestReferenceFilterBuilder.builder().build());
    }

    @Override
    public @Nullable Integer resolvableDiscussionsCount() {
        return cursor.scalar("resolvableDiscussionsCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer resolvedDiscussionsCount() {
        return cursor.scalar("resolvedDiscussionsCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> resourceLabelEvents(
            final Paging paging,
            final GitLabMergeRequestResourceLabelEventsFilter filter,
            final Function<GitLabMergeRequestResourceLabelEventSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "resourceLabelEvents",
                child -> selection.apply(new GitLabMergeRequestResourceLabelEventSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("labelId", "LabelID", filter.labelId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> resourceLabelEvents(
            final Paging paging, final Function<GitLabMergeRequestResourceLabelEventSelector, R> selection) {
        return resourceLabelEvents(
                paging,
                GitLabMergeRequestResourceLabelEventsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable Boolean retargeted() {
        return cursor.scalar("retargeted", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reviewDiscussions(
            final String reviewId, final Paging paging, final Function<GitLabDiscussionSelector, R> selection) {
        requireNonNull(reviewId, "reviewId");
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "reviewDiscussions",
                child -> selection.apply(new GitLabDiscussionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("reviewId", "ReviewID!", reviewId));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reviewers(
            final Paging paging, final Function<GitLabMergeRequestReviewerSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "reviewers",
                child -> selection.apply(new GitLabMergeRequestReviewerSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R riskAssessment(
            final Function<GitLabMergeRequestRiskAssessmentSelector, R> selection) {
        return cursor.object(
                "riskAssessment", child -> selection.apply(new GitLabMergeRequestRiskAssessmentSelectorImpl(child)));
    }

    @Deprecated(since = "16.11")
    @Override
    public @Nullable Boolean securityAutoFix() {
        return cursor.scalar("securityAutoFix", LeafType.BOOLEAN);
    }

    @Override
    public boolean securityReportsUpToDateOnTargetBranch() {
        return cursor.requiredScalar("securityReportsUpToDateOnTargetBranch", LeafType.BOOLEAN);
    }

    @Override
    public boolean shouldBeRebased() {
        return cursor.requiredScalar("shouldBeRebased", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean shouldRemoveSourceBranch() {
        return cursor.scalar("shouldRemoveSourceBranch", LeafType.BOOLEAN);
    }

    @Override
    public String sourceBranch() {
        return cursor.requiredScalar("sourceBranch", LeafType.STRING);
    }

    @Override
    public boolean sourceBranchExists() {
        return cursor.requiredScalar("sourceBranchExists", LeafType.BOOLEAN);
    }

    @Override
    public boolean sourceBranchProtected() {
        return cursor.requiredScalar("sourceBranchProtected", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sourceProject(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("sourceProject", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer sourceProjectId() {
        return cursor.scalar("sourceProjectId", LeafType.INT);
    }

    @Override
    public boolean squash() {
        return cursor.requiredScalar("squash", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String squashCommitMessage() {
        return cursor.scalar("squashCommitMessage", LeafType.STRING);
    }

    @Override
    public boolean squashOnMerge() {
        return cursor.requiredScalar("squashOnMerge", LeafType.BOOLEAN);
    }

    @Override
    public boolean squashReadOnly() {
        return cursor.requiredScalar("squashReadOnly", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> stack(final Function<GitLabMergeRequestSelector, R> selection) {
        return cursor.list("stack", child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)));
    }

    @Override
    public GitLabMergeRequestState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitLabMergeRequestState::of, GitLabMergeRequestState.MERGED));
    }

    @Override
    public boolean subscribed() {
        return cursor.requiredScalar("subscribed", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R suggestedReviewers(
            final Function<GitLabSuggestedReviewersTypeSelector, R> selection) {
        return cursor.object(
                "suggestedReviewers", child -> selection.apply(new GitLabSuggestedReviewersTypeSelectorImpl(child)));
    }

    @Override
    public boolean supportsLockOnMerge() {
        return cursor.requiredScalar("supportsLockOnMerge", LeafType.BOOLEAN);
    }

    @Override
    public String targetBranch() {
        return cursor.requiredScalar("targetBranch", LeafType.STRING);
    }

    @Override
    public boolean targetBranchExists() {
        return cursor.requiredScalar("targetBranchExists", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String targetBranchPath() {
        return cursor.scalar("targetBranchPath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R targetProject(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("targetProject", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public int targetProjectId() {
        return cursor.requiredScalar("targetProjectId", LeafType.INT);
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
    public @Nullable Integer timeToMerge() {
        return cursor.scalar("timeToMerge", LeafType.INT);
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
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public int upvotes() {
        return cursor.requiredScalar("upvotes", LeafType.INT);
    }

    @Override
    public @Nullable Integer userDiscussionsCount() {
        return cursor.scalar("userDiscussionsCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer userNotesCount() {
        return cursor.scalar("userNotesCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabMergeRequestPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabMergeRequestPermissionsSelectorImpl(child)));
    }

    @Override
    public String webPath() {
        return cursor.requiredScalar("webPath", LeafType.STRING);
    }

    @Override
    public @Nullable String webUrl() {
        return cursor.scalar("webUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workItemRelations(
            final Paging paging,
            final GitLabMergeRequestWorkItemRelationsFilter filter,
            final Function<GitLabMergeRequestWorkItemRelationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "workItemRelations",
                child -> selection.apply(new GitLabMergeRequestWorkItemRelationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "types",
                        "[MergeRequestWorkItemLinkType!]",
                        filter.types(),
                        GitLabMergeRequestWorkItemLinkType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workItemRelations(
            final Paging paging, final Function<GitLabMergeRequestWorkItemRelationSelector, R> selection) {
        return workItemRelations(
                paging,
                GitLabMergeRequestWorkItemRelationsFilterBuilder.builder().build(),
                selection);
    }
}
