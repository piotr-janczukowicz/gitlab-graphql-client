package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabQuerySelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R abuseReport(String id, Function<GitLabAbuseReportSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> accessTokenPermissions(
            Function<GitLabAccessTokenPermissionSelector, R> selection);

    <R extends @Nullable Object> List<R> addOnPurchases(
            GitLabQueryAddOnPurchasesFilter filter, Function<GitLabAddOnPurchaseSelector, R> selection);

    <R extends @Nullable Object> List<R> addOnPurchases(Function<GitLabAddOnPurchaseSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> adminDuoAvailabilityNamespaces(
            Paging paging,
            GitLabQueryAdminDuoAvailabilityNamespacesFilter filter,
            Function<GitLabAdminDuoAvailabilityNamespaceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> adminDuoAvailabilityNamespaces(
            Paging paging, Function<GitLabAdminDuoAvailabilityNamespaceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> adminGroups(
            Paging paging, GitLabQueryAdminGroupsFilter filter, Function<GitLabGroupInterfaceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> adminGroups(
            Paging paging, Function<GitLabGroupInterfaceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R adminMemberRole(
            GitLabQueryAdminMemberRoleFilter filter, Function<GitLabAdminMemberRoleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R adminMemberRole(Function<GitLabAdminMemberRoleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> adminMemberRolePermissions(
            Paging paging, Function<GitLabCustomizableAdminPermissionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> adminMemberRoles(
            Paging paging,
            GitLabQueryAdminMemberRolesFilter filter,
            Function<GitLabAdminMemberRoleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> adminMemberRoles(
            Paging paging, Function<GitLabAdminMemberRoleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> adminProjects(
            Paging paging,
            GitLabQueryAdminProjectsFilter filter,
            Function<GitLabProjectInterfaceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> adminProjects(
            Paging paging, Function<GitLabProjectInterfaceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String aiCatalogAgentFlowConfig(String agentVersionId, GitLabAiCatalogFlowConfigType flowConfigType);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiCatalogBuiltInTools(
            Paging paging, Function<GitLabAiCatalogBuiltInToolSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiCatalogConfiguredItems(
            Paging paging,
            GitLabQueryAiCatalogConfiguredItemsFilter filter,
            Function<GitLabAiCatalogItemConsumerSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiCatalogConfiguredItems(
            Paging paging, Function<GitLabAiCatalogItemConsumerSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiCatalogCustomAndFoundationalItems(
            Paging paging,
            GitLabQueryAiCatalogCustomAndFoundationalItemsFilter filter,
            Function<GitLabAiCatalogCustomAndFoundationalItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiCatalogCustomAndFoundationalItems(
            Paging paging, Function<GitLabAiCatalogCustomAndFoundationalItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogItem(
            String id, GitLabQueryAiCatalogItemFilter filter, Function<GitLabAiCatalogItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogItem(
            String id, Function<GitLabAiCatalogItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogItemConsumer(
            String id, Function<GitLabAiCatalogItemConsumerSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiCatalogItemVersions(
            Paging paging,
            GitLabQueryAiCatalogItemVersionsFilter filter,
            Function<GitLabAiCatalogItemVersionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiCatalogItemVersions(
            Paging paging, Function<GitLabAiCatalogItemVersionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiCatalogItems(
            Paging paging, GitLabQueryAiCatalogItemsFilter filter, Function<GitLabAiCatalogItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiCatalogItems(
            Paging paging, Function<GitLabAiCatalogItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogMcpServer(
            String id, Function<GitLabAiCatalogMcpServerSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiCatalogMcpServers(
            Paging paging, Function<GitLabAiCatalogMcpServerSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiCatalogMcpTools(
            Paging paging, Function<GitLabAiCatalogMcpToolSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiChatAvailableModels(
            GitLabQueryAiChatAvailableModelsFilter filter, Function<GitLabAvailableModelsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiChatAvailableModels(
            Function<GitLabAvailableModelsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R aiChatContextPresets(
            GitLabQueryAiChatContextPresetsFilter filter, Function<GitLabContextPresetSelector, R> selection);

    <R extends @Nullable Object> @Nullable R aiChatContextPresets(Function<GitLabContextPresetSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiChatIncludedProjects(
            Paging paging,
            GitLabQueryAiChatIncludedProjectsFilter filter,
            Function<GitLabProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiChatIncludedProjects(
            Paging paging, Function<GitLabProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiConversationThreads(
            Paging paging,
            GitLabQueryAiConversationThreadsFilter filter,
            Function<GitLabAiConversationsThreadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiConversationThreads(
            Paging paging, Function<GitLabAiConversationsThreadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    Connection<String> aiDomainSettings(
            GitLabAiDomainSettingType domainSettingType, Paging paging, GitLabQueryAiDomainSettingsFilter filter);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    Connection<String> aiDomainSettings(GitLabAiDomainSettingType domainSettingType, Paging paging);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiFeatureSettings(
            Paging paging,
            GitLabQueryAiFeatureSettingsFilter filter,
            Function<GitLabAiFeatureSettingSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiFeatureSettings(
            Paging paging, Function<GitLabAiFeatureSettingSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiFlowsMetadata(
            GitLabQueryAiFlowsMetadataFilter filter, Function<GitLabAiFlowsMetadataSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiFlowsMetadata(Function<GitLabAiFlowsMetadataSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiFoundationalChatAgent(
            String reference, Function<GitLabAiFoundationalChatAgentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiFoundationalChatAgents(
            Paging paging,
            GitLabQueryAiFoundationalChatAgentsFilter filter,
            Function<GitLabAiFoundationalChatAgentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiFoundationalChatAgents(
            Paging paging, Function<GitLabAiFoundationalChatAgentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiMessages(
            Paging paging, GitLabQueryAiMessagesFilter filter, Function<GitLabAiMessageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiMessages(
            Paging paging, Function<GitLabAiMessageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiModelBoundary(
            GitLabQueryAiModelBoundaryFilter filter, Function<GitLabAiModelBoundarySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiModelBoundary(Function<GitLabAiModelBoundarySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiModelSelectionNamespaceSettings(
            String groupId,
            Paging paging,
            Function<GitLabAiModelSelectionNamespaceFeatureSettingSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiSelfHostedModels(
            Paging paging,
            GitLabQueryAiSelfHostedModelsFilter filter,
            Function<GitLabAiSelfHostedModelSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiSelfHostedModels(
            Paging paging, Function<GitLabAiSelfHostedModelSelector, R> selection);

    <R extends @Nullable Object> List<R> aiSlashCommands(String url, Function<GitLabSlashCommandSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiToolRules(
            String fullPath,
            Paging paging,
            GitLabQueryAiToolRulesFilter filter,
            Function<GitLabAiToolRuleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiToolRules(
            String fullPath, Paging paging, Function<GitLabAiToolRuleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiUsageData(Function<GitLabAiInstanceUsageDataSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> artifactCentralRoleAssignments(
            Paging paging,
            GitLabQueryArtifactCentralRoleAssignmentsFilter filter,
            Function<GitLabArtifactCentralRoleAssignmentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> artifactCentralRoleAssignments(
            Paging paging, Function<GitLabArtifactCentralRoleAssignmentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralRoleGroupImportPreview(
            String groupId,
            List<String> resourceIds,
            GitLabQueryArtifactCentralRoleGroupImportPreviewFilter filter,
            Function<GitLabArtifactCentralRoleGroupImportPreviewSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralRoleGroupImportPreview(
            String groupId,
            List<String> resourceIds,
            Function<GitLabArtifactCentralRoleGroupImportPreviewSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> artifactRegistryRoleAssignments(
            Paging paging,
            GitLabQueryArtifactRegistryRoleAssignmentsFilter filter,
            Function<GitLabArtifactCentralRoleAssignmentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> artifactRegistryRoleAssignments(
            Paging paging, Function<GitLabArtifactCentralRoleAssignmentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> auditEventDefinitions(
            Paging paging, Function<GitLabAuditEventDefinitionSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> Connection<R> auditEventsInstanceAmazonS3Configurations(
            Paging paging, Function<GitLabInstanceAmazonS3ConfigurationTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> auditEventsInstanceStreamingDestinations(
            Paging paging, Function<GitLabInstanceAuditEventStreamingDestinationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R blobSearch(
            String search, GitLabQueryBlobSearchFilter filter, Function<GitLabBlobSearchSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R blobSearch(String search, Function<GitLabBlobSearchSelector, R> selection);

    <R extends @Nullable Object> @Nullable R boardList(
            String id, GitLabQueryBoardListFilter filter, Function<GitLabBoardListSelector, R> selection);

    <R extends @Nullable Object> @Nullable R boardList(String id, Function<GitLabBoardListSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ciApplicationSettings(
            Function<GitLabCiApplicationSettingsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ciCatalogBundledResource(
            String serverFqdn, String fullPath, Function<GitLabCiCatalogBundledResourceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> ciCatalogBundledResources(
            Paging paging,
            GitLabQueryCiCatalogBundledResourcesFilter filter,
            Function<GitLabCiCatalogBundledResourceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> ciCatalogBundledResources(
            Paging paging, Function<GitLabCiCatalogBundledResourceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ciCatalogResource(
            GitLabQueryCiCatalogResourceFilter filter, Function<GitLabCiCatalogResourceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ciCatalogResource(Function<GitLabCiCatalogResourceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> ciCatalogResources(
            Paging paging,
            GitLabQueryCiCatalogResourcesFilter filter,
            Function<GitLabCiCatalogResourceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> ciCatalogResources(
            Paging paging, Function<GitLabCiCatalogResourceSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.1")
    <R extends @Nullable Object> @Nullable R ciConfig(
            String projectPath,
            String content,
            GitLabQueryCiConfigFilter filter,
            Function<GitLabCiConfigSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.1")
    <R extends @Nullable Object> @Nullable R ciConfig(
            String projectPath, String content, Function<GitLabCiConfigSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ciDedicatedHostedRunnerFilters(
            Function<GitLabCiDedicatedHostedRunnerFiltersSelector, R> selection);

    <R extends @Nullable Object> Connection<R> ciDedicatedHostedRunnerUsage(
            Paging paging,
            GitLabQueryCiDedicatedHostedRunnerUsageFilter filter,
            Function<GitLabCiDedicatedHostedRunnerUsageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> ciDedicatedHostedRunnerUsage(
            Paging paging, Function<GitLabCiDedicatedHostedRunnerUsageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> ciMinutesProjectMonthlyUsage(
            Paging paging,
            GitLabQueryCiMinutesProjectMonthlyUsageFilter filter,
            Function<GitLabCiMinutesProjectMonthlyUsageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> ciMinutesProjectMonthlyUsage(
            Paging paging, Function<GitLabCiMinutesProjectMonthlyUsageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> ciMinutesUsage(
            Paging paging,
            GitLabQueryCiMinutesUsageFilter filter,
            Function<GitLabCiMinutesNamespaceMonthlyUsageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> ciMinutesUsage(
            Paging paging, Function<GitLabCiMinutesNamespaceMonthlyUsageSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ciPipelineStage(String id, Function<GitLabCiStageSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ciQueueingHistory(
            GitLabQueryCiQueueingHistoryFilter filter, Function<GitLabQueueingDelayHistorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R ciQueueingHistory(
            Function<GitLabQueueingDelayHistorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> ciVariables(
            Paging paging,
            GitLabQueryCiVariablesFilter filter,
            Function<GitLabCiInstanceVariableSelector, R> selection);

    <R extends @Nullable Object> Connection<R> ciVariables(
            Paging paging, Function<GitLabCiInstanceVariableSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cloudConnectorStatus(
            Function<GitLabCloudConnectorStatusSelector, R> selection);

    <R extends @Nullable Object> List<R> complianceFrameworkTemplates(
            GitLabQueryComplianceFrameworkTemplatesFilter filter,
            Function<GitLabComplianceFrameworkTemplateSelector, R> selection);

    <R extends @Nullable Object> List<R> complianceFrameworkTemplates(
            Function<GitLabComplianceFrameworkTemplateSelector, R> selection);

    <R extends @Nullable Object> @Nullable R complianceRequirementControls(
            Function<GitLabComplianceRequirementControlSelector, R> selection);

    <R extends @Nullable Object> @Nullable R containerRepository(
            String id, Function<GitLabContainerRepositoryDetailsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R currentLicense(Function<GitLabCurrentLicenseSelector, R> selection);

    <R extends @Nullable Object> @Nullable R currentUser(Function<GitLabCurrentUserSelector, R> selection);

    <R extends @Nullable Object> @Nullable R customDashboard(
            String id, Function<GitLabCustomDashboardSelector, R> selection);

    <R extends @Nullable Object> Connection<R> customDashboards(
            Paging paging,
            GitLabQueryCustomDashboardsFilter filter,
            Function<GitLabCustomDashboardInterfaceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> customDashboards(
            Paging paging, Function<GitLabCustomDashboardInterfaceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R customField(String id, Function<GitLabCustomFieldSelector, R> selection);

    <R extends @Nullable Object> @Nullable R customSystemDashboard(
            String slug, Function<GitLabCustomSystemDashboardSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dependency(String id, Function<GitLabDependencySelector, R> selection);

    <R extends @Nullable Object> R designManagement(Function<GitLabDesignManagementSelector, R> selection);

    <R extends @Nullable Object> Connection<R> devopsAdoptionEnabledNamespaces(
            Paging paging,
            GitLabQueryDevopsAdoptionEnabledNamespacesFilter filter,
            Function<GitLabDevopsAdoptionEnabledNamespaceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> devopsAdoptionEnabledNamespaces(
            Paging paging, Function<GitLabDevopsAdoptionEnabledNamespaceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabAiDuoChatUnavailableReason duoChatUnavailableReason(GitLabQueryDuoChatUnavailableReasonFilter filter);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabAiDuoChatUnavailableReason duoChatUnavailableReason();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> duoDefaultNamespaceCandidates(
            Paging paging, Function<GitLabNamespaceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R duoSettings(Function<GitLabDuoSettingsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> duoWorkflowBranches(
            String workflowId, String threadTs, Function<GitLabDuoWorkflowBranchSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> duoWorkflowEvents(
            String workflowId, Paging paging, Function<GitLabDuoWorkflowEventSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> duoWorkflowRecentSessionProjects(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> duoWorkflowWorkflows(
            Paging paging,
            GitLabQueryDuoWorkflowWorkflowsFilter filter,
            Function<GitLabDuoWorkflowSelector, R> selection);

    <R extends @Nullable Object> Connection<R> duoWorkflowWorkflows(
            Paging paging, Function<GitLabDuoWorkflowSelector, R> selection);

    String echo(String text);

    <R extends @Nullable Object> @Nullable R epicBoardList(
            String id, GitLabQueryEpicBoardListFilter filter, Function<GitLabEpicListSelector, R> selection);

    <R extends @Nullable Object> @Nullable R epicBoardList(String id, Function<GitLabEpicListSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.4")
    boolean featureFlagEnabled(String name);

    <R extends @Nullable Object> List<R> frecentGroups(
            GitLabQueryFrecentGroupsFilter filter, Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> List<R> frecentGroups(Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> List<R> frecentProjects(Function<GitLabProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R functionalVerificationStatus(
            GitLabFunctionalVerificationCheckType checkType,
            Function<GitLabFunctionalVerificationStatusSelector, R> selection);

    <R extends @Nullable Object> @Nullable R geoNode(
            GitLabQueryGeoNodeFilter filter, Function<GitLabGeoNodeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R geoNode(Function<GitLabGeoNodeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean gitlabCreditsAvailable(GitLabQueryGitlabCreditsAvailableFilter filter);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean gitlabCreditsAvailable();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabAiCreditsDenialReason gitlabCreditsUnavailableReason(GitLabQueryGitlabCreditsUnavailableReasonFilter filter);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabAiCreditsDenialReason gitlabCreditsUnavailableReason();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R gitlabIntelligenceConfig(
            Function<GitLabIntelligenceConfigSelector, R> selection);

    @Nullable Boolean gitpodEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R googleCloudArtifactRegistryRepositoryArtifact(
            String googleCloudProjectId,
            String location,
            String repository,
            String image,
            String projectPath,
            Function<GitLabGoogleCloudArtifactRegistryArtifactDetailsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R group(String fullPath, Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> @Nullable R groupSecret(
            String groupPath, String name, Function<GitLabGroupSecretSelector, R> selection);

    <R extends @Nullable Object> Connection<R> groupSecrets(
            String groupPath, Paging paging, Function<GitLabGroupSecretSelector, R> selection);

    @Nullable Integer groupSecretsCount(String groupPath);

    <R extends @Nullable Object> @Nullable R groupSecretsManager(
            String groupPath, Function<GitLabGroupSecretsManagerSelector, R> selection);

    <R extends @Nullable Object> Connection<R> groupSecretsNeedingRotation(
            String groupPath, Paging paging, Function<GitLabGroupSecretSelector, R> selection);

    <R extends @Nullable Object> Connection<R> groupSecretsPermissions(
            String groupPath, Paging paging, Function<GitLabGroupSecretsPermissionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> groups(
            Paging paging, GitLabQueryGroupsFilter filter, Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> groups(Paging paging, Function<GitLabGroupSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> Connection<R> instanceExternalAuditEventDestinations(
            Paging paging, Function<GitLabInstanceExternalAuditEventDestinationSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> Connection<R> instanceGoogleCloudLoggingConfigurations(
            Paging paging, Function<GitLabInstanceGoogleCloudLoggingConfigurationTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R instanceSecretsManagerEnrollment(
            Function<GitLabSecretsManagerInstanceEnrollmentSelector, R> selection);

    <R extends @Nullable Object> @Nullable R instanceSecurityDashboard(
            Function<GitLabInstanceSecurityDashboardSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> integrationExclusions(
            GitLabIntegrationType integrationName,
            Paging paging,
            Function<GitLabIntegrationExclusionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issue(String id, Function<GitLabIssueSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> issues(
            Paging paging, GitLabQueryIssuesFilter filter, Function<GitLabIssueSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> issues(Paging paging, Function<GitLabIssueSelector, R> selection);

    <R extends @Nullable Object> @Nullable R iteration(String id, Function<GitLabIterationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> jobs(
            Paging paging, GitLabQueryJobsFilter filter, Function<GitLabCiJobInterfaceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> jobs(Paging paging, Function<GitLabCiJobInterfaceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> ldapAdminRoleLinks(
            Paging paging, Function<GitLabLdapAdminRoleLinkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> licenseHistoryEntries(
            Paging paging, Function<GitLabLicenseHistoryEntrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R memberRole(
            GitLabQueryMemberRoleFilter filter, Function<GitLabMemberRoleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R memberRole(Function<GitLabMemberRoleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> memberRolePermissions(
            Paging paging, Function<GitLabCustomizableStandardPermissionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> memberRoles(
            Paging paging, GitLabQueryMemberRolesFilter filter, Function<GitLabMemberRoleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> memberRoles(
            Paging paging, Function<GitLabMemberRoleSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequest(String id, Function<GitLabMergeRequestSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> mergeRequests(
            Paging paging, GitLabQueryMergeRequestsFilter filter, Function<GitLabMergeRequestSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> mergeRequests(
            Paging paging, Function<GitLabMergeRequestSelector, R> selection);

    <R extends @Nullable Object> @Nullable R metadata(Function<GitLabMetadataSelector, R> selection);

    <R extends @Nullable Object> @Nullable R milestone(String id, Function<GitLabMilestoneSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mlCandidate(String id, Function<GitLabMlCandidateSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mlExperiment(String id, Function<GitLabMlExperimentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mlModel(String id, Function<GitLabMlModelSelector, R> selection);

    <R extends @Nullable Object> @Nullable R namespace(String fullPath, Function<GitLabNamespaceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R namespaceSecretsManagerEnrollment(
            String namespacePath, Function<GitLabSecretsManagerEnrollmentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> namespaceSecurityProjects(
            String namespaceId,
            Paging paging,
            GitLabQueryNamespaceSecurityProjectsFilter filter,
            Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> namespaceSecurityProjects(
            String namespaceId, Paging paging, Function<GitLabProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R note(String id, Function<GitLabNoteSelector, R> selection);

    boolean openbaoHealth();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R orbit(Function<GitLabOrbitSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R organization(
            GitLabQueryOrganizationFilter filter, Function<GitLabOrganizationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R organization(Function<GitLabOrganizationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> organizations(
            Paging paging, GitLabQueryOrganizationsFilter filter, Function<GitLabOrganizationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> organizations(
            Paging paging, Function<GitLabOrganizationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R packageValue(
            String id, Function<GitLabPackageDetailsTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> packageMetadataAdvisories(
            List<String> identifiers,
            Paging paging,
            GitLabQueryPackageMetadataAdvisoriesFilter filter,
            Function<GitLabPackageMetadataAdvisorySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> packageMetadataAdvisories(
            List<String> identifiers, Paging paging, Function<GitLabPackageMetadataAdvisorySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R packageMetadataAdvisory(
            GitLabQueryPackageMetadataAdvisoryFilter filter,
            Function<GitLabPackageMetadataAdvisorySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R packageMetadataAdvisory(
            Function<GitLabPackageMetadataAdvisorySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R packageMetadataAdvisorySyncStatus(
            Function<GitLabPackageMetadataAdvisorySyncStatusSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R pipelineExecutionSchedulePolicyTestRun(
            String id, Function<GitLabPolicyScheduleTestRunSelector, R> selection);

    <R extends @Nullable Object> @Nullable R project(String fullPath, Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectComplianceViolation(
            String id, Function<GitLabProjectComplianceViolationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectSecret(
            String projectPath, String name, Function<GitLabProjectSecretSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projectSecrets(
            String projectPath, Paging paging, Function<GitLabProjectSecretSelector, R> selection);

    @Nullable Integer projectSecretsCount(String projectPath);

    <R extends @Nullable Object> @Nullable R projectSecretsManager(
            String projectPath, Function<GitLabProjectSecretsManagerSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projectSecretsNeedingRotation(
            String projectPath, Paging paging, Function<GitLabProjectSecretSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projectSecretsPermissions(
            String projectPath, Paging paging, Function<GitLabProjectSecretsPermissionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projects(
            Paging paging, GitLabQueryProjectsFilter filter, Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projects(Paging paging, Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R queryComplexity(Function<GitLabQueryComplexitySelector, R> selection);

    List<GitLabVisibilityLevelsEnum> restrictedVisibilityLevels();

    <R extends @Nullable Object> @Nullable R runner(String id, Function<GitLabCiRunnerSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "15.9")
    <R extends @Nullable Object> Connection<R> runnerPlatforms(
            Paging paging, Function<GitLabRunnerPlatformSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "15.9")
    <R extends @Nullable Object> @Nullable R runnerSetup(
            String platform,
            String architecture,
            GitLabQueryRunnerSetupFilter filter,
            Function<GitLabRunnerSetupSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "15.9")
    <R extends @Nullable Object> @Nullable R runnerSetup(
            String platform, String architecture, Function<GitLabRunnerSetupSelector, R> selection);

    <R extends @Nullable Object> List<R> runnerUsage(
            GitLabQueryRunnerUsageFilter filter, Function<GitLabCiRunnerUsageSelector, R> selection);

    <R extends @Nullable Object> List<R> runnerUsage(Function<GitLabCiRunnerUsageSelector, R> selection);

    <R extends @Nullable Object> List<R> runnerUsageByProject(
            GitLabQueryRunnerUsageByProjectFilter filter, Function<GitLabCiRunnerUsageByProjectSelector, R> selection);

    <R extends @Nullable Object> List<R> runnerUsageByProject(
            Function<GitLabCiRunnerUsageByProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> runners(
            Paging paging, GitLabQueryRunnersFilter filter, Function<GitLabCiRunnerSelector, R> selection);

    <R extends @Nullable Object> Connection<R> runners(Paging paging, Function<GitLabCiRunnerSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R secretsManagerInstanceEntitlement(
            Function<GitLabSecretsManagerEntitlementSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityConfiguration(
            String projectId, Function<GitLabSecurityConfigurationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R securityScanProfile(String id, Function<GitLabScanProfileTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> securityScanProfileVariables(
            GitLabSecurityScanProfileType scanType, Function<GitLabSecurityScanProfileVariableSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> selfManagedAddOnEligibleUsers(
            GitLabSubscriptionsAddOnType addOnType,
            List<String> addOnPurchaseIds,
            Paging paging,
            GitLabQuerySelfManagedAddOnEligibleUsersFilter filter,
            Function<GitLabAddOnUserSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> selfManagedAddOnEligibleUsers(
            GitLabSubscriptionsAddOnType addOnType,
            List<String> addOnPurchaseIds,
            Paging paging,
            Function<GitLabAddOnUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> selfManagedUsersQueuedForRolePromotion(
            Paging paging, Function<GitLabUsersQueuedForRolePromotionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> snippets(
            Paging paging, GitLabQuerySnippetsFilter filter, Function<GitLabSnippetSelector, R> selection);

    <R extends @Nullable Object> Connection<R> snippets(Paging paging, Function<GitLabSnippetSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> spdxLicenses(Function<GitLabSpdxLicenseSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R standardRole(
            GitLabQueryStandardRoleFilter filter, Function<GitLabStandardRoleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R standardRole(Function<GitLabStandardRoleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> standardRoles(
            Paging paging, GitLabQueryStandardRolesFilter filter, Function<GitLabStandardRoleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> standardRoles(
            Paging paging, Function<GitLabStandardRoleSelector, R> selection);

    <R extends @Nullable Object> Connection<R> subscriptionFutureEntries(
            Paging paging, Function<GitLabSubscriptionFutureEntrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R subscriptionUsage(
            GitLabQuerySubscriptionUsageFilter filter, Function<GitLabSubscriptionUsageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R subscriptionUsage(Function<GitLabSubscriptionUsageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R syntheticNote(
            String sha, String noteableId, Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> Connection<R> timelogs(
            Paging paging, GitLabQueryTimelogsFilter filter, Function<GitLabTimelogSelector, R> selection);

    <R extends @Nullable Object> Connection<R> timelogs(Paging paging, Function<GitLabTimelogSelector, R> selection);

    <R extends @Nullable Object> @Nullable R todo(String id, Function<GitLabTodoSelector, R> selection);

    <R extends @Nullable Object> Connection<R> topics(
            Paging paging, GitLabQueryTopicsFilter filter, Function<GitLabTopicSelector, R> selection);

    <R extends @Nullable Object> Connection<R> topics(Paging paging, Function<GitLabTopicSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R trialUsage(
            GitLabQueryTrialUsageFilter filter, Function<GitLabTrialUsageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R trialUsage(Function<GitLabTrialUsageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> usageTrendsMeasurements(
            GitLabMeasurementIdentifier identifier,
            Paging paging,
            GitLabQueryUsageTrendsMeasurementsFilter filter,
            Function<GitLabUsageTrendsMeasurementSelector, R> selection);

    <R extends @Nullable Object> Connection<R> usageTrendsMeasurements(
            GitLabMeasurementIdentifier identifier,
            Paging paging,
            Function<GitLabUsageTrendsMeasurementSelector, R> selection);

    <R extends @Nullable Object> @Nullable R user(
            GitLabQueryUserFilter filter, Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> Connection<R> users(
            Paging paging, GitLabQueryUsersFilter filter, Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> Connection<R> users(Paging paging, Function<GitLabUserCoreSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R virtualRegistriesContainerRegistry(
            String id, Function<GitLabContainerRegistryDetailsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R virtualRegistriesContainerUpstream(
            String id, Function<GitLabContainerUpstreamDetailsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R virtualRegistriesPackagesMavenRegistry(
            String id, Function<GitLabMavenRegistryDetailsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R virtualRegistriesPackagesMavenUpstream(
            String id, Function<GitLabMavenUpstreamDetailsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> vulnerabilities(
            Paging paging, GitLabQueryVulnerabilitiesFilter filter, Function<GitLabVulnerabilitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> vulnerabilities(
            Paging paging, Function<GitLabVulnerabilitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> vulnerabilitiesCountByDay(
            LocalDate startDate,
            LocalDate endDate,
            Paging paging,
            Function<GitLabVulnerabilitiesCountByDaySelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerability(
            String id, Function<GitLabVulnerabilitySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R wikiPage(
            GitLabQueryWikiPageFilter filter, Function<GitLabWikiPageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R wikiPage(Function<GitLabWikiPageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItem(String id, Function<GitLabWorkItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workItemAllowedStatuses(
            Paging paging,
            GitLabQueryWorkItemAllowedStatusesFilter filter,
            Function<GitLabWorkItemStatusSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workItemAllowedStatuses(
            Paging paging, Function<GitLabWorkItemStatusSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemDescriptionTemplateContent(
            GitLabWorkItemDescriptionTemplateContentInput templateContentInput,
            Function<GitLabWorkItemDescriptionTemplateSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> workItemTypeIconDefinitions(
            Function<GitLabWorkItemTypeIconDefinitionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workItemsByReference(
            List<String> refs,
            Paging paging,
            GitLabQueryWorkItemsByReferenceFilter filter,
            Function<GitLabWorkItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workItemsByReference(
            List<String> refs, Paging paging, Function<GitLabWorkItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workforceHierarchies(
            Paging paging, Function<GitLabWorkforceHierarchySelector, R> selection);

    <R extends @Nullable Object> @Nullable R workspace(String id, Function<GitLabWorkspaceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> workspaces(
            Paging paging, GitLabQueryWorkspacesFilter filter, Function<GitLabWorkspaceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> workspaces(
            Paging paging, Function<GitLabWorkspaceSelector, R> selection);
}
