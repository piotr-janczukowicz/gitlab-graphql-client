package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabProjectSelector {

    @Nullable Double actualRepositorySizeLimit();

    @Nullable String adminEditPath();

    @Nullable String adminShowPath();

    <R extends @Nullable Object> Connection<R> agentConfigurations(
            Paging paging, Function<GitLabAgentConfigurationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiAgentIdentities(
            Paging paging,
            GitLabProjectAiAgentIdentitiesFilter filter,
            Function<GitLabAiAgentIdentitySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiAgentIdentities(
            Paging paging, Function<GitLabAiAgentIdentitySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogItem(
            String id, GitLabProjectAiCatalogItemFilter filter, Function<GitLabAiCatalogItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogItem(
            String id, Function<GitLabAiCatalogItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogItemConsumerForItem(
            String id,
            GitLabProjectAiCatalogItemConsumerForItemFilter filter,
            Function<GitLabAiCatalogItemConsumerSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogItemConsumerForItem(
            String id, Function<GitLabAiCatalogItemConsumerSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiCatalogItems(
            Paging paging,
            GitLabProjectAiCatalogItemsFilter filter,
            Function<GitLabAiCatalogItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiCatalogItems(
            Paging paging, Function<GitLabAiCatalogItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiFlowTriggers(
            Paging paging,
            GitLabProjectAiFlowTriggersFilter filter,
            Function<GitLabAiFlowTriggerTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiFlowTriggers(
            Paging paging, Function<GitLabAiFlowTriggerTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiGovernanceMetrics(
            GitLabProjectAiGovernanceMetricsFilter filter, Function<GitLabAiGovernanceMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiGovernanceMetrics(
            Function<GitLabAiGovernanceMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiGovernanceSessions(
            Paging paging,
            GitLabProjectAiGovernanceSessionsFilter filter,
            Function<GitLabAiGovernanceSessionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiGovernanceSessions(
            Paging paging, Function<GitLabAiGovernanceSessionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiGovernanceToolCalls(
            GitLabProjectAiGovernanceToolCallsFilter filter,
            Function<GitLabAiGovernanceToolCallsReportSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiGovernanceToolCalls(
            Function<GitLabAiGovernanceToolCallsReportSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiMemories(
            Paging paging, GitLabProjectAiMemoriesFilter filter, Function<GitLabAiProjectMemorySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiMemories(
            Paging paging, Function<GitLabAiProjectMemorySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiMetrics(
            GitLabProjectAiMetricsFilter filter, Function<GitLabAiMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiMetrics(Function<GitLabAiMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiUsageData(Function<GitLabAiUsageDataSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiUserMetrics(
            Paging paging, GitLabProjectAiUserMetricsFilter filter, Function<GitLabAiUserMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiUserMetrics(
            Paging paging, Function<GitLabAiUserMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> aiXrayReports(
            Paging paging, Function<GitLabAiXrayReportSelector, R> selection);

    <R extends @Nullable Object> @Nullable R alertManagementAlert(
            GitLabProjectAlertManagementAlertFilter filter, Function<GitLabAlertManagementAlertSelector, R> selection);

    <R extends @Nullable Object> @Nullable R alertManagementAlert(
            Function<GitLabAlertManagementAlertSelector, R> selection);

    <R extends @Nullable Object> @Nullable R alertManagementAlertStatusCounts(
            GitLabProjectAlertManagementAlertStatusCountsFilter filter,
            Function<GitLabAlertManagementAlertStatusCountsTypeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R alertManagementAlertStatusCounts(
            Function<GitLabAlertManagementAlertStatusCountsTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> alertManagementAlerts(
            Paging paging,
            GitLabProjectAlertManagementAlertsFilter filter,
            Function<GitLabAlertManagementAlertSelector, R> selection);

    <R extends @Nullable Object> Connection<R> alertManagementAlerts(
            Paging paging, Function<GitLabAlertManagementAlertSelector, R> selection);

    <R extends @Nullable Object> Connection<R> alertManagementHttpIntegrations(
            Paging paging,
            GitLabProjectAlertManagementHttpIntegrationsFilter filter,
            Function<GitLabAlertManagementHttpIntegrationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> alertManagementHttpIntegrations(
            Paging paging, Function<GitLabAlertManagementHttpIntegrationSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.2")
    <R extends @Nullable Object> Connection<R> alertManagementIntegrations(
            Paging paging,
            GitLabProjectAlertManagementIntegrationsFilter filter,
            Function<GitLabAlertManagementIntegrationSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.2")
    <R extends @Nullable Object> Connection<R> alertManagementIntegrations(
            Paging paging, Function<GitLabAlertManagementIntegrationSelector, R> selection);

    <R extends @Nullable Object> List<R> alertManagementPayloadFields(
            String payloadExample, Function<GitLabAlertManagementPayloadAlertFieldSelector, R> selection);

    @Nullable Boolean allowMergeOnSkippedPipeline();

    boolean allowsMultipleMergeRequestAssignees();

    boolean allowsMultipleMergeRequestReviewers();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R analytics(Function<GitLabAnalyticsSelector, R> selection);

    <R extends @Nullable Object> List<R> analyzerStatuses(
            Function<GitLabAnalyzerProjectStatusTypeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R apiFuzzingCiConfiguration(
            Function<GitLabApiFuzzingCiConfigurationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> approvalPolicies(
            Paging paging,
            GitLabProjectApprovalPoliciesFilter filter,
            Function<GitLabApprovalPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> approvalPolicies(
            Paging paging, Function<GitLabApprovalPolicySelector, R> selection);

    @Nullable Boolean archived();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> ascpComponents(
            Paging paging,
            GitLabProjectAscpComponentsFilter filter,
            Function<GitLabAscpComponentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> ascpComponents(
            Paging paging, Function<GitLabAscpComponentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> ascpScans(
            Paging paging, GitLabProjectAscpScansFilter filter, Function<GitLabAscpScanSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> ascpScans(Paging paging, Function<GitLabAscpScanSelector, R> selection);

    @Nullable Boolean autocloseReferencedIssues();

    <R extends @Nullable Object> List<R> autocompleteUsers(
            GitLabProjectAutocompleteUsersFilter filter, Function<GitLabAutocompletedUserSelector, R> selection);

    <R extends @Nullable Object> List<R> autocompleteUsers(Function<GitLabAutocompletedUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> availableDeployKeys(
            Paging paging,
            GitLabProjectAvailableDeployKeysFilter filter,
            Function<GitLabAccessLevelDeployKeySelector, R> selection);

    <R extends @Nullable Object> Connection<R> availableDeployKeys(
            Paging paging, Function<GitLabAccessLevelDeployKeySelector, R> selection);

    @Nullable String avatarUrl();

    <R extends @Nullable Object> @Nullable R board(String id, Function<GitLabBoardSelector, R> selection);

    <R extends @Nullable Object> Connection<R> boards(
            Paging paging, GitLabProjectBoardsFilter filter, Function<GitLabBoardSelector, R> selection);

    <R extends @Nullable Object> Connection<R> boards(Paging paging, Function<GitLabBoardSelector, R> selection);

    <R extends @Nullable Object> Connection<R> branchRules(
            Paging paging, GitLabProjectBranchRulesFilter filter, Function<GitLabBranchRuleSelector, R> selection);

    <R extends @Nullable Object> Connection<R> branchRules(
            Paging paging, Function<GitLabBranchRuleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R businessLogicScanEstimate(
            Function<GitLabSecurityScanEstimateSelector, R> selection);

    <R extends @Nullable Object> Connection<R> ciAccessAuthorizedAgents(
            Paging paging, Function<GitLabClusterAgentAuthorizationCiAccessSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ciCdSettings(Function<GitLabProjectCiCdSettingSelector, R> selection);

    String ciConfigPathOrDefault();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> ciConfigVariables(
            String ref,
            GitLabProjectCiConfigVariablesFilter filter,
            Function<GitLabCiConfigVariableSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> ciConfigVariables(
            String ref, Function<GitLabCiConfigVariableSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> ciDownstreamProjectSubscriptions(
            Paging paging, Function<GitLabCiProjectSubscriptionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> ciJobTokenAuthLogs(
            Paging paging, Function<GitLabCiJobTokenAuthLogSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ciJobTokenScope(Function<GitLabCiJobTokenScopeTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ciJobTokenScopeAllowlist(
            Function<GitLabCiJobTokenScopeAllowlistSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> ciPipelineCreationInputs(
            String ref,
            GitLabProjectCiPipelineCreationInputsFilter filter,
            Function<GitLabCiInputsSpecSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> ciPipelineCreationInputs(
            String ref, Function<GitLabCiInputsSpecSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ciPipelineCreationRequest(
            String requestId, Function<GitLabCiPipelineCreationRequestSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.6")
    <R extends @Nullable Object> Connection<R> ciSubscribedProjects(
            Paging paging, Function<GitLabCiSubscriptionsProjectSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.6")
    <R extends @Nullable Object> Connection<R> ciSubscriptionsProjects(
            Paging paging, Function<GitLabCiSubscriptionsProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ciTemplate(String name, Function<GitLabCiTemplateSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> ciUpstreamProjectSubscriptions(
            Paging paging, Function<GitLabCiProjectSubscriptionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> ciVariables(
            Paging paging,
            GitLabProjectCiVariablesFilter filter,
            Function<GitLabCiProjectVariableSelector, R> selection);

    <R extends @Nullable Object> Connection<R> ciVariables(
            Paging paging, Function<GitLabCiProjectVariableSelector, R> selection);

    <R extends @Nullable Object> @Nullable R clusterAgent(
            String name, GitLabProjectClusterAgentFilter filter, Function<GitLabClusterAgentSelector, R> selection);

    <R extends @Nullable Object> @Nullable R clusterAgent(
            String name, Function<GitLabClusterAgentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> clusterAgents(
            Paging paging, GitLabProjectClusterAgentsFilter filter, Function<GitLabClusterAgentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> clusterAgents(
            Paging paging, Function<GitLabClusterAgentSelector, R> selection);

    <R extends @Nullable Object> @Nullable R codeCoverageSummary(
            Function<GitLabCodeCoverageSummarySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R commitReferences(
            String commitSha, Function<GitLabCommitReferencesSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> complianceControlStatus(
            Paging paging,
            GitLabProjectComplianceControlStatusFilter filter,
            Function<GitLabProjectComplianceControlStatusTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> complianceControlStatus(
            Paging paging, Function<GitLabProjectComplianceControlStatusTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> complianceFrameworks(
            Paging paging,
            GitLabProjectComplianceFrameworksFilter filter,
            Function<GitLabComplianceFrameworkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> complianceFrameworks(
            Paging paging, Function<GitLabComplianceFrameworkSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> complianceRequirementStatuses(
            Paging paging,
            GitLabProjectComplianceRequirementStatusesFilter filter,
            Function<GitLabProjectComplianceRequirementStatusSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> complianceRequirementStatuses(
            Paging paging, Function<GitLabProjectComplianceRequirementStatusSelector, R> selection);

    <R extends @Nullable Object> Connection<R> complianceStandardsAdherence(
            Paging paging,
            GitLabProjectComplianceStandardsAdherenceFilter filter,
            Function<GitLabComplianceStandardsAdherenceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> complianceStandardsAdherence(
            Paging paging, Function<GitLabComplianceStandardsAdherenceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> componentUsages(
            Paging paging, Function<GitLabCiCatalogResourceComponentUsageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> componentVersions(
            String componentName, Paging paging, Function<GitLabComponentVersionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> components(
            GitLabProjectComponentsFilter filter, Function<GitLabComponentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> components(Function<GitLabComponentSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R containerExpirationPolicy(
            Function<GitLabContainerExpirationPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> containerProtectionRepositoryRules(
            Paging paging, Function<GitLabContainerProtectionRepositoryRuleSelector, R> selection);

    <R extends @Nullable Object> Connection<R> containerProtectionTagRules(
            Paging paging, Function<GitLabContainerProtectionTagRuleSelector, R> selection);

    @Nullable Boolean containerRegistryEnabled();

    <R extends @Nullable Object> Connection<R> containerRepositories(
            Paging paging,
            GitLabProjectContainerRepositoriesFilter filter,
            Function<GitLabContainerRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> containerRepositories(
            Paging paging, Function<GitLabContainerRepositorySelector, R> selection);

    int containerRepositoriesCount();

    @Nullable Boolean containerScanningForRegistryEnabled();

    <R extends @Nullable Object> @Nullable R containerTagsExpirationPolicy(
            Function<GitLabContainerTagsExpirationPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> corpuses(
            Paging paging, Function<GitLabCoverageFuzzingCorpusSelector, R> selection);

    @Nullable Instant createdAt();

    <R extends @Nullable Object> List<R> customAttributes(Function<GitLabCustomAttributeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> customizableDashboardVisualizations(
            Paging paging,
            GitLabProjectCustomizableDashboardVisualizationsFilter filter,
            Function<GitLabCustomizableDashboardVisualizationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> customizableDashboardVisualizations(
            Paging paging, Function<GitLabCustomizableDashboardVisualizationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> customizableDashboards(
            Paging paging,
            GitLabProjectCustomizableDashboardsFilter filter,
            Function<GitLabCustomizableDashboardSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> customizableDashboards(
            Paging paging, Function<GitLabCustomizableDashboardSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R dapFactoryConfiguration(
            Function<GitLabDapFactoryConfigurationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R dapFactoryConfigurationValidation(
            String content, Function<GitLabDapFactoryValidationResultSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastProfile(
            String id, GitLabProjectDastProfileFilter filter, Function<GitLabDastProfileSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastProfile(String id, Function<GitLabDastProfileSelector, R> selection);

    <R extends @Nullable Object> Connection<R> dastProfiles(
            Paging paging, GitLabProjectDastProfilesFilter filter, Function<GitLabDastProfileSelector, R> selection);

    <R extends @Nullable Object> Connection<R> dastProfiles(
            Paging paging, Function<GitLabDastProfileSelector, R> selection);

    <R extends @Nullable Object> Connection<R> dastScannerProfiles(
            Paging paging, Function<GitLabDastScannerProfileSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastSiteProfile(
            String id, Function<GitLabDastSiteProfileSelector, R> selection);

    <R extends @Nullable Object> Connection<R> dastSiteProfiles(
            Paging paging, Function<GitLabDastSiteProfileSelector, R> selection);

    <R extends @Nullable Object> Connection<R> dastSiteValidations(
            Paging paging,
            GitLabProjectDastSiteValidationsFilter filter,
            Function<GitLabDastSiteValidationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> dastSiteValidations(
            Paging paging, Function<GitLabDastSiteValidationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dataTransfer(
            GitLabProjectDataTransferFilter filter, Function<GitLabProjectDataTransferSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dataTransfer(Function<GitLabProjectDataTransferSelector, R> selection);

    <R extends @Nullable Object> @Nullable R defaultMergeRequestTarget(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> dependencies(
            Paging paging, GitLabProjectDependenciesFilter filter, Function<GitLabDependencySelector, R> selection);

    <R extends @Nullable Object> Connection<R> dependencies(
            Paging paging, Function<GitLabDependencySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R dependencyFirewallActivitySummary(
            GitLabProjectDependencyFirewallActivitySummaryFilter filter,
            Function<GitLabDependencyFirewallActivitySummarySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R dependencyFirewallActivitySummary(
            Function<GitLabDependencyFirewallActivitySummarySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> dependencyFirewallRuleActivity(
            GitLabProjectDependencyFirewallRuleActivityFilter filter,
            Function<GitLabDependencyFirewallRuleActivitySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> dependencyFirewallRuleActivity(
            Function<GitLabDependencyFirewallRuleActivitySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R dependencyPaths(
            String occurrence,
            GitLabProjectDependencyPathsFilter filter,
            Function<GitLabDependencyPathPageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R dependencyPaths(
            String occurrence, Function<GitLabDependencyPathPageSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dependencyProxyPackagesSetting(
            Function<GitLabDependencyProxyPackagesSettingSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> dependencyTrackedRefs(
            String componentVersionId,
            Paging paging,
            GitLabProjectDependencyTrackedRefsFilter filter,
            Function<GitLabDependencyTrackedRefSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> dependencyTrackedRefs(
            String componentVersionId, Paging paging, Function<GitLabDependencyTrackedRefSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deployment(String iid, Function<GitLabDeploymentSelector, R> selection);

    @Nullable String description();

    @Nullable String descriptionHtml();

    <R extends @Nullable Object> @Nullable R detailedImportStatus(
            Function<GitLabDetailedImportStatusSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dora(Function<GitLabDoraSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean duoAgenticChatAvailable();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean duoClassicChatAvailable();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabDuoCodeReviewLevel duoCodeReviewDefaultLevel();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean duoCodeSuggestionsEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R duoContextExclusionSettings(
            Function<GitLabDuoContextExclusionSettingsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean duoDependencyBumpBreakingChangesAvailable();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean duoFeaturesEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> duoMcpServerNames();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer duoMcpServersCount();

    <R extends @Nullable Object> Connection<R> duoWorkflowEvents(
            String workflowId, Paging paging, Function<GitLabDuoWorkflowEventSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean duoWorkflowRunnerAvailable();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> duoWorkflowSessionArtifacts(
            Paging paging,
            GitLabProjectDuoWorkflowSessionArtifactsFilter filter,
            Function<GitLabDuoWorkflowSessionArtifactSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> duoWorkflowSessionArtifacts(
            Paging paging, Function<GitLabDuoWorkflowSessionArtifactSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R duoWorkflowStatusCheck(
            Function<GitLabDuoWorkflowEnablementSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String duoWorkflowUsableRunnerType();

    <R extends @Nullable Object> Connection<R> duoWorkflowWorkflows(
            Paging paging,
            GitLabProjectDuoWorkflowWorkflowsFilter filter,
            Function<GitLabDuoWorkflowSelector, R> selection);

    <R extends @Nullable Object> Connection<R> duoWorkflowWorkflows(
            Paging paging, Function<GitLabDuoWorkflowSelector, R> selection);

    String editPath();

    <R extends @Nullable Object> @Nullable R environment(
            GitLabProjectEnvironmentFilter filter, Function<GitLabEnvironmentSelector, R> selection);

    <R extends @Nullable Object> @Nullable R environment(Function<GitLabEnvironmentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> environments(
            Paging paging, GitLabProjectEnvironmentsFilter filter, Function<GitLabEnvironmentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> environments(
            Paging paging, Function<GitLabEnvironmentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String exploreCatalogPath();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R flowMetrics(
            Function<GitLabProjectValueStreamAnalyticsFlowMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R forkDetails(
            GitLabProjectForkDetailsFilter filter, Function<GitLabForkDetailsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R forkDetails(Function<GitLabForkDetailsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> forkTargets(
            Paging paging, GitLabProjectForkTargetsFilter filter, Function<GitLabNamespaceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> forkTargets(
            Paging paging, Function<GitLabNamespaceSelector, R> selection);

    <R extends @Nullable Object> @Nullable R forkedFrom(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R forkingAccessLevel(
            Function<GitLabProjectFeatureAccessSelector, R> selection);

    int forksCount();

    String fullPath();

    <R extends @Nullable Object> @Nullable R gitlabSubscriptionsPreviewBillableUserChange(
            GitLabSubscriptionsUserRole role,
            GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilter filter,
            Function<GitLabPreviewBillableUserChangeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R gitlabSubscriptionsPreviewBillableUserChange(
            GitLabSubscriptionsUserRole role, Function<GitLabPreviewBillableUserChangeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R googleCloudArtifactRegistryRepository(
            Function<GitLabGoogleCloudArtifactRegistryRepositorySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R governSettingsPreview(
            Function<GitLabGovernSettingsPreviewSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.3")
    <R extends @Nullable Object> @Nullable R grafanaIntegration(
            Function<GitLabGrafanaIntegrationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R group(Function<GitLabGroupSelector, R> selection);

    boolean hasJiraVulnerabilityIssueCreationEnabled();

    @Nullable String httpUrlToRepo();

    String id();

    @Nullable String importStatus();

    <R extends @Nullable Object> Connection<R> incidentManagementEscalationPolicies(
            Paging paging,
            GitLabProjectIncidentManagementEscalationPoliciesFilter filter,
            Function<GitLabEscalationPolicyTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> incidentManagementEscalationPolicies(
            Paging paging, Function<GitLabEscalationPolicyTypeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R incidentManagementEscalationPolicy(
            String id,
            GitLabProjectIncidentManagementEscalationPolicyFilter filter,
            Function<GitLabEscalationPolicyTypeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R incidentManagementEscalationPolicy(
            String id, Function<GitLabEscalationPolicyTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> incidentManagementOncallSchedules(
            Paging paging,
            GitLabProjectIncidentManagementOncallSchedulesFilter filter,
            Function<GitLabIncidentManagementOncallScheduleSelector, R> selection);

    <R extends @Nullable Object> Connection<R> incidentManagementOncallSchedules(
            Paging paging, Function<GitLabIncidentManagementOncallScheduleSelector, R> selection);

    <R extends @Nullable Object> @Nullable R incidentManagementTimelineEvent(
            String incidentId, String id, Function<GitLabTimelineEventTypeSelector, R> selection);

    <R extends @Nullable Object> List<R> incidentManagementTimelineEventTags(
            Function<GitLabTimelineEventTagTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> incidentManagementTimelineEvents(
            String incidentId, Paging paging, Function<GitLabTimelineEventTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> inheritedCiVariables(
            Paging paging,
            GitLabProjectInheritedCiVariablesFilter filter,
            Function<GitLabInheritedCiVariableSelector, R> selection);

    <R extends @Nullable Object> Connection<R> inheritedCiVariables(
            Paging paging, Function<GitLabInheritedCiVariableSelector, R> selection);

    @Nullable Boolean isCatalogResource();

    boolean isForked();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean isPublished();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean isSelfArchived();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean isSelfDeletionInProgress();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean isSelfDeletionScheduled();

    <R extends @Nullable Object> @Nullable R issue(
            GitLabProjectIssueFilter filter, Function<GitLabIssueSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issue(Function<GitLabIssueSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueStatusCounts(
            GitLabProjectIssueStatusCountsFilter filter, Function<GitLabIssueStatusCountsTypeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueStatusCounts(
            Function<GitLabIssueStatusCountsTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issues(
            Paging paging, GitLabProjectIssuesFilter filter, Function<GitLabIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issues(Paging paging, Function<GitLabIssueSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issuesAccessLevel(
            Function<GitLabProjectFeatureAccessSelector, R> selection);

    @Nullable Boolean issuesEnabled();

    <R extends @Nullable Object> Connection<R> iterationCadences(
            Paging paging,
            GitLabProjectIterationCadencesFilter filter,
            Function<GitLabIterationCadenceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> iterationCadences(
            Paging paging, Function<GitLabIterationCadenceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> iterations(
            Paging paging, GitLabProjectIterationsFilter filter, Function<GitLabIterationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> iterations(
            Paging paging, Function<GitLabIterationSelector, R> selection);

    @Nullable String jiraImportStatus();

    <R extends @Nullable Object> Connection<R> jiraImports(
            Paging paging, Function<GitLabJiraImportSelector, R> selection);

    <R extends @Nullable Object> @Nullable R job(String id, Function<GitLabCiJobSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> jobAnalytics(
            Paging paging, GitLabProjectJobAnalyticsFilter filter, Function<GitLabCiJobAnalyticsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> jobAnalytics(
            Paging paging, Function<GitLabCiJobAnalyticsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> jobs(
            Paging paging, GitLabProjectJobsFilter filter, Function<GitLabCiJobSelector, R> selection);

    <R extends @Nullable Object> Connection<R> jobs(Paging paging, Function<GitLabCiJobSelector, R> selection);

    @Nullable Boolean jobsEnabled();

    <R extends @Nullable Object> @Nullable R label(String title, Function<GitLabLabelSelector, R> selection);

    <R extends @Nullable Object> Connection<R> labels(
            Paging paging, GitLabProjectLabelsFilter filter, Function<GitLabLabelSelector, R> selection);

    <R extends @Nullable Object> Connection<R> labels(Paging paging, Function<GitLabLabelSelector, R> selection);

    <R extends @Nullable Object> List<R> languages(Function<GitLabRepositoryLanguageSelector, R> selection);

    @Nullable Instant lastActivityAt();

    @Nullable Boolean lfsEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R licensedFeatureAvailability(
            GitLabLicensedFeature feature, Function<GitLabLicensedFeatureAvailabilitySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean markedForDeletion();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Instant markedForDeletionOn();

    <R extends @Nullable Object> R maxAccessLevel(Function<GitLabAccessLevelSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> memberRoles(
            Paging paging, GitLabProjectMemberRolesFilter filter, Function<GitLabMemberRoleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> memberRoles(
            Paging paging, Function<GitLabMemberRoleSelector, R> selection);

    @Nullable String mergeCommitTemplate();

    <R extends @Nullable Object> @Nullable R mergeRequest(
            String iid, Function<GitLabMergeRequestSelector, R> selection);

    @Nullable String mergeRequestTitleRegex();

    @Nullable String mergeRequestTitleRegexDescription();

    <R extends @Nullable Object> Connection<R> mergeRequests(
            Paging paging, GitLabProjectMergeRequestsFilter filter, Function<GitLabMergeRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> mergeRequests(
            Paging paging, Function<GitLabMergeRequestSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestsAccessLevel(
            Function<GitLabProjectFeatureAccessSelector, R> selection);

    @Nullable Boolean mergeRequestsDefaultTargetSelf();

    boolean mergeRequestsDisableCommittersApproval();

    @Nullable Boolean mergeRequestsEnabled();

    @Nullable Boolean mergeRequestsFfOnlyEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> mergeTrains(
            Paging paging, GitLabProjectMergeTrainsFilter filter, Function<GitLabMergeTrainSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> mergeTrains(
            Paging paging, Function<GitLabMergeTrainSelector, R> selection);

    <R extends @Nullable Object> Connection<R> milestones(
            Paging paging, GitLabProjectMilestonesFilter filter, Function<GitLabMilestoneSelector, R> selection);

    <R extends @Nullable Object> Connection<R> milestones(
            Paging paging, Function<GitLabMilestoneSelector, R> selection);

    <R extends @Nullable Object> Connection<R> mlExperiments(
            Paging paging, GitLabProjectMlExperimentsFilter filter, Function<GitLabMlExperimentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> mlExperiments(
            Paging paging, Function<GitLabMlExperimentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> mlModels(
            Paging paging, GitLabProjectMlModelsFilter filter, Function<GitLabMlModelSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> mlModels(Paging paging, Function<GitLabMlModelSelector, R> selection);

    String name();

    String nameWithNamespace();

    <R extends @Nullable Object> @Nullable R namespace(Function<GitLabNamespaceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> nestedEnvironments(
            Paging paging,
            GitLabProjectNestedEnvironmentsFilter filter,
            Function<GitLabNestedEnvironmentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> nestedEnvironments(
            Paging paging, Function<GitLabNestedEnvironmentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> newMergeRequestPipelines(
            String sourceBranch,
            Paging paging,
            GitLabProjectNewMergeRequestPipelinesFilter filter,
            Function<GitLabPipelineSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> newMergeRequestPipelines(
            String sourceBranch, Paging paging, Function<GitLabPipelineSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> observabilityLogsLinks(
            Paging paging,
            GitLabProjectObservabilityLogsLinksFilter filter,
            Function<GitLabObservabilityLogSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> observabilityLogsLinks(
            Paging paging, Function<GitLabObservabilityLogSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> observabilityMetricsLinks(
            Paging paging,
            GitLabProjectObservabilityMetricsLinksFilter filter,
            Function<GitLabObservabilityMetricSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> observabilityMetricsLinks(
            Paging paging, Function<GitLabObservabilityMetricSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> observabilityTracesLinks(
            Paging paging,
            GitLabProjectObservabilityTracesLinksFilter filter,
            Function<GitLabObservabilityTraceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> observabilityTracesLinks(
            Paging paging, Function<GitLabObservabilityTraceSelector, R> selection);

    @Nullable Boolean onlyAllowMergeIfAllDiscussionsAreResolved();

    @Nullable Boolean onlyAllowMergeIfAllStatusChecksPassed();

    @Nullable Boolean onlyAllowMergeIfPipelineSucceeds();

    @Nullable Integer openIssuesCount();

    @Nullable Integer openMergeRequestsCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R orbit(Function<GitLabOrbitNamespaceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> packages(
            Paging paging, GitLabProjectPackagesFilter filter, Function<GitLabPackageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> packages(Paging paging, Function<GitLabPackageSelector, R> selection);

    <R extends @Nullable Object> @Nullable R packagesCleanupPolicy(
            Function<GitLabPackagesCleanupPolicySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> packagesProtectionRules(
            Paging paging, Function<GitLabPackagesProtectionRuleSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pagesDeployments(
            Paging paging,
            GitLabProjectPagesDeploymentsFilter filter,
            Function<GitLabPagesDeploymentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pagesDeployments(
            Paging paging, Function<GitLabPagesDeploymentSelector, R> selection);

    boolean pagesForceHttps();

    boolean pagesUseUniqueDomain();

    String path();

    <R extends @Nullable Object> Connection<R> pathLocks(
            Paging paging, GitLabProjectPathLocksFilter filter, Function<GitLabPathLockSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pathLocks(Paging paging, Function<GitLabPathLockSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pendingMemberApprovals(
            Paging paging, Function<GitLabMemberApprovalSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String permanentDeletionDate();

    <R extends @Nullable Object> @Nullable R pipeline(
            GitLabProjectPipelineFilter filter, Function<GitLabPipelineSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pipeline(Function<GitLabPipelineSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pipelineAnalytics(
            GitLabProjectPipelineAnalyticsFilter filter, Function<GitLabPipelineAnalyticsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pipelineAnalytics(Function<GitLabPipelineAnalyticsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pipelineCounts(
            GitLabProjectPipelineCountsFilter filter, Function<GitLabPipelineCountsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pipelineCounts(Function<GitLabPipelineCountsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineExecutionPolicies(
            Paging paging,
            GitLabProjectPipelineExecutionPoliciesFilter filter,
            Function<GitLabPipelineExecutionPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineExecutionPolicies(
            Paging paging, Function<GitLabPipelineExecutionPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineExecutionSchedulePolicies(
            Paging paging,
            GitLabProjectPipelineExecutionSchedulePoliciesFilter filter,
            Function<GitLabPipelineExecutionSchedulePolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineExecutionSchedulePolicies(
            Paging paging, Function<GitLabPipelineExecutionSchedulePolicySelector, R> selection);

    <R extends @Nullable Object> @Nullable R pipelineScheduleStatusCounts(
            Function<GitLabPipelineScheduleStatusCountSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineSchedules(
            Paging paging,
            GitLabProjectPipelineSchedulesFilter filter,
            Function<GitLabPipelineScheduleSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineSchedules(
            Paging paging, Function<GitLabPipelineScheduleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> pipelineTriggers(
            Paging paging, Function<GitLabPipelineTriggerSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelines(
            Paging paging, GitLabProjectPipelinesFilter filter, Function<GitLabPipelineSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelines(Paging paging, Function<GitLabPipelineSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R policyStore(Function<GitLabPolicyStoreSelector, R> selection);

    @Nullable Boolean preReceiveSecretDetectionEnabled();

    boolean preventMergeWithoutJiraIssueEnabled();

    @Nullable Boolean printingMergeRequestLinkEnabled();

    <R extends @Nullable Object> Connection<R> projectMembers(
            Paging paging,
            GitLabProjectProjectMembersFilter filter,
            Function<GitLabMemberInterfaceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projectMembers(
            Paging paging, Function<GitLabMemberInterfaceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R projectPlanLimits(Function<GitLabProjectPlanLimitsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> protectableBranches();

    @Nullable Boolean publicJobs();

    <R extends @Nullable Object> @Nullable R pushRules(Function<GitLabPushRulesSelector, R> selection);

    <R extends @Nullable Object> Connection<R> recentIssueBoards(
            Paging paging, Function<GitLabBoardSelector, R> selection);

    <R extends @Nullable Object> @Nullable R release(String tagName, Function<GitLabReleaseSelector, R> selection);

    <R extends @Nullable Object> Connection<R> releases(
            Paging paging, GitLabProjectReleasesFilter filter, Function<GitLabReleaseSelector, R> selection);

    <R extends @Nullable Object> Connection<R> releases(Paging paging, Function<GitLabReleaseSelector, R> selection);

    @Nullable Boolean removeSourceBranchAfterMerge();

    <R extends @Nullable Object> @Nullable R repository(Function<GitLabRepositorySelector, R> selection);

    @Nullable Double repositorySizeExcess();

    @Nullable Boolean requestAccessEnabled();

    <R extends @Nullable Object> @Nullable R requirement(
            GitLabProjectRequirementFilter filter, Function<GitLabRequirementSelector, R> selection);

    <R extends @Nullable Object> @Nullable R requirement(Function<GitLabRequirementSelector, R> selection);

    <R extends @Nullable Object> @Nullable R requirementStatesCount(
            Function<GitLabRequirementStatesCountSelector, R> selection);

    <R extends @Nullable Object> Connection<R> requirements(
            Paging paging, GitLabProjectRequirementsFilter filter, Function<GitLabRequirementSelector, R> selection);

    <R extends @Nullable Object> Connection<R> requirements(
            Paging paging, Function<GitLabRequirementSelector, R> selection);

    <R extends @Nullable Object> @Nullable R rootGroup(Function<GitLabGroupSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R runnerCloudProvisioning(
            GitLabCiRunnerCloudProvider provider,
            String cloudProjectId,
            Function<GitLabCiRunnerCloudProvisioningSelector, R> selection);

    <R extends @Nullable Object> Connection<R> runners(
            Paging paging, GitLabProjectRunnersFilter filter, Function<GitLabCiRunnerSelector, R> selection);

    <R extends @Nullable Object> Connection<R> runners(Paging paging, Function<GitLabCiRunnerSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sastCiConfiguration(
            Function<GitLabSastCiConfigurationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> savedReplies(
            Paging paging, Function<GitLabProjectSavedReplySelector, R> selection);

    <R extends @Nullable Object> @Nullable R savedReply(
            String id, Function<GitLabProjectSavedReplySelector, R> selection);

    <R extends @Nullable Object> Connection<R> scanExecutionPolicies(
            Paging paging,
            GitLabProjectScanExecutionPoliciesFilter filter,
            Function<GitLabScanExecutionPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> scanExecutionPolicies(
            Paging paging, Function<GitLabScanExecutionPolicySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> scanProfileStatuses(
            Function<GitLabScanProfileProjectStatusSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.9")
    <R extends @Nullable Object> Connection<R> scanResultPolicies(
            Paging paging,
            GitLabProjectScanResultPoliciesFilter filter,
            Function<GitLabScanResultPolicySelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.9")
    <R extends @Nullable Object> Connection<R> scanResultPolicies(
            Paging paging, Function<GitLabScanResultPolicySelector, R> selection);

    @Nullable Boolean secretPushProtectionEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> securityAttributes(
            Paging paging, Function<GitLabSecurityAttributeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> securityCategories(Function<GitLabSecurityCategorySelector, R> selection);

    @Nullable String securityConfigurationPath();

    @Nullable String securityDashboardPath();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityExclusion(
            String id,
            GitLabProjectSecurityExclusionFilter filter,
            Function<GitLabProjectSecurityExclusionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityExclusion(
            String id, Function<GitLabProjectSecurityExclusionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> securityExclusions(
            Paging paging,
            GitLabProjectSecurityExclusionsFilter filter,
            Function<GitLabProjectSecurityExclusionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> securityExclusions(
            Paging paging, Function<GitLabProjectSecurityExclusionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityMetrics(
            GitLabProjectSecurityMetricsFilter filter, Function<GitLabSecurityMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityMetrics(Function<GitLabSecurityMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> securityPolicies(
            Paging paging,
            GitLabProjectSecurityPoliciesFilter filter,
            Function<GitLabSecurityPolicyTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> securityPolicies(
            Paging paging, Function<GitLabSecurityPolicyTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> securityPolicyEligibleProjects(
            Paging paging,
            GitLabProjectSecurityPolicyEligibleProjectsFilter filter,
            Function<GitLabProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> securityPolicyEligibleProjects(
            Paging paging, Function<GitLabProjectSelector, R> selection);

    @Nullable Boolean securityPolicyPipelineMustSucceed();

    <R extends @Nullable Object> @Nullable R securityPolicyProject(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> securityPolicyProjectLinkedGroups(
            Paging paging,
            GitLabProjectSecurityPolicyProjectLinkedGroupsFilter filter,
            Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> securityPolicyProjectLinkedGroups(
            Paging paging, Function<GitLabGroupSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.4")
    <R extends @Nullable Object> Connection<R> securityPolicyProjectLinkedNamespaces(
            Paging paging, Function<GitLabNamespaceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> securityPolicyProjectLinkedProjects(
            Paging paging, Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> securityPolicyProjectSuggestions(
            String search,
            Paging paging,
            GitLabProjectSecurityPolicyProjectSuggestionsFilter filter,
            Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> securityPolicyProjectSuggestions(
            String search, Paging paging, Function<GitLabProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> securityScanProfiles(Function<GitLabScanProfileTypeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityScanners(Function<GitLabSecurityScannersSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> securityTrackedRefs(
            Paging paging,
            GitLabProjectSecurityTrackedRefsFilter filter,
            Function<GitLabSecurityTrackedRefSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> securityTrackedRefs(
            Paging paging, Function<GitLabSecurityTrackedRefSelector, R> selection);

    <R extends @Nullable Object> List<R> securityTrainingProviders(
            GitLabProjectSecurityTrainingProvidersFilter filter,
            Function<GitLabProjectSecurityTrainingSelector, R> selection);

    <R extends @Nullable Object> List<R> securityTrainingProviders(
            Function<GitLabProjectSecurityTrainingSelector, R> selection);

    <R extends @Nullable Object> List<R> securityTrainingUrls(
            List<String> identifierExternalIds,
            GitLabProjectSecurityTrainingUrlsFilter filter,
            Function<GitLabSecurityTrainingUrlSelector, R> selection);

    <R extends @Nullable Object> List<R> securityTrainingUrls(
            List<String> identifierExternalIds, Function<GitLabSecurityTrainingUrlSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sentryDetailedError(
            String id, Function<GitLabSentryDetailedErrorSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sentryErrors(Function<GitLabSentryErrorCollectionSelector, R> selection);

    @Nullable String serviceDeskAddress();

    @Nullable Boolean serviceDeskEnabled();

    <R extends @Nullable Object> Connection<R> services(
            Paging paging, GitLabProjectServicesFilter filter, Function<GitLabServiceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> services(Paging paging, Function<GitLabServiceSelector, R> selection);

    @Nullable Boolean sharedRunnersEnabled();

    <R extends @Nullable Object> Connection<R> snippets(
            Paging paging, GitLabProjectSnippetsFilter filter, Function<GitLabSnippetSelector, R> selection);

    <R extends @Nullable Object> Connection<R> snippets(Paging paging, Function<GitLabSnippetSelector, R> selection);

    @Nullable Boolean snippetsEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R softwareFactoryConfiguration(
            Function<GitLabAiCatalogSoftwareFactoryConfigurationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> softwareFactoryStages(
            Function<GitLabProjectSoftwareFactoryStageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sourcedMergeRequests(
            List<String> sourceBranches,
            Paging paging,
            GitLabProjectSourcedMergeRequestsFilter filter,
            Function<GitLabMergeRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sourcedMergeRequests(
            List<String> sourceBranches, Paging paging, Function<GitLabMergeRequestSelector, R> selection);

    @Nullable String squashCommitTemplate();

    boolean squashReadOnly();

    @Nullable String sshUrlToRepo();

    int starCount();

    <R extends @Nullable Object> @Nullable R statistics(Function<GitLabProjectStatisticsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R statisticsDetailsPaths(
            Function<GitLabProjectStatisticsRedirectSelector, R> selection);

    @Nullable String suggestionCommitMessage();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "13.12")
    @Nullable String tagList();

    <R extends @Nullable Object> Connection<R> targetBranchRules(
            Paging paging, Function<GitLabProjectTargetBranchRuleSelector, R> selection);

    <R extends @Nullable Object> @Nullable R terraformState(
            String name, Function<GitLabTerraformStateSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> terraformStateProtectionRules(
            Paging paging, Function<GitLabTerraformStateProtectionRuleSelector, R> selection);

    <R extends @Nullable Object> Connection<R> terraformStates(
            Paging paging, Function<GitLabTerraformStateSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> timelogCategories(
            Paging paging, Function<GitLabTimeTrackingTimelogCategorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> timelogs(
            Paging paging, GitLabProjectTimelogsFilter filter, Function<GitLabTimelogSelector, R> selection);

    <R extends @Nullable Object> Connection<R> timelogs(Paging paging, Function<GitLabTimelogSelector, R> selection);

    List<String> topics();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String trackingKey();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean transferInProgress();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R triageAndRemediationCoverage(
            Function<GitLabTriageAndRemediationCoverageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    Connection<String> unprotectedBranches(Paging paging, GitLabProjectUnprotectedBranchesFilter filter);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    Connection<String> unprotectedBranches(Paging paging);

    @Nullable Instant updatedAt();

    <R extends @Nullable Object> Connection<R> userAccessAuthorizedAgents(
            Paging paging, Function<GitLabClusterAgentAuthorizationUserAccessSelector, R> selection);

    <R extends @Nullable Object> R userPermissions(Function<GitLabProjectPermissionsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R valueStreamAnalytics(
            Function<GitLabValueStreamAnalyticsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R valueStreamDashboardUsageOverview(
            GitLabTimeframe timeframe,
            GitLabValueStreamDashboardProjectLevelMetric identifier,
            Function<GitLabValueStreamDashboardCountSelector, R> selection);

    <R extends @Nullable Object> Connection<R> valueStreams(
            Paging paging, GitLabProjectValueStreamsFilter filter, Function<GitLabValueStreamSelector, R> selection);

    <R extends @Nullable Object> Connection<R> valueStreams(
            Paging paging, Function<GitLabValueStreamSelector, R> selection);

    @Nullable String visibility();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> visibleForks(
            Paging paging, GitLabProjectVisibleForksFilter filter, Function<GitLabProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> visibleForks(
            Paging paging, Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> vulnerabilities(
            Paging paging,
            GitLabProjectVulnerabilitiesFilter filter,
            Function<GitLabVulnerabilitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> vulnerabilities(
            Paging paging, Function<GitLabVulnerabilitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> vulnerabilitiesCountByDay(
            LocalDate startDate,
            LocalDate endDate,
            Paging paging,
            Function<GitLabVulnerabilitiesCountByDaySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> vulnerabilityArchives(
            Function<GitLabVulnerabilityArchiveSelector, R> selection);

    List<String> vulnerabilityIdentifierSearch(String name);

    <R extends @Nullable Object> Connection<R> vulnerabilityImages(
            Paging paging, Function<GitLabVulnerabilityContainerImageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R vulnerabilityManagementBundleTrial(
            Function<GitLabVulnerabilityManagementBundleTrialSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> vulnerabilityManagementPolicies(
            Paging paging,
            GitLabProjectVulnerabilityManagementPoliciesFilter filter,
            Function<GitLabVulnerabilityManagementPolicySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> vulnerabilityManagementPolicies(
            Paging paging, Function<GitLabVulnerabilityManagementPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> vulnerabilityScanners(
            Paging paging, Function<GitLabVulnerabilityScannerSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilitySeveritiesCount(
            GitLabProjectVulnerabilitySeveritiesCountFilter filter,
            Function<GitLabVulnerabilitySeveritiesCountSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilitySeveritiesCount(
            Function<GitLabVulnerabilitySeveritiesCountSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilityStatistic(
            Function<GitLabVulnerabilityStatisticTypeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilityWorkflowExecution(
            GitLabVulnerabilityDuoWorkflow workflow,
            GitLabProjectVulnerabilityWorkflowExecutionFilter filter,
            Function<GitLabVulnerabilityWorkflowExecutionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilityWorkflowExecution(
            GitLabVulnerabilityDuoWorkflow workflow,
            Function<GitLabVulnerabilityWorkflowExecutionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean webBasedCommitSigningEnabled();

    String webPath();

    @Nullable String webUrl();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R webhook(String id, Function<GitLabProjectHookSelector, R> selection);

    @Nullable Boolean wikiEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> wikiPages(
            Paging paging, GitLabProjectWikiPagesFilter filter, Function<GitLabWikiPageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> wikiPages(Paging paging, Function<GitLabWikiPageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemStateCounts(
            GitLabProjectWorkItemStateCountsFilter filter,
            Function<GitLabWorkItemStateCountsTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemStateCounts(
            Function<GitLabWorkItemStateCountsTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> workItemTypes(
            Paging paging, GitLabProjectWorkItemTypesFilter filter, Function<GitLabWorkItemTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> workItemTypes(
            Paging paging, Function<GitLabWorkItemTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workItems(
            Paging paging, GitLabProjectWorkItemsFilter filter, Function<GitLabWorkItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workItems(Paging paging, Function<GitLabWorkItemSelector, R> selection);
}
