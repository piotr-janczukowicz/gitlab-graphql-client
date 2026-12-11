package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDuoWorkflowSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String agentName();

    List<String> agentPrivilegesNames();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogItem(Function<GitLabAiCatalogItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String aiCatalogItemVersionId();

    List<String> allExecutorLogsUrls();

    @Nullable Boolean allowAgentToRequestUser();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean allowClientInjectedMcpTools();

    @Nullable Boolean archived();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> auditEvents(
            Paging paging, Function<GitLabAiAuditEventSelector, R> selection);

    Instant createdAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabDuoWorkflowDropReason dropReason();

    @Nullable GitLabWorkflowEnvironment environment();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabDuoWorkflowFailureCategory failureCategory();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String failureCause();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean fileAttachmentsAllowed();

    <R extends @Nullable Object> @Nullable R firstCheckpoint(
            GitLabDuoWorkflowFirstCheckpointFilter filter, Function<GitLabDuoWorkflowEventSelector, R> selection);

    <R extends @Nullable Object> @Nullable R firstCheckpoint(Function<GitLabDuoWorkflowEventSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String flowMetadataId();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String flowMetadataSchemaVersion();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String flowMetadataVersion();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R flowTrigger(Function<GitLabAiFlowTriggerTypeSelector, R> selection);

    @Nullable String goal();

    String humanStatus();

    String id();

    @Nullable Boolean incrementalCheckpointsEnabled();

    <R extends @Nullable Object> Connection<R> inverseWorkflowLinks(
            Paging paging,
            GitLabDuoWorkflowInverseWorkflowLinksFilter filter,
            Function<GitLabDuoWorkflowWorkflowLinkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> inverseWorkflowLinks(
            Paging paging, Function<GitLabDuoWorkflowWorkflowLinkSelector, R> selection);

    @Nullable String lastExecutorLogsUrl();

    <R extends @Nullable Object> @Nullable R latestCheckpoint(
            GitLabDuoWorkflowLatestCheckpointFilter filter, Function<GitLabDuoWorkflowEventSelector, R> selection);

    <R extends @Nullable Object> @Nullable R latestCheckpoint(Function<GitLabDuoWorkflowEventSelector, R> selection);

    @Nullable Boolean mcpEnabled();

    <R extends @Nullable Object> @Nullable R mergeRequest(Function<GitLabMergeRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> mergeRequestLinks(
            Paging paging,
            GitLabDuoWorkflowMergeRequestLinksFilter filter,
            Function<GitLabDuoWorkflowMergeRequestLinkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> mergeRequestLinks(
            Paging paging, Function<GitLabDuoWorkflowMergeRequestLinkSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String modelMetadataIdentifier();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String modelMetadataName();

    @Nullable String name();

    <R extends @Nullable Object> @Nullable R namespace(Function<GitLabNamespaceSelector, R> selection);

    @Nullable String namespaceId();

    <R extends @Nullable Object> Connection<R> noteLinks(
            Paging paging,
            GitLabDuoWorkflowNoteLinksFilter filter,
            Function<GitLabDuoWorkflowNoteLinkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> noteLinks(
            Paging paging, Function<GitLabDuoWorkflowNoteLinkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineLinks(
            Paging paging,
            GitLabDuoWorkflowPipelineLinksFilter filter,
            Function<GitLabDuoWorkflowPipelineLinkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineLinks(
            Paging paging, Function<GitLabDuoWorkflowPipelineLinkSelector, R> selection);

    List<String> preApprovedAgentPrivilegesNames();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    @Nullable String projectId();

    @Nullable Integer resourceIid();

    @Nullable String resourceWebUrl();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R restartedAs(Function<GitLabDuoWorkflowSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String sourceLink();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabDuoWorkflowSourceType sourceType();

    @Nullable Boolean stalled();

    @Nullable GitLabDuoWorkflowStatus status();

    @Nullable GitLabDuoWorkflowStatusGroup statusGroup();

    @Nullable String statusName();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> subagents(Function<GitLabDuoWorkflowSubagentSelector, R> selection);

    @Nullable String summary();

    @Nullable String title();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabJson toolAccessPolicies(GitLabDuoWorkflowToolAccessPoliciesFilter filter);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabJson toolAccessPolicies();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R toolAccessPolicy(
            GitLabDuoWorkflowToolAccessPolicyFilter filter,
            Function<GitLabDuoWorkflowToolAccessPolicySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R toolAccessPolicy(
            Function<GitLabDuoWorkflowToolAccessPolicySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R toolCallApprovalMatch(
            String toolCallArgs,
            String toolName,
            Function<GitLabDuoWorkflowToolCallApprovalMatchSelector, R> selection);

    @Nullable GitLabJson toolCallApprovals();

    boolean toolCallApproved(String toolCallArgs, String toolName);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R toolCallGovernance(
            String toolCallArgs, String toolName, Function<GitLabDuoWorkflowToolCallGovernanceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabDuoWorkflowTriggerSource triggerSource();

    Instant updatedAt();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);

    String userId();

    <R extends @Nullable Object> @Nullable R userPermissions(
            Function<GitLabDuoWorkflowPermissionsSelector, R> selection);

    @Nullable String webPath();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean webSearchAllowed();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> webSearchDeniedDomains();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean webSearchEnabled();

    @Nullable String webUrl();

    <R extends @Nullable Object> @Nullable R workItem(Function<GitLabWorkItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> workItemLinks(
            Paging paging,
            GitLabDuoWorkflowWorkItemLinksFilter filter,
            Function<GitLabDuoWorkflowWorkItemLinkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> workItemLinks(
            Paging paging, Function<GitLabDuoWorkflowWorkItemLinkSelector, R> selection);

    @Nullable String workflowDefinition();

    <R extends @Nullable Object> Connection<R> workflowLinks(
            Paging paging,
            GitLabDuoWorkflowWorkflowLinksFilter filter,
            Function<GitLabDuoWorkflowWorkflowLinkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> workflowLinks(
            Paging paging, Function<GitLabDuoWorkflowWorkflowLinkSelector, R> selection);
}
