package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAuditEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowDropReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowFailureCategory;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowFirstCheckpointFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowFirstCheckpointFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowInverseWorkflowLinksFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowInverseWorkflowLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowLatestCheckpointFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowLatestCheckpointFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowMergeRequestLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowMergeRequestLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowMergeRequestLinksFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowMergeRequestLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowNoteLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowNoteLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowNoteLinksFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowNoteLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowPipelineLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowPipelineLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowPipelineLinksFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowPipelineLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSourceType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatusGroup;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSubagentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolAccessPoliciesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolAccessPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolAccessPolicyFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolAccessPolicyFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolAccessPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolCallApprovalMatchSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolCallGovernanceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowTriggerSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkItemLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkItemLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkItemLinksFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkItemLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkflowLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkflowLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkflowLinksFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkflowLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkflowEnvironment;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowSelectorImpl implements GitLabDuoWorkflowSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_STRING_NON_NULL = "String!";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_FILTER = "filter";
    private static final String LINK_TYPE = "linkType";
    private static final String PARAM_PROJECT_ID = "projectId";
    private static final String PARAM_TOOL_CALL_ARGS = "toolCallArgs";
    private static final String PARAM_TOOL_NAME = "toolName";

    private final Cursor cursor;

    GitLabDuoWorkflowSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String agentName() {
        return cursor.scalar("agentName", LeafType.STRING);
    }

    @Override
    public List<String> agentPrivilegesNames() {
        return cursor.scalarList("agentPrivilegesNames", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiCatalogItem(
            final Function<GitLabAiCatalogItemSelector, R> selection) {
        return cursor.object("aiCatalogItem", child -> selection.apply(new GitLabAiCatalogItemSelectorImpl(child)));
    }

    @Override
    public @Nullable String aiCatalogItemVersionId() {
        return cursor.scalar("aiCatalogItemVersionId", LeafType.STRING);
    }

    @Override
    public List<String> allExecutorLogsUrls() {
        return cursor.scalarList("allExecutorLogsUrls", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean allowAgentToRequestUser() {
        return cursor.scalar("allowAgentToRequestUser", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean allowClientInjectedMcpTools() {
        return cursor.scalar("allowClientInjectedMcpTools", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean archived() {
        return cursor.scalar("archived", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> auditEvents(
            final Paging paging, final Function<GitLabAiAuditEventSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "auditEvents",
                child -> selection.apply(new GitLabAiAuditEventSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabDuoWorkflowDropReason dropReason() {
        return cursor.scalar(
                "dropReason", LeafType.ofEnum(GitLabDuoWorkflowDropReason::of, GitLabDuoWorkflowDropReason.JOB_FAILED));
    }

    @Override
    public @Nullable GitLabWorkflowEnvironment environment() {
        return cursor.scalar(
                "environment", LeafType.ofEnum(GitLabWorkflowEnvironment::of, GitLabWorkflowEnvironment.CHAT_PARTIAL));
    }

    @Override
    public @Nullable GitLabDuoWorkflowFailureCategory failureCategory() {
        return cursor.scalar(
                "failureCategory",
                LeafType.ofEnum(GitLabDuoWorkflowFailureCategory::of, GitLabDuoWorkflowFailureCategory.USER_FIXABLE));
    }

    @Override
    public @Nullable String failureCause() {
        return cursor.scalar("failureCause", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean fileAttachmentsAllowed() {
        return cursor.scalar("fileAttachmentsAllowed", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R firstCheckpoint(
            final GitLabDuoWorkflowFirstCheckpointFilter filter,
            final Function<GitLabDuoWorkflowEventSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "firstCheckpoint",
                child -> selection.apply(new GitLabDuoWorkflowEventSelectorImpl(child)),
                Argument.of("checkpointNs", TYPE_STRING, filter.checkpointNs()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R firstCheckpoint(
            final Function<GitLabDuoWorkflowEventSelector, R> selection) {
        return firstCheckpoint(
                GitLabDuoWorkflowFirstCheckpointFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String flowMetadataId() {
        return cursor.scalar("flowMetadataId", LeafType.STRING);
    }

    @Override
    public @Nullable String flowMetadataSchemaVersion() {
        return cursor.scalar("flowMetadataSchemaVersion", LeafType.STRING);
    }

    @Override
    public @Nullable String flowMetadataVersion() {
        return cursor.scalar("flowMetadataVersion", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R flowTrigger(
            final Function<GitLabAiFlowTriggerTypeSelector, R> selection) {
        return cursor.object("flowTrigger", child -> selection.apply(new GitLabAiFlowTriggerTypeSelectorImpl(child)));
    }

    @Override
    public @Nullable String goal() {
        return cursor.scalar("goal", LeafType.STRING);
    }

    @Override
    public String humanStatus() {
        return cursor.requiredScalar("humanStatus", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean incrementalCheckpointsEnabled() {
        return cursor.scalar("incrementalCheckpointsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> inverseWorkflowLinks(
            final Paging paging,
            final GitLabDuoWorkflowInverseWorkflowLinksFilter filter,
            final Function<GitLabDuoWorkflowWorkflowLinkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "inverseWorkflowLinks",
                child -> selection.apply(new GitLabDuoWorkflowWorkflowLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        LINK_TYPE,
                        "DuoWorkflowWorkflowLinkType",
                        filter.linkType(),
                        GitLabDuoWorkflowWorkflowLinkType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> inverseWorkflowLinks(
            final Paging paging, final Function<GitLabDuoWorkflowWorkflowLinkSelector, R> selection) {
        return inverseWorkflowLinks(
                paging,
                GitLabDuoWorkflowInverseWorkflowLinksFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable String lastExecutorLogsUrl() {
        return cursor.scalar("lastExecutorLogsUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R latestCheckpoint(
            final GitLabDuoWorkflowLatestCheckpointFilter filter,
            final Function<GitLabDuoWorkflowEventSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "latestCheckpoint",
                child -> selection.apply(new GitLabDuoWorkflowEventSelectorImpl(child)),
                Argument.of("checkpointNs", TYPE_STRING, filter.checkpointNs()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R latestCheckpoint(
            final Function<GitLabDuoWorkflowEventSelector, R> selection) {
        return latestCheckpoint(
                GitLabDuoWorkflowLatestCheckpointFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Boolean mcpEnabled() {
        return cursor.scalar("mcpEnabled", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeRequest(
            final Function<GitLabMergeRequestSelector, R> selection) {
        return cursor.object("mergeRequest", child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> mergeRequestLinks(
            final Paging paging,
            final GitLabDuoWorkflowMergeRequestLinksFilter filter,
            final Function<GitLabDuoWorkflowMergeRequestLinkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "mergeRequestLinks",
                child -> selection.apply(new GitLabDuoWorkflowMergeRequestLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        LINK_TYPE,
                        "DuoWorkflowMergeRequestLinkType",
                        filter.linkType(),
                        GitLabDuoWorkflowMergeRequestLinkType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> mergeRequestLinks(
            final Paging paging, final Function<GitLabDuoWorkflowMergeRequestLinkSelector, R> selection) {
        return mergeRequestLinks(
                paging,
                GitLabDuoWorkflowMergeRequestLinksFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable String modelMetadataIdentifier() {
        return cursor.scalar("modelMetadataIdentifier", LeafType.STRING);
    }

    @Override
    public @Nullable String modelMetadataName() {
        return cursor.scalar("modelMetadataName", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R namespace(final Function<GitLabNamespaceSelector, R> selection) {
        return cursor.object("namespace", child -> selection.apply(new GitLabNamespaceSelectorImpl(child)));
    }

    @Override
    public @Nullable String namespaceId() {
        return cursor.scalar("namespaceId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> noteLinks(
            final Paging paging,
            final GitLabDuoWorkflowNoteLinksFilter filter,
            final Function<GitLabDuoWorkflowNoteLinkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "noteLinks",
                child -> selection.apply(new GitLabDuoWorkflowNoteLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        LINK_TYPE, "DuoWorkflowNoteLinkType", filter.linkType(), GitLabDuoWorkflowNoteLinkType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> noteLinks(
            final Paging paging, final Function<GitLabDuoWorkflowNoteLinkSelector, R> selection) {
        return noteLinks(
                paging, GitLabDuoWorkflowNoteLinksFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pipelineLinks(
            final Paging paging,
            final GitLabDuoWorkflowPipelineLinksFilter filter,
            final Function<GitLabDuoWorkflowPipelineLinkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "pipelineLinks",
                child -> selection.apply(new GitLabDuoWorkflowPipelineLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        LINK_TYPE,
                        "DuoWorkflowPipelineLinkType",
                        filter.linkType(),
                        GitLabDuoWorkflowPipelineLinkType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pipelineLinks(
            final Paging paging, final Function<GitLabDuoWorkflowPipelineLinkSelector, R> selection) {
        return pipelineLinks(
                paging, GitLabDuoWorkflowPipelineLinksFilterBuilder.builder().build(), selection);
    }

    @Override
    public List<String> preApprovedAgentPrivilegesNames() {
        return cursor.scalarList("preApprovedAgentPrivilegesNames", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable String projectId() {
        return cursor.scalar(PARAM_PROJECT_ID, LeafType.STRING);
    }

    @Override
    public @Nullable Integer resourceIid() {
        return cursor.scalar("resourceIid", LeafType.INT);
    }

    @Override
    public @Nullable String resourceWebUrl() {
        return cursor.scalar("resourceWebUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R restartedAs(
            final Function<GitLabDuoWorkflowSelector, R> selection) {
        return cursor.object("restartedAs", child -> selection.apply(new GitLabDuoWorkflowSelectorImpl(child)));
    }

    @Override
    public @Nullable String sourceLink() {
        return cursor.scalar("sourceLink", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabDuoWorkflowSourceType sourceType() {
        return cursor.scalar(
                "sourceType", LeafType.ofEnum(GitLabDuoWorkflowSourceType::of, GitLabDuoWorkflowSourceType.SLACK));
    }

    @Override
    public @Nullable Boolean stalled() {
        return cursor.scalar("stalled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabDuoWorkflowStatus status() {
        return cursor.scalar("status", LeafType.ofEnum(GitLabDuoWorkflowStatus::of, GitLabDuoWorkflowStatus.CREATED));
    }

    @Override
    public @Nullable GitLabDuoWorkflowStatusGroup statusGroup() {
        return cursor.scalar(
                "statusGroup", LeafType.ofEnum(GitLabDuoWorkflowStatusGroup::of, GitLabDuoWorkflowStatusGroup.ACTIVE));
    }

    @Override
    public @Nullable String statusName() {
        return cursor.scalar("statusName", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> subagents(
            final Function<GitLabDuoWorkflowSubagentSelector, R> selection) {
        return cursor.list("subagents", child -> selection.apply(new GitLabDuoWorkflowSubagentSelectorImpl(child)));
    }

    @Override
    public @Nullable String summary() {
        return cursor.scalar("summary", LeafType.STRING);
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabJson toolAccessPolicies(final GitLabDuoWorkflowToolAccessPoliciesFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "toolAccessPolicies",
                LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")),
                Argument.of(PARAM_PROJECT_ID, "ProjectID", filter.projectId()));
    }

    @Override
    public @Nullable GitLabJson toolAccessPolicies() {
        return toolAccessPolicies(
                GitLabDuoWorkflowToolAccessPoliciesFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R toolAccessPolicy(
            final GitLabDuoWorkflowToolAccessPolicyFilter filter,
            final Function<GitLabDuoWorkflowToolAccessPolicySelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "toolAccessPolicy",
                child -> selection.apply(new GitLabDuoWorkflowToolAccessPolicySelectorImpl(child)),
                Argument.of(PARAM_PROJECT_ID, "ProjectID", filter.projectId()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R toolAccessPolicy(
            final Function<GitLabDuoWorkflowToolAccessPolicySelector, R> selection) {
        return toolAccessPolicy(
                GitLabDuoWorkflowToolAccessPolicyFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> R toolCallApprovalMatch(
            final String toolCallArgs,
            final String toolName,
            final Function<GitLabDuoWorkflowToolCallApprovalMatchSelector, R> selection) {
        requireNonNull(toolCallArgs, PARAM_TOOL_CALL_ARGS);
        requireNonNull(toolName, PARAM_TOOL_NAME);
        return cursor.requiredObject(
                "toolCallApprovalMatch",
                child -> selection.apply(new GitLabDuoWorkflowToolCallApprovalMatchSelectorImpl(child)),
                Argument.of(PARAM_TOOL_CALL_ARGS, TYPE_STRING_NON_NULL, toolCallArgs),
                Argument.of(PARAM_TOOL_NAME, TYPE_STRING_NON_NULL, toolName));
    }

    @Override
    public @Nullable GitLabJson toolCallApprovals() {
        return cursor.scalar("toolCallApprovals", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public boolean toolCallApproved(final String toolCallArgs, final String toolName) {
        requireNonNull(toolCallArgs, PARAM_TOOL_CALL_ARGS);
        requireNonNull(toolName, PARAM_TOOL_NAME);
        return cursor.requiredScalar(
                "toolCallApproved",
                LeafType.BOOLEAN,
                Argument.of(PARAM_TOOL_CALL_ARGS, TYPE_STRING_NON_NULL, toolCallArgs),
                Argument.of(PARAM_TOOL_NAME, TYPE_STRING_NON_NULL, toolName));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R toolCallGovernance(
            final String toolCallArgs,
            final String toolName,
            final Function<GitLabDuoWorkflowToolCallGovernanceSelector, R> selection) {
        requireNonNull(toolCallArgs, PARAM_TOOL_CALL_ARGS);
        requireNonNull(toolName, PARAM_TOOL_NAME);
        return cursor.object(
                "toolCallGovernance",
                child -> selection.apply(new GitLabDuoWorkflowToolCallGovernanceSelectorImpl(child)),
                Argument.of(PARAM_TOOL_CALL_ARGS, TYPE_STRING_NON_NULL, toolCallArgs),
                Argument.of(PARAM_TOOL_NAME, TYPE_STRING_NON_NULL, toolName));
    }

    @Override
    public @Nullable GitLabDuoWorkflowTriggerSource triggerSource() {
        return cursor.scalar(
                "triggerSource",
                LeafType.ofEnum(GitLabDuoWorkflowTriggerSource::of, GitLabDuoWorkflowTriggerSource.HUMAN));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public String userId() {
        return cursor.requiredScalar("userId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R userPermissions(
            final Function<GitLabDuoWorkflowPermissionsSelector, R> selection) {
        return cursor.object(
                "userPermissions", child -> selection.apply(new GitLabDuoWorkflowPermissionsSelectorImpl(child)));
    }

    @Override
    public @Nullable String webPath() {
        return cursor.scalar("webPath", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean webSearchAllowed() {
        return cursor.scalar("webSearchAllowed", LeafType.BOOLEAN);
    }

    @Override
    public List<String> webSearchDeniedDomains() {
        return cursor.requiredScalarList("webSearchDeniedDomains", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean webSearchEnabled() {
        return cursor.scalar("webSearchEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String webUrl() {
        return cursor.scalar("webUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workItem(final Function<GitLabWorkItemSelector, R> selection) {
        return cursor.object("workItem", child -> selection.apply(new GitLabWorkItemSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workItemLinks(
            final Paging paging,
            final GitLabDuoWorkflowWorkItemLinksFilter filter,
            final Function<GitLabDuoWorkflowWorkItemLinkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "workItemLinks",
                child -> selection.apply(new GitLabDuoWorkflowWorkItemLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        LINK_TYPE,
                        "DuoWorkflowWorkItemLinkType",
                        filter.linkType(),
                        GitLabDuoWorkflowWorkItemLinkType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workItemLinks(
            final Paging paging, final Function<GitLabDuoWorkflowWorkItemLinkSelector, R> selection) {
        return workItemLinks(
                paging, GitLabDuoWorkflowWorkItemLinksFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String workflowDefinition() {
        return cursor.scalar("workflowDefinition", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workflowLinks(
            final Paging paging,
            final GitLabDuoWorkflowWorkflowLinksFilter filter,
            final Function<GitLabDuoWorkflowWorkflowLinkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "workflowLinks",
                child -> selection.apply(new GitLabDuoWorkflowWorkflowLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        LINK_TYPE,
                        "DuoWorkflowWorkflowLinkType",
                        filter.linkType(),
                        GitLabDuoWorkflowWorkflowLinkType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workflowLinks(
            final Paging paging, final Function<GitLabDuoWorkflowWorkflowLinkSelector, R> selection) {
        return workflowLinks(
                paging, GitLabDuoWorkflowWorkflowLinksFilterBuilder.builder().build(), selection);
    }
}
