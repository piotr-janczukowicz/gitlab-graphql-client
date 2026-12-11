package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAuditEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowDropReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowFailureCategory;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowFirstCheckpointFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowInverseWorkflowLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowLatestCheckpointFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowMergeRequestLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowMergeRequestLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowMergeRequestLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowNoteLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowNoteLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowNoteLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowPipelineLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowPipelineLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowPipelineLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSourceType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatusGroup;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSubagentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolAccessPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolAccessPolicyFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolAccessPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolCallApprovalMatchSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolCallApprovalMatchType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolCallGovernanceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowTriggerSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkItemLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkItemLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkItemLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkflowLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkflowLinkType;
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
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String TEXT = "text";

    private static final String RESPONSE = "{" + "\"agentName\":\"x\"" + "," + "\"agentPrivilegesNames\":[\"x\"]" + ","
            + "\"aiCatalogItem\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"aiCatalogItemVersionId\":\"x\""
            + "," + "\"allExecutorLogsUrls\":[\"x\"]" + "," + "\"allowAgentToRequestUser\":true" + ","
            + "\"allowClientInjectedMcpTools\":true" + "," + "\"archived\":true" + ","
            + "\"auditEvents\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"dropReason\":\"JOB_FAILED\"" + ","
            + "\"environment\":\"CHAT_PARTIAL\"" + "," + "\"failureCategory\":\"USER_FIXABLE\"" + ","
            + "\"failureCause\":\"x\"" + "," + "\"fileAttachmentsAllowed\":true" + ","
            + "\"firstCheckpoint\":{\"checkpointNs\": \"x\"}" + "," + "\"flowMetadataId\":\"x\"" + ","
            + "\"flowMetadataSchemaVersion\":\"x\"" + "," + "\"flowMetadataVersion\":\"x\"" + ","
            + "\"flowTrigger\":{\"active\": true}" + "," + "\"goal\":\"x\"" + "," + "\"humanStatus\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"incrementalCheckpointsEnabled\":true" + ","
            + "\"inverseWorkflowLinks\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"lastExecutorLogsUrl\":\"x\"" + "," + "\"latestCheckpoint\":{\"checkpointNs\": \"x\"}" + ","
            + "\"mcpEnabled\":true" + "," + "\"mergeRequest\":{\"allowCollaboration\": true}" + ","
            + "\"mergeRequestLinks\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"modelMetadataIdentifier\":\"x\"" + "," + "\"modelMetadataName\":\"x\"" + "," + "\"name\":\"x\""
            + "," + "\"namespace\":{\"achievementsPath\": \"x\"}" + "," + "\"namespaceId\":\"x\"" + ","
            + "\"noteLinks\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pipelineLinks\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"preApprovedAgentPrivilegesNames\":[\"x\"]" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"projectId\":\"x\"" + ","
            + "\"resourceIid\":1" + "," + "\"resourceWebUrl\":\"x\"" + "," + "\"restartedAs\":{\"agentName\": \"x\"}"
            + "," + "\"sourceLink\":\"x\"" + "," + "\"sourceType\":\"SLACK\"" + "," + "\"stalled\":true" + ","
            + "\"status\":\"CREATED\"" + "," + "\"statusGroup\":\"ACTIVE\"" + "," + "\"statusName\":\"x\"" + ","
            + "\"subagents\":[{\"description\": \"x\"}]" + "," + "\"summary\":\"x\"" + "," + "\"title\":\"x\"" + ","
            + "\"toolAccessPolicies\":\"text\"" + "," + "\"toolAccessPolicy\":{\"allow\": [\"x\"]}" + ","
            + "\"toolCallApprovalMatch\":{\"matchType\": \"EXACT_HASH\"}" + "," + "\"toolCallApprovals\":\"text\"" + ","
            + "\"toolCallApproved\":true" + "," + "\"toolCallGovernance\":{\"governingContainerPath\": \"x\"}" + ","
            + "\"triggerSource\":\"HUMAN\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"user\":{\"active\": true}" + "," + "\"userId\":\"x\"" + ","
            + "\"userPermissions\":{\"deleteDuoWorkflow\": true}" + "," + "\"webPath\":\"x\"" + ","
            + "\"webSearchAllowed\":true" + "," + "\"webSearchDeniedDomains\":[\"x\"]" + ","
            + "\"webSearchEnabled\":true" + "," + "\"webUrl\":\"x\"" + "," + "\"workItem\":{\"archived\": true}" + ","
            + "\"workItemLinks\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"workflowDefinition\":\"x\"" + ","
            + "\"workflowLinks\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitLabDuoWorkflowSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agentName());
        values.add(selector.agentPrivilegesNames());
        values.add(selector.aiCatalogItem(GitLabAiCatalogItemSelector::createdAt));
        values.add(selector.aiCatalogItemVersionId());
        values.add(selector.allExecutorLogsUrls());
        values.add(selector.allowAgentToRequestUser());
        values.add(selector.allowClientInjectedMcpTools());
        values.add(selector.archived());
        values.add(selector.auditEvents(Paging.first(1), GitLabAiAuditEventSelector::createdAt));
        values.add(selector.createdAt());
        values.add(selector.dropReason());
        values.add(selector.environment());
        values.add(selector.failureCategory());
        values.add(selector.failureCause());
        values.add(selector.fileAttachmentsAllowed());
        values.add(selector.firstCheckpoint(
                GitLabDuoWorkflowFirstCheckpointFilterBuilder.builder()
                        .checkpointNs("x")
                        .build(),
                GitLabDuoWorkflowEventSelector::checkpointNs));
        values.add(selector.flowMetadataId());
        values.add(selector.flowMetadataSchemaVersion());
        values.add(selector.flowMetadataVersion());
        values.add(selector.flowTrigger(GitLabAiFlowTriggerTypeSelector::active));
        values.add(selector.goal());
        values.add(selector.humanStatus());
        values.add(selector.id());
        values.add(selector.incrementalCheckpointsEnabled());
        values.add(selector.inverseWorkflowLinks(
                Paging.first(1),
                GitLabDuoWorkflowInverseWorkflowLinksFilterBuilder.builder()
                        .linkType(GitLabDuoWorkflowWorkflowLinkType.SOURCE)
                        .build(),
                GitLabDuoWorkflowWorkflowLinkSelector::createdAt));
        values.add(selector.lastExecutorLogsUrl());
        values.add(selector.latestCheckpoint(
                GitLabDuoWorkflowLatestCheckpointFilterBuilder.builder()
                        .checkpointNs("x")
                        .build(),
                GitLabDuoWorkflowEventSelector::checkpointNs));
        values.add(selector.mcpEnabled());
        values.add(selector.mergeRequest(GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.mergeRequestLinks(
                Paging.first(1),
                GitLabDuoWorkflowMergeRequestLinksFilterBuilder.builder()
                        .linkType(GitLabDuoWorkflowMergeRequestLinkType.SOURCE)
                        .build(),
                GitLabDuoWorkflowMergeRequestLinkSelector::createdAt));
        values.add(selector.modelMetadataIdentifier());
        values.add(selector.modelMetadataName());
        values.add(selector.name());
        values.add(selector.namespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.namespaceId());
        values.add(selector.noteLinks(
                Paging.first(1),
                GitLabDuoWorkflowNoteLinksFilterBuilder.builder()
                        .linkType(GitLabDuoWorkflowNoteLinkType.CREATED)
                        .build(),
                GitLabDuoWorkflowNoteLinkSelector::createdAt));
        values.add(selector.pipelineLinks(
                Paging.first(1),
                GitLabDuoWorkflowPipelineLinksFilterBuilder.builder()
                        .linkType(GitLabDuoWorkflowPipelineLinkType.SOURCE)
                        .build(),
                GitLabDuoWorkflowPipelineLinkSelector::createdAt));
        values.add(selector.preApprovedAgentPrivilegesNames());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.projectId());
        values.add(selector.resourceIid());
        values.add(selector.resourceWebUrl());
        values.add(selector.restartedAs(GitLabDuoWorkflowSelector::agentName));
        values.add(selector.sourceLink());
        values.add(selector.sourceType());
        values.add(selector.stalled());
        values.add(selector.status());
        values.add(selector.statusGroup());
        values.add(selector.statusName());
        values.add(selector.subagents(GitLabDuoWorkflowSubagentSelector::description));
        values.add(selector.summary());
        values.add(selector.title());
        values.add(selector.toolAccessPolicies(GitLabDuoWorkflowToolAccessPoliciesFilterBuilder.builder()
                .projectId("x")
                .build()));
        values.add(selector.toolAccessPolicy(
                GitLabDuoWorkflowToolAccessPolicyFilterBuilder.builder()
                        .projectId("x")
                        .build(),
                GitLabDuoWorkflowToolAccessPolicySelector::allow));
        values.add(selector.toolCallApprovalMatch("x", "x", GitLabDuoWorkflowToolCallApprovalMatchSelector::matchType));
        values.add(selector.toolCallApprovals());
        values.add(selector.toolCallApproved("x", "x"));
        values.add(selector.toolCallGovernance(
                "x", "x", GitLabDuoWorkflowToolCallGovernanceSelector::governingContainerPath));
        values.add(selector.triggerSource());
        values.add(selector.updatedAt());
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.userId());
        values.add(selector.userPermissions(GitLabDuoWorkflowPermissionsSelector::deleteDuoWorkflow));
        values.add(selector.webPath());
        values.add(selector.webSearchAllowed());
        values.add(selector.webSearchDeniedDomains());
        values.add(selector.webSearchEnabled());
        values.add(selector.webUrl());
        values.add(selector.workItem(GitLabWorkItemSelector::archived));
        values.add(selector.workItemLinks(
                Paging.first(1),
                GitLabDuoWorkflowWorkItemLinksFilterBuilder.builder()
                        .linkType(GitLabDuoWorkflowWorkItemLinkType.SOURCE)
                        .build(),
                GitLabDuoWorkflowWorkItemLinkSelector::createdAt));
        values.add(selector.workflowDefinition());
        values.add(selector.workflowLinks(
                Paging.first(1),
                GitLabDuoWorkflowWorkflowLinksFilterBuilder.builder()
                        .linkType(GitLabDuoWorkflowWorkflowLinkType.SOURCE)
                        .build(),
                GitLabDuoWorkflowWorkflowLinkSelector::createdAt));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabDuoWorkflowSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.firstCheckpoint(GitLabDuoWorkflowEventSelector::checkpointNs));
        values.add(selector.inverseWorkflowLinks(Paging.first(1), GitLabDuoWorkflowWorkflowLinkSelector::createdAt));
        values.add(selector.latestCheckpoint(GitLabDuoWorkflowEventSelector::checkpointNs));
        values.add(selector.mergeRequestLinks(Paging.first(1), GitLabDuoWorkflowMergeRequestLinkSelector::createdAt));
        values.add(selector.noteLinks(Paging.first(1), GitLabDuoWorkflowNoteLinkSelector::createdAt));
        values.add(selector.pipelineLinks(Paging.first(1), GitLabDuoWorkflowPipelineLinkSelector::createdAt));
        values.add(selector.toolAccessPolicies());
        values.add(selector.toolAccessPolicy(GitLabDuoWorkflowToolAccessPolicySelector::allow));
        values.add(selector.workItemLinks(Paging.first(1), GitLabDuoWorkflowWorkItemLinkSelector::createdAt));
        values.add(selector.workflowLinks(Paging.first(1), GitLabDuoWorkflowWorkflowLinkSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDuoWorkflowSelectorImpl::new, GitLabDuoWorkflowSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        List.of("x"),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        List.of("x"),
                        true,
                        true,
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabDuoWorkflowDropReason.JOB_FAILED,
                        GitLabWorkflowEnvironment.CHAT_PARTIAL,
                        GitLabDuoWorkflowFailureCategory.USER_FIXABLE,
                        "x",
                        true,
                        "x",
                        "x",
                        "x",
                        "x",
                        true,
                        "x",
                        "x",
                        "x",
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        true,
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        List.of("x"),
                        1.5,
                        "x",
                        1,
                        "x",
                        "x",
                        "x",
                        GitLabDuoWorkflowSourceType.SLACK,
                        true,
                        GitLabDuoWorkflowStatus.CREATED,
                        GitLabDuoWorkflowStatusGroup.ACTIVE,
                        "x",
                        List.of("x"),
                        "x",
                        "x",
                        GitLabJson.of(TEXT),
                        List.of("x"),
                        GitLabDuoWorkflowToolCallApprovalMatchType.EXACT_HASH,
                        GitLabJson.of(TEXT),
                        true,
                        "x",
                        GitLabDuoWorkflowTriggerSource.HUMAN,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        true,
                        "x",
                        true,
                        List.of("x"),
                        true,
                        "x",
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDuoWorkflowSelectorImpl::new, GitLabDuoWorkflowSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        GitLabJson.of(TEXT),
                        List.of("x"),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
