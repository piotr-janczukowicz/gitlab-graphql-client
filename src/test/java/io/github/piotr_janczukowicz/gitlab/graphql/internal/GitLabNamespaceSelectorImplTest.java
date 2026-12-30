package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAchievementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiDomainSettingType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiNamespaceSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAssigneeWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCdSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkFiltersBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHealthStatusFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHierarchyFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSourceUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSourceUserStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSearchableField;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLicensedFeature;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLicensedFeatureAvailabilitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMarkdownPathsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceAchievementsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceAddOnEligibleUsersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceAiDomainSettingsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceApprovalPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceAvailableFeaturesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceClusterAgentFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceComplianceFrameworksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceCustomFieldsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceImportSourceUsersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceMilestonesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacePagesDeploymentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacePipelineExecutionPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacePipelineExecutionSchedulePoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacePlanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceProjectSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSavedViewsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceScanExecutionPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceScanResultPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSecurityPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSidebarSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceStatusesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceVulnerabilityManagementPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceWorkItemDescriptionTemplatesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceWorkItemStateCountsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceWorkItemTypesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceWorkItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceWorkItemsWidgetsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacesLinkPathsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNegatedWorkItemFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPagesDeploymentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionSchedulePolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreActionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProgressFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseTagWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementLegacyFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementStatusFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRootStorageStatisticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanExecutionPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanResultPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyRelationType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyTypeLimitsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityReportTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSharedRunnersSetting;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSourceUserSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionHistoryChangeType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionHistorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionsAddOnType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionsUserSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeTrackingTimelogCategorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeframeBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedWorkItemFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVerificationStatusFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityManagementPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWeightWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDescriptionTemplateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemLifecycleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemParentWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemRelativeDateFiltersInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSavedViewTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStateCountsTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusCategoryEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetStatusFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemsSavedViewsSort;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabNamespaceSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{"
            + "\"achievements\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"achievementsPath\":\"x\"" + "," + "\"actualRepositorySizeLimit\":1.5" + ","
            + "\"actualSizeLimit\":1.5" + ","
            + "\"addOnEligibleUsers\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"additionalPurchasedStorageSize\":1.5" + ","
            + "\"aiDomainSettings\":{\"nodes\": [\"x\"], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"aiSettings\":{\"aiCatalogRestrictedToGroupHierarchy\": true}" + ","
            + "\"approvalPolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"availableFeatures\":{\"hasBlockedIssuesFeature\": true}" + "," + "\"avatarUrl\":\"x\"" + ","
            + "\"canPushInitialCommit\":true" + "," + "\"ciCdSettings\":{\"pipelineVariablesDefaultRole\": \"x\"}" + ","
            + "\"complianceFrameworks\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"containsLockedProjects\":true" + "," + "\"crossProjectPipelineAvailable\":true" + ","
            + "\"customFields\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"description\":\"x\"" + "," + "\"descriptionHtml\":\"x\"" + "," + "\"designatedAsCsp\":true" + ","
            + "\"fullName\":\"x\"" + "," + "\"fullPath\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"importSourceUsers\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"lfsEnabled\":true" + "," + "\"licensedFeatureAvailability\":{\"available\": true}" + ","
            + "\"licensedFeatures\":{\"hasBlockedIssuesFeature\": true}" + ","
            + "\"lifecycleTemplates\":[{\"id\": \"x\"}]" + ","
            + "\"lifecycles\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"linkPaths\":{\"autocompleteAwardEmojisPath\": \"x\"}" + ","
            + "\"markdownPaths\":{\"autocompleteSourcesPath\": \"text\"}" + "," + "\"mergeRequestsEnabled\":true" + ","
            + "\"metadata\":{\"groupId\": \"x\"}" + ","
            + "\"milestones\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + "," + "\"namespaceSettings\":{\"stepUpAuthRequiredOauthProvider\": \"x\"}" + ","
            + "\"packageSettings\":{\"auditEventsEnabled\": true}" + ","
            + "\"pagesDeployments\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"path\":\"x\"" + ","
            + "\"pipelineExecutionPolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pipelineExecutionSchedulePolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"plan\":{\"isPaid\": true}" + "," + "\"policyStore\":{\"actions\": [{\"id\": \"x\"}]}" + ","
            + "\"projects\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"remoteDevelopmentClusterAgents\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repositorySizeExcessProjectCount\":1" + "," + "\"requestAccessEnabled\":true" + ","
            + "\"rootNamespace\":{\"achievementsPath\": \"x\"}" + ","
            + "\"rootStorageStatistics\":{\"buildArtifactsSize\": 1.5}" + ","
            + "\"savedViews\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"scanExecutionPolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"scanResultPolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"securityPolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"securityPolicyLimits\":{\"approval\": {\"maxActiveReached\": true}}" + ","
            + "\"securityPolicyProject\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"sharedRunnersSetting\":\"DISABLED_AND_UNOVERRIDABLE\"" + "," + "\"sidebar\":{\"openEpicsCount\": 1}"
            + ","
            + "\"statuses\":{\"nodes\": [{\"category\": \"TRIAGE\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"storageSizeLimit\":1.5" + "," + "\"subscribedSavedViewLimit\":1" + ","
            + "\"subscriptionHistory\":{\"nodes\": [{\"changeType\": \"GITLAB_SUBSCRIPTION_UPDATED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"timelogCategories\":{\"nodes\": [{\"billable\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"totalRepositorySize\":1.5" + "," + "\"totalRepositorySizeExcess\":1.5" + ","
            + "\"userPermissions\":{\"adminIssue\": true}" + "," + "\"visibility\":\"x\"" + ","
            + "\"vulnerabilityManagementPolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"webPath\":\"x\"" + "," + "\"webUrl\":\"x\"" + "," + "\"workItem\":{\"archived\": true}" + ","
            + "\"workItemDescriptionTemplates\":{\"nodes\": [{\"category\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"workItemMoveTargets\":[{\"sourceType\": {\"archived\": true}}]" + ","
            + "\"workItemSettings\":{\"customizableTypeVisibility\": true}" + ","
            + "\"workItemStateCounts\":{\"all\": 1}" + ","
            + "\"workItemTypes\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"workItems\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"workItemsWidgets\":[\"x\"]" + ","
            + "\"workspacesClusterAgents\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitLabNamespaceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.achievements(
                Paging.first(1),
                GitLabNamespaceAchievementsFilterBuilder.builder()
                        .ids(List.of("x"))
                        .build(),
                GitLabAchievementSelector::avatarUrl));
        values.add(selector.achievementsPath());
        values.add(selector.actualRepositorySizeLimit());
        values.add(selector.actualSizeLimit());
        values.add(selector.addOnEligibleUsers(
                GitLabSubscriptionsAddOnType.DUO_CORE,
                List.of("x"),
                Paging.first(1),
                GitLabNamespaceAddOnEligibleUsersFilterBuilder.builder()
                        .sort(GitLabSubscriptionsUserSort.ID_ASC)
                        .search("x")
                        .filterByAssignedSeat("x")
                        .build(),
                GitLabAddOnUserSelector::active));
        values.add(selector.additionalPurchasedStorageSize());
        values.add(selector.aiDomainSettings(
                GitLabAiDomainSettingType.ALLOWED,
                Paging.first(1),
                GitLabNamespaceAiDomainSettingsFilterBuilder.builder()
                        .search("x")
                        .build()));
        values.add(selector.aiSettings(GitLabAiNamespaceSettingsSelector::aiCatalogRestrictedToGroupHierarchy));
        values.add(selector.approvalPolicies(
                Paging.first(1),
                GitLabNamespaceApprovalPoliciesFilterBuilder.builder()
                        .relationship(GitLabSecurityPolicyRelationType.DIRECT)
                        .includeUnscoped(true)
                        .deduplicatePolicies(true)
                        .build(),
                GitLabApprovalPolicySelector::csp));
        values.add(selector.availableFeatures(GitLabNamespaceAvailableFeaturesSelector::hasBlockedIssuesFeature));
        values.add(selector.avatarUrl());
        values.add(selector.canPushInitialCommit());
        values.add(selector.ciCdSettings(GitLabCiCdSettingsSelector::pipelineVariablesDefaultRole));
        values.add(selector.complianceFrameworks(
                Paging.first(1),
                GitLabNamespaceComplianceFrameworksFilterBuilder.builder()
                        .id("x")
                        .search("x")
                        .sort(GitLabComplianceFrameworkSort.NAME_ASC)
                        .ids(List.of("x"))
                        .build(),
                GitLabComplianceFrameworkSelector::color));
        values.add(selector.containsLockedProjects());
        values.add(selector.crossProjectPipelineAvailable());
        values.add(selector.customFields(
                Paging.first(1),
                GitLabNamespaceCustomFieldsFilterBuilder.builder()
                        .active(true)
                        .fieldType(GitLabCustomFieldType.SINGLE_SELECT)
                        .search("x")
                        .workItemTypeId("x")
                        .build(),
                GitLabCustomFieldSelector::active));
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.designatedAsCsp());
        values.add(selector.fullName());
        values.add(selector.fullPath());
        values.add(selector.id());
        values.add(selector.importSourceUsers(
                Paging.first(1),
                GitLabNamespaceImportSourceUsersFilterBuilder.builder()
                        .statuses(List.of(GitLabImportSourceUserStatus.PENDING_REASSIGNMENT))
                        .search("x")
                        .sort(GitLabSourceUserSort.STATUS_ASC)
                        .build(),
                GitLabImportSourceUserSelector::createdAt));
        values.add(selector.lfsEnabled());
        values.add(selector.licensedFeatureAvailability(
                GitLabLicensedFeature.AUDIT_EVENTS, GitLabLicensedFeatureAvailabilitySelector::available));
        values.add(selector.licensedFeatures(GitLabNamespaceAvailableFeaturesSelector::hasBlockedIssuesFeature));
        values.add(selector.lifecycleTemplates(GitLabWorkItemLifecycleSelector::id));
        values.add(selector.lifecycles(Paging.first(1), GitLabWorkItemLifecycleSelector::id));
        values.add(selector.linkPaths(GitLabNamespacesLinkPathsSelector::autocompleteAwardEmojisPath));
        values.add(selector.markdownPaths(GitLabMarkdownPathsSelector::autocompleteSourcesPath));
        values.add(selector.mergeRequestsEnabled());
        values.add(selector.metadata(GitLabNamespaceMetadataSelector::groupId));
        values.add(selector.milestones(
                Paging.first(1),
                GitLabNamespaceMilestonesFilterBuilder.builder()
                        .timeframe(GitLabTimeframeBuilder.builder()
                                .start(LocalDate.of(2024, 5, 1))
                                .end(LocalDate.of(2024, 5, 1))
                                .build())
                        .ids(List.of("x"))
                        .state(GitLabMilestoneStateEnum.ACTIVE)
                        .title("x")
                        .searchTitle("x")
                        .containingDate(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .sort(GitLabMilestoneSort.DUE_DATE_ASC)
                        .includeAncestors(true)
                        .includeDescendants(true)
                        .build(),
                GitLabMilestoneSelector::createdAt));
        values.add(selector.name());
        values.add(selector.namespaceSettings(GitLabNamespaceSettingsSelector::stepUpAuthRequiredOauthProvider));
        values.add(selector.packageSettings(GitLabPackageSettingsSelector::auditEventsEnabled));
        values.add(selector.pagesDeployments(
                Paging.first(1),
                GitLabNamespacePagesDeploymentsFilterBuilder.builder()
                        .active(true)
                        .sort(GitLabSort.UPDATED_DESC)
                        .versioned(true)
                        .build(),
                GitLabPagesDeploymentSelector::active));
        values.add(selector.path());
        values.add(selector.pipelineExecutionPolicies(
                Paging.first(1),
                GitLabNamespacePipelineExecutionPoliciesFilterBuilder.builder()
                        .relationship(GitLabSecurityPolicyRelationType.DIRECT)
                        .includeUnscoped(true)
                        .deduplicatePolicies(true)
                        .build(),
                GitLabPipelineExecutionPolicySelector::csp));
        values.add(selector.pipelineExecutionSchedulePolicies(
                Paging.first(1),
                GitLabNamespacePipelineExecutionSchedulePoliciesFilterBuilder.builder()
                        .relationship(GitLabSecurityPolicyRelationType.DIRECT)
                        .includeUnscoped(true)
                        .deduplicatePolicies(true)
                        .build(),
                GitLabPipelineExecutionSchedulePolicySelector::csp));
        values.add(selector.plan(GitLabNamespacePlanSelector::isPaid));
        values.add(selector.policyStore(child -> child.actions(GitLabPolicyStoreActionSelector::id)));
        values.add(selector.projects(
                Paging.first(1),
                GitLabNamespaceProjectsFilterBuilder.builder()
                        .includeSubgroups(true)
                        .includeSiblingProjects(true)
                        .includeArchived(true)
                        .notAimedForDeletion(true)
                        .search("x")
                        .sort(GitLabNamespaceProjectSort.SIMILARITY)
                        .ids(List.of("x"))
                        .withIssuesEnabled(true)
                        .withMergeRequestsEnabled(true)
                        .withNamespaceDomainPages(true)
                        .archivedOnly(true)
                        .complianceFrameworkFilters(GitLabComplianceFrameworkFiltersBuilder.builder()
                                .build())
                        .hasCodeCoverage(true)
                        .hasVulnerabilities(true)
                        .sbomComponentId("x")
                        .build(),
                GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.remoteDevelopmentClusterAgents(
                GitLabNamespaceClusterAgentFilter.AVAILABLE, Paging.first(1), GitLabClusterAgentSelector::createdAt));
        values.add(selector.repositorySizeExcessProjectCount());
        values.add(selector.requestAccessEnabled());
        values.add(selector.rootNamespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.rootStorageStatistics(GitLabRootStorageStatisticsSelector::buildArtifactsSize));
        values.add(selector.savedViews(
                Paging.first(1),
                GitLabNamespaceSavedViewsFilterBuilder.builder()
                        .id("x")
                        .search("x")
                        .subscribedOnly(true)
                        .sort(GitLabWorkItemsSavedViewsSort.RELATIVE_POSITION)
                        .build(),
                GitLabWorkItemSavedViewTypeSelector::description));
        values.add(selector.scanExecutionPolicies(
                Paging.first(1),
                GitLabNamespaceScanExecutionPoliciesFilterBuilder.builder()
                        .actionScanTypes(List.of(GitLabSecurityReportTypeEnum.SAST))
                        .relationship(GitLabSecurityPolicyRelationType.DIRECT)
                        .includeUnscoped(true)
                        .deduplicatePolicies(true)
                        .build(),
                GitLabScanExecutionPolicySelector::csp));
        values.add(selector.scanResultPolicies(
                Paging.first(1),
                GitLabNamespaceScanResultPoliciesFilterBuilder.builder()
                        .relationship(GitLabSecurityPolicyRelationType.DIRECT)
                        .includeUnscoped(true)
                        .deduplicatePolicies(true)
                        .build(),
                GitLabScanResultPolicySelector::csp));
        values.add(selector.securityPolicies(
                Paging.first(1),
                GitLabNamespaceSecurityPoliciesFilterBuilder.builder()
                        .relationship(GitLabSecurityPolicyRelationType.DIRECT)
                        .includeUnscoped(true)
                        .type(GitLabPolicyType.APPROVAL_POLICY)
                        .enabled(true)
                        .build(),
                GitLabSecurityPolicyTypeSelector::csp));
        values.add(selector.securityPolicyLimits(
                child -> child.approval(GitLabSecurityPolicyTypeLimitsSelector::maxActiveReached)));
        values.add(selector.securityPolicyProject(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.sharedRunnersSetting());
        values.add(selector.sidebar(GitLabNamespaceSidebarSelector::openEpicsCount));
        values.add(selector.statuses(
                Paging.first(1),
                GitLabNamespaceStatusesFilterBuilder.builder().ids(List.of("x")).build(),
                GitLabWorkItemStatusSelector::category));
        values.add(selector.storageSizeLimit());
        values.add(selector.subscribedSavedViewLimit());
        values.add(selector.subscriptionHistory(Paging.first(1), GitLabSubscriptionHistorySelector::changeType));
        values.add(selector.timelogCategories(Paging.first(1), GitLabTimeTrackingTimelogCategorySelector::billable));
        values.add(selector.totalRepositorySize());
        values.add(selector.totalRepositorySizeExcess());
        values.add(selector.userPermissions(GitLabNamespacePermissionsSelector::adminIssue));
        values.add(selector.visibility());
        values.add(selector.vulnerabilityManagementPolicies(
                Paging.first(1),
                GitLabNamespaceVulnerabilityManagementPoliciesFilterBuilder.builder()
                        .relationship(GitLabSecurityPolicyRelationType.DIRECT)
                        .includeUnscoped(true)
                        .deduplicatePolicies(true)
                        .build(),
                GitLabVulnerabilityManagementPolicySelector::csp));
        values.add(selector.webPath());
        values.add(selector.webUrl());
        values.add(selector.workItem("x", GitLabWorkItemSelector::archived));
        values.add(selector.workItemDescriptionTemplates(
                Paging.first(1),
                GitLabNamespaceWorkItemDescriptionTemplatesFilterBuilder.builder()
                        .name("x")
                        .search("x")
                        .nameSearch("x")
                        .build(),
                GitLabWorkItemDescriptionTemplateSelector::category));
        values.add(selector.workItemMoveTargets(
                "x", List.of("x"), child -> child.sourceType(GitLabWorkItemTypeSelector::archived)));
        values.add(selector.workItemSettings(GitLabWorkItemSettingsSelector::customizableTypeVisibility));
        values.add(selector.workItemStateCounts(
                GitLabNamespaceWorkItemStateCountsFilterBuilder.builder()
                        .search("x")
                        .in(List.of(GitLabIssuableSearchableField.TITLE))
                        .ids(List.of("x"))
                        .authorUsername("x")
                        .confidential(true)
                        .assigneeUsernames(List.of("x"))
                        .assigneeWildcardId(GitLabAssigneeWildcardId.NONE)
                        .labelName(List.of("x"))
                        .milestoneTitle(List.of("x"))
                        .milestoneWildcardId(GitLabMilestoneWildcardId.NONE)
                        .myReactionEmoji("x")
                        .iids(List.of("x"))
                        .state(GitLabIssuableState.OPENED)
                        .types(List.of(GitLabIssueType.ISSUE))
                        .workItemTypeIds(List.of("x"))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .dueBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .dueAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .closedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .closedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .relativeDateFilters(GitLabWorkItemRelativeDateFiltersInputBuilder.builder()
                                .build())
                        .subscribed(GitLabSubscriptionStatus.EXPLICITLY_SUBSCRIBED)
                        .not(GitLabNegatedWorkItemFilterInputBuilder.builder().build())
                        .or(GitLabUnionedWorkItemFilterInputBuilder.builder().build())
                        .hierarchyFilters(
                                GitLabHierarchyFilterInputBuilder.builder().build())
                        .parentIds(List.of("x"))
                        .parentWildcardId(GitLabWorkItemParentWildcardId.NONE)
                        .includeDescendantWorkItems(true)
                        .releaseTag(List.of("x"))
                        .releaseTagWildcardId(GitLabReleaseTagWildcardId.NONE)
                        .crmContactId("x")
                        .crmOrganizationId("x")
                        .iid("x")
                        .sort(GitLabWorkItemSort.CLOSED_AT_ASC)
                        .verificationStatusWidget(GitLabVerificationStatusFilterInputBuilder.builder()
                                .verificationStatus(GitLabRequirementStatusFilter.MISSING)
                                .build())
                        .progressWidget(
                                GitLabProgressFilterInputBuilder.builder().build())
                        .requirementLegacyWidget(GitLabRequirementLegacyFilterInputBuilder.builder()
                                .legacyIids(List.of("x"))
                                .build())
                        .healthStatusFilter(GitLabHealthStatusFilter.NONE)
                        .weight("x")
                        .weightWildcardId(GitLabWeightWildcardId.NONE)
                        .customField(List.of(GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder()
                                .build()))
                        .status(GitLabWorkItemWidgetStatusFilterInputBuilder.builder()
                                .build())
                        .iterationId(List.of("x"))
                        .iterationWildcardId(GitLabIterationWildcardId.NONE)
                        .iterationCadenceId(List.of("x"))
                        .includeAncestors(true)
                        .includeDescendants(true)
                        .excludeProjects(true)
                        .excludeGroupWorkItems(true)
                        .includeArchived(true)
                        .timeframe(GitLabTimeframeBuilder.builder()
                                .start(LocalDate.of(2024, 5, 1))
                                .end(LocalDate.of(2024, 5, 1))
                                .build())
                        .build(),
                GitLabWorkItemStateCountsTypeSelector::all));
        values.add(selector.workItemTypes(
                Paging.first(1),
                GitLabNamespaceWorkItemTypesFilterBuilder.builder()
                        .name(GitLabIssueType.ISSUE)
                        .onlyAvailable(true)
                        .build(),
                GitLabWorkItemTypeSelector::archived));
        values.add(selector.workItems(
                Paging.first(1),
                GitLabNamespaceWorkItemsFilterBuilder.builder()
                        .search("x")
                        .in(List.of(GitLabIssuableSearchableField.TITLE))
                        .ids(List.of("x"))
                        .authorUsername("x")
                        .confidential(true)
                        .assigneeUsernames(List.of("x"))
                        .assigneeWildcardId(GitLabAssigneeWildcardId.NONE)
                        .labelName(List.of("x"))
                        .milestoneTitle(List.of("x"))
                        .milestoneWildcardId(GitLabMilestoneWildcardId.NONE)
                        .myReactionEmoji("x")
                        .iids(List.of("x"))
                        .state(GitLabIssuableState.OPENED)
                        .types(List.of(GitLabIssueType.ISSUE))
                        .workItemTypeIds(List.of("x"))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .dueBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .dueAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .closedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .closedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .relativeDateFilters(GitLabWorkItemRelativeDateFiltersInputBuilder.builder()
                                .build())
                        .subscribed(GitLabSubscriptionStatus.EXPLICITLY_SUBSCRIBED)
                        .not(GitLabNegatedWorkItemFilterInputBuilder.builder().build())
                        .or(GitLabUnionedWorkItemFilterInputBuilder.builder().build())
                        .hierarchyFilters(
                                GitLabHierarchyFilterInputBuilder.builder().build())
                        .parentIds(List.of("x"))
                        .parentWildcardId(GitLabWorkItemParentWildcardId.NONE)
                        .includeDescendantWorkItems(true)
                        .releaseTag(List.of("x"))
                        .releaseTagWildcardId(GitLabReleaseTagWildcardId.NONE)
                        .crmContactId("x")
                        .crmOrganizationId("x")
                        .iid("x")
                        .sort(GitLabWorkItemSort.CLOSED_AT_ASC)
                        .verificationStatusWidget(GitLabVerificationStatusFilterInputBuilder.builder()
                                .verificationStatus(GitLabRequirementStatusFilter.MISSING)
                                .build())
                        .progressWidget(
                                GitLabProgressFilterInputBuilder.builder().build())
                        .requirementLegacyWidget(GitLabRequirementLegacyFilterInputBuilder.builder()
                                .legacyIids(List.of("x"))
                                .build())
                        .healthStatusFilter(GitLabHealthStatusFilter.NONE)
                        .weight("x")
                        .weightWildcardId(GitLabWeightWildcardId.NONE)
                        .customField(List.of(GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder()
                                .build()))
                        .status(GitLabWorkItemWidgetStatusFilterInputBuilder.builder()
                                .build())
                        .iterationId(List.of("x"))
                        .iterationWildcardId(GitLabIterationWildcardId.NONE)
                        .iterationCadenceId(List.of("x"))
                        .includeAncestors(true)
                        .includeDescendants(true)
                        .excludeProjects(true)
                        .excludeGroupWorkItems(true)
                        .includeArchived(true)
                        .timeframe(GitLabTimeframeBuilder.builder()
                                .start(LocalDate.of(2024, 5, 1))
                                .end(LocalDate.of(2024, 5, 1))
                                .build())
                        .build(),
                GitLabWorkItemSelector::archived));
        values.add(selector.workItemsWidgets(
                List.of("x"),
                GitLabNamespaceWorkItemsWidgetsFilterBuilder.builder()
                        .union(true)
                        .build()));
        values.add(selector.workspacesClusterAgents(
                GitLabNamespaceClusterAgentFilter.AVAILABLE, Paging.first(1), GitLabClusterAgentSelector::createdAt));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabNamespaceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.achievements(Paging.first(1), GitLabAchievementSelector::avatarUrl));
        values.add(selector.addOnEligibleUsers(
                GitLabSubscriptionsAddOnType.DUO_CORE, List.of("x"), Paging.first(1), GitLabAddOnUserSelector::active));
        values.add(selector.aiDomainSettings(GitLabAiDomainSettingType.ALLOWED, Paging.first(1)));
        values.add(selector.approvalPolicies(Paging.first(1), GitLabApprovalPolicySelector::csp));
        values.add(selector.complianceFrameworks(Paging.first(1), GitLabComplianceFrameworkSelector::color));
        values.add(selector.customFields(Paging.first(1), GitLabCustomFieldSelector::active));
        values.add(selector.importSourceUsers(Paging.first(1), GitLabImportSourceUserSelector::createdAt));
        values.add(selector.milestones(Paging.first(1), GitLabMilestoneSelector::createdAt));
        values.add(selector.pagesDeployments(Paging.first(1), GitLabPagesDeploymentSelector::active));
        values.add(selector.pipelineExecutionPolicies(Paging.first(1), GitLabPipelineExecutionPolicySelector::csp));
        values.add(selector.pipelineExecutionSchedulePolicies(
                Paging.first(1), GitLabPipelineExecutionSchedulePolicySelector::csp));
        values.add(selector.projects(Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.savedViews(Paging.first(1), GitLabWorkItemSavedViewTypeSelector::description));
        values.add(selector.scanExecutionPolicies(Paging.first(1), GitLabScanExecutionPolicySelector::csp));
        values.add(selector.scanResultPolicies(Paging.first(1), GitLabScanResultPolicySelector::csp));
        values.add(selector.securityPolicies(Paging.first(1), GitLabSecurityPolicyTypeSelector::csp));
        values.add(selector.statuses(Paging.first(1), GitLabWorkItemStatusSelector::category));
        values.add(selector.vulnerabilityManagementPolicies(
                Paging.first(1), GitLabVulnerabilityManagementPolicySelector::csp));
        values.add(selector.workItemDescriptionTemplates(
                Paging.first(1), GitLabWorkItemDescriptionTemplateSelector::category));
        values.add(selector.workItemStateCounts(GitLabWorkItemStateCountsTypeSelector::all));
        values.add(selector.workItemTypes(Paging.first(1), GitLabWorkItemTypeSelector::archived));
        values.add(selector.workItems(Paging.first(1), GitLabWorkItemSelector::archived));
        values.add(selector.workItemsWidgets(List.of("x")));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabNamespaceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabNamespaceSelectorImpl::new, GitLabNamespaceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        1.5,
                        1.5,
                        new Connection<>(List.of(true), false, null),
                        1.5,
                        new Connection<>(List.of("x"), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        true,
                        "x",
                        true,
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        true,
                        true,
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        true,
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        true,
                        true,
                        List.of("x"),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        GitLabJson.of("text"),
                        true,
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        true,
                        new Connection<>(List.of(true), false, null),
                        "x",
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        true,
                        List.of("x"),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        true,
                        "x",
                        1.5,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        true,
                        1.5,
                        GitLabSharedRunnersSetting.DISABLED_AND_UNOVERRIDABLE,
                        1,
                        new Connection<>(List.of(GitLabWorkItemStatusCategoryEnum.TRIAGE), false, null),
                        1.5,
                        1,
                        new Connection<>(
                                List.of(GitLabSubscriptionHistoryChangeType.GITLAB_SUBSCRIPTION_UPDATED), false, null),
                        new Connection<>(List.of(true), false, null),
                        1.5,
                        1.5,
                        true,
                        "x",
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        true,
                        new Connection<>(List.of("x"), false, null),
                        List.of(true),
                        true,
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        List.of("x"),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabNamespaceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabNamespaceSelectorImpl::new, GitLabNamespaceSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitLabWorkItemStatusCategoryEnum.TRIAGE), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        List.of("x"));
    }
}
