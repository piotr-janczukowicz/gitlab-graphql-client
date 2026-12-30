package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabNamespaceSelector {

    <R extends @Nullable Object> Connection<R> achievements(
            Paging paging, GitLabNamespaceAchievementsFilter filter, Function<GitLabAchievementSelector, R> selection);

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
            GitLabNamespaceAddOnEligibleUsersFilter filter,
            Function<GitLabAddOnUserSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> addOnEligibleUsers(
            GitLabSubscriptionsAddOnType addOnType,
            List<String> addOnPurchaseIds,
            Paging paging,
            Function<GitLabAddOnUserSelector, R> selection);

    @Nullable Double additionalPurchasedStorageSize();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    Connection<String> aiDomainSettings(
            GitLabAiDomainSettingType domainSettingType, Paging paging, GitLabNamespaceAiDomainSettingsFilter filter);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    Connection<String> aiDomainSettings(GitLabAiDomainSettingType domainSettingType, Paging paging);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiSettings(Function<GitLabAiNamespaceSettingsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> approvalPolicies(
            Paging paging,
            GitLabNamespaceApprovalPoliciesFilter filter,
            Function<GitLabApprovalPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> approvalPolicies(
            Paging paging, Function<GitLabApprovalPolicySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R availableFeatures(Function<GitLabNamespaceAvailableFeaturesSelector, R> selection);

    @Nullable String avatarUrl();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean canPushInitialCommit();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ciCdSettings(Function<GitLabCiCdSettingsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> complianceFrameworks(
            Paging paging,
            GitLabNamespaceComplianceFrameworksFilter filter,
            Function<GitLabComplianceFrameworkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> complianceFrameworks(
            Paging paging, Function<GitLabComplianceFrameworkSelector, R> selection);

    @Nullable Boolean containsLockedProjects();

    boolean crossProjectPipelineAvailable();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> customFields(
            Paging paging, GitLabNamespaceCustomFieldsFilter filter, Function<GitLabCustomFieldSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> customFields(
            Paging paging, Function<GitLabCustomFieldSelector, R> selection);

    @Nullable String description();

    @Nullable String descriptionHtml();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean designatedAsCsp();

    String fullName();

    String fullPath();

    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> importSourceUsers(
            Paging paging,
            GitLabNamespaceImportSourceUsersFilter filter,
            Function<GitLabImportSourceUserSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> importSourceUsers(
            Paging paging, Function<GitLabImportSourceUserSelector, R> selection);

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
    <R extends @Nullable Object> @Nullable R markdownPaths(Function<GitLabMarkdownPathsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean mergeRequestsEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R metadata(Function<GitLabNamespaceMetadataSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> milestones(
            Paging paging, GitLabNamespaceMilestonesFilter filter, Function<GitLabMilestoneSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> milestones(
            Paging paging, Function<GitLabMilestoneSelector, R> selection);

    String name();

    <R extends @Nullable Object> @Nullable R namespaceSettings(Function<GitLabNamespaceSettingsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R packageSettings(Function<GitLabPackageSettingsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pagesDeployments(
            Paging paging,
            GitLabNamespacePagesDeploymentsFilter filter,
            Function<GitLabPagesDeploymentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pagesDeployments(
            Paging paging, Function<GitLabPagesDeploymentSelector, R> selection);

    String path();

    <R extends @Nullable Object> Connection<R> pipelineExecutionPolicies(
            Paging paging,
            GitLabNamespacePipelineExecutionPoliciesFilter filter,
            Function<GitLabPipelineExecutionPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineExecutionPolicies(
            Paging paging, Function<GitLabPipelineExecutionPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineExecutionSchedulePolicies(
            Paging paging,
            GitLabNamespacePipelineExecutionSchedulePoliciesFilter filter,
            Function<GitLabPipelineExecutionSchedulePolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineExecutionSchedulePolicies(
            Paging paging, Function<GitLabPipelineExecutionSchedulePolicySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R plan(Function<GitLabNamespacePlanSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R policyStore(Function<GitLabPolicyStoreSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projects(
            Paging paging, GitLabNamespaceProjectsFilter filter, Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projects(Paging paging, Function<GitLabProjectSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.8")
    <R extends @Nullable Object> Connection<R> remoteDevelopmentClusterAgents(
            GitLabNamespaceClusterAgentFilter filter, Paging paging, Function<GitLabClusterAgentSelector, R> selection);

    @Nullable Integer repositorySizeExcessProjectCount();

    @Nullable Boolean requestAccessEnabled();

    <R extends @Nullable Object> R rootNamespace(Function<GitLabNamespaceSelector, R> selection);

    <R extends @Nullable Object> @Nullable R rootStorageStatistics(
            Function<GitLabRootStorageStatisticsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> savedViews(
            Paging paging,
            GitLabNamespaceSavedViewsFilter filter,
            Function<GitLabWorkItemSavedViewTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> savedViews(
            Paging paging, Function<GitLabWorkItemSavedViewTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> scanExecutionPolicies(
            Paging paging,
            GitLabNamespaceScanExecutionPoliciesFilter filter,
            Function<GitLabScanExecutionPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> scanExecutionPolicies(
            Paging paging, Function<GitLabScanExecutionPolicySelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.9")
    <R extends @Nullable Object> Connection<R> scanResultPolicies(
            Paging paging,
            GitLabNamespaceScanResultPoliciesFilter filter,
            Function<GitLabScanResultPolicySelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.9")
    <R extends @Nullable Object> Connection<R> scanResultPolicies(
            Paging paging, Function<GitLabScanResultPolicySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> securityPolicies(
            Paging paging,
            GitLabNamespaceSecurityPoliciesFilter filter,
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

    @Nullable GitLabSharedRunnersSetting sharedRunnersSetting();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R sidebar(Function<GitLabNamespaceSidebarSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> statuses(
            Paging paging, GitLabNamespaceStatusesFilter filter, Function<GitLabWorkItemStatusSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> statuses(
            Paging paging, Function<GitLabWorkItemStatusSelector, R> selection);

    @Nullable Double storageSizeLimit();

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

    @Nullable Double totalRepositorySize();

    @Nullable Double totalRepositorySizeExcess();

    <R extends @Nullable Object> R userPermissions(Function<GitLabNamespacePermissionsSelector, R> selection);

    @Nullable String visibility();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> vulnerabilityManagementPolicies(
            Paging paging,
            GitLabNamespaceVulnerabilityManagementPoliciesFilter filter,
            Function<GitLabVulnerabilityManagementPolicySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> vulnerabilityManagementPolicies(
            Paging paging, Function<GitLabVulnerabilityManagementPolicySelector, R> selection);

    @Nullable String webPath();

    @Nullable String webUrl();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItem(String iid, Function<GitLabWorkItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workItemDescriptionTemplates(
            Paging paging,
            GitLabNamespaceWorkItemDescriptionTemplatesFilter filter,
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

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemStateCounts(
            GitLabNamespaceWorkItemStateCountsFilter filter,
            Function<GitLabWorkItemStateCountsTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemStateCounts(
            Function<GitLabWorkItemStateCountsTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workItemTypes(
            Paging paging,
            GitLabNamespaceWorkItemTypesFilter filter,
            Function<GitLabWorkItemTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workItemTypes(
            Paging paging, Function<GitLabWorkItemTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workItems(
            Paging paging, GitLabNamespaceWorkItemsFilter filter, Function<GitLabWorkItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workItems(Paging paging, Function<GitLabWorkItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> workItemsWidgets(List<String> ids, GitLabNamespaceWorkItemsWidgetsFilter filter);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> workItemsWidgets(List<String> ids);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workspacesClusterAgents(
            GitLabNamespaceClusterAgentFilter filter, Paging paging, Function<GitLabClusterAgentSelector, R> selection);
}
