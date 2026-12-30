package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.math.BigInteger;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabGroupSelector {

    <R extends @Nullable Object> Connection<R> achievements(
            Paging paging, GitLabGroupAchievementsFilter filter, Function<GitLabAchievementSelector, R> selection);

    <R extends @Nullable Object> Connection<R> achievements(
            Paging paging, Function<GitLabAchievementSelector, R> selection);

    @Nullable String achievementsPath();

    @Nullable Double actualRepositorySizeLimit();

    @Nullable Double actualSizeLimit();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> addOnEligibleUsers(
            GitLabSubscriptionsAddOnType addOnType,
            List<String> addOnPurchaseIds,
            Paging paging,
            GitLabGroupAddOnEligibleUsersFilter filter,
            Function<GitLabAddOnUserSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> addOnEligibleUsers(
            GitLabSubscriptionsAddOnType addOnType,
            List<String> addOnPurchaseIds,
            Paging paging,
            Function<GitLabAddOnUserSelector, R> selection);

    @Nullable Double additionalPurchasedStorageSize();

    @Nullable String adminEditPath();

    @Nullable String adminShowPath();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiAgentIdentities(
            Paging paging,
            GitLabGroupAiAgentIdentitiesFilter filter,
            Function<GitLabAiAgentIdentitySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiAgentIdentities(
            Paging paging, Function<GitLabAiAgentIdentitySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean aiAuditEventsStorageEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiCatalogItems(
            Paging paging, GitLabGroupAiCatalogItemsFilter filter, Function<GitLabAiCatalogItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiCatalogItems(
            Paging paging, Function<GitLabAiCatalogItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    Connection<String> aiDomainSettings(
            GitLabAiDomainSettingType domainSettingType, Paging paging, GitLabGroupAiDomainSettingsFilter filter);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    Connection<String> aiDomainSettings(GitLabAiDomainSettingType domainSettingType, Paging paging);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean aiGovernanceDapDashboardEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean aiGovernanceExternalAgentsDashboardEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean aiGovernanceMcpAuditingEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiGovernanceMetrics(
            GitLabGroupAiGovernanceMetricsFilter filter, Function<GitLabAiGovernanceMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiGovernanceMetrics(
            Function<GitLabAiGovernanceMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiGovernanceSessions(
            Paging paging,
            GitLabGroupAiGovernanceSessionsFilter filter,
            Function<GitLabAiGovernanceSessionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiGovernanceSessions(
            Paging paging, Function<GitLabAiGovernanceSessionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiGovernanceToolCalls(
            GitLabGroupAiGovernanceToolCallsFilter filter,
            Function<GitLabAiGovernanceToolCallsReportSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiGovernanceToolCalls(
            Function<GitLabAiGovernanceToolCallsReportSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiMetrics(
            GitLabGroupAiMetricsFilter filter, Function<GitLabAiMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiMetrics(Function<GitLabAiMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiSettings(Function<GitLabAiNamespaceSettingsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiUsageData(Function<GitLabAiUsageDataSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiUserMetrics(
            Paging paging, GitLabGroupAiUserMetricsFilter filter, Function<GitLabAiUserMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiUserMetrics(
            Paging paging, Function<GitLabAiUserMetricsSelector, R> selection);

    boolean allowStaleRunnerPruning();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> Connection<R> amazonS3Configurations(
            Paging paging, Function<GitLabAmazonS3ConfigurationTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R analytics(Function<GitLabAnalyticsSelector, R> selection);

    <R extends @Nullable Object> List<R> analyzerStatuses(Function<GitLabAnalyzerGroupStatusTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R anthropicComplianceIntegration(
            Function<GitLabAnthropicComplianceIntegrationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> approvalPolicies(
            Paging paging,
            GitLabGroupApprovalPoliciesFilter filter,
            Function<GitLabApprovalPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> approvalPolicies(
            Paging paging, Function<GitLabApprovalPolicySelector, R> selection);

    @Nullable Boolean archived();

    @Nullable Boolean autoDevopsEnabled();

    <R extends @Nullable Object> List<R> autocompleteUsers(
            GitLabGroupAutocompleteUsersFilter filter, Function<GitLabAutocompletedUserSelector, R> selection);

    <R extends @Nullable Object> List<R> autocompleteUsers(Function<GitLabAutocompletedUserSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R availableFeatures(Function<GitLabNamespaceAvailableFeaturesSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> availableSecurityScanProfiles(
            GitLabGroupAvailableSecurityScanProfilesFilter filter,
            Function<GitLabScanProfileTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> availableSecurityScanProfiles(
            Function<GitLabScanProfileTypeSelector, R> selection);

    @Nullable String avatarUrl();

    @Nullable Integer billableMembersCount(GitLabGroupBillableMembersCountFilter filter);

    @Nullable Integer billableMembersCount();

    <R extends @Nullable Object> @Nullable R board(String id, Function<GitLabBoardSelector, R> selection);

    <R extends @Nullable Object> Connection<R> boards(
            Paging paging, GitLabGroupBoardsFilter filter, Function<GitLabBoardSelector, R> selection);

    <R extends @Nullable Object> Connection<R> boards(Paging paging, Function<GitLabBoardSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean builtInProjectTemplatesEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean canPushInitialCommit();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ciCdSettings(Function<GitLabCiCdSettingsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ciQueueingHistory(
            GitLabGroupCiQueueingHistoryFilter filter, Function<GitLabQueueingDelayHistorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R ciQueueingHistory(
            Function<GitLabQueueingDelayHistorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> ciVariables(
            Paging paging, GitLabGroupCiVariablesFilter filter, Function<GitLabCiGroupVariableSelector, R> selection);

    <R extends @Nullable Object> Connection<R> ciVariables(
            Paging paging, Function<GitLabCiGroupVariableSelector, R> selection);

    <R extends @Nullable Object> Connection<R> clusterAgents(
            Paging paging, GitLabGroupClusterAgentsFilter filter, Function<GitLabClusterAgentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> clusterAgents(
            Paging paging, Function<GitLabClusterAgentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> codeCoverageActivities(
            LocalDate startDate, Paging paging, Function<GitLabCodeCoverageActivitySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R complianceFrameworkCoverageSummary(
            Function<GitLabComplianceFrameworkCoverageSummarySelector, R> selection);

    <R extends @Nullable Object> Connection<R> complianceFrameworks(
            Paging paging,
            GitLabGroupComplianceFrameworksFilter filter,
            Function<GitLabComplianceFrameworkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> complianceFrameworks(
            Paging paging, Function<GitLabComplianceFrameworkSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> complianceFrameworksCoverageDetails(
            Paging paging, Function<GitLabComplianceFrameworkCoverageDetailSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> complianceFrameworksNeedingAttention(
            Paging paging, Function<GitLabComplianceFrameworksNeedingAttentionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R complianceRequirementControlCoverage(
            Function<GitLabRequirementControlCoverageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R complianceRequirementCoverage(
            Function<GitLabRequirementCoverageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> componentVersions(
            String componentName, Paging paging, Function<GitLabComponentVersionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> components(
            GitLabGroupComponentsFilter filter, Function<GitLabComponentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> components(Function<GitLabComponentSelector, R> selection);

    <R extends @Nullable Object> @Nullable R contactStateCounts(
            GitLabGroupContactStateCountsFilter filter, Function<GitLabContactStateCountsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R contactStateCounts(
            Function<GitLabContactStateCountsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> contacts(
            Paging paging,
            GitLabGroupContactsFilter filter,
            Function<GitLabCustomerRelationsContactSelector, R> selection);

    <R extends @Nullable Object> Connection<R> contacts(
            Paging paging, Function<GitLabCustomerRelationsContactSelector, R> selection);

    <R extends @Nullable Object> Connection<R> containerRepositories(
            Paging paging,
            GitLabGroupContainerRepositoriesFilter filter,
            Function<GitLabContainerRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> containerRepositories(
            Paging paging, Function<GitLabContainerRepositorySelector, R> selection);

    int containerRepositoriesCount();

    @Nullable Boolean containsLockedProjects();

    <R extends @Nullable Object> Connection<R> contributions(
            LocalDate from,
            LocalDate to,
            Paging paging,
            Function<GitLabContributionAnalyticsContributionSelector, R> selection);

    @Nullable Instant createdAt();

    boolean crossProjectPipelineAvailable();

    <R extends @Nullable Object> List<R> customAttributes(Function<GitLabCustomAttributeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> customEmoji(
            Paging paging, GitLabGroupCustomEmojiFilter filter, Function<GitLabCustomEmojiSelector, R> selection);

    <R extends @Nullable Object> Connection<R> customEmoji(
            Paging paging, Function<GitLabCustomEmojiSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R customField(String id, Function<GitLabCustomFieldSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> customFields(
            Paging paging, GitLabGroupCustomFieldsFilter filter, Function<GitLabCustomFieldSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> customFields(
            Paging paging, Function<GitLabCustomFieldSelector, R> selection);

    <R extends @Nullable Object> Connection<R> customizableDashboardVisualizations(
            Paging paging,
            GitLabGroupCustomizableDashboardVisualizationsFilter filter,
            Function<GitLabCustomizableDashboardVisualizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> customizableDashboardVisualizations(
            Paging paging, Function<GitLabCustomizableDashboardVisualizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> customizableDashboards(
            Paging paging,
            GitLabGroupCustomizableDashboardsFilter filter,
            Function<GitLabCustomizableDashboardSelector, R> selection);

    <R extends @Nullable Object> Connection<R> customizableDashboards(
            Paging paging, Function<GitLabCustomizableDashboardSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dataTransfer(
            GitLabGroupDataTransferFilter filter, Function<GitLabGroupDataTransferSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dataTransfer(Function<GitLabGroupDataTransferSelector, R> selection);

    <R extends @Nullable Object> Connection<R> dependencies(
            Paging paging, GitLabGroupDependenciesFilter filter, Function<GitLabDependencySelector, R> selection);

    <R extends @Nullable Object> Connection<R> dependencies(
            Paging paging, Function<GitLabDependencySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> dependencyAggregations(
            Paging paging,
            GitLabGroupDependencyAggregationsFilter filter,
            Function<GitLabDependencyAggregationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> dependencyAggregations(
            Paging paging, Function<GitLabDependencyAggregationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R dependencyFirewall(
            Function<GitLabDependencyFirewallSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R dependencyFirewallActivitySummary(
            GitLabGroupDependencyFirewallActivitySummaryFilter filter,
            Function<GitLabDependencyFirewallActivitySummarySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R dependencyFirewallActivitySummary(
            Function<GitLabDependencyFirewallActivitySummarySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> dependencyFirewallRuleActivity(
            GitLabGroupDependencyFirewallRuleActivityFilter filter,
            Function<GitLabDependencyFirewallRuleActivitySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> dependencyFirewallRuleActivity(
            Function<GitLabDependencyFirewallRuleActivitySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> dependencyLocations(
            String componentVersionId,
            Paging paging,
            GitLabGroupDependencyLocationsFilter filter,
            Function<GitLabDependencyLocationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> dependencyLocations(
            String componentVersionId, Paging paging, Function<GitLabDependencyLocationSelector, R> selection);

    int dependencyProxyBlobCount();

    <R extends @Nullable Object> Connection<R> dependencyProxyBlobs(
            Paging paging, Function<GitLabDependencyProxyBlobSelector, R> selection);

    int dependencyProxyImageCount();

    String dependencyProxyImagePrefix();

    <R extends @Nullable Object> @Nullable R dependencyProxyImageTtlPolicy(
            Function<GitLabDependencyProxyImageTtlGroupPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> dependencyProxyManifests(
            Paging paging, Function<GitLabDependencyProxyManifestSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dependencyProxySetting(
            Function<GitLabDependencyProxySettingSelector, R> selection);

    String dependencyProxyTotalSize();

    BigInteger dependencyProxyTotalSizeBytes();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.1")
    int dependencyProxyTotalSizeInBytes();

    <R extends @Nullable Object> Connection<R> descendantGroups(
            Paging paging, GitLabGroupDescendantGroupsFilter filter, Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> descendantGroups(
            Paging paging, Function<GitLabGroupSelector, R> selection);

    int descendantGroupsCount();

    @Nullable String description();

    @Nullable String descriptionHtml();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean designatedAsCsp();

    <R extends @Nullable Object> @Nullable R dora(Function<GitLabGroupDoraSelector, R> selection);

    <R extends @Nullable Object> Connection<R> doraPerformanceScoreCounts(
            Paging paging,
            GitLabGroupDoraPerformanceScoreCountsFilter filter,
            Function<GitLabDoraPerformanceScoreCountSelector, R> selection);

    <R extends @Nullable Object> Connection<R> doraPerformanceScoreCounts(
            Paging paging, Function<GitLabDoraPerformanceScoreCountSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean duoAutoModeEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean duoFeaturesEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> duoMcpServerNames();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String duoSettingsPath();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean duoWorkflowRunnerAvailable();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> duoWorkflowSessionArtifacts(
            Paging paging,
            GitLabGroupDuoWorkflowSessionArtifactsFilter filter,
            Function<GitLabDuoWorkflowSessionArtifactSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> duoWorkflowSessionArtifacts(
            Paging paging, Function<GitLabDuoWorkflowSessionArtifactSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R duoWorkflowStatusCheck(
            Function<GitLabDuoWorkflowGroupEnablementSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String duoWorkflowUsableRunnerType();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> duoWorkflowWorkflows(
            Paging paging,
            GitLabGroupDuoWorkflowWorkflowsFilter filter,
            Function<GitLabDuoWorkflowSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> duoWorkflowWorkflows(
            Paging paging, Function<GitLabDuoWorkflowSelector, R> selection);

    String editPath();

    @Nullable Boolean emailsDisabled();

    @Nullable Boolean emailsEnabled();

    @Nullable Boolean enforceFreeUserCap();

    <R extends @Nullable Object> Connection<R> environmentScopes(
            Paging paging,
            GitLabGroupEnvironmentScopesFilter filter,
            Function<GitLabCiGroupEnvironmentScopeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> environmentScopes(
            Paging paging, Function<GitLabCiGroupEnvironmentScopeSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R epic(
            GitLabGroupEpicFilter filter, Function<GitLabEpicSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R epic(Function<GitLabEpicSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R epicBoard(String id, Function<GitLabEpicBoardSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> Connection<R> epicBoards(
            Paging paging, Function<GitLabEpicBoardSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> Connection<R> epics(
            Paging paging, GitLabGroupEpicsFilter filter, Function<GitLabEpicSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> Connection<R> epics(Paging paging, Function<GitLabEpicSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    @Nullable Boolean epicsEnabled();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> Connection<R> externalAuditEventDestinations(
            Paging paging, Function<GitLabExternalAuditEventDestinationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> externalAuditEventStreamingDestinations(
            Paging paging, Function<GitLabGroupAuditEventStreamingDestinationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R flowMetrics(
            Function<GitLabGroupValueStreamAnalyticsFlowMetricsSelector, R> selection);

    @Nullable String fullName();

    String fullPath();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R gitlabSubscription(Function<GitLabSubscriptionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R gitlabSubscriptionsPreviewBillableUserChange(
            GitLabSubscriptionsUserRole role,
            GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilter filter,
            Function<GitLabPreviewBillableUserChangeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R gitlabSubscriptionsPreviewBillableUserChange(
            GitLabSubscriptionsUserRole role, Function<GitLabPreviewBillableUserChangeSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> Connection<R> googleCloudLoggingConfigurations(
            Paging paging, Function<GitLabGoogleCloudLoggingConfigurationTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> groupMembers(
            Paging paging, GitLabGroupGroupMembersFilter filter, Function<GitLabGroupMemberSelector, R> selection);

    <R extends @Nullable Object> Connection<R> groupMembers(
            Paging paging, Function<GitLabGroupMemberSelector, R> selection);

    int groupMembersCount(GitLabGroupGroupMembersCountFilter filter);

    int groupMembersCount();

    @Nullable String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> importSourceUsers(
            Paging paging,
            GitLabGroupImportSourceUsersFilter filter,
            Function<GitLabImportSourceUserSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> importSourceUsers(
            Paging paging, Function<GitLabImportSourceUserSelector, R> selection);

    @Nullable Boolean isLinkedToSubscription();

    @Nullable Boolean isSelfArchived();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean isSelfDeletionInProgress();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean isSelfDeletionScheduled();

    <R extends @Nullable Object> Connection<R> issues(
            Paging paging, GitLabGroupIssuesFilter filter, Function<GitLabIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issues(Paging paging, Function<GitLabIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> iterationCadences(
            Paging paging,
            GitLabGroupIterationCadencesFilter filter,
            Function<GitLabIterationCadenceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> iterationCadences(
            Paging paging, Function<GitLabIterationCadenceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> iterations(
            Paging paging, GitLabGroupIterationsFilter filter, Function<GitLabIterationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> iterations(
            Paging paging, Function<GitLabIterationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R label(String title, Function<GitLabLabelSelector, R> selection);

    <R extends @Nullable Object> Connection<R> labels(
            Paging paging, GitLabGroupLabelsFilter filter, Function<GitLabLabelSelector, R> selection);

    <R extends @Nullable Object> Connection<R> labels(Paging paging, Function<GitLabLabelSelector, R> selection);

    @Nullable Boolean lfsEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R licensedFeatureAvailability(
            GitLabLicensedFeature feature, Function<GitLabLicensedFeatureAvailabilitySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R licensedFeatures(Function<GitLabNamespaceAvailableFeaturesSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> lifecycleTemplates(Function<GitLabWorkItemLifecycleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> lifecycles(
            Paging paging, Function<GitLabWorkItemLifecycleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R linkPaths(Function<GitLabNamespacesLinkPathsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean lockAiAuditEventsStorageEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean lockAiGovernanceDapDashboardEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean lockAiGovernanceExternalAgentsDashboardEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean lockAiGovernanceMcpAuditingEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean lockBuiltInProjectTemplatesEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean lockDuoAutoModeEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean lockDuoFeaturesEnabled();

    @Nullable Boolean lockMathRenderingLimitsEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean lockToolApprovalForSessionEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R markdownPaths(Function<GitLabMarkdownPathsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean markedForDeletion();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Instant markedForDeletionOn();

    @Nullable Boolean mathRenderingLimitsEnabled();

    <R extends @Nullable Object> R maxAccessLevel(Function<GitLabAccessLevelSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> memberRoles(
            Paging paging, GitLabGroupMemberRolesFilter filter, Function<GitLabMemberRoleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> memberRoles(
            Paging paging, Function<GitLabMemberRoleSelector, R> selection);

    @Nullable Boolean mentionsDisabled();

    <R extends @Nullable Object> Connection<R> mergeRequests(
            Paging paging, GitLabGroupMergeRequestsFilter filter, Function<GitLabMergeRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> mergeRequests(
            Paging paging, Function<GitLabMergeRequestSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean mergeRequestsEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R metadata(Function<GitLabNamespaceMetadataSelector, R> selection);

    <R extends @Nullable Object> Connection<R> milestones(
            Paging paging, GitLabGroupMilestonesFilter filter, Function<GitLabMilestoneSelector, R> selection);

    <R extends @Nullable Object> Connection<R> milestones(
            Paging paging, Function<GitLabMilestoneSelector, R> selection);

    @Nullable String name();

    <R extends @Nullable Object> @Nullable R namespaceSettings(Function<GitLabNamespaceSettingsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R orbit(Function<GitLabOrbitNamespaceSelector, R> selection);

    <R extends @Nullable Object> @Nullable R organizationStateCounts(
            GitLabGroupOrganizationStateCountsFilter filter,
            Function<GitLabOrganizationStateCountsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R organizationStateCounts(
            Function<GitLabOrganizationStateCountsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> organizations(
            Paging paging,
            GitLabGroupOrganizationsFilter filter,
            Function<GitLabCustomerRelationsOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> organizations(
            Paging paging, Function<GitLabCustomerRelationsOrganizationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R packageSettings(Function<GitLabPackageSettingsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> packages(
            Paging paging, GitLabGroupPackagesFilter filter, Function<GitLabPackageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> packages(Paging paging, Function<GitLabPackageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pagesDeployments(
            Paging paging,
            GitLabGroupPagesDeploymentsFilter filter,
            Function<GitLabPagesDeploymentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pagesDeployments(
            Paging paging, Function<GitLabPagesDeploymentSelector, R> selection);

    <R extends @Nullable Object> @Nullable R parent(Function<GitLabGroupSelector, R> selection);

    String path();

    <R extends @Nullable Object> Connection<R> pendingMemberApprovals(
            Paging paging, Function<GitLabMemberApprovalSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> pendingMembers(
            Paging paging, Function<GitLabPendingMemberInterfaceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String permanentDeletionDate();

    <R extends @Nullable Object> @Nullable R pipelineAnalytics(
            GitLabGroupPipelineAnalyticsFilter filter, Function<GitLabPipelineAnalyticsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pipelineAnalytics(Function<GitLabPipelineAnalyticsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineExecutionPolicies(
            Paging paging,
            GitLabGroupPipelineExecutionPoliciesFilter filter,
            Function<GitLabPipelineExecutionPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineExecutionPolicies(
            Paging paging, Function<GitLabPipelineExecutionPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineExecutionSchedulePolicies(
            Paging paging,
            GitLabGroupPipelineExecutionSchedulePoliciesFilter filter,
            Function<GitLabPipelineExecutionSchedulePolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineExecutionSchedulePolicies(
            Paging paging, Function<GitLabPipelineExecutionSchedulePolicySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R plan(Function<GitLabNamespacePlanSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R policyStore(Function<GitLabPolicyStoreSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> projectComplianceRequirementsStatus(
            Paging paging,
            GitLabGroupProjectComplianceRequirementsStatusFilter filter,
            Function<GitLabProjectComplianceRequirementStatusSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> projectComplianceRequirementsStatus(
            Paging paging, Function<GitLabProjectComplianceRequirementStatusSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projectComplianceStandardsAdherence(
            Paging paging,
            GitLabGroupProjectComplianceStandardsAdherenceFilter filter,
            Function<GitLabComplianceStandardsAdherenceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projectComplianceStandardsAdherence(
            Paging paging, Function<GitLabComplianceStandardsAdherenceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projectComplianceViolations(
            Paging paging,
            GitLabGroupProjectComplianceViolationsFilter filter,
            Function<GitLabProjectComplianceViolationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projectComplianceViolations(
            Paging paging, Function<GitLabProjectComplianceViolationSelector, R> selection);

    @Nullable String projectCreationLevel();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R projectStatistics(
            Function<GitLabNamespaceProjectStatisticsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projects(
            Paging paging, GitLabGroupProjectsFilter filter, Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projects(Paging paging, Function<GitLabProjectSelector, R> selection);

    int projectsCount();

    <R extends @Nullable Object> Connection<R> recentIssueBoards(
            Paging paging, Function<GitLabBoardSelector, R> selection);

    <R extends @Nullable Object> Connection<R> releases(
            Paging paging, GitLabGroupReleasesFilter filter, Function<GitLabReleaseSelector, R> selection);

    <R extends @Nullable Object> Connection<R> releases(Paging paging, Function<GitLabReleaseSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.8")
    <R extends @Nullable Object> Connection<R> remoteDevelopmentClusterAgents(
            GitLabNamespaceClusterAgentFilter filter, Paging paging, Function<GitLabClusterAgentSelector, R> selection);

    @Nullable Integer repositorySizeExcessProjectCount();

    @Nullable Boolean requestAccessEnabled();

    @Nullable Boolean requireTwoFactorAuthentication();

    <R extends @Nullable Object> R rootNamespace(Function<GitLabNamespaceSelector, R> selection);

    <R extends @Nullable Object> @Nullable R rootStorageStatistics(
            Function<GitLabRootStorageStatisticsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R runnerCloudProvisioning(
            GitLabCiRunnerCloudProvider provider,
            String cloudProjectId,
            Function<GitLabCiRunnerCloudProvisioningSelector, R> selection);

    <R extends @Nullable Object> Connection<R> runners(
            Paging paging, GitLabGroupRunnersFilter filter, Function<GitLabCiRunnerSelector, R> selection);

    <R extends @Nullable Object> Connection<R> runners(Paging paging, Function<GitLabCiRunnerSelector, R> selection);

    <R extends @Nullable Object> Connection<R> savedReplies(
            Paging paging, GitLabGroupSavedRepliesFilter filter, Function<GitLabGroupSavedReplySelector, R> selection);

    <R extends @Nullable Object> Connection<R> savedReplies(
            Paging paging, Function<GitLabGroupSavedReplySelector, R> selection);

    <R extends @Nullable Object> @Nullable R savedReply(
            String id, Function<GitLabGroupSavedReplySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> savedViews(
            Paging paging,
            GitLabGroupSavedViewsFilter filter,
            Function<GitLabWorkItemSavedViewTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> savedViews(
            Paging paging, Function<GitLabWorkItemSavedViewTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> scanExecutionPolicies(
            Paging paging,
            GitLabGroupScanExecutionPoliciesFilter filter,
            Function<GitLabScanExecutionPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> scanExecutionPolicies(
            Paging paging, Function<GitLabScanExecutionPolicySelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.9")
    <R extends @Nullable Object> Connection<R> scanResultPolicies(
            Paging paging,
            GitLabGroupScanResultPoliciesFilter filter,
            Function<GitLabScanResultPolicySelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.9")
    <R extends @Nullable Object> Connection<R> scanResultPolicies(
            Paging paging, Function<GitLabScanResultPolicySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R secretsManagerEntitlement(
            Function<GitLabSecretsManagerEntitlementSelector, R> selection);

    <R extends @Nullable Object> List<R> securityCategories(Function<GitLabSecurityCategorySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityMetrics(
            GitLabGroupSecurityMetricsFilter filter, Function<GitLabSecurityMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityMetrics(Function<GitLabSecurityMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> securityPolicies(
            Paging paging,
            GitLabGroupSecurityPoliciesFilter filter,
            Function<GitLabSecurityPolicyTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> securityPolicies(
            Paging paging, Function<GitLabSecurityPolicyTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityPolicyLimits(
            Function<GitLabSecurityPolicyLimitsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityPolicyProject(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> securityPolicyProjectSuggestions(
            String search,
            Paging paging,
            GitLabGroupSecurityPolicyProjectSuggestionsFilter filter,
            Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> securityPolicyProjectSuggestions(
            String search, Paging paging, Function<GitLabProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityPostureCounters(
            Function<GitLabSecurityPostureCountersSelector, R> selection);

    @Nullable Boolean shareWithGroupLock();

    <R extends @Nullable Object> Connection<R> sharedGroups(
            Paging paging, GitLabGroupSharedGroupsFilter filter, Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sharedGroups(Paging paging, Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sharedProjects(
            Paging paging, GitLabGroupSharedProjectsFilter filter, Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sharedProjects(
            Paging paging, Function<GitLabProjectSelector, R> selection);

    @Nullable GitLabSharedRunnersSetting sharedRunnersSetting();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R sidebar(Function<GitLabNamespaceSidebarSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R standardRole(
            GitLabGroupStandardRoleFilter filter, Function<GitLabStandardRoleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R standardRole(Function<GitLabStandardRoleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> standardRoles(
            Paging paging, GitLabGroupStandardRolesFilter filter, Function<GitLabStandardRoleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> standardRoles(
            Paging paging, Function<GitLabStandardRoleSelector, R> selection);

    <R extends @Nullable Object> @Nullable R stats(Function<GitLabGroupStatsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> statuses(
            Paging paging, GitLabGroupStatusesFilter filter, Function<GitLabWorkItemStatusSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> statuses(
            Paging paging, Function<GitLabWorkItemStatusSelector, R> selection);

    @Nullable Double storageSizeLimit();

    @Nullable String subgroupCreationLevel();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int subscribedSavedViewLimit();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> subscriptionHistory(
            Paging paging, Function<GitLabSubscriptionHistorySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> timelogCategories(
            Paging paging, Function<GitLabTimeTrackingTimelogCategorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> timelogs(
            Paging paging, GitLabGroupTimelogsFilter filter, Function<GitLabTimelogSelector, R> selection);

    <R extends @Nullable Object> Connection<R> timelogs(Paging paging, Function<GitLabTimelogSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean toolApprovalForSessionEnabled();

    @Nullable Double totalRepositorySize();

    @Nullable Double totalRepositorySizeExcess();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean transferInProgress();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R triageAndRemediationCoverageCounters(
            GitLabGroupTriageAndRemediationCoverageCountersFilter filter,
            Function<GitLabTriageAndRemediationCoverageCountersSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R triageAndRemediationCoverageCounters(
            Function<GitLabTriageAndRemediationCoverageCountersSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R triageAndRemediationCreditEstimate(
            List<GitLabSecurityScanProfileTriggerInput> triggers,
            GitLabGroupTriageAndRemediationCreditEstimateFilter filter,
            Function<GitLabTriageAndRemediationCreditEstimateSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R triageAndRemediationCreditEstimate(
            List<GitLabSecurityScanProfileTriggerInput> triggers,
            Function<GitLabTriageAndRemediationCreditEstimateSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> triageAndRemediationFlowStatuses(
            Function<GitLabTriageAndRemediationTriggerFlowStatusSelector, R> selection);

    @Nullable Integer twoFactorGracePeriod();

    @Nullable Instant updatedAt();

    <R extends @Nullable Object> R userPermissions(Function<GitLabGroupPermissionsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R valueStreamAnalytics(
            Function<GitLabValueStreamAnalyticsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R valueStreamDashboardUsageOverview(
            GitLabTimeframe timeframe,
            GitLabValueStreamDashboardMetric identifier,
            Function<GitLabValueStreamDashboardCountSelector, R> selection);

    <R extends @Nullable Object> Connection<R> valueStreams(
            Paging paging, GitLabGroupValueStreamsFilter filter, Function<GitLabValueStreamSelector, R> selection);

    <R extends @Nullable Object> Connection<R> valueStreams(
            Paging paging, Function<GitLabValueStreamSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R virtualRegistriesCleanupPolicy(
            Function<GitLabVirtualRegistryCleanupPolicySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> virtualRegistriesContainerRegistries(
            Paging paging, Function<GitLabContainerRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> virtualRegistriesContainerUpstreams(
            Paging paging,
            GitLabGroupVirtualRegistriesContainerUpstreamsFilter filter,
            Function<GitLabContainerUpstreamSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> virtualRegistriesContainerUpstreams(
            Paging paging, Function<GitLabContainerUpstreamSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> virtualRegistriesPackagesMavenRegistries(
            Paging paging, Function<GitLabMavenRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> virtualRegistriesPackagesMavenUpstreams(
            Paging paging,
            GitLabGroupVirtualRegistriesPackagesMavenUpstreamsFilter filter,
            Function<GitLabMavenUpstreamSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> virtualRegistriesPackagesMavenUpstreams(
            Paging paging, Function<GitLabMavenUpstreamSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R virtualRegistriesSetting(
            Function<GitLabVirtualRegistriesSettingSelector, R> selection);

    @Nullable String visibility();

    <R extends @Nullable Object> Connection<R> vulnerabilities(
            Paging paging, GitLabGroupVulnerabilitiesFilter filter, Function<GitLabVulnerabilitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> vulnerabilities(
            Paging paging, Function<GitLabVulnerabilitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> vulnerabilitiesCountByDay(
            LocalDate startDate,
            LocalDate endDate,
            Paging paging,
            Function<GitLabVulnerabilitiesCountByDaySelector, R> selection);

    <R extends @Nullable Object> List<R> vulnerabilityGrades(
            GitLabGroupVulnerabilityGradesFilter filter,
            Function<GitLabVulnerableProjectsByGradeSelector, R> selection);

    <R extends @Nullable Object> List<R> vulnerabilityGrades(
            Function<GitLabVulnerableProjectsByGradeSelector, R> selection);

    List<String> vulnerabilityIdentifierSearch(String name);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> vulnerabilityManagementPolicies(
            Paging paging,
            GitLabGroupVulnerabilityManagementPoliciesFilter filter,
            Function<GitLabVulnerabilityManagementPolicySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> vulnerabilityManagementPolicies(
            Paging paging, Function<GitLabVulnerabilityManagementPolicySelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilityNamespaceStatistic(
            Function<GitLabVulnerabilityNamespaceStatisticTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> vulnerabilityScanners(
            Paging paging, Function<GitLabVulnerabilityScannerSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilitySeveritiesCount(
            GitLabGroupVulnerabilitySeveritiesCountFilter filter,
            Function<GitLabVulnerabilitySeveritiesCountSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilitySeveritiesCount(
            Function<GitLabVulnerabilitySeveritiesCountSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean webBasedCommitSigningEnabled();

    String webPath();

    String webUrl();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R webhook(String id, Function<GitLabGroupHookSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> wikiPages(
            Paging paging, GitLabGroupWikiPagesFilter filter, Function<GitLabWikiPageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> wikiPages(Paging paging, Function<GitLabWikiPageSelector, R> selection);

    <R extends @Nullable Object> @Nullable R workItem(String iid, Function<GitLabWorkItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workItemDescriptionTemplates(
            Paging paging,
            GitLabGroupWorkItemDescriptionTemplatesFilter filter,
            Function<GitLabWorkItemDescriptionTemplateSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workItemDescriptionTemplates(
            Paging paging, Function<GitLabWorkItemDescriptionTemplateSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> workItemMoveTargets(
            String sourceFullPath, List<String> sourceTypeIds, Function<GitLabWorkItemMoveTargetSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemSettings(Function<GitLabWorkItemSettingsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R workItemStateCounts(
            GitLabGroupWorkItemStateCountsFilter filter, Function<GitLabWorkItemStateCountsTypeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R workItemStateCounts(
            Function<GitLabWorkItemStateCountsTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> workItemTypes(
            Paging paging, GitLabGroupWorkItemTypesFilter filter, Function<GitLabWorkItemTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> workItemTypes(
            Paging paging, Function<GitLabWorkItemTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> workItems(
            Paging paging, GitLabGroupWorkItemsFilter filter, Function<GitLabWorkItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> workItems(Paging paging, Function<GitLabWorkItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> workItemsWidgets(List<String> ids, GitLabGroupWorkItemsWidgetsFilter filter);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> workItemsWidgets(List<String> ids);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workforceSyncDefects(
            Paging paging,
            GitLabGroupWorkforceSyncDefectsFilter filter,
            Function<GitLabWorkforceSyncDefectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workforceSyncDefects(
            Paging paging, Function<GitLabWorkforceSyncDefectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workforceSyncStatus(
            Function<GitLabWorkforceSyncStatusSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workspacesClusterAgents(
            GitLabNamespaceClusterAgentFilter filter, Paging paging, Function<GitLabClusterAgentSelector, R> selection);
}
