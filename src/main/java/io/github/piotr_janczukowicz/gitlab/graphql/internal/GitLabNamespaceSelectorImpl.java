package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAchievementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiDomainSettingType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiNamespaceSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAssigneeWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCdSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkFilters;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHealthStatusFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHierarchyFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSourceUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSourceUserStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSearchableField;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLicensedFeature;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLicensedFeatureAvailabilitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMarkdownPathsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceAchievementsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceAchievementsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceAddOnEligibleUsersFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceAddOnEligibleUsersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceAiDomainSettingsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceAiDomainSettingsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceApprovalPoliciesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceApprovalPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceAvailableFeaturesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceClusterAgentFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceComplianceFrameworksFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceComplianceFrameworksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceCustomFieldsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceCustomFieldsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceImportSourceUsersFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceImportSourceUsersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceMilestonesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceMilestonesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacePagesDeploymentsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacePagesDeploymentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacePipelineExecutionPoliciesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacePipelineExecutionPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacePipelineExecutionSchedulePoliciesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacePipelineExecutionSchedulePoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacePlanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceProjectSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceProjectsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSavedViewsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSavedViewsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceScanExecutionPoliciesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceScanExecutionPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceScanResultPoliciesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceScanResultPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSecurityPoliciesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSecurityPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSidebarSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceStatusesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceStatusesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceVulnerabilityManagementPoliciesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceVulnerabilityManagementPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceWorkItemDescriptionTemplatesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceWorkItemDescriptionTemplatesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceWorkItemStateCountsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceWorkItemStateCountsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceWorkItemTypesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceWorkItemTypesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceWorkItemsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceWorkItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceWorkItemsWidgetsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceWorkItemsWidgetsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacesLinkPathsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNegatedWorkItemFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPagesDeploymentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionSchedulePolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProgressFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseTagWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementLegacyFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRootStorageStatisticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanExecutionPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanResultPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyLimitsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyRelationType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityReportTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSharedRunnersSetting;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSourceUserSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionHistorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionsAddOnType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionsUserSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeTrackingTimelogCategorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeframe;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedWorkItemFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVerificationStatusFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityManagementPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWeightWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDescriptionTemplateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemLifecycleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemMoveTargetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemParentWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemRelativeDateFiltersInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSavedViewTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStateCountsTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCustomFieldFilterInputType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetStatusFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemsSavedViewsSort;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabNamespaceSelectorImpl implements GitLabNamespaceSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_SECURITY_POLICY_RELATION_TYPE = "SecurityPolicyRelationType";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String TYPE_TIMEFRAME = "Timeframe";
    private static final String TYPE_TIME = "Time";
    private static final String TYPE_WORK_ITEM_ID_NON_NULL_LIST = "[WorkItemID!]";
    private static final String TYPE_STRING_NON_NULL_LIST = "[String!]";
    private static final String PARAM_PAGING = "paging";
    private static final String PARAM_FILTER = "filter";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_IDS = "ids";
    private static final String SORT = "sort";
    private static final String SEARCH = "search";
    private static final String RELATIONSHIP = "relationship";
    private static final String INCLUDE_UNSCOPED = "includeUnscoped";
    private static final String DEDUPLICATE_POLICIES = "deduplicatePolicies";
    private static final String PARAM_ID = "id";
    private static final String TIMEFRAME = "timeframe";
    private static final String STATE = "state";
    private static final String INCLUDE_ANCESTORS = "includeAncestors";
    private static final String INCLUDE_DESCENDANTS = "includeDescendants";
    private static final String PARAM_NAME = "name";
    private static final String INCLUDE_ARCHIVED = "includeArchived";
    private static final String PARAM_IID = "iid";

    private final Cursor cursor;

    GitLabNamespaceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> achievements(
            final Paging paging,
            final GitLabNamespaceAchievementsFilter filter,
            final Function<GitLabAchievementSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "achievements",
                child -> selection.apply(new GitLabAchievementSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_IDS, "[AchievementsAchievementID!]", filter.ids()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> achievements(
            final Paging paging, final Function<GitLabAchievementSelector, R> selection) {
        return achievements(
                paging, GitLabNamespaceAchievementsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String achievementsPath() {
        return cursor.scalar("achievementsPath", LeafType.STRING);
    }

    @Override
    public @Nullable Double actualRepositorySizeLimit() {
        return cursor.scalar("actualRepositorySizeLimit", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double actualSizeLimit() {
        return cursor.scalar("actualSizeLimit", LeafType.FLOAT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> addOnEligibleUsers(
            final GitLabSubscriptionsAddOnType addOnType,
            final List<String> addOnPurchaseIds,
            final Paging paging,
            final GitLabNamespaceAddOnEligibleUsersFilter filter,
            final Function<GitLabAddOnUserSelector, R> selection) {
        requireNonNull(addOnType, "addOnType");
        requireNonNull(addOnPurchaseIds, "addOnPurchaseIds");
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "addOnEligibleUsers",
                child -> selection.apply(new GitLabAddOnUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(SORT, "GitlabSubscriptionsUserSort", filter.sort(), GitLabSubscriptionsUserSort::value),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of(
                        "addOnType", "GitlabSubscriptionsAddOnType!", addOnType, GitLabSubscriptionsAddOnType::value),
                Argument.of("addOnPurchaseIds", "[GitlabSubscriptionsAddOnPurchaseID!]!", addOnPurchaseIds),
                Argument.of("filterByAssignedSeat", TYPE_STRING, filter.filterByAssignedSeat()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> addOnEligibleUsers(
            final GitLabSubscriptionsAddOnType addOnType,
            final List<String> addOnPurchaseIds,
            final Paging paging,
            final Function<GitLabAddOnUserSelector, R> selection) {
        return addOnEligibleUsers(
                addOnType,
                addOnPurchaseIds,
                paging,
                GitLabNamespaceAddOnEligibleUsersFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable Double additionalPurchasedStorageSize() {
        return cursor.scalar("additionalPurchasedStorageSize", LeafType.FLOAT);
    }

    @Override
    public Connection<String> aiDomainSettings(
            final GitLabAiDomainSettingType domainSettingType,
            final Paging paging,
            final GitLabNamespaceAiDomainSettingsFilter filter) {
        requireNonNull(domainSettingType, "domainSettingType");
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalarPage(
                "aiDomainSettings",
                LeafType.STRING,
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "domainSettingType",
                        "AiDomainSettingType!",
                        domainSettingType,
                        GitLabAiDomainSettingType::value),
                Argument.of(SEARCH, TYPE_STRING, filter.search()));
    }

    @Override
    public Connection<String> aiDomainSettings(final GitLabAiDomainSettingType domainSettingType, final Paging paging) {
        return aiDomainSettings(
                domainSettingType,
                paging,
                GitLabNamespaceAiDomainSettingsFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiSettings(
            final Function<GitLabAiNamespaceSettingsSelector, R> selection) {
        return cursor.object("aiSettings", child -> selection.apply(new GitLabAiNamespaceSettingsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> approvalPolicies(
            final Paging paging,
            final GitLabNamespaceApprovalPoliciesFilter filter,
            final Function<GitLabApprovalPolicySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "approvalPolicies",
                child -> selection.apply(new GitLabApprovalPolicySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        RELATIONSHIP,
                        TYPE_SECURITY_POLICY_RELATION_TYPE,
                        filter.relationship(),
                        GitLabSecurityPolicyRelationType::value),
                Argument.of(INCLUDE_UNSCOPED, TYPE_BOOLEAN, filter.includeUnscoped()),
                Argument.of(DEDUPLICATE_POLICIES, TYPE_BOOLEAN, filter.deduplicatePolicies()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> approvalPolicies(
            final Paging paging, final Function<GitLabApprovalPolicySelector, R> selection) {
        return approvalPolicies(
                paging, GitLabNamespaceApprovalPoliciesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> R availableFeatures(
            final Function<GitLabNamespaceAvailableFeaturesSelector, R> selection) {
        return cursor.requiredObject(
                "availableFeatures", child -> selection.apply(new GitLabNamespaceAvailableFeaturesSelectorImpl(child)));
    }

    @Override
    public @Nullable String avatarUrl() {
        return cursor.scalar("avatarUrl", LeafType.STRING);
    }

    @Override
    public boolean canPushInitialCommit() {
        return cursor.requiredScalar("canPushInitialCommit", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ciCdSettings(
            final Function<GitLabCiCdSettingsSelector, R> selection) {
        return cursor.object("ciCdSettings", child -> selection.apply(new GitLabCiCdSettingsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> complianceFrameworks(
            final Paging paging,
            final GitLabNamespaceComplianceFrameworksFilter filter,
            final Function<GitLabComplianceFrameworkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "complianceFrameworks",
                child -> selection.apply(new GitLabComplianceFrameworkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_ID, "ComplianceManagementFrameworkID", filter.id()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of(SORT, "ComplianceFrameworkSort", filter.sort(), GitLabComplianceFrameworkSort::value),
                Argument.of(PARAM_IDS, "[ComplianceManagementFrameworkID!]", filter.ids()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> complianceFrameworks(
            final Paging paging, final Function<GitLabComplianceFrameworkSelector, R> selection) {
        return complianceFrameworks(
                paging,
                GitLabNamespaceComplianceFrameworksFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable Boolean containsLockedProjects() {
        return cursor.scalar("containsLockedProjects", LeafType.BOOLEAN);
    }

    @Override
    public boolean crossProjectPipelineAvailable() {
        return cursor.requiredScalar("crossProjectPipelineAvailable", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> customFields(
            final Paging paging,
            final GitLabNamespaceCustomFieldsFilter filter,
            final Function<GitLabCustomFieldSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "customFields",
                child -> selection.apply(new GitLabCustomFieldSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("active", TYPE_BOOLEAN, filter.active()),
                Argument.of("fieldType", "CustomFieldType", filter.fieldType(), GitLabCustomFieldType::value),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of("workItemTypeId", "WorkItemsTypeID", filter.workItemTypeId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> customFields(
            final Paging paging, final Function<GitLabCustomFieldSelector, R> selection) {
        return customFields(
                paging, GitLabNamespaceCustomFieldsFilterBuilder.builder().build(), selection);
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
    public boolean designatedAsCsp() {
        return cursor.requiredScalar("designatedAsCsp", LeafType.BOOLEAN);
    }

    @Override
    public String fullName() {
        return cursor.requiredScalar("fullName", LeafType.STRING);
    }

    @Override
    public String fullPath() {
        return cursor.requiredScalar("fullPath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar(PARAM_ID, LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> importSourceUsers(
            final Paging paging,
            final GitLabNamespaceImportSourceUsersFilter filter,
            final Function<GitLabImportSourceUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "importSourceUsers",
                child -> selection.apply(new GitLabImportSourceUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "statuses",
                        "[ImportSourceUserStatus!]",
                        filter.statuses(),
                        GitLabImportSourceUserStatus::value),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of(SORT, "SourceUserSort", filter.sort(), GitLabSourceUserSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> importSourceUsers(
            final Paging paging, final Function<GitLabImportSourceUserSelector, R> selection) {
        return importSourceUsers(
                paging, GitLabNamespaceImportSourceUsersFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Boolean lfsEnabled() {
        return cursor.scalar("lfsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R licensedFeatureAvailability(
            final GitLabLicensedFeature feature,
            final Function<GitLabLicensedFeatureAvailabilitySelector, R> selection) {
        requireNonNull(feature, "feature");
        return cursor.requiredObject(
                "licensedFeatureAvailability",
                child -> selection.apply(new GitLabLicensedFeatureAvailabilitySelectorImpl(child)),
                Argument.of("feature", "LicensedFeature!", feature, GitLabLicensedFeature::value));
    }

    @Override
    public <R extends @Nullable Object> R licensedFeatures(
            final Function<GitLabNamespaceAvailableFeaturesSelector, R> selection) {
        return cursor.requiredObject(
                "licensedFeatures", child -> selection.apply(new GitLabNamespaceAvailableFeaturesSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> lifecycleTemplates(
            final Function<GitLabWorkItemLifecycleSelector, R> selection) {
        return cursor.list(
                "lifecycleTemplates", child -> selection.apply(new GitLabWorkItemLifecycleSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> lifecycles(
            final Paging paging, final Function<GitLabWorkItemLifecycleSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "lifecycles",
                child -> selection.apply(new GitLabWorkItemLifecycleSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R linkPaths(
            final Function<GitLabNamespacesLinkPathsSelector, R> selection) {
        return cursor.object("linkPaths", child -> selection.apply(new GitLabNamespacesLinkPathsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R markdownPaths(
            final Function<GitLabMarkdownPathsSelector, R> selection) {
        return cursor.object("markdownPaths", child -> selection.apply(new GitLabMarkdownPathsSelectorImpl(child)));
    }

    @Override
    public boolean mergeRequestsEnabled() {
        return cursor.requiredScalar("mergeRequestsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R metadata(
            final Function<GitLabNamespaceMetadataSelector, R> selection) {
        return cursor.object("metadata", child -> selection.apply(new GitLabNamespaceMetadataSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> milestones(
            final Paging paging,
            final GitLabNamespaceMilestonesFilter filter,
            final Function<GitLabMilestoneSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "milestones",
                child -> selection.apply(new GitLabMilestoneSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(TIMEFRAME, TYPE_TIMEFRAME, filter.timeframe(), GitLabTimeframe::toVariable),
                Argument.of(PARAM_IDS, "[ID!]", filter.ids()),
                Argument.of(STATE, "MilestoneStateEnum", filter.state(), GitLabMilestoneStateEnum::value),
                Argument.of("title", TYPE_STRING, filter.title()),
                Argument.of("searchTitle", TYPE_STRING, filter.searchTitle()),
                Argument.of("containingDate", TYPE_TIME, filter.containingDate()),
                Argument.of(SORT, "MilestoneSort", filter.sort(), GitLabMilestoneSort::value),
                Argument.of(INCLUDE_ANCESTORS, TYPE_BOOLEAN, filter.includeAncestors()),
                Argument.of(INCLUDE_DESCENDANTS, TYPE_BOOLEAN, filter.includeDescendants()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> milestones(
            final Paging paging, final Function<GitLabMilestoneSelector, R> selection) {
        return milestones(
                paging, GitLabNamespaceMilestonesFilterBuilder.builder().build(), selection);
    }

    @Override
    public String name() {
        return cursor.requiredScalar(PARAM_NAME, LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R namespaceSettings(
            final Function<GitLabNamespaceSettingsSelector, R> selection) {
        return cursor.object(
                "namespaceSettings", child -> selection.apply(new GitLabNamespaceSettingsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R packageSettings(
            final Function<GitLabPackageSettingsSelector, R> selection) {
        return cursor.object("packageSettings", child -> selection.apply(new GitLabPackageSettingsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pagesDeployments(
            final Paging paging,
            final GitLabNamespacePagesDeploymentsFilter filter,
            final Function<GitLabPagesDeploymentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "pagesDeployments",
                child -> selection.apply(new GitLabPagesDeploymentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("active", TYPE_BOOLEAN, filter.active()),
                Argument.of(SORT, "Sort", filter.sort(), GitLabSort::value),
                Argument.of("versioned", TYPE_BOOLEAN, filter.versioned()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pagesDeployments(
            final Paging paging, final Function<GitLabPagesDeploymentSelector, R> selection) {
        return pagesDeployments(
                paging, GitLabNamespacePagesDeploymentsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pipelineExecutionPolicies(
            final Paging paging,
            final GitLabNamespacePipelineExecutionPoliciesFilter filter,
            final Function<GitLabPipelineExecutionPolicySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "pipelineExecutionPolicies",
                child -> selection.apply(new GitLabPipelineExecutionPolicySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        RELATIONSHIP,
                        TYPE_SECURITY_POLICY_RELATION_TYPE,
                        filter.relationship(),
                        GitLabSecurityPolicyRelationType::value),
                Argument.of(INCLUDE_UNSCOPED, TYPE_BOOLEAN, filter.includeUnscoped()),
                Argument.of(DEDUPLICATE_POLICIES, TYPE_BOOLEAN, filter.deduplicatePolicies()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pipelineExecutionPolicies(
            final Paging paging, final Function<GitLabPipelineExecutionPolicySelector, R> selection) {
        return pipelineExecutionPolicies(
                paging,
                GitLabNamespacePipelineExecutionPoliciesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pipelineExecutionSchedulePolicies(
            final Paging paging,
            final GitLabNamespacePipelineExecutionSchedulePoliciesFilter filter,
            final Function<GitLabPipelineExecutionSchedulePolicySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "pipelineExecutionSchedulePolicies",
                child -> selection.apply(new GitLabPipelineExecutionSchedulePolicySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        RELATIONSHIP,
                        TYPE_SECURITY_POLICY_RELATION_TYPE,
                        filter.relationship(),
                        GitLabSecurityPolicyRelationType::value),
                Argument.of(INCLUDE_UNSCOPED, TYPE_BOOLEAN, filter.includeUnscoped()),
                Argument.of(DEDUPLICATE_POLICIES, TYPE_BOOLEAN, filter.deduplicatePolicies()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pipelineExecutionSchedulePolicies(
            final Paging paging, final Function<GitLabPipelineExecutionSchedulePolicySelector, R> selection) {
        return pipelineExecutionSchedulePolicies(
                paging,
                GitLabNamespacePipelineExecutionSchedulePoliciesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R plan(final Function<GitLabNamespacePlanSelector, R> selection) {
        return cursor.object("plan", child -> selection.apply(new GitLabNamespacePlanSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R policyStore(
            final Function<GitLabPolicyStoreSelector, R> selection) {
        return cursor.object("policyStore", child -> selection.apply(new GitLabPolicyStoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging,
            final GitLabNamespaceProjectsFilter filter,
            final Function<GitLabProjectSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "projects",
                child -> selection.apply(new GitLabProjectSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("includeSubgroups", TYPE_BOOLEAN, filter.includeSubgroups()),
                Argument.of("includeSiblingProjects", TYPE_BOOLEAN, filter.includeSiblingProjects()),
                Argument.of(INCLUDE_ARCHIVED, TYPE_BOOLEAN, filter.includeArchived()),
                Argument.of("notAimedForDeletion", TYPE_BOOLEAN, filter.notAimedForDeletion()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of(SORT, "NamespaceProjectSort", filter.sort(), GitLabNamespaceProjectSort::value),
                Argument.of(PARAM_IDS, "[ID!]", filter.ids()),
                Argument.of("withIssuesEnabled", TYPE_BOOLEAN, filter.withIssuesEnabled()),
                Argument.of("withMergeRequestsEnabled", TYPE_BOOLEAN, filter.withMergeRequestsEnabled()),
                Argument.of("withNamespaceDomainPages", TYPE_BOOLEAN, filter.withNamespaceDomainPages()),
                Argument.of("archivedOnly", TYPE_BOOLEAN, filter.archivedOnly()),
                Argument.of(
                        "complianceFrameworkFilters",
                        "ComplianceFrameworkFilters",
                        filter.complianceFrameworkFilters(),
                        GitLabComplianceFrameworkFilters::toVariable),
                Argument.of("hasCodeCoverage", TYPE_BOOLEAN, filter.hasCodeCoverage()),
                Argument.of("hasVulnerabilities", TYPE_BOOLEAN, filter.hasVulnerabilities()),
                Argument.of("sbomComponentId", "ID", filter.sbomComponentId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging, final Function<GitLabProjectSelector, R> selection) {
        return projects(paging, GitLabNamespaceProjectsFilterBuilder.builder().build(), selection);
    }

    @Deprecated(since = "17.8")
    @Override
    public <R extends @Nullable Object> Connection<R> remoteDevelopmentClusterAgents(
            final GitLabNamespaceClusterAgentFilter filter,
            final Paging paging,
            final Function<GitLabClusterAgentSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "remoteDevelopmentClusterAgents",
                child -> selection.apply(new GitLabClusterAgentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        PARAM_FILTER,
                        "NamespaceClusterAgentFilter!",
                        filter,
                        GitLabNamespaceClusterAgentFilter::value));
    }

    @Override
    public @Nullable Integer repositorySizeExcessProjectCount() {
        return cursor.scalar("repositorySizeExcessProjectCount", LeafType.INT);
    }

    @Override
    public @Nullable Boolean requestAccessEnabled() {
        return cursor.scalar("requestAccessEnabled", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R rootNamespace(final Function<GitLabNamespaceSelector, R> selection) {
        return cursor.requiredObject("rootNamespace", child -> selection.apply(new GitLabNamespaceSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R rootStorageStatistics(
            final Function<GitLabRootStorageStatisticsSelector, R> selection) {
        return cursor.object(
                "rootStorageStatistics", child -> selection.apply(new GitLabRootStorageStatisticsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> savedViews(
            final Paging paging,
            final GitLabNamespaceSavedViewsFilter filter,
            final Function<GitLabWorkItemSavedViewTypeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "savedViews",
                child -> selection.apply(new GitLabWorkItemSavedViewTypeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_ID, "WorkItemsSavedViewsSavedViewID", filter.id()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of("subscribedOnly", TYPE_BOOLEAN, filter.subscribedOnly()),
                Argument.of(SORT, "WorkItemsSavedViewsSort", filter.sort(), GitLabWorkItemsSavedViewsSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> savedViews(
            final Paging paging, final Function<GitLabWorkItemSavedViewTypeSelector, R> selection) {
        return savedViews(
                paging, GitLabNamespaceSavedViewsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> scanExecutionPolicies(
            final Paging paging,
            final GitLabNamespaceScanExecutionPoliciesFilter filter,
            final Function<GitLabScanExecutionPolicySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "scanExecutionPolicies",
                child -> selection.apply(new GitLabScanExecutionPolicySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "actionScanTypes",
                        "[SecurityReportTypeEnum!]",
                        filter.actionScanTypes(),
                        GitLabSecurityReportTypeEnum::value),
                Argument.of(
                        RELATIONSHIP,
                        TYPE_SECURITY_POLICY_RELATION_TYPE,
                        filter.relationship(),
                        GitLabSecurityPolicyRelationType::value),
                Argument.of(INCLUDE_UNSCOPED, TYPE_BOOLEAN, filter.includeUnscoped()),
                Argument.of(DEDUPLICATE_POLICIES, TYPE_BOOLEAN, filter.deduplicatePolicies()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> scanExecutionPolicies(
            final Paging paging, final Function<GitLabScanExecutionPolicySelector, R> selection) {
        return scanExecutionPolicies(
                paging,
                GitLabNamespaceScanExecutionPoliciesFilterBuilder.builder().build(),
                selection);
    }

    @Deprecated(since = "16.9")
    @Override
    public <R extends @Nullable Object> Connection<R> scanResultPolicies(
            final Paging paging,
            final GitLabNamespaceScanResultPoliciesFilter filter,
            final Function<GitLabScanResultPolicySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "scanResultPolicies",
                child -> selection.apply(new GitLabScanResultPolicySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        RELATIONSHIP,
                        TYPE_SECURITY_POLICY_RELATION_TYPE,
                        filter.relationship(),
                        GitLabSecurityPolicyRelationType::value),
                Argument.of(INCLUDE_UNSCOPED, TYPE_BOOLEAN, filter.includeUnscoped()),
                Argument.of(DEDUPLICATE_POLICIES, TYPE_BOOLEAN, filter.deduplicatePolicies()));
    }

    @Deprecated(since = "16.9")
    @Override
    public <R extends @Nullable Object> Connection<R> scanResultPolicies(
            final Paging paging, final Function<GitLabScanResultPolicySelector, R> selection) {
        return scanResultPolicies(
                paging, GitLabNamespaceScanResultPoliciesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> securityPolicies(
            final Paging paging,
            final GitLabNamespaceSecurityPoliciesFilter filter,
            final Function<GitLabSecurityPolicyTypeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "securityPolicies",
                child -> selection.apply(new GitLabSecurityPolicyTypeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        RELATIONSHIP,
                        TYPE_SECURITY_POLICY_RELATION_TYPE,
                        filter.relationship(),
                        GitLabSecurityPolicyRelationType::value),
                Argument.of(INCLUDE_UNSCOPED, TYPE_BOOLEAN, filter.includeUnscoped()),
                Argument.of("type", "PolicyType", filter.type(), GitLabPolicyType::value),
                Argument.of("enabled", TYPE_BOOLEAN, filter.enabled()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> securityPolicies(
            final Paging paging, final Function<GitLabSecurityPolicyTypeSelector, R> selection) {
        return securityPolicies(
                paging, GitLabNamespaceSecurityPoliciesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R securityPolicyLimits(
            final Function<GitLabSecurityPolicyLimitsSelector, R> selection) {
        return cursor.object(
                "securityPolicyLimits", child -> selection.apply(new GitLabSecurityPolicyLimitsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R securityPolicyProject(
            final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("securityPolicyProject", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabSharedRunnersSetting sharedRunnersSetting() {
        return cursor.scalar(
                "sharedRunnersSetting",
                LeafType.ofEnum(GitLabSharedRunnersSetting::of, GitLabSharedRunnersSetting.DISABLED_AND_UNOVERRIDABLE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sidebar(
            final Function<GitLabNamespaceSidebarSelector, R> selection) {
        return cursor.object("sidebar", child -> selection.apply(new GitLabNamespaceSidebarSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> statuses(
            final Paging paging,
            final GitLabNamespaceStatusesFilter filter,
            final Function<GitLabWorkItemStatusSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "statuses",
                child -> selection.apply(new GitLabWorkItemStatusSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_IDS, "[WorkItemsStatusesStatusID!]", filter.ids()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> statuses(
            final Paging paging, final Function<GitLabWorkItemStatusSelector, R> selection) {
        return statuses(paging, GitLabNamespaceStatusesFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Double storageSizeLimit() {
        return cursor.scalar("storageSizeLimit", LeafType.FLOAT);
    }

    @Override
    public int subscribedSavedViewLimit() {
        return cursor.requiredScalar("subscribedSavedViewLimit", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> subscriptionHistory(
            final Paging paging, final Function<GitLabSubscriptionHistorySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "subscriptionHistory",
                child -> selection.apply(new GitLabSubscriptionHistorySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> timelogCategories(
            final Paging paging, final Function<GitLabTimeTrackingTimelogCategorySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "timelogCategories",
                child -> selection.apply(new GitLabTimeTrackingTimelogCategorySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Double totalRepositorySize() {
        return cursor.scalar("totalRepositorySize", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double totalRepositorySizeExcess() {
        return cursor.scalar("totalRepositorySizeExcess", LeafType.FLOAT);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabNamespacePermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabNamespacePermissionsSelectorImpl(child)));
    }

    @Override
    public @Nullable String visibility() {
        return cursor.scalar("visibility", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilityManagementPolicies(
            final Paging paging,
            final GitLabNamespaceVulnerabilityManagementPoliciesFilter filter,
            final Function<GitLabVulnerabilityManagementPolicySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "vulnerabilityManagementPolicies",
                child -> selection.apply(new GitLabVulnerabilityManagementPolicySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        RELATIONSHIP,
                        TYPE_SECURITY_POLICY_RELATION_TYPE,
                        filter.relationship(),
                        GitLabSecurityPolicyRelationType::value),
                Argument.of(INCLUDE_UNSCOPED, TYPE_BOOLEAN, filter.includeUnscoped()),
                Argument.of(DEDUPLICATE_POLICIES, TYPE_BOOLEAN, filter.deduplicatePolicies()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilityManagementPolicies(
            final Paging paging, final Function<GitLabVulnerabilityManagementPolicySelector, R> selection) {
        return vulnerabilityManagementPolicies(
                paging,
                GitLabNamespaceVulnerabilityManagementPoliciesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable String webPath() {
        return cursor.scalar("webPath", LeafType.STRING);
    }

    @Override
    public @Nullable String webUrl() {
        return cursor.scalar("webUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workItem(
            final String iid, final Function<GitLabWorkItemSelector, R> selection) {
        requireNonNull(iid, PARAM_IID);
        return cursor.object(
                "workItem",
                child -> selection.apply(new GitLabWorkItemSelectorImpl(child)),
                Argument.of(PARAM_IID, "String!", iid));
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> workItemDescriptionTemplates(
            final Paging paging,
            final GitLabNamespaceWorkItemDescriptionTemplatesFilter filter,
            final Function<GitLabWorkItemDescriptionTemplateSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "workItemDescriptionTemplates",
                child -> selection.apply(new GitLabWorkItemDescriptionTemplateSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_NAME, TYPE_STRING, filter.name()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of("nameSearch", TYPE_STRING, filter.nameSearch()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workItemDescriptionTemplates(
            final Paging paging, final Function<GitLabWorkItemDescriptionTemplateSelector, R> selection) {
        return workItemDescriptionTemplates(
                paging,
                GitLabNamespaceWorkItemDescriptionTemplatesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> workItemMoveTargets(
            final String sourceFullPath,
            final List<String> sourceTypeIds,
            final Function<GitLabWorkItemMoveTargetSelector, R> selection) {
        requireNonNull(sourceFullPath, "sourceFullPath");
        requireNonNull(sourceTypeIds, "sourceTypeIds");
        return cursor.list(
                "workItemMoveTargets",
                child -> selection.apply(new GitLabWorkItemMoveTargetSelectorImpl(child)),
                Argument.of("sourceFullPath", "String!", sourceFullPath),
                Argument.of("sourceTypeIds", "[WorkItemsTypeID!]!", sourceTypeIds));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workItemSettings(
            final Function<GitLabWorkItemSettingsSelector, R> selection) {
        return cursor.object(
                "workItemSettings", child -> selection.apply(new GitLabWorkItemSettingsSelectorImpl(child)));
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> @Nullable R workItemStateCounts(
            final GitLabNamespaceWorkItemStateCountsFilter filter,
            final Function<GitLabWorkItemStateCountsTypeSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "workItemStateCounts",
                child -> selection.apply(new GitLabWorkItemStateCountsTypeSelectorImpl(child)),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of("in", "[IssuableSearchableField!]", filter.in(), GitLabIssuableSearchableField::value),
                Argument.of(PARAM_IDS, TYPE_WORK_ITEM_ID_NON_NULL_LIST, filter.ids()),
                Argument.of("authorUsername", TYPE_STRING, filter.authorUsername()),
                Argument.of("confidential", TYPE_BOOLEAN, filter.confidential()),
                Argument.of("assigneeUsernames", TYPE_STRING_NON_NULL_LIST, filter.assigneeUsernames()),
                Argument.of(
                        "assigneeWildcardId",
                        "AssigneeWildcardId",
                        filter.assigneeWildcardId(),
                        GitLabAssigneeWildcardId::value),
                Argument.of("labelName", TYPE_STRING_NON_NULL_LIST, filter.labelName()),
                Argument.of("milestoneTitle", TYPE_STRING_NON_NULL_LIST, filter.milestoneTitle()),
                Argument.of(
                        "milestoneWildcardId",
                        "MilestoneWildcardId",
                        filter.milestoneWildcardId(),
                        GitLabMilestoneWildcardId::value),
                Argument.of("myReactionEmoji", TYPE_STRING, filter.myReactionEmoji()),
                Argument.of("iids", TYPE_STRING_NON_NULL_LIST, filter.iids()),
                Argument.of(STATE, "IssuableState", filter.state(), GitLabIssuableState::value),
                Argument.of("types", "[IssueType!]", filter.types(), GitLabIssueType::value),
                Argument.of("workItemTypeIds", "[WorkItemsTypeID!]", filter.workItemTypeIds()),
                Argument.of("createdBefore", TYPE_TIME, filter.createdBefore()),
                Argument.of("createdAfter", TYPE_TIME, filter.createdAfter()),
                Argument.of("updatedBefore", TYPE_TIME, filter.updatedBefore()),
                Argument.of("updatedAfter", TYPE_TIME, filter.updatedAfter()),
                Argument.of("dueBefore", TYPE_TIME, filter.dueBefore()),
                Argument.of("dueAfter", TYPE_TIME, filter.dueAfter()),
                Argument.of("closedBefore", TYPE_TIME, filter.closedBefore()),
                Argument.of("closedAfter", TYPE_TIME, filter.closedAfter()),
                Argument.of(
                        "relativeDateFilters",
                        "WorkItemRelativeDateFiltersInput",
                        filter.relativeDateFilters(),
                        GitLabWorkItemRelativeDateFiltersInput::toVariable),
                Argument.of("subscribed", "SubscriptionStatus", filter.subscribed(), GitLabSubscriptionStatus::value),
                Argument.of(
                        "not",
                        "NegatedWorkItemFilterInput",
                        filter.not(),
                        GitLabNegatedWorkItemFilterInput::toVariable),
                Argument.of(
                        "or", "UnionedWorkItemFilterInput", filter.or(), GitLabUnionedWorkItemFilterInput::toVariable),
                Argument.of(
                        "hierarchyFilters",
                        "HierarchyFilterInput",
                        filter.hierarchyFilters(),
                        GitLabHierarchyFilterInput::toVariable),
                Argument.of("parentIds", TYPE_WORK_ITEM_ID_NON_NULL_LIST, filter.parentIds()),
                Argument.of(
                        "parentWildcardId",
                        "WorkItemParentWildcardId",
                        filter.parentWildcardId(),
                        GitLabWorkItemParentWildcardId::value),
                Argument.of("includeDescendantWorkItems", TYPE_BOOLEAN, filter.includeDescendantWorkItems()),
                Argument.of("releaseTag", TYPE_STRING_NON_NULL_LIST, filter.releaseTag()),
                Argument.of(
                        "releaseTagWildcardId",
                        "ReleaseTagWildcardId",
                        filter.releaseTagWildcardId(),
                        GitLabReleaseTagWildcardId::value),
                Argument.of("crmContactId", TYPE_STRING, filter.crmContactId()),
                Argument.of("crmOrganizationId", TYPE_STRING, filter.crmOrganizationId()),
                Argument.of(PARAM_IID, TYPE_STRING, filter.iid()),
                Argument.of(SORT, "WorkItemSort", filter.sort(), GitLabWorkItemSort::value),
                Argument.of(
                        "verificationStatusWidget",
                        "VerificationStatusFilterInput",
                        filter.verificationStatusWidget(),
                        GitLabVerificationStatusFilterInput::toVariable),
                Argument.of(
                        "progressWidget",
                        "ProgressFilterInput",
                        filter.progressWidget(),
                        GitLabProgressFilterInput::toVariable),
                Argument.of(
                        "requirementLegacyWidget",
                        "RequirementLegacyFilterInput",
                        filter.requirementLegacyWidget(),
                        GitLabRequirementLegacyFilterInput::toVariable),
                Argument.of(
                        "healthStatusFilter",
                        "HealthStatusFilter",
                        filter.healthStatusFilter(),
                        GitLabHealthStatusFilter::value),
                Argument.of("weight", TYPE_STRING, filter.weight()),
                Argument.of(
                        "weightWildcardId",
                        "WeightWildcardId",
                        filter.weightWildcardId(),
                        GitLabWeightWildcardId::value),
                Argument.of(
                        "customField",
                        "[WorkItemWidgetCustomFieldFilterInputType!]",
                        filter.customField(),
                        GitLabWorkItemWidgetCustomFieldFilterInputType::toVariable),
                Argument.of(
                        "status",
                        "WorkItemWidgetStatusFilterInput",
                        filter.status(),
                        GitLabWorkItemWidgetStatusFilterInput::toVariable),
                Argument.of("iterationId", "[ID]", filter.iterationId()),
                Argument.of(
                        "iterationWildcardId",
                        "IterationWildcardId",
                        filter.iterationWildcardId(),
                        GitLabIterationWildcardId::value),
                Argument.of("iterationCadenceId", "[IterationsCadenceID!]", filter.iterationCadenceId()),
                Argument.of(INCLUDE_ANCESTORS, TYPE_BOOLEAN, filter.includeAncestors()),
                Argument.of(INCLUDE_DESCENDANTS, TYPE_BOOLEAN, filter.includeDescendants()),
                Argument.of("excludeProjects", TYPE_BOOLEAN, filter.excludeProjects()),
                Argument.of("excludeGroupWorkItems", TYPE_BOOLEAN, filter.excludeGroupWorkItems()),
                Argument.of(INCLUDE_ARCHIVED, TYPE_BOOLEAN, filter.includeArchived()),
                Argument.of(TIMEFRAME, TYPE_TIMEFRAME, filter.timeframe(), GitLabTimeframe::toVariable));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workItemStateCounts(
            final Function<GitLabWorkItemStateCountsTypeSelector, R> selection) {
        return workItemStateCounts(
                GitLabNamespaceWorkItemStateCountsFilterBuilder.builder().build(), selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> workItemTypes(
            final Paging paging,
            final GitLabNamespaceWorkItemTypesFilter filter,
            final Function<GitLabWorkItemTypeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "workItemTypes",
                child -> selection.apply(new GitLabWorkItemTypeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_NAME, "IssueType", filter.name(), GitLabIssueType::value),
                Argument.of("onlyAvailable", TYPE_BOOLEAN, filter.onlyAvailable()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workItemTypes(
            final Paging paging, final Function<GitLabWorkItemTypeSelector, R> selection) {
        return workItemTypes(
                paging, GitLabNamespaceWorkItemTypesFilterBuilder.builder().build(), selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> workItems(
            final Paging paging,
            final GitLabNamespaceWorkItemsFilter filter,
            final Function<GitLabWorkItemSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "workItems",
                child -> selection.apply(new GitLabWorkItemSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(SEARCH, TYPE_STRING, filter.search()),
                Argument.of("in", "[IssuableSearchableField!]", filter.in(), GitLabIssuableSearchableField::value),
                Argument.of(PARAM_IDS, TYPE_WORK_ITEM_ID_NON_NULL_LIST, filter.ids()),
                Argument.of("authorUsername", TYPE_STRING, filter.authorUsername()),
                Argument.of("confidential", TYPE_BOOLEAN, filter.confidential()),
                Argument.of("assigneeUsernames", TYPE_STRING_NON_NULL_LIST, filter.assigneeUsernames()),
                Argument.of(
                        "assigneeWildcardId",
                        "AssigneeWildcardId",
                        filter.assigneeWildcardId(),
                        GitLabAssigneeWildcardId::value),
                Argument.of("labelName", TYPE_STRING_NON_NULL_LIST, filter.labelName()),
                Argument.of("milestoneTitle", TYPE_STRING_NON_NULL_LIST, filter.milestoneTitle()),
                Argument.of(
                        "milestoneWildcardId",
                        "MilestoneWildcardId",
                        filter.milestoneWildcardId(),
                        GitLabMilestoneWildcardId::value),
                Argument.of("myReactionEmoji", TYPE_STRING, filter.myReactionEmoji()),
                Argument.of("iids", TYPE_STRING_NON_NULL_LIST, filter.iids()),
                Argument.of(STATE, "IssuableState", filter.state(), GitLabIssuableState::value),
                Argument.of("types", "[IssueType!]", filter.types(), GitLabIssueType::value),
                Argument.of("workItemTypeIds", "[WorkItemsTypeID!]", filter.workItemTypeIds()),
                Argument.of("createdBefore", TYPE_TIME, filter.createdBefore()),
                Argument.of("createdAfter", TYPE_TIME, filter.createdAfter()),
                Argument.of("updatedBefore", TYPE_TIME, filter.updatedBefore()),
                Argument.of("updatedAfter", TYPE_TIME, filter.updatedAfter()),
                Argument.of("dueBefore", TYPE_TIME, filter.dueBefore()),
                Argument.of("dueAfter", TYPE_TIME, filter.dueAfter()),
                Argument.of("closedBefore", TYPE_TIME, filter.closedBefore()),
                Argument.of("closedAfter", TYPE_TIME, filter.closedAfter()),
                Argument.of(
                        "relativeDateFilters",
                        "WorkItemRelativeDateFiltersInput",
                        filter.relativeDateFilters(),
                        GitLabWorkItemRelativeDateFiltersInput::toVariable),
                Argument.of("subscribed", "SubscriptionStatus", filter.subscribed(), GitLabSubscriptionStatus::value),
                Argument.of(
                        "not",
                        "NegatedWorkItemFilterInput",
                        filter.not(),
                        GitLabNegatedWorkItemFilterInput::toVariable),
                Argument.of(
                        "or", "UnionedWorkItemFilterInput", filter.or(), GitLabUnionedWorkItemFilterInput::toVariable),
                Argument.of(
                        "hierarchyFilters",
                        "HierarchyFilterInput",
                        filter.hierarchyFilters(),
                        GitLabHierarchyFilterInput::toVariable),
                Argument.of("parentIds", TYPE_WORK_ITEM_ID_NON_NULL_LIST, filter.parentIds()),
                Argument.of(
                        "parentWildcardId",
                        "WorkItemParentWildcardId",
                        filter.parentWildcardId(),
                        GitLabWorkItemParentWildcardId::value),
                Argument.of("includeDescendantWorkItems", TYPE_BOOLEAN, filter.includeDescendantWorkItems()),
                Argument.of("releaseTag", TYPE_STRING_NON_NULL_LIST, filter.releaseTag()),
                Argument.of(
                        "releaseTagWildcardId",
                        "ReleaseTagWildcardId",
                        filter.releaseTagWildcardId(),
                        GitLabReleaseTagWildcardId::value),
                Argument.of("crmContactId", TYPE_STRING, filter.crmContactId()),
                Argument.of("crmOrganizationId", TYPE_STRING, filter.crmOrganizationId()),
                Argument.of(PARAM_IID, TYPE_STRING, filter.iid()),
                Argument.of(SORT, "WorkItemSort", filter.sort(), GitLabWorkItemSort::value),
                Argument.of(
                        "verificationStatusWidget",
                        "VerificationStatusFilterInput",
                        filter.verificationStatusWidget(),
                        GitLabVerificationStatusFilterInput::toVariable),
                Argument.of(
                        "progressWidget",
                        "ProgressFilterInput",
                        filter.progressWidget(),
                        GitLabProgressFilterInput::toVariable),
                Argument.of(
                        "requirementLegacyWidget",
                        "RequirementLegacyFilterInput",
                        filter.requirementLegacyWidget(),
                        GitLabRequirementLegacyFilterInput::toVariable),
                Argument.of(
                        "healthStatusFilter",
                        "HealthStatusFilter",
                        filter.healthStatusFilter(),
                        GitLabHealthStatusFilter::value),
                Argument.of("weight", TYPE_STRING, filter.weight()),
                Argument.of(
                        "weightWildcardId",
                        "WeightWildcardId",
                        filter.weightWildcardId(),
                        GitLabWeightWildcardId::value),
                Argument.of(
                        "customField",
                        "[WorkItemWidgetCustomFieldFilterInputType!]",
                        filter.customField(),
                        GitLabWorkItemWidgetCustomFieldFilterInputType::toVariable),
                Argument.of(
                        "status",
                        "WorkItemWidgetStatusFilterInput",
                        filter.status(),
                        GitLabWorkItemWidgetStatusFilterInput::toVariable),
                Argument.of("iterationId", "[ID]", filter.iterationId()),
                Argument.of(
                        "iterationWildcardId",
                        "IterationWildcardId",
                        filter.iterationWildcardId(),
                        GitLabIterationWildcardId::value),
                Argument.of("iterationCadenceId", "[IterationsCadenceID!]", filter.iterationCadenceId()),
                Argument.of(INCLUDE_ANCESTORS, TYPE_BOOLEAN, filter.includeAncestors()),
                Argument.of(INCLUDE_DESCENDANTS, TYPE_BOOLEAN, filter.includeDescendants()),
                Argument.of("excludeProjects", TYPE_BOOLEAN, filter.excludeProjects()),
                Argument.of("excludeGroupWorkItems", TYPE_BOOLEAN, filter.excludeGroupWorkItems()),
                Argument.of(INCLUDE_ARCHIVED, TYPE_BOOLEAN, filter.includeArchived()),
                Argument.of(TIMEFRAME, TYPE_TIMEFRAME, filter.timeframe(), GitLabTimeframe::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workItems(
            final Paging paging, final Function<GitLabWorkItemSelector, R> selection) {
        return workItems(paging, GitLabNamespaceWorkItemsFilterBuilder.builder().build(), selection);
    }

    @Override
    public List<String> workItemsWidgets(final List<String> ids, final GitLabNamespaceWorkItemsWidgetsFilter filter) {
        requireNonNull(ids, PARAM_IDS);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalarList(
                "workItemsWidgets",
                LeafType.STRING,
                Argument.of(PARAM_IDS, "[WorkItemsTypeID!]!", ids),
                Argument.of("union", "Boolean!", filter.union()));
    }

    @Override
    public List<String> workItemsWidgets(final List<String> ids) {
        return workItemsWidgets(
                ids, GitLabNamespaceWorkItemsWidgetsFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workspacesClusterAgents(
            final GitLabNamespaceClusterAgentFilter filter,
            final Paging paging,
            final Function<GitLabClusterAgentSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "workspacesClusterAgents",
                child -> selection.apply(new GitLabClusterAgentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        PARAM_FILTER,
                        "NamespaceClusterAgentFilter!",
                        filter,
                        GitLabNamespaceClusterAgentFilter::value));
    }
}
