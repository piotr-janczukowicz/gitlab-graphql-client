package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiSuggestedReviewerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAwardEmojiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBlockingMergeRequestsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiPipelineCreationRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerReportGenerationStatus;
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
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowMergeRequestLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowMergeRequestLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFindingReportsComparerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFindingReportsComparerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestApprovalStateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestAssigneeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestAuthorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestConflictSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestConflictStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestCurrentUserTodosFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestDiffSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestDiffStatsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestDiffsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestDiscussionsWithActivityFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestDuoWorkflowLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestFindingReportsComparerFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestLinkedWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestLinkedWorkItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestMergeSourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestMergeabilityCheckSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestPipelinesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestReferenceFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestResourceLabelEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestResourceLabelEventsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestReviewerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskAssessmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestWorkItemLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestWorkItemRelationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestWorkItemRelationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeTrainCarSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeabilityCheckIdentifier;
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
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabResourceLabelEventAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanModeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSuggestedReviewersTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTaskCompletionStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoActionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDiscussionsSort;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabMergeRequestSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"agentPresence\":{\"agentCatalogWebPath\": \"x\"}" + ","
            + "\"aiSuggestedReviewers\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"allowCollaboration\":true" + "," + "\"allowsMultipleAssignees\":true" + ","
            + "\"allowsMultipleReviewers\":true" + "," + "\"approvalState\":{\"approvalRulesOverwritten\": true}" + ","
            + "\"approvalsLeft\":1" + "," + "\"approvalsRequired\":1" + "," + "\"approved\":true" + ","
            + "\"approvedBy\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"assignees\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"author\":{\"active\": true}" + "," + "\"autoMergeEnabled\":true" + ","
            + "\"autoMergeStrategy\":\"x\"" + "," + "\"availableAutoMergeStrategies\":[\"x\"]" + ","
            + "\"availableQuickActions\":[{\"aliases\": [\"x\"]}]" + ","
            + "\"awardEmoji\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"blockingMergeRequests\":{\"hiddenCount\": 1}" + ","
            + "\"changeRequesters\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"closedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"codequalityReportsComparer\":{\"status\": \"PARSED\"}" + ","
            + "\"commenters\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"commitCount\":1" + ","
            + "\"commits\":{\"nodes\": [{\"authorEmail\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"commitsWithoutMergeCommits\":{\"nodes\": [{\"authorEmail\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"committers\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"conflictFiles\":{\"nodes\": [{\"content\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"conflictStatus\":\"HAS_CONFLICTS\"" + "," + "\"conflicts\":true" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"currentUserTodos\":{\"nodes\": [{\"action\": \"assigned\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"defaultMergeCommitMessage\":\"x\"" + "," + "\"defaultSquashCommitMessage\":\"x\"" + ","
            + "\"description\":\"x\"" + "," + "\"descriptionHtml\":\"x\"" + ","
            + "\"detailedMergeStatus\":\"UNCHECKED\"" + "," + "\"diffHeadSha\":\"x\"" + ","
            + "\"diffRefs\":{\"baseSha\": \"x\"}" + "," + "\"diffStats\":[{\"additions\": 1}]" + ","
            + "\"diffStatsSummary\":{\"additions\": 1}" + ","
            + "\"diffs\":{\"nodes\": [{\"aMode\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"diffsOverflow\":true" + "," + "\"discussionLocked\":true" + ","
            + "\"discussions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"discussionsWithActivity\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"divergedFromTargetBranch\":true" + "," + "\"downvotes\":1" + "," + "\"draft\":true" + ","
            + "\"duoDependencyBumpBreakingChangesAvailable\":true" + ","
            + "\"duoWorkflowLinks\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"duoWorkflows\":{\"nodes\": [{\"agentName\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"findingReportsComparer\":{\"status\": \"PARSED\"}" + "," + "\"forceRemoveSourceBranch\":true"
            + "," + "\"groupedApprovalsLeft\":1" + "," + "\"groupedApprovalsRequired\":1" + "," + "\"hasCi\":true" + ","
            + "\"hasSecurityReports\":true" + "," + "\"headPipeline\":{\"active\": true}" + "," + "\"hidden\":true"
            + "," + "\"humanTimeEstimate\":\"x\"" + "," + "\"humanTotalTimeSpent\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"iid\":\"x\"" + "," + "\"inProgressMergeCommitSha\":\"x\"" + ","
            + "\"labels\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"linkedWorkItems\":[{\"linkType\": \"CLOSES\"}]" + "," + "\"lockVersion\":1" + ","
            + "\"mergeAfter\":\"2024-05-01T10:15:30Z\"" + "," + "\"mergeBefore\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"mergeCommitSha\":\"x\"" + "," + "\"mergeError\":\"x\"" + "," + "\"mergeOngoing\":true" + ","
            + "\"mergePipeline\":{\"active\": true}" + ","
            + "\"mergeRequestDiffs\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"mergeSource\":{\"commitSha\": \"x\"}" + "," + "\"mergeStatus\":\"x\"" + ","
            + "\"mergeStatusEnum\":\"UNCHECKED\"" + "," + "\"mergeTrainCar\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}"
            + "," + "\"mergeTrainIndex\":1" + "," + "\"mergeTrainsCount\":1" + "," + "\"mergeUser\":{\"active\": true}"
            + "," + "\"mergeWhenPipelineSucceeds\":true" + ","
            + "\"mergeabilityChecks\":[{\"identifier\": \"NOT_OPEN\"}]" + "," + "\"mergeable\":true" + ","
            + "\"mergeableDiscussionsState\":true" + "," + "\"mergedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"milestone\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"name\":\"x\"" + ","
            + "\"notes\":{\"nodes\": [{\"agentSessionAction\": \"STARTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"participants\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"pipelineCreationRequests\":[{\"error\": \"x\"}]" + ","
            + "\"pipelines\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"policiesOverridingApprovalSettings\":[{\"editPath\": \"x\"}]" + ","
            + "\"policyBypassStatuses\":[{\"allowBypass\": true}]" + ","
            + "\"policyViolations\":{\"violationsCount\": 1}" + "," + "\"preparedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"preparing\":true" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"projectId\":1"
            + "," + "\"rebaseCommitSha\":\"x\"" + "," + "\"rebaseInProgress\":true" + "," + "\"reference\":\"x\"" + ","
            + "\"resolvableDiscussionsCount\":1" + "," + "\"resolvedDiscussionsCount\":1" + ","
            + "\"resourceLabelEvents\":{\"nodes\": [{\"action\": \"ADD\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"retargeted\":true" + ","
            + "\"reviewDiscussions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"reviewers\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"riskAssessment\":{\"assessedFilesCount\": 1}" + "," + "\"securityAutoFix\":true" + ","
            + "\"securityReportsUpToDateOnTargetBranch\":true" + "," + "\"shouldBeRebased\":true" + ","
            + "\"shouldRemoveSourceBranch\":true" + "," + "\"sourceBranch\":\"x\"" + "," + "\"sourceBranchExists\":true"
            + "," + "\"sourceBranchProtected\":true" + "," + "\"sourceProject\":{\"actualRepositorySizeLimit\": 1.5}"
            + "," + "\"sourceProjectId\":1" + "," + "\"squash\":true" + "," + "\"squashCommitMessage\":\"x\"" + ","
            + "\"squashOnMerge\":true" + "," + "\"squashReadOnly\":true" + ","
            + "\"stack\":[{\"allowCollaboration\": true}]" + "," + "\"state\":\"merged\"" + "," + "\"subscribed\":true"
            + "," + "\"suggestedReviewers\":{\"accepted\": [\"x\"]}" + "," + "\"supportsLockOnMerge\":true" + ","
            + "\"targetBranch\":\"x\"" + "," + "\"targetBranchExists\":true" + "," + "\"targetBranchPath\":\"x\"" + ","
            + "\"targetProject\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"targetProjectId\":1" + ","
            + "\"taskCompletionStatus\":{\"completedCount\": 1}" + "," + "\"timeEstimate\":1" + ","
            + "\"timeToMerge\":1" + ","
            + "\"timelogs\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"title\":\"x\"" + "," + "\"titleHtml\":\"x\"" + "," + "\"totalTimeSpent\":1" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"upvotes\":1" + "," + "\"userDiscussionsCount\":1"
            + "," + "\"userNotesCount\":1" + "," + "\"userPermissions\":{\"adminMergeRequest\": true}" + ","
            + "\"webPath\":\"x\"" + "," + "\"webUrl\":\"x\"" + ","
            + "\"workItemRelations\":{\"nodes\": [{\"fromMrDescription\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitLabMergeRequestSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agentPresence(GitLabDuoWorkflowAgentPresenceSelector::agentCatalogWebPath));
        values.add(selector.aiSuggestedReviewers(Paging.first(1), GitLabAiSuggestedReviewerSelector::createdAt));
        values.add(selector.allowCollaboration());
        values.add(selector.allowsMultipleAssignees());
        values.add(selector.allowsMultipleReviewers());
        values.add(selector.approvalState(GitLabMergeRequestApprovalStateSelector::approvalRulesOverwritten));
        values.add(selector.approvalsLeft());
        values.add(selector.approvalsRequired());
        values.add(selector.approved());
        values.add(selector.approvedBy(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.assignees(Paging.first(1), GitLabMergeRequestAssigneeSelector::active));
        values.add(selector.author(GitLabMergeRequestAuthorSelector::active));
        values.add(selector.autoMergeEnabled());
        values.add(selector.autoMergeStrategy());
        values.add(selector.availableAutoMergeStrategies());
        values.add(selector.availableQuickActions(GitLabQuickActionCommandSelector::aliases));
        values.add(selector.awardEmoji(Paging.first(1), GitLabAwardEmojiSelector::description));
        values.add(selector.blockingMergeRequests(GitLabBlockingMergeRequestsSelector::hiddenCount));
        values.add(selector.changeRequesters(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.closedAt());
        values.add(selector.codequalityReportsComparer(GitLabCodequalityReportsComparerSelector::status));
        values.add(selector.commenters(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.commitCount());
        values.add(selector.commits(Paging.first(1), GitLabCommitSelector::authorEmail));
        values.add(selector.commitsWithoutMergeCommits(Paging.first(1), GitLabCommitSelector::authorEmail));
        values.add(selector.committers(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.conflictFiles(Paging.first(1), GitLabMergeRequestConflictSelector::content));
        values.add(selector.conflictStatus());
        values.add(selector.conflicts());
        values.add(selector.createdAt());
        values.add(selector.currentUserTodos(
                Paging.first(1),
                GitLabMergeRequestCurrentUserTodosFilterBuilder.builder()
                        .state(GitLabTodoStateEnum.PENDING)
                        .noteId("x")
                        .build(),
                GitLabTodoSelector::action));
        values.add(selector.defaultMergeCommitMessage());
        values.add(selector.defaultSquashCommitMessage());
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.detailedMergeStatus());
        values.add(selector.diffHeadSha());
        values.add(selector.diffRefs(GitLabDiffRefsSelector::baseSha));
        values.add(selector.diffStats(
                GitLabMergeRequestDiffStatsFilterBuilder.builder().path("x").build(),
                GitLabDiffStatsSelector::additions));
        values.add(selector.diffStatsSummary(GitLabDiffStatsSummarySelector::additions));
        values.add(selector.diffs(
                Paging.first(1),
                GitLabMergeRequestDiffsFilterBuilder.builder()
                        .expanded(true)
                        .path("x")
                        .build(),
                GitLabDiffSelector::aMode));
        values.add(selector.diffsOverflow());
        values.add(selector.discussionLocked());
        values.add(selector.discussions(Paging.first(1), GitLabDiscussionSelector::createdAt));
        values.add(selector.discussionsWithActivity(
                Paging.first(1),
                GitLabMergeRequestDiscussionsWithActivityFilterBuilder.builder()
                        .filter(GitLabNotesFilterType.ALL_NOTES)
                        .sort(GitLabWorkItemDiscussionsSort.CREATED_ASC)
                        .build(),
                GitLabDiscussionSelector::createdAt));
        values.add(selector.divergedFromTargetBranch());
        values.add(selector.downvotes());
        values.add(selector.draft());
        values.add(selector.duoDependencyBumpBreakingChangesAvailable());
        values.add(selector.duoWorkflowLinks(
                Paging.first(1),
                GitLabMergeRequestDuoWorkflowLinksFilterBuilder.builder()
                        .linkType(GitLabDuoWorkflowMergeRequestLinkType.SOURCE)
                        .build(),
                GitLabDuoWorkflowMergeRequestLinkSelector::createdAt));
        values.add(selector.duoWorkflows(Paging.first(1), GitLabDuoWorkflowSelector::agentName));
        values.add(selector.findingReportsComparer(
                GitLabComparableSecurityReportType.SAST,
                GitLabMergeRequestFindingReportsComparerFilterBuilder.builder()
                        .scanMode(GitLabScanModeEnum.ALL)
                        .build(),
                GitLabFindingReportsComparerSelector::status));
        values.add(selector.forceRemoveSourceBranch());
        values.add(selector.groupedApprovalsLeft());
        values.add(selector.groupedApprovalsRequired());
        values.add(selector.hasCi());
        values.add(selector.hasSecurityReports());
        values.add(selector.headPipeline(GitLabPipelineSelector::active));
        values.add(selector.hidden());
        values.add(selector.humanTimeEstimate());
        values.add(selector.humanTotalTimeSpent());
        values.add(selector.id());
        values.add(selector.iid());
        values.add(selector.inProgressMergeCommitSha());
        values.add(selector.labels(Paging.first(1), GitLabLabelSelector::archived));
        values.add(selector.linkedWorkItems(
                GitLabMergeRequestLinkedWorkItemsFilterBuilder.builder()
                        .types(List.of(GitLabMergeRequestWorkItemLinkType.CLOSES))
                        .build(),
                GitLabMergeRequestLinkedWorkItemSelector::linkType));
        values.add(selector.lockVersion());
        values.add(selector.mergeAfter());
        values.add(selector.mergeBefore());
        values.add(selector.mergeCommitSha());
        values.add(selector.mergeError());
        values.add(selector.mergeOngoing());
        values.add(selector.mergePipeline(GitLabPipelineSelector::active));
        values.add(selector.mergeRequestDiffs(Paging.first(1), GitLabMergeRequestDiffSelector::createdAt));
        values.add(selector.mergeSource(GitLabMergeRequestMergeSourceSelector::commitSha));
        values.add(selector.mergeStatus());
        values.add(selector.mergeStatusEnum());
        values.add(selector.mergeTrainCar(GitLabMergeTrainCarSelector::createdAt));
        values.add(selector.mergeTrainIndex());
        values.add(selector.mergeTrainsCount());
        values.add(selector.mergeUser(GitLabUserCoreSelector::active));
        values.add(selector.mergeWhenPipelineSucceeds());
        values.add(selector.mergeabilityChecks(GitLabMergeRequestMergeabilityCheckSelector::identifier));
        values.add(selector.mergeable());
        values.add(selector.mergeableDiscussionsState());
        values.add(selector.mergedAt());
        values.add(selector.milestone(GitLabMilestoneSelector::createdAt));
        values.add(selector.name());
        values.add(selector.notes(
                Paging.first(1),
                GitLabMergeRequestNotesFilterBuilder.builder()
                        .filter(GitLabNotesFilterType.ALL_NOTES)
                        .build(),
                GitLabNoteSelector::agentSessionAction));
        values.add(selector.participants(Paging.first(1), GitLabMergeRequestParticipantSelector::active));
        values.add(selector.pipelineCreationRequests(GitLabCiPipelineCreationRequestSelector::error));
        values.add(selector.pipelines(
                Paging.first(1),
                GitLabMergeRequestPipelinesFilterBuilder.builder()
                        .status(GitLabPipelineStatusEnum.CREATED)
                        .scope(GitLabPipelineScopeEnum.RUNNING)
                        .ref("x")
                        .refType(GitLabRefType.HEADS)
                        .sha("x")
                        .source("x")
                        .ids(List.of("x"))
                        .updatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .username("x")
                        .build(),
                GitLabPipelineSelector::active));
        values.add(selector.policiesOverridingApprovalSettings(GitLabPolicyApprovalSettingsOverrideSelector::editPath));
        values.add(selector.policyBypassStatuses(GitLabPolicyBypassStatusSelector::allowBypass));
        values.add(selector.policyViolations(GitLabPolicyViolationDetailsSelector::violationsCount));
        values.add(selector.preparedAt());
        values.add(selector.preparing());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.projectId());
        values.add(selector.rebaseCommitSha());
        values.add(selector.rebaseInProgress());
        values.add(selector.reference(
                GitLabMergeRequestReferenceFilterBuilder.builder().full(true).build()));
        values.add(selector.resolvableDiscussionsCount());
        values.add(selector.resolvedDiscussionsCount());
        values.add(selector.resourceLabelEvents(
                Paging.first(1),
                GitLabMergeRequestResourceLabelEventsFilterBuilder.builder()
                        .labelId("x")
                        .build(),
                GitLabMergeRequestResourceLabelEventSelector::action));
        values.add(selector.retargeted());
        values.add(selector.reviewDiscussions("x", Paging.first(1), GitLabDiscussionSelector::createdAt));
        values.add(selector.reviewers(Paging.first(1), GitLabMergeRequestReviewerSelector::active));
        values.add(selector.riskAssessment(GitLabMergeRequestRiskAssessmentSelector::assessedFilesCount));
        values.add(selector.securityAutoFix());
        values.add(selector.securityReportsUpToDateOnTargetBranch());
        values.add(selector.shouldBeRebased());
        values.add(selector.shouldRemoveSourceBranch());
        values.add(selector.sourceBranch());
        values.add(selector.sourceBranchExists());
        values.add(selector.sourceBranchProtected());
        values.add(selector.sourceProject(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.sourceProjectId());
        values.add(selector.squash());
        values.add(selector.squashCommitMessage());
        values.add(selector.squashOnMerge());
        values.add(selector.squashReadOnly());
        values.add(selector.stack(GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.state());
        values.add(selector.subscribed());
        values.add(selector.suggestedReviewers(GitLabSuggestedReviewersTypeSelector::accepted));
        values.add(selector.supportsLockOnMerge());
        values.add(selector.targetBranch());
        values.add(selector.targetBranchExists());
        values.add(selector.targetBranchPath());
        values.add(selector.targetProject(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.targetProjectId());
        values.add(selector.taskCompletionStatus(GitLabTaskCompletionStatusSelector::completedCount));
        values.add(selector.timeEstimate());
        values.add(selector.timeToMerge());
        values.add(selector.timelogs(Paging.first(1), GitLabTimelogSelector::id));
        values.add(selector.title());
        values.add(selector.titleHtml());
        values.add(selector.totalTimeSpent());
        values.add(selector.updatedAt());
        values.add(selector.upvotes());
        values.add(selector.userDiscussionsCount());
        values.add(selector.userNotesCount());
        values.add(selector.userPermissions(GitLabMergeRequestPermissionsSelector::adminMergeRequest));
        values.add(selector.webPath());
        values.add(selector.webUrl());
        values.add(selector.workItemRelations(
                Paging.first(1),
                GitLabMergeRequestWorkItemRelationsFilterBuilder.builder()
                        .types(List.of(GitLabMergeRequestWorkItemLinkType.CLOSES))
                        .build(),
                GitLabMergeRequestWorkItemRelationSelector::fromMrDescription));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabMergeRequestSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.currentUserTodos(Paging.first(1), GitLabTodoSelector::action));
        values.add(selector.diffStats(GitLabDiffStatsSelector::additions));
        values.add(selector.diffs(Paging.first(1), GitLabDiffSelector::aMode));
        values.add(selector.discussionsWithActivity(Paging.first(1), GitLabDiscussionSelector::createdAt));
        values.add(selector.duoWorkflowLinks(Paging.first(1), GitLabDuoWorkflowMergeRequestLinkSelector::createdAt));
        values.add(selector.findingReportsComparer(
                GitLabComparableSecurityReportType.SAST, GitLabFindingReportsComparerSelector::status));
        values.add(selector.linkedWorkItems(GitLabMergeRequestLinkedWorkItemSelector::linkType));
        values.add(selector.notes(Paging.first(1), GitLabNoteSelector::agentSessionAction));
        values.add(selector.pipelines(Paging.first(1), GitLabPipelineSelector::active));
        values.add(selector.reference());
        values.add(selector.resourceLabelEvents(Paging.first(1), GitLabMergeRequestResourceLabelEventSelector::action));
        values.add(selector.workItemRelations(
                Paging.first(1), GitLabMergeRequestWorkItemRelationSelector::fromMrDescription));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabMergeRequestSelectorImpl::new, GitLabMergeRequestSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        true,
                        true,
                        true,
                        1,
                        1,
                        true,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        true,
                        true,
                        "x",
                        List.of("x"),
                        List.of(List.of("x")),
                        new Connection<>(List.of("x"), false, null),
                        1,
                        new Connection<>(List.of(true), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabCodequalityReportsComparerReportGenerationStatus.PARSED,
                        new Connection<>(List.of(true), false, null),
                        1,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        GitLabMergeRequestConflictStatus.HAS_CONFLICTS,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(GitLabTodoActionEnum.ASSIGNED), false, null),
                        "x",
                        "x",
                        "x",
                        "x",
                        GitLabDetailedMergeStatus.UNCHECKED,
                        "x",
                        "x",
                        List.of(1),
                        1,
                        new Connection<>(List.of("x"), false, null),
                        true,
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        1,
                        true,
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        GitLabFindingReportsComparerStatus.PARSED,
                        true,
                        1,
                        1,
                        true,
                        true,
                        true,
                        true,
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of(true), false, null),
                        List.of(GitLabMergeRequestWorkItemLinkType.CLOSES),
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        true,
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        GitLabMergeStatus.UNCHECKED,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        1,
                        true,
                        true,
                        List.of(GitLabMergeabilityCheckIdentifier.NOT_OPEN),
                        true,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null),
                        new Connection<>(List.of(true), false, null),
                        List.of("x"),
                        new Connection<>(List.of(true), false, null),
                        List.of("x"),
                        List.of(true),
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        1.5,
                        1,
                        "x",
                        true,
                        "x",
                        1,
                        1,
                        new Connection<>(List.of(GitLabResourceLabelEventAction.ADD), false, null),
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        1,
                        true,
                        true,
                        true,
                        true,
                        "x",
                        true,
                        true,
                        1.5,
                        1,
                        true,
                        "x",
                        true,
                        true,
                        List.of(true),
                        GitLabMergeRequestState.MERGED,
                        true,
                        List.of("x"),
                        true,
                        "x",
                        true,
                        "x",
                        1.5,
                        1,
                        1,
                        1,
                        1,
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        1,
                        1,
                        true,
                        "x",
                        "x",
                        new Connection<>(List.of(true), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabMergeRequestSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestSelectorImpl::new,
                GitLabMergeRequestSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitLabTodoActionEnum.ASSIGNED), false, null),
                        List.of(1),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        GitLabFindingReportsComparerStatus.PARSED,
                        List.of(GitLabMergeRequestWorkItemLinkType.CLOSES),
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        new Connection<>(List.of(GitLabResourceLabelEventAction.ADD), false, null),
                        new Connection<>(List.of(true), false, null));
    }
}
