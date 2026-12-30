package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAchievementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAggregationStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAgentIdentitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAgentIdentityStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogGroupItemEnabledBy;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemsSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiDomainSettingType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiExternalAgentType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceAgentClass;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceMetricsTimeframe;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionNegatedFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionTriggerEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceToolCallsReportSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceToolRisk;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiNamespaceSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUserMetricsSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAmazonS3ConfigurationTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerGroupStatusTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerTypeForStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnthropicComplianceIntegrationDisabledReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnthropicComplianceIntegrationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAssigneeWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAttributeFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAttributeFilterOperator;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAutocompletedUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCdSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiGroupEnvironmentScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiGroupVariableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiPipelineSources;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerCloudProvider;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerGkeProvisioningSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerMembershipFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerUpgradeStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariableSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeCoverageActivitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkCoverageDetailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkCoverageSummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkFiltersBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworksNeedingAttentionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceStandardsAdherenceCheckName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceStandardsAdherenceInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceStandardsAdherenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComponentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComponentVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContactSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContactStateCountsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositorySort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerUpstreamSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContributionAnalyticsContributionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomAttributeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomEmojiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomerRelationsContactSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomerRelationsContactState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomerRelationsOrganizationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomerRelationsOrganizationState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardCategory;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardVisualizationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyAggregationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallActivitySummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallRuleActivitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyLocationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxyBlobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxyImageTtlGroupPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxyManifestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxySettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencySort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraPerformanceScoreCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraProjectFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowGroupEnablementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSessionArtifactNegatedFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSessionArtifactSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSourceType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatusGroup;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsWorkflowSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEgressNodeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicBoardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExternalAuditEventDestinationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudLoggingConfigurationTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupAchievementsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupAddOnEligibleUsersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupAiAgentIdentitiesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupAiCatalogItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupAiDomainSettingsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupAiGovernanceMetricsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupAiGovernanceSessionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupAiGovernanceToolCallsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupAiMetricsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupAiUserMetricsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupApprovalPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupAuditEventStreamingDestinationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupAutocompleteUsersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupAvailableSecurityScanProfilesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupBillableMembersCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupBoardsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupCiQueueingHistoryFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupCiVariablesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupClusterAgentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupComplianceFrameworksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupComponentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupContactStateCountsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupContactsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupContainerRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupCustomEmojiFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupCustomFieldsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupCustomizableDashboardVisualizationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupCustomizableDashboardsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDataTransferFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDependenciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDependencyAggregationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDependencyFirewallActivitySummaryFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDependencyFirewallRuleActivityFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDependencyLocationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDescendantGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDoraPerformanceScoreCountsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDuoWorkflowWorkflowsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupEnvironmentScopesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupEpicFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupEpicsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupGroupMembersCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupGroupMembersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupHookSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupImportSourceUsersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupIssuesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupIterationCadencesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupIterationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupLabelsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupMemberRelation;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupMemberRolesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupMilestonesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupOrganizationStateCountsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupPackagesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupPagesDeploymentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupPipelineAnalyticsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupPipelineExecutionPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupPipelineExecutionSchedulePoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupProjectComplianceRequirementsStatusFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupProjectComplianceStandardsAdherenceFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupProjectComplianceViolationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupProjectRequirementComplianceStatusInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupReleaseSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupReleaseStatsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupReleasesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupRunnersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSavedRepliesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSavedReplySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSavedViewsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupScanExecutionPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupScanResultPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecurityMetricsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecurityPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecurityPolicyProjectSuggestionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSharedGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSharedProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupStandardRoleFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupStandardRolesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupStatusesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupTimelogsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupTriageAndRemediationCoverageCountersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupTriageAndRemediationCreditEstimateFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupVirtualRegistriesContainerUpstreamsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupVirtualRegistriesPackagesMavenUpstreamsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupVulnerabilitiesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupVulnerabilityGradesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupVulnerabilityManagementPoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupVulnerabilitySeveritiesCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupWikiPagesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupWorkItemDescriptionTemplatesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupWorkItemStateCountsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupWorkItemTypesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupWorkItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupWorkItemsWidgetsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupWorkforceSyncDefectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHealthStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHealthStatusFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHierarchyFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSourceUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSourceUserStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSearchableField;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationCadenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationSearchableField;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSearchFieldList;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLicensedFeature;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLicensedFeatureAvailabilitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMarkdownPathsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberApprovalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRolesOrderBy;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestReviewState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsResolverNegatedParamsBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceAvailableFeaturesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceClusterAgentFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacePlanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceProjectSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceProjectStatisticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSidebarSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacesLinkPathsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNegatedEpicFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNegatedIssueFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNegatedWorkItemFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationStateCountsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageGroupSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageManager;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPagesDeploymentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPendingMemberInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineAnalyticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionSchedulePolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreActionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolations;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPreviewBillableUserChangeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProgressFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceRequirementStatusOrderBy;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceRequirementStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceViolationFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceViolationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueueingHistoryTimeSeriesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReachabilityType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseTagWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementControlCoverageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementCoverageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementLegacyFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementStatusFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReviewerWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRiskScoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRootStorageStatisticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSbomSourceType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanExecutionPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanResultPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerEntitlementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyRelationType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyTypeLimitsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPostureCountersSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityReportTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileTriggerInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrackedRefScope;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSharedRunnersSetting;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSortDirectionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSourceUserSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabStandardRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionHistoryChangeType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionHistorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionsAddOnType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionsUserRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionsUserSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeTrackingTimelogCategorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeframeBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationCoverageCountersSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationCreditEstimateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationTriggerFlowStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedEpicFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedIssueFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedMergeRequestFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedWorkItemFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamAnalyticsMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamDashboardCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamDashboardMetric;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVerificationStatusFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVirtualRegistriesSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVirtualRegistryCleanupPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesCountByDaySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityAuthenticationFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityAuthorizationFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDismissalReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDueDateWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityFindingTokenStatusState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityGrade;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityManagementPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityNamespaceStatisticTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityOwasp2021Top10;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityOwasp2025Top10;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityOwaspTop10;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityScannerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySecurityBoundaryFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySensitiveDataFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeveritiesCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerableProjectsByGradeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookAlertStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWeightWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWikiPageFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWikiPageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWikiPageSort;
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
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkflowEnvironment;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceSyncDefectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceSyncDefectSubjectKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceSyncStatusSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabGroupSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String TEXT = "text";

    private static final String RESPONSE = "{"
            + "\"achievements\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"achievementsPath\":\"x\"" + "," + "\"actualRepositorySizeLimit\":1.5" + ","
            + "\"actualSizeLimit\":1.5" + ","
            + "\"addOnEligibleUsers\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"additionalPurchasedStorageSize\":1.5" + "," + "\"adminEditPath\":\"x\"" + ","
            + "\"adminShowPath\":\"x\"" + ","
            + "\"aiAgentIdentities\":{\"nodes\": [{\"agentType\": \"CLAUDE_CODE\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"aiAuditEventsStorageEnabled\":true" + ","
            + "\"aiCatalogItems\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"aiDomainSettings\":{\"nodes\": [\"x\"], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"aiGovernanceDapDashboardEnabled\":true" + ","
            + "\"aiGovernanceExternalAgentsDashboardEnabled\":true" + "," + "\"aiGovernanceMcpAuditingEnabled\":true"
            + "," + "\"aiGovernanceMetrics\":{\"violationsCount\": 1}" + ","
            + "\"aiGovernanceSessions\":{\"nodes\": [{\"agentType\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"aiGovernanceToolCalls\":{\"approximate\": true}" + ","
            + "\"aiMetrics\":{\"codeContributorsCount\": 1}" + ","
            + "\"aiSettings\":{\"aiCatalogRestrictedToGroupHierarchy\": true}" + ","
            + "\"aiUsageData\":{\"all\": {\"nodes\": [{\"event\": \"CODE_SUGGESTIONS_REQUESTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + ","
            + "\"aiUserMetrics\":{\"nodes\": [{\"lastDuoActivityOn\": \"2024-05-01\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"allowStaleRunnerPruning\":true" + ","
            + "\"amazonS3Configurations\":{\"nodes\": [{\"accessKeyXid\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"analytics\":{\"agentPlatformCreditsSyncedAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"analyzerStatuses\":[{\"analyzerType\": \"DEPENDENCY_SCANNING_POST_PROCESSING\"}]" + ","
            + "\"anthropicComplianceIntegration\":{\"disabledReason\": \"INVALID_KEY\"}" + ","
            + "\"approvalPolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"archived\":true" + "," + "\"autoDevopsEnabled\":true" + ","
            + "\"autocompleteUsers\":[{\"active\": true}]" + ","
            + "\"availableFeatures\":{\"hasBlockedIssuesFeature\": true}" + ","
            + "\"availableSecurityScanProfiles\":[{\"configuration\": \"text\"}]" + "," + "\"avatarUrl\":\"x\"" + ","
            + "\"billableMembersCount\":1" + "," + "\"board\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"boards\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"builtInProjectTemplatesEnabled\":true" + "," + "\"canPushInitialCommit\":true" + ","
            + "\"ciCdSettings\":{\"pipelineVariablesDefaultRole\": \"x\"}" + ","
            + "\"ciQueueingHistory\":{\"timeSeries\": [{\"p50\": 1.5}]}" + ","
            + "\"ciVariables\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"clusterAgents\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"codeCoverageActivities\":{\"nodes\": [{\"averageCoverage\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"complianceFrameworkCoverageSummary\":{\"coveredCount\": 1}" + ","
            + "\"complianceFrameworks\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"complianceFrameworksCoverageDetails\":{\"nodes\": [{\"coveredCount\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"complianceFrameworksNeedingAttention\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"complianceRequirementControlCoverage\":{\"failed\": 1}" + ","
            + "\"complianceRequirementCoverage\":{\"failed\": 1}" + ","
            + "\"componentVersions\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"components\":[{\"id\": \"x\"}]" + "," + "\"contactStateCounts\":{\"active\": 1}" + ","
            + "\"contacts\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"containerRepositories\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"containerRepositoriesCount\":1" + "," + "\"containsLockedProjects\":true" + ","
            + "\"contributions\":{\"nodes\": [{\"issuesClosed\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"crossProjectPipelineAvailable\":true" + ","
            + "\"customAttributes\":[{\"key\": \"x\"}]" + ","
            + "\"customEmoji\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"customField\":{\"active\": true}" + ","
            + "\"customFields\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"customizableDashboardVisualizations\":{\"nodes\": [{\"data\": \"text\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"customizableDashboards\":{\"nodes\": [{\"category\": \"ANALYTICS\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"dataTransfer\":{\"egressNodes\": {\"nodes\": [{\"artifactsEgress\": \"1\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + ","
            + "\"dependencies\":{\"nodes\": [{\"hasDependencyPaths\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"dependencyAggregations\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"dependencyFirewall\":{\"status\": \"OFF\"}" + ","
            + "\"dependencyFirewallActivitySummary\":{\"activeRules\": 1}" + ","
            + "\"dependencyFirewallRuleActivity\":[{\"activityCount\": 1}]" + ","
            + "\"dependencyLocations\":{\"nodes\": [{\"hasDependencyPaths\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"dependencyProxyBlobCount\":1" + ","
            + "\"dependencyProxyBlobs\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"dependencyProxyImageCount\":1" + "," + "\"dependencyProxyImagePrefix\":\"x\"" + ","
            + "\"dependencyProxyImageTtlPolicy\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"dependencyProxyManifests\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"dependencyProxySetting\":{\"enabled\": true}" + "," + "\"dependencyProxyTotalSize\":\"x\"" + ","
            + "\"dependencyProxyTotalSizeBytes\":\"1\"" + "," + "\"dependencyProxyTotalSizeInBytes\":1" + ","
            + "\"descendantGroups\":{\"nodes\": [{\"achievementsPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"descendantGroupsCount\":1" + "," + "\"description\":\"x\"" + "," + "\"descriptionHtml\":\"x\""
            + "," + "\"designatedAsCsp\":true" + "," + "\"dora\":{\"metrics\": [{\"changeFailureRate\": 1.5}]}" + ","
            + "\"doraPerformanceScoreCounts\":{\"nodes\": [{\"highProjectsCount\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"duoAutoModeEnabled\":true" + "," + "\"duoFeaturesEnabled\":true" + ","
            + "\"duoMcpServerNames\":[\"x\"]" + "," + "\"duoSettingsPath\":\"x\"" + ","
            + "\"duoWorkflowRunnerAvailable\":true" + ","
            + "\"duoWorkflowSessionArtifacts\":{\"nodes\": [{\"agentType\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"duoWorkflowStatusCheck\":{\"enabledFoundationalFlows\": [\"x\"]}" + ","
            + "\"duoWorkflowUsableRunnerType\":\"x\"" + ","
            + "\"duoWorkflowWorkflows\":{\"nodes\": [{\"agentName\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"editPath\":\"x\"" + "," + "\"emailsDisabled\":true" + "," + "\"emailsEnabled\":true" + ","
            + "\"enforceFreeUserCap\":true" + ","
            + "\"environmentScopes\":{\"nodes\": [{\"name\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"epic\":{\"blocked\": true}" + "," + "\"epicBoard\":{\"displayColors\": true}" + ","
            + "\"epicBoards\":{\"nodes\": [{\"displayColors\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"epics\":{\"nodes\": [{\"blocked\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"epicsEnabled\":true" + ","
            + "\"externalAuditEventDestinations\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"externalAuditEventStreamingDestinations\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"flowMetrics\":{\"cycleTime\": {\"identifier\": \"x\"}}" + "," + "\"fullName\":\"x\"" + ","
            + "\"fullPath\":\"x\"" + "," + "\"gitlabSubscription\":{\"active\": true}" + ","
            + "\"gitlabSubscriptionsPreviewBillableUserChange\":{\"newBillableUserCount\": 1}" + ","
            + "\"googleCloudLoggingConfigurations\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"groupMembers\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"groupMembersCount\":1" + "," + "\"id\":\"x\"" + ","
            + "\"importSourceUsers\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"isLinkedToSubscription\":true" + "," + "\"isSelfArchived\":true" + ","
            + "\"isSelfDeletionInProgress\":true" + "," + "\"isSelfDeletionScheduled\":true" + ","
            + "\"issues\":{\"nodes\": [{\"blocked\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"iterationCadences\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"iterations\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"label\":{\"archived\": true}" + ","
            + "\"labels\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"lfsEnabled\":true" + "," + "\"licensedFeatureAvailability\":{\"available\": true}" + ","
            + "\"licensedFeatures\":{\"hasBlockedIssuesFeature\": true}" + ","
            + "\"lifecycleTemplates\":[{\"id\": \"x\"}]" + ","
            + "\"lifecycles\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"linkPaths\":{\"autocompleteAwardEmojisPath\": \"x\"}" + ","
            + "\"lockAiAuditEventsStorageEnabled\":true" + "," + "\"lockAiGovernanceDapDashboardEnabled\":true" + ","
            + "\"lockAiGovernanceExternalAgentsDashboardEnabled\":true" + ","
            + "\"lockAiGovernanceMcpAuditingEnabled\":true" + "," + "\"lockBuiltInProjectTemplatesEnabled\":true" + ","
            + "\"lockDuoAutoModeEnabled\":true" + "," + "\"lockDuoFeaturesEnabled\":true" + ","
            + "\"lockMathRenderingLimitsEnabled\":true" + "," + "\"lockToolApprovalForSessionEnabled\":true" + ","
            + "\"markdownPaths\":{\"autocompleteSourcesPath\": \"text\"}" + "," + "\"markedForDeletion\":true" + ","
            + "\"markedForDeletionOn\":\"2024-05-01T10:15:30Z\"" + "," + "\"mathRenderingLimitsEnabled\":true" + ","
            + "\"maxAccessLevel\":{\"humanAccess\": \"x\"}" + ","
            + "\"memberRoles\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"mentionsDisabled\":true" + ","
            + "\"mergeRequests\":{\"nodes\": [{\"allowCollaboration\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"mergeRequestsEnabled\":true" + "," + "\"metadata\":{\"groupId\": \"x\"}" + ","
            + "\"milestones\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + "," + "\"namespaceSettings\":{\"stepUpAuthRequiredOauthProvider\": \"x\"}" + ","
            + "\"orbit\":{\"enabled\": true}" + "," + "\"organizationStateCounts\":{\"active\": 1}" + ","
            + "\"organizations\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"packageSettings\":{\"auditEventsEnabled\": true}" + ","
            + "\"packages\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pagesDeployments\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"parent\":{\"achievementsPath\": \"x\"}" + "," + "\"path\":\"x\"" + ","
            + "\"pendingMemberApprovals\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pendingMembers\":{\"nodes\": [{\"approved\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"permanentDeletionDate\":\"x\"" + ","
            + "\"pipelineAnalytics\":{\"monthPipelinesLabels\": [\"x\"]}" + ","
            + "\"pipelineExecutionPolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pipelineExecutionSchedulePolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"plan\":{\"isPaid\": true}" + "," + "\"policyStore\":{\"actions\": [{\"id\": \"x\"}]}" + ","
            + "\"projectComplianceRequirementsStatus\":{\"nodes\": [{\"failCount\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"projectComplianceStandardsAdherence\":{\"nodes\": [{\"checkName\": \"PREVENT_APPROVAL_BY_MERGE_REQUEST_AUTHOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"projectComplianceViolations\":{\"nodes\": [{\"aiAuditEventId\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"projectCreationLevel\":\"x\"" + "," + "\"projectStatistics\":{\"buildArtifactsSize\": 1.5}" + ","
            + "\"projects\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"projectsCount\":1" + ","
            + "\"recentIssueBoards\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"releases\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"remoteDevelopmentClusterAgents\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repositorySizeExcessProjectCount\":1" + "," + "\"requestAccessEnabled\":true" + ","
            + "\"requireTwoFactorAuthentication\":true" + "," + "\"rootNamespace\":{\"achievementsPath\": \"x\"}" + ","
            + "\"rootStorageStatistics\":{\"buildArtifactsSize\": 1.5}" + ","
            + "\"runnerCloudProvisioning\":{\"__typename\": \"CiRunnerGkeProvisioning\", \"projectSetupShellScript\": \"x\"}"
            + ","
            + "\"runners\":{\"nodes\": [{\"accessLevel\": \"NOT_PROTECTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"savedReplies\":{\"nodes\": [{\"content\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"savedReply\":{\"content\": \"x\"}" + ","
            + "\"savedViews\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"scanExecutionPolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"scanResultPolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"secretsManagerEntitlement\":{\"betaProgramEnded\": true}" + ","
            + "\"securityCategories\":[{\"description\": \"x\"}]" + ","
            + "\"securityMetrics\":{\"riskScore\": {\"projectCount\": 1}}" + ","
            + "\"securityPolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"securityPolicyLimits\":{\"approval\": {\"maxActiveReached\": true}}" + ","
            + "\"securityPolicyProject\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"securityPolicyProjectSuggestions\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"securityPostureCounters\":{\"total\": 1}" + "," + "\"shareWithGroupLock\":true" + ","
            + "\"sharedGroups\":{\"nodes\": [{\"achievementsPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"sharedProjects\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"sharedRunnersSetting\":\"DISABLED_AND_UNOVERRIDABLE\"" + ","
            + "\"sidebar\":{\"openEpicsCount\": 1}" + "," + "\"standardRole\":{\"accessLevel\": 1}" + ","
            + "\"standardRoles\":{\"nodes\": [{\"accessLevel\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"stats\":{\"releaseStats\": {\"releasesCount\": 1}}" + ","
            + "\"statuses\":{\"nodes\": [{\"category\": \"TRIAGE\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"storageSizeLimit\":1.5" + "," + "\"subgroupCreationLevel\":\"x\"" + ","
            + "\"subscribedSavedViewLimit\":1" + ","
            + "\"subscriptionHistory\":{\"nodes\": [{\"changeType\": \"GITLAB_SUBSCRIPTION_UPDATED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"timelogCategories\":{\"nodes\": [{\"billable\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"timelogs\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"toolApprovalForSessionEnabled\":true" + "," + "\"totalRepositorySize\":1.5" + ","
            + "\"totalRepositorySizeExcess\":1.5" + "," + "\"transferInProgress\":true" + ","
            + "\"triageAndRemediationCoverageCounters\":{\"autoCount\": 1}" + ","
            + "\"triageAndRemediationCreditEstimate\":{\"sampled\": true}" + ","
            + "\"triageAndRemediationFlowStatuses\":[{\"flowName\": \"x\"}]" + "," + "\"twoFactorGracePeriod\":1" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"userPermissions\":{\"adminAiCatalogItemConsumer\": true}" + ","
            + "\"valueStreamAnalytics\":{\"aggregationStatus\": {\"enabled\": true}}" + ","
            + "\"valueStreamDashboardUsageOverview\":{\"count\": 1}" + ","
            + "\"valueStreams\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"virtualRegistriesCleanupPolicy\":{\"cadence\": 1}" + ","
            + "\"virtualRegistriesContainerRegistries\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"virtualRegistriesContainerUpstreams\":{\"nodes\": [{\"cacheValidityHours\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"virtualRegistriesPackagesMavenRegistries\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"virtualRegistriesPackagesMavenUpstreams\":{\"nodes\": [{\"cacheValidityHours\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"virtualRegistriesSetting\":{\"enabled\": true}" + "," + "\"visibility\":\"x\"" + ","
            + "\"vulnerabilities\":{\"nodes\": [{\"aiExplanationAvailable\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"vulnerabilitiesCountByDay\":{\"nodes\": [{\"critical\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"vulnerabilityGrades\":[{\"count\": 1}]" + "," + "\"vulnerabilityIdentifierSearch\":[\"x\"]" + ","
            + "\"vulnerabilityManagementPolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"vulnerabilityNamespaceStatistic\":{\"critical\": 1}" + ","
            + "\"vulnerabilityScanners\":{\"nodes\": [{\"externalId\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"vulnerabilitySeveritiesCount\":{\"critical\": 1}" + "," + "\"webBasedCommitSigningEnabled\":true"
            + "," + "\"webPath\":\"x\"" + "," + "\"webUrl\":\"x\"" + ","
            + "\"webhook\":{\"alertStatus\": \"EXECUTABLE\"}" + ","
            + "\"wikiPages\":{\"nodes\": [{\"content\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"workItem\":{\"archived\": true}" + ","
            + "\"workItemDescriptionTemplates\":{\"nodes\": [{\"category\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"workItemMoveTargets\":[{\"sourceType\": {\"archived\": true}}]" + ","
            + "\"workItemSettings\":{\"customizableTypeVisibility\": true}" + ","
            + "\"workItemStateCounts\":{\"all\": 1}" + ","
            + "\"workItemTypes\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"workItems\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"workItemsWidgets\":[\"x\"]" + ","
            + "\"workforceSyncDefects\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"workforceSyncStatus\":{\"lastSuccessfulSyncAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"workspacesClusterAgents\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitLabGroupSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.achievements(
                Paging.first(1),
                GitLabGroupAchievementsFilterBuilder.builder().ids(List.of("x")).build(),
                GitLabAchievementSelector::avatarUrl));
        values.add(selector.achievementsPath());
        values.add(selector.actualRepositorySizeLimit());
        values.add(selector.actualSizeLimit());
        values.add(selector.addOnEligibleUsers(
                GitLabSubscriptionsAddOnType.DUO_CORE,
                List.of("x"),
                Paging.first(1),
                GitLabGroupAddOnEligibleUsersFilterBuilder.builder()
                        .sort(GitLabSubscriptionsUserSort.ID_ASC)
                        .search("x")
                        .filterByAssignedSeat("x")
                        .build(),
                GitLabAddOnUserSelector::active));
        values.add(selector.additionalPurchasedStorageSize());
        values.add(selector.adminEditPath());
        values.add(selector.adminShowPath());
        values.add(selector.aiAgentIdentities(
                Paging.first(1),
                GitLabGroupAiAgentIdentitiesFilterBuilder.builder()
                        .agentTypes(List.of(GitLabAiExternalAgentType.CLAUDE_CODE))
                        .userId("x")
                        .status(GitLabAiAgentIdentityStatus.ACTIVE)
                        .build(),
                GitLabAiAgentIdentitySelector::agentType));
        values.add(selector.aiAuditEventsStorageEnabled());
        values.add(selector.aiCatalogItems(
                Paging.first(1),
                GitLabGroupAiCatalogItemsFilterBuilder.builder()
                        .itemTypes(List.of(GitLabAiCatalogItemType.AGENT))
                        .enabledBy(List.of(GitLabAiCatalogGroupItemEnabledBy.INHERITANCE))
                        .excludeFoundational(true)
                        .search("x")
                        .sort(GitLabAiCatalogItemsSort.CATALOG_PRIORITY)
                        .build(),
                GitLabAiCatalogItemSelector::createdAt));
        values.add(selector.aiDomainSettings(
                GitLabAiDomainSettingType.ALLOWED,
                Paging.first(1),
                GitLabGroupAiDomainSettingsFilterBuilder.builder().search("x").build()));
        values.add(selector.aiGovernanceDapDashboardEnabled());
        values.add(selector.aiGovernanceExternalAgentsDashboardEnabled());
        values.add(selector.aiGovernanceMcpAuditingEnabled());
        values.add(selector.aiGovernanceMetrics(
                GitLabGroupAiGovernanceMetricsFilterBuilder.builder()
                        .timeframe(GitLabAiGovernanceMetricsTimeframe.LAST_24_HOURS)
                        .agentClass(GitLabAiGovernanceAgentClass.ALL)
                        .build(),
                GitLabAiGovernanceMetricsSelector::violationsCount));
        values.add(selector.aiGovernanceSessions(
                Paging.first(1),
                GitLabGroupAiGovernanceSessionsFilterBuilder.builder()
                        .id("x")
                        .flowType("x")
                        .agentClass(GitLabAiGovernanceAgentClass.ALL)
                        .agentType("x")
                        .sessionStartedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .sessionStartedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .triggeredByUserId("x")
                        .toolName("x")
                        .toolRisk(GitLabAiGovernanceToolRisk.READ)
                        .triggerEventType(GitLabAiGovernanceSessionTriggerEventType.MENTION)
                        .hasViolation(true)
                        .not(GitLabAiGovernanceSessionNegatedFilterInputBuilder.builder()
                                .build())
                        .projectPath("x")
                        .build(),
                GitLabAiGovernanceSessionSelector::agentType));
        values.add(selector.aiGovernanceToolCalls(
                GitLabGroupAiGovernanceToolCallsFilterBuilder.builder()
                        .timeframe(GitLabAiGovernanceMetricsTimeframe.LAST_24_HOURS)
                        .agentClass(GitLabAiGovernanceAgentClass.ALL)
                        .build(),
                GitLabAiGovernanceToolCallsReportSelector::approximate));
        values.add(selector.aiMetrics(
                GitLabGroupAiMetricsFilterBuilder.builder()
                        .startDate(LocalDate.of(2024, 5, 1))
                        .endDate(LocalDate.of(2024, 5, 1))
                        .build(),
                GitLabAiMetricsSelector::codeContributorsCount));
        values.add(selector.aiSettings(GitLabAiNamespaceSettingsSelector::aiCatalogRestrictedToGroupHierarchy));
        values.add(selector.aiUsageData(child -> child.all(Paging.first(1), GitLabAiUsageEventSelector::event)));
        values.add(selector.aiUserMetrics(
                Paging.first(1),
                GitLabGroupAiUserMetricsFilterBuilder.builder()
                        .startDate(LocalDate.of(2024, 5, 1))
                        .endDate(LocalDate.of(2024, 5, 1))
                        .sort(GitLabAiUserMetricsSort.TOTAL_EVENTS_COUNT_DESC)
                        .build(),
                GitLabAiUserMetricsSelector::lastDuoActivityOn));
        values.add(selector.allowStaleRunnerPruning());
        values.add(selector.amazonS3Configurations(
                Paging.first(1), GitLabAmazonS3ConfigurationTypeSelector::accessKeyXid));
        values.add(selector.analytics(GitLabAnalyticsSelector::agentPlatformCreditsSyncedAt));
        values.add(selector.analyzerStatuses(GitLabAnalyzerGroupStatusTypeSelector::analyzerType));
        values.add(
                selector.anthropicComplianceIntegration(GitLabAnthropicComplianceIntegrationSelector::disabledReason));
        values.add(selector.approvalPolicies(
                Paging.first(1),
                GitLabGroupApprovalPoliciesFilterBuilder.builder()
                        .relationship(GitLabSecurityPolicyRelationType.DIRECT)
                        .includeUnscoped(true)
                        .deduplicatePolicies(true)
                        .build(),
                GitLabApprovalPolicySelector::csp));
        values.add(selector.archived());
        values.add(selector.autoDevopsEnabled());
        values.add(selector.autocompleteUsers(
                GitLabGroupAutocompleteUsersFilterBuilder.builder().search("x").build(),
                GitLabAutocompletedUserSelector::active));
        values.add(selector.availableFeatures(GitLabNamespaceAvailableFeaturesSelector::hasBlockedIssuesFeature));
        values.add(selector.availableSecurityScanProfiles(
                GitLabGroupAvailableSecurityScanProfilesFilterBuilder.builder()
                        .type(GitLabSecurityScanProfileType.SAST)
                        .gitlabRecommended(true)
                        .build(),
                GitLabScanProfileTypeSelector::configuration));
        values.add(selector.avatarUrl());
        values.add(selector.billableMembersCount(GitLabGroupBillableMembersCountFilterBuilder.builder()
                .requestedHostedPlan("x")
                .build()));
        values.add(selector.board("x", GitLabBoardSelector::createdAt));
        values.add(selector.boards(
                Paging.first(1),
                GitLabGroupBoardsFilterBuilder.builder().id("x").build(),
                GitLabBoardSelector::createdAt));
        values.add(selector.builtInProjectTemplatesEnabled());
        values.add(selector.canPushInitialCommit());
        values.add(selector.ciCdSettings(GitLabCiCdSettingsSelector::pipelineVariablesDefaultRole));
        values.add(selector.ciQueueingHistory(
                GitLabGroupCiQueueingHistoryFilterBuilder.builder()
                        .fromTime(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .toTime(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                child -> child.timeSeries(GitLabQueueingHistoryTimeSeriesSelector::p50)));
        values.add(selector.ciVariables(
                Paging.first(1),
                GitLabGroupCiVariablesFilterBuilder.builder()
                        .sort(GitLabCiVariableSort.KEY_ASC)
                        .build(),
                GitLabCiGroupVariableSelector::description));
        values.add(selector.clusterAgents(
                Paging.first(1),
                GitLabGroupClusterAgentsFilterBuilder.builder()
                        .hasVulnerabilities(true)
                        .hasRemoteDevelopmentAgentConfig(true)
                        .hasWorkspacesAgentConfig(true)
                        .hasRemoteDevelopmentEnabled(true)
                        .build(),
                GitLabClusterAgentSelector::createdAt));
        values.add(selector.codeCoverageActivities(
                LocalDate.of(2024, 5, 1), Paging.first(1), GitLabCodeCoverageActivitySelector::averageCoverage));
        values.add(selector.complianceFrameworkCoverageSummary(
                GitLabComplianceFrameworkCoverageSummarySelector::coveredCount));
        values.add(selector.complianceFrameworks(
                Paging.first(1),
                GitLabGroupComplianceFrameworksFilterBuilder.builder()
                        .id("x")
                        .search("x")
                        .sort(GitLabComplianceFrameworkSort.NAME_ASC)
                        .ids(List.of("x"))
                        .build(),
                GitLabComplianceFrameworkSelector::color));
        values.add(selector.complianceFrameworksCoverageDetails(
                Paging.first(1), GitLabComplianceFrameworkCoverageDetailSelector::coveredCount));
        values.add(selector.complianceFrameworksNeedingAttention(
                Paging.first(1), GitLabComplianceFrameworksNeedingAttentionSelector::id));
        values.add(selector.complianceRequirementControlCoverage(GitLabRequirementControlCoverageSelector::failed));
        values.add(selector.complianceRequirementCoverage(GitLabRequirementCoverageSelector::failed));
        values.add(selector.componentVersions("x", Paging.first(1), GitLabComponentVersionSelector::id));
        values.add(selector.components(
                GitLabGroupComponentsFilterBuilder.builder().name("x").build(), GitLabComponentSelector::id));
        values.add(selector.contactStateCounts(
                GitLabGroupContactStateCountsFilterBuilder.builder()
                        .search("x")
                        .state(GitLabCustomerRelationsContactState.ALL)
                        .build(),
                GitLabContactStateCountsSelector::active));
        values.add(selector.contacts(
                Paging.first(1),
                GitLabGroupContactsFilterBuilder.builder()
                        .sort(GitLabContactSort.FIRST_NAME_ASC)
                        .search("x")
                        .state(GitLabCustomerRelationsContactState.ALL)
                        .ids(List.of("x"))
                        .build(),
                GitLabCustomerRelationsContactSelector::active));
        values.add(selector.containerRepositories(
                Paging.first(1),
                GitLabGroupContainerRepositoriesFilterBuilder.builder()
                        .name("x")
                        .sort(GitLabContainerRepositorySort.NAME_ASC)
                        .build(),
                GitLabContainerRepositorySelector::createdAt));
        values.add(selector.containerRepositoriesCount());
        values.add(selector.containsLockedProjects());
        values.add(selector.contributions(
                LocalDate.of(2024, 5, 1),
                LocalDate.of(2024, 5, 1),
                Paging.first(1),
                GitLabContributionAnalyticsContributionSelector::issuesClosed));
        values.add(selector.createdAt());
        values.add(selector.crossProjectPipelineAvailable());
        values.add(selector.customAttributes(GitLabCustomAttributeSelector::key));
        values.add(selector.customEmoji(
                Paging.first(1),
                GitLabGroupCustomEmojiFilterBuilder.builder()
                        .includeAncestorGroups(true)
                        .build(),
                GitLabCustomEmojiSelector::createdAt));
        values.add(selector.customField("x", GitLabCustomFieldSelector::active));
        values.add(selector.customFields(
                Paging.first(1),
                GitLabGroupCustomFieldsFilterBuilder.builder()
                        .active(true)
                        .fieldType(GitLabCustomFieldType.SINGLE_SELECT)
                        .search("x")
                        .workItemTypeId("x")
                        .build(),
                GitLabCustomFieldSelector::active));
        values.add(selector.customizableDashboardVisualizations(
                Paging.first(1),
                GitLabGroupCustomizableDashboardVisualizationsFilterBuilder.builder()
                        .slug("x")
                        .build(),
                GitLabCustomizableDashboardVisualizationSelector::data));
        values.add(selector.customizableDashboards(
                Paging.first(1),
                GitLabGroupCustomizableDashboardsFilterBuilder.builder()
                        .slug("x")
                        .category(GitLabCustomizableDashboardCategory.ANALYTICS)
                        .build(),
                GitLabCustomizableDashboardSelector::category));
        values.add(selector.dataTransfer(
                GitLabGroupDataTransferFilterBuilder.builder()
                        .from(LocalDate.of(2024, 5, 1))
                        .to(LocalDate.of(2024, 5, 1))
                        .build(),
                child -> child.egressNodes(Paging.first(1), GitLabEgressNodeSelector::artifactsEgress)));
        values.add(selector.dependencies(
                Paging.first(1),
                GitLabGroupDependenciesFilterBuilder.builder()
                        .sort(GitLabDependencySort.NAME_DESC)
                        .packageManagers(List.of(GitLabPackageManager.BUNDLER))
                        .componentNames(List.of("x"))
                        .componentIds(List.of("x"))
                        .sourceTypes(List.of(GitLabSbomSourceType.CONTAINER_SCANNING_FOR_REGISTRY))
                        .componentVersions(List.of("x"))
                        .licenses(List.of("x"))
                        .notComponentVersions(List.of("x"))
                        .policyViolations(List.of(GitLabPolicyViolations.DISMISSED_IN_MR))
                        .trackedRefIds(List.of("x"))
                        .trackedRefsScope(GitLabSecurityTrackedRefScope.DEFAULT_BRANCHES)
                        .malware(true)
                        .build(),
                GitLabDependencySelector::hasDependencyPaths));
        values.add(selector.dependencyAggregations(
                Paging.first(1),
                GitLabGroupDependencyAggregationsFilterBuilder.builder()
                        .sort(GitLabDependencySort.NAME_DESC)
                        .packageManagers(List.of(GitLabPackageManager.BUNDLER))
                        .componentNames(List.of("x"))
                        .componentIds(List.of("x"))
                        .sourceTypes(List.of(GitLabSbomSourceType.CONTAINER_SCANNING_FOR_REGISTRY))
                        .componentVersions(List.of("x"))
                        .licenses(List.of("x"))
                        .notComponentVersions(List.of("x"))
                        .policyViolations(List.of(GitLabPolicyViolations.DISMISSED_IN_MR))
                        .trackedRefIds(List.of("x"))
                        .trackedRefsScope(GitLabSecurityTrackedRefScope.DEFAULT_BRANCHES)
                        .malware(true)
                        .projectCountMin(1)
                        .projectCountMax(1)
                        .projectIds(List.of("x"))
                        .build(),
                GitLabDependencyAggregationSelector::id));
        values.add(selector.dependencyFirewall(GitLabDependencyFirewallSelector::status));
        values.add(selector.dependencyFirewallActivitySummary(
                GitLabGroupDependencyFirewallActivitySummaryFilterBuilder.builder()
                        .from(LocalDate.of(2024, 5, 1))
                        .to(LocalDate.of(2024, 5, 1))
                        .build(),
                GitLabDependencyFirewallActivitySummarySelector::activeRules));
        values.add(selector.dependencyFirewallRuleActivity(
                GitLabGroupDependencyFirewallRuleActivityFilterBuilder.builder()
                        .from(LocalDate.of(2024, 5, 1))
                        .to(LocalDate.of(2024, 5, 1))
                        .build(),
                GitLabDependencyFirewallRuleActivitySelector::activityCount));
        values.add(selector.dependencyLocations(
                "x",
                Paging.first(1),
                GitLabGroupDependencyLocationsFilterBuilder.builder()
                        .search("x")
                        .build(),
                GitLabDependencyLocationSelector::hasDependencyPaths));
        values.add(selector.dependencyProxyBlobCount());
        values.add(selector.dependencyProxyBlobs(Paging.first(1), GitLabDependencyProxyBlobSelector::createdAt));
        values.add(selector.dependencyProxyImageCount());
        values.add(selector.dependencyProxyImagePrefix());
        values.add(selector.dependencyProxyImageTtlPolicy(GitLabDependencyProxyImageTtlGroupPolicySelector::createdAt));
        values.add(
                selector.dependencyProxyManifests(Paging.first(1), GitLabDependencyProxyManifestSelector::createdAt));
        values.add(selector.dependencyProxySetting(GitLabDependencyProxySettingSelector::enabled));
        values.add(selector.dependencyProxyTotalSize());
        values.add(selector.dependencyProxyTotalSizeBytes());
        values.add(selector.dependencyProxyTotalSizeInBytes());
        values.add(selector.descendantGroups(
                Paging.first(1),
                GitLabGroupDescendantGroupsFilterBuilder.builder()
                        .includeParentDescendants(true)
                        .owned(true)
                        .search("x")
                        .ids(List.of("x"))
                        .archived(true)
                        .sort(GitLabGroupSort.SIMILARITY)
                        .build(),
                GitLabGroupSelector::achievementsPath));
        values.add(selector.descendantGroupsCount());
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.designatedAsCsp());
        values.add(selector.dora(child -> child.metrics(GitLabDoraMetricSelector::changeFailureRate)));
        values.add(selector.doraPerformanceScoreCounts(
                Paging.first(1),
                GitLabGroupDoraPerformanceScoreCountsFilterBuilder.builder()
                        .projectFilters(
                                GitLabDoraProjectFilterInputBuilder.builder().build())
                        .build(),
                GitLabDoraPerformanceScoreCountSelector::highProjectsCount));
        values.add(selector.duoAutoModeEnabled());
        values.add(selector.duoFeaturesEnabled());
        values.add(selector.duoMcpServerNames());
        values.add(selector.duoSettingsPath());
        values.add(selector.duoWorkflowRunnerAvailable());
        values.add(selector.duoWorkflowSessionArtifacts(
                Paging.first(1),
                GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder.builder()
                        .workflowDefinition("x")
                        .agentClass(GitLabAiGovernanceAgentClass.ALL)
                        .workflowCreatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .workflowCreatedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .not(GitLabDuoWorkflowSessionArtifactNegatedFilterInputBuilder.builder()
                                .build())
                        .workflowId("x")
                        .triggeredByUserId("x")
                        .projectPath("x")
                        .build(),
                GitLabDuoWorkflowSessionArtifactSelector::agentType));
        values.add(selector.duoWorkflowStatusCheck(GitLabDuoWorkflowGroupEnablementSelector::enabledFoundationalFlows));
        values.add(selector.duoWorkflowUsableRunnerType());
        values.add(selector.duoWorkflowWorkflows(
                Paging.first(1),
                GitLabGroupDuoWorkflowWorkflowsFilterBuilder.builder()
                        .projectPath("x")
                        .projectId("x")
                        .namespaceId("x")
                        .mergeRequestIid("x")
                        .type("x")
                        .excludeTypes(List.of("x"))
                        .excludeSourceTypes(List.of(GitLabDuoWorkflowSourceType.SLACK))
                        .excludeCreatedInteractiveCliSessions(true)
                        .sort(GitLabDuoWorkflowsWorkflowSort.STATUS_ASC)
                        .environment(GitLabWorkflowEnvironment.CHAT_PARTIAL)
                        .workflowId("x")
                        .ids(List.of("x"))
                        .search("x")
                        .statusGroup(GitLabDuoWorkflowStatusGroup.ACTIVE)
                        .statuses(List.of(GitLabDuoWorkflowStatus.CREATED))
                        .updatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .workItemIid("x")
                        .build(),
                GitLabDuoWorkflowSelector::agentName));
        values.add(selector.editPath());
        values.add(selector.emailsDisabled());
        values.add(selector.emailsEnabled());
        values.add(selector.enforceFreeUserCap());
        values.add(selector.environmentScopes(
                Paging.first(1),
                GitLabGroupEnvironmentScopesFilterBuilder.builder()
                        .name("x")
                        .search("x")
                        .build(),
                GitLabCiGroupEnvironmentScopeSelector::name));
        values.add(selector.epic(
                GitLabGroupEpicFilterBuilder.builder()
                        .timeframe(GitLabTimeframeBuilder.builder()
                                .start(LocalDate.of(2024, 5, 1))
                                .end(LocalDate.of(2024, 5, 1))
                                .build())
                        .search("x")
                        .in(List.of(GitLabIssuableSearchableField.TITLE))
                        .iid("x")
                        .iids(List.of("x"))
                        .state(GitLabEpicState.ALL)
                        .sort(GitLabEpicSort.START_DATE_DESC)
                        .authorUsername("x")
                        .labelName(List.of("x"))
                        .milestoneTitle("x")
                        .iidStartsWith("x")
                        .includeAncestorGroups(true)
                        .includeDescendantGroups(true)
                        .confidential(true)
                        .myReactionEmoji("x")
                        .subscribed(GitLabSubscriptionStatus.EXPLICITLY_SUBSCRIBED)
                        .customField(List.of(GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder()
                                .build()))
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .not(GitLabNegatedEpicFilterInputBuilder.builder().build())
                        .or(GitLabUnionedEpicFilterInputBuilder.builder().build())
                        .topLevelHierarchyOnly(true)
                        .build(),
                GitLabEpicSelector::blocked));
        values.add(selector.epicBoard("x", GitLabEpicBoardSelector::displayColors));
        values.add(selector.epicBoards(Paging.first(1), GitLabEpicBoardSelector::displayColors));
        values.add(selector.epics(
                Paging.first(1),
                GitLabGroupEpicsFilterBuilder.builder()
                        .timeframe(GitLabTimeframeBuilder.builder()
                                .start(LocalDate.of(2024, 5, 1))
                                .end(LocalDate.of(2024, 5, 1))
                                .build())
                        .search("x")
                        .in(List.of(GitLabIssuableSearchableField.TITLE))
                        .iid("x")
                        .iids(List.of("x"))
                        .state(GitLabEpicState.ALL)
                        .sort(GitLabEpicSort.START_DATE_DESC)
                        .authorUsername("x")
                        .labelName(List.of("x"))
                        .milestoneTitle("x")
                        .iidStartsWith("x")
                        .includeAncestorGroups(true)
                        .includeDescendantGroups(true)
                        .confidential(true)
                        .myReactionEmoji("x")
                        .subscribed(GitLabSubscriptionStatus.EXPLICITLY_SUBSCRIBED)
                        .customField(List.of(GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder()
                                .build()))
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .not(GitLabNegatedEpicFilterInputBuilder.builder().build())
                        .or(GitLabUnionedEpicFilterInputBuilder.builder().build())
                        .topLevelHierarchyOnly(true)
                        .build(),
                GitLabEpicSelector::blocked));
        values.add(selector.epicsEnabled());
        values.add(selector.externalAuditEventDestinations(
                Paging.first(1), GitLabExternalAuditEventDestinationSelector::active));
        values.add(selector.externalAuditEventStreamingDestinations(
                Paging.first(1), GitLabGroupAuditEventStreamingDestinationSelector::active));
        values.add(selector.flowMetrics(child -> child.cycleTime(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabValueStreamAnalyticsMetricSelector::identifier)));
        values.add(selector.fullName());
        values.add(selector.fullPath());
        values.add(selector.gitlabSubscription(GitLabSubscriptionSelector::active));
        values.add(selector.gitlabSubscriptionsPreviewBillableUserChange(
                GitLabSubscriptionsUserRole.GUEST,
                GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder.builder()
                        .addGroupId(1)
                        .addUserEmails(List.of("x"))
                        .addUserIds(List.of(1))
                        .memberRoleId(1)
                        .build(),
                GitLabPreviewBillableUserChangeSelector::newBillableUserCount));
        values.add(selector.googleCloudLoggingConfigurations(
                Paging.first(1), GitLabGoogleCloudLoggingConfigurationTypeSelector::active));
        values.add(selector.groupMembers(
                Paging.first(1),
                GitLabGroupGroupMembersFilterBuilder.builder()
                        .search("x")
                        .sort(GitLabMemberSort.ACCESS_LEVEL_ASC)
                        .relations(List.of(GitLabGroupMemberRelation.DIRECT))
                        .accessLevels(List.of(GitLabAccessLevelEnum.NO_ACCESS))
                        .enterprise(true)
                        .ids(List.of("x"))
                        .build(),
                GitLabGroupMemberSelector::createdAt));
        values.add(selector.groupMembersCount(GitLabGroupGroupMembersCountFilterBuilder.builder()
                .excludeInvites(true)
                .limit(1)
                .build()));
        values.add(selector.id());
        values.add(selector.importSourceUsers(
                Paging.first(1),
                GitLabGroupImportSourceUsersFilterBuilder.builder()
                        .statuses(List.of(GitLabImportSourceUserStatus.PENDING_REASSIGNMENT))
                        .search("x")
                        .sort(GitLabSourceUserSort.STATUS_ASC)
                        .build(),
                GitLabImportSourceUserSelector::createdAt));
        values.add(selector.isLinkedToSubscription());
        values.add(selector.isSelfArchived());
        values.add(selector.isSelfDeletionInProgress());
        values.add(selector.isSelfDeletionScheduled());
        values.add(selector.issues(
                Paging.first(1),
                GitLabGroupIssuesFilterBuilder.builder()
                        .search("x")
                        .in(List.of(GitLabIssuableSearchableField.TITLE))
                        .assigneeId("x")
                        .assigneeUsername("x")
                        .assigneeUsernames(List.of("x"))
                        .assigneeWildcardId(GitLabAssigneeWildcardId.NONE)
                        .authorUsername("x")
                        .closedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .closedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .confidential(true)
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .crmContactId("x")
                        .crmOrganizationId("x")
                        .dueAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .dueBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .iid("x")
                        .iids(List.of("x"))
                        .labelName(List.of("x"))
                        .milestoneTitle(List.of("x"))
                        .milestoneWildcardId(GitLabMilestoneWildcardId.NONE)
                        .myReactionEmoji("x")
                        .not(GitLabNegatedIssueFilterInputBuilder.builder().build())
                        .or(GitLabUnionedIssueFilterInputBuilder.builder().build())
                        .subscribed(GitLabSubscriptionStatus.EXPLICITLY_SUBSCRIBED)
                        .types(List.of(GitLabIssueType.ISSUE))
                        .updatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .workItemTypeIds(List.of("x"))
                        .customField(List.of(GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder()
                                .build()))
                        .epicId("x")
                        .epicWildcardId(GitLabEpicWildcardId.NONE)
                        .includeSubepics(true)
                        .iterationId(List.of("x"))
                        .iterationTitle("x")
                        .iterationWildcardId(GitLabIterationWildcardId.NONE)
                        .iterationCadenceId(List.of("x"))
                        .weight("x")
                        .weightWildcardId(GitLabWeightWildcardId.NONE)
                        .healthStatusFilter(GitLabHealthStatusFilter.NONE)
                        .status(GitLabWorkItemWidgetStatusFilterInputBuilder.builder()
                                .build())
                        .sort(GitLabIssueSort.DUE_DATE_ASC)
                        .state(GitLabIssuableState.OPENED)
                        .healthStatus(GitLabHealthStatus.ON_TRACK)
                        .includeSubgroups(true)
                        .includeArchived(true)
                        .build(),
                GitLabIssueSelector::blocked));
        values.add(selector.iterationCadences(
                Paging.first(1),
                GitLabGroupIterationCadencesFilterBuilder.builder()
                        .id("x")
                        .title("x")
                        .durationInWeeks(1)
                        .automatic(true)
                        .active(true)
                        .includeAncestorGroups(true)
                        .build(),
                GitLabIterationCadenceSelector::active));
        values.add(selector.iterations(
                Paging.first(1),
                GitLabGroupIterationsFilterBuilder.builder()
                        .timeframe(GitLabTimeframeBuilder.builder()
                                .start(LocalDate.of(2024, 5, 1))
                                .end(LocalDate.of(2024, 5, 1))
                                .build())
                        .state(GitLabIterationState.UPCOMING)
                        .title("x")
                        .search("x")
                        .in(List.of(GitLabIterationSearchableField.TITLE))
                        .id("x")
                        .iid("x")
                        .includeAncestors(true)
                        .includeDescendants(true)
                        .iterationCadenceIds(List.of("x"))
                        .sort(GitLabIterationSort.CADENCE_AND_DUE_DATE_ASC)
                        .build(),
                GitLabIterationSelector::createdAt));
        values.add(selector.label("x", GitLabLabelSelector::archived));
        values.add(selector.labels(
                Paging.first(1),
                GitLabGroupLabelsFilterBuilder.builder()
                        .title("x")
                        .searchTerm("x")
                        .fuzzySearch(true)
                        .searchIn(List.of(GitLabLabelSearchFieldList.TITLE))
                        .includeAncestorGroups(true)
                        .archived(true)
                        .includeDescendantGroups(true)
                        .onlyGroupLabels(true)
                        .build(),
                GitLabLabelSelector::archived));
        values.add(selector.lfsEnabled());
        values.add(selector.licensedFeatureAvailability(
                GitLabLicensedFeature.AUDIT_EVENTS, GitLabLicensedFeatureAvailabilitySelector::available));
        values.add(selector.licensedFeatures(GitLabNamespaceAvailableFeaturesSelector::hasBlockedIssuesFeature));
        values.add(selector.lifecycleTemplates(GitLabWorkItemLifecycleSelector::id));
        values.add(selector.lifecycles(Paging.first(1), GitLabWorkItemLifecycleSelector::id));
        values.add(selector.linkPaths(GitLabNamespacesLinkPathsSelector::autocompleteAwardEmojisPath));
        values.add(selector.lockAiAuditEventsStorageEnabled());
        values.add(selector.lockAiGovernanceDapDashboardEnabled());
        values.add(selector.lockAiGovernanceExternalAgentsDashboardEnabled());
        values.add(selector.lockAiGovernanceMcpAuditingEnabled());
        values.add(selector.lockBuiltInProjectTemplatesEnabled());
        values.add(selector.lockDuoAutoModeEnabled());
        values.add(selector.lockDuoFeaturesEnabled());
        values.add(selector.lockMathRenderingLimitsEnabled());
        values.add(selector.lockToolApprovalForSessionEnabled());
        values.add(selector.markdownPaths(GitLabMarkdownPathsSelector::autocompleteSourcesPath));
        values.add(selector.markedForDeletion());
        values.add(selector.markedForDeletionOn());
        values.add(selector.mathRenderingLimitsEnabled());
        values.add(selector.maxAccessLevel(GitLabAccessLevelSelector::humanAccess));
        values.add(selector.memberRoles(
                Paging.first(1),
                GitLabGroupMemberRolesFilterBuilder.builder()
                        .assignable(true)
                        .id("x")
                        .ids(List.of("x"))
                        .orderBy(GitLabMemberRolesOrderBy.NAME)
                        .sort(GitLabSortDirectionEnum.ASC)
                        .build(),
                GitLabMemberRoleSelector::createdAt));
        values.add(selector.mentionsDisabled());
        values.add(selector.mergeRequests(
                Paging.first(1),
                GitLabGroupMergeRequestsFilterBuilder.builder()
                        .search("x")
                        .in(List.of(GitLabIssuableSearchableField.TITLE))
                        .approver(List.of("x"))
                        .approvedBy(List.of("x"))
                        .releaseTag("x")
                        .iids(List.of("x"))
                        .mergedBy("x")
                        .myReactionEmoji("x")
                        .or(GitLabUnionedMergeRequestFilterInputBuilder.builder()
                                .build())
                        .sourceBranches(List.of("x"))
                        .targetBranches(List.of("x"))
                        .state(GitLabMergeRequestState.MERGED)
                        .draft(true)
                        .blobPath("x")
                        .closedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .closedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .deployedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .deployedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .deploymentId("x")
                        .environmentName("x")
                        .updatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .ignoredReviewerUsername("x")
                        .labelName(List.of("x"))
                        .labels(List.of("x"))
                        .mergedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .mergedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .milestoneTitle("x")
                        .milestoneWildcardId(GitLabMilestoneWildcardId.NONE)
                        .reviewState(GitLabMergeRequestReviewState.UNREVIEWED)
                        .reviewStates(List.of(GitLabMergeRequestReviewState.UNREVIEWED))
                        .subscribed(GitLabSubscriptionStatus.EXPLICITLY_SUBSCRIBED)
                        .not(GitLabMergeRequestsResolverNegatedParamsBuilder.builder()
                                .build())
                        .sort(GitLabMergeRequestSort.MERGED_AT_ASC)
                        .includeSubgroups(true)
                        .includeArchived(true)
                        .assigneeUsername("x")
                        .assigneeUsernames(List.of("x"))
                        .assigneeWildcardId(GitLabAssigneeWildcardId.NONE)
                        .reviewerUsername("x")
                        .reviewerWildcardId(GitLabReviewerWildcardId.NONE)
                        .authorUsername("x")
                        .build(),
                GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.mergeRequestsEnabled());
        values.add(selector.metadata(GitLabNamespaceMetadataSelector::groupId));
        values.add(selector.milestones(
                Paging.first(1),
                GitLabGroupMilestonesFilterBuilder.builder()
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
        values.add(selector.orbit(GitLabOrbitNamespaceSelector::enabled));
        values.add(selector.organizationStateCounts(
                GitLabGroupOrganizationStateCountsFilterBuilder.builder()
                        .search("x")
                        .state(GitLabCustomerRelationsOrganizationState.ALL)
                        .build(),
                GitLabOrganizationStateCountsSelector::active));
        values.add(selector.organizations(
                Paging.first(1),
                GitLabGroupOrganizationsFilterBuilder.builder()
                        .sort(GitLabOrganizationSort.NAME_ASC)
                        .search("x")
                        .state(GitLabCustomerRelationsOrganizationState.ALL)
                        .ids(List.of("x"))
                        .build(),
                GitLabCustomerRelationsOrganizationSelector::active));
        values.add(selector.packageSettings(GitLabPackageSettingsSelector::auditEventsEnabled));
        values.add(selector.packages(
                Paging.first(1),
                GitLabGroupPackagesFilterBuilder.builder()
                        .sort(GitLabPackageGroupSort.PROJECT_PATH_DESC)
                        .packageName("x")
                        .packageType(GitLabPackageTypeEnum.MAVEN)
                        .packageVersion("x")
                        .status(GitLabPackageStatus.DEFAULT)
                        .includeVersionless(true)
                        .build(),
                GitLabPackageSelector::createdAt));
        values.add(selector.pagesDeployments(
                Paging.first(1),
                GitLabGroupPagesDeploymentsFilterBuilder.builder()
                        .active(true)
                        .sort(GitLabSort.UPDATED_DESC)
                        .versioned(true)
                        .build(),
                GitLabPagesDeploymentSelector::active));
        values.add(selector.parent(GitLabGroupSelector::achievementsPath));
        values.add(selector.path());
        values.add(selector.pendingMemberApprovals(Paging.first(1), GitLabMemberApprovalSelector::createdAt));
        values.add(selector.pendingMembers(Paging.first(1), GitLabPendingMemberInterfaceSelector::approved));
        values.add(selector.permanentDeletionDate());
        values.add(selector.pipelineAnalytics(
                GitLabGroupPipelineAnalyticsFilterBuilder.builder()
                        .source(GitLabCiPipelineSources.UNKNOWN)
                        .ref("x")
                        .fromTime(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .toTime(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .subgroupFullPaths(List.of("x"))
                        .nameSearch("x")
                        .build(),
                GitLabPipelineAnalyticsSelector::monthPipelinesLabels));
        values.add(selector.pipelineExecutionPolicies(
                Paging.first(1),
                GitLabGroupPipelineExecutionPoliciesFilterBuilder.builder()
                        .relationship(GitLabSecurityPolicyRelationType.DIRECT)
                        .includeUnscoped(true)
                        .deduplicatePolicies(true)
                        .build(),
                GitLabPipelineExecutionPolicySelector::csp));
        values.add(selector.pipelineExecutionSchedulePolicies(
                Paging.first(1),
                GitLabGroupPipelineExecutionSchedulePoliciesFilterBuilder.builder()
                        .relationship(GitLabSecurityPolicyRelationType.DIRECT)
                        .includeUnscoped(true)
                        .deduplicatePolicies(true)
                        .build(),
                GitLabPipelineExecutionSchedulePolicySelector::csp));
        values.add(selector.plan(GitLabNamespacePlanSelector::isPaid));
        values.add(selector.policyStore(child -> child.actions(GitLabPolicyStoreActionSelector::id)));
        values.add(selector.projectComplianceRequirementsStatus(
                Paging.first(1),
                GitLabGroupProjectComplianceRequirementsStatusFilterBuilder.builder()
                        .filters(GitLabGroupProjectRequirementComplianceStatusInputBuilder.builder()
                                .build())
                        .orderBy(GitLabProjectComplianceRequirementStatusOrderBy.PROJECT)
                        .build(),
                GitLabProjectComplianceRequirementStatusSelector::failCount));
        values.add(selector.projectComplianceStandardsAdherence(
                Paging.first(1),
                GitLabGroupProjectComplianceStandardsAdherenceFilterBuilder.builder()
                        .filters(GitLabComplianceStandardsAdherenceInputBuilder.builder()
                                .build())
                        .build(),
                GitLabComplianceStandardsAdherenceSelector::checkName));
        values.add(selector.projectComplianceViolations(
                Paging.first(1),
                GitLabGroupProjectComplianceViolationsFilterBuilder.builder()
                        .filters(GitLabProjectComplianceViolationFilterInputBuilder.builder()
                                .build())
                        .build(),
                GitLabProjectComplianceViolationSelector::aiAuditEventId));
        values.add(selector.projectCreationLevel());
        values.add(selector.projectStatistics(GitLabNamespaceProjectStatisticsSelector::buildArtifactsSize));
        values.add(selector.projects(
                Paging.first(1),
                GitLabGroupProjectsFilterBuilder.builder()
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
        values.add(selector.projectsCount());
        values.add(selector.recentIssueBoards(Paging.first(1), GitLabBoardSelector::createdAt));
        values.add(selector.releases(
                Paging.first(1),
                GitLabGroupReleasesFilterBuilder.builder()
                        .sort(GitLabGroupReleaseSort.RELEASED_AT_DESC)
                        .build(),
                GitLabReleaseSelector::createdAt));
        values.add(selector.remoteDevelopmentClusterAgents(
                GitLabNamespaceClusterAgentFilter.AVAILABLE, Paging.first(1), GitLabClusterAgentSelector::createdAt));
        values.add(selector.repositorySizeExcessProjectCount());
        values.add(selector.requestAccessEnabled());
        values.add(selector.requireTwoFactorAuthentication());
        values.add(selector.rootNamespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.rootStorageStatistics(GitLabRootStorageStatisticsSelector::buildArtifactsSize));
        values.add(selector.runnerCloudProvisioning(
                GitLabCiRunnerCloudProvider.GOOGLE_CLOUD,
                "x",
                child -> child.on(
                        GitLabCiRunnerGkeProvisioningSelector.class,
                        GitLabCiRunnerGkeProvisioningSelector::projectSetupShellScript)));
        values.add(selector.runners(
                Paging.first(1),
                GitLabGroupRunnersFilterBuilder.builder()
                        .active(true)
                        .paused(true)
                        .status(GitLabCiRunnerStatus.ONLINE)
                        .type(GitLabCiRunnerType.INSTANCE_TYPE)
                        .tagList(List.of("x"))
                        .search("x")
                        .sort(GitLabCiRunnerSort.CONTACTED_ASC)
                        .upgradeStatus(GitLabCiRunnerUpgradeStatus.INVALID)
                        .creatorId("x")
                        .creatorUsername("x")
                        .versionPrefix("x")
                        .ownerFullPath("x")
                        .membership(GitLabCiRunnerMembershipFilter.DIRECT)
                        .build(),
                GitLabCiRunnerSelector::accessLevel));
        values.add(selector.savedReplies(
                Paging.first(1),
                GitLabGroupSavedRepliesFilterBuilder.builder()
                        .includeAncestorGroups(true)
                        .build(),
                GitLabGroupSavedReplySelector::content));
        values.add(selector.savedReply("x", GitLabGroupSavedReplySelector::content));
        values.add(selector.savedViews(
                Paging.first(1),
                GitLabGroupSavedViewsFilterBuilder.builder()
                        .id("x")
                        .search("x")
                        .subscribedOnly(true)
                        .sort(GitLabWorkItemsSavedViewsSort.RELATIVE_POSITION)
                        .build(),
                GitLabWorkItemSavedViewTypeSelector::description));
        values.add(selector.scanExecutionPolicies(
                Paging.first(1),
                GitLabGroupScanExecutionPoliciesFilterBuilder.builder()
                        .actionScanTypes(List.of(GitLabSecurityReportTypeEnum.SAST))
                        .relationship(GitLabSecurityPolicyRelationType.DIRECT)
                        .includeUnscoped(true)
                        .deduplicatePolicies(true)
                        .build(),
                GitLabScanExecutionPolicySelector::csp));
        values.add(selector.scanResultPolicies(
                Paging.first(1),
                GitLabGroupScanResultPoliciesFilterBuilder.builder()
                        .relationship(GitLabSecurityPolicyRelationType.DIRECT)
                        .includeUnscoped(true)
                        .deduplicatePolicies(true)
                        .build(),
                GitLabScanResultPolicySelector::csp));
        values.add(selector.secretsManagerEntitlement(GitLabSecretsManagerEntitlementSelector::betaProgramEnded));
        values.add(selector.securityCategories(GitLabSecurityCategorySelector::description));
        values.add(selector.securityMetrics(
                GitLabGroupSecurityMetricsFilterBuilder.builder()
                        .projectId(List.of("x"))
                        .reportType(List.of(GitLabVulnerabilityReportType.SAST))
                        .securityAttributesFilters(List.of(GitLabAttributeFilterInputBuilder.builder()
                                .operator(GitLabAttributeFilterOperator.IS_ONE_OF)
                                .attributes(List.of("x"))
                                .build()))
                        .trackedRefIds(List.of("x"))
                        .build(),
                child -> child.riskScore(GitLabRiskScoreSelector::projectCount)));
        values.add(selector.securityPolicies(
                Paging.first(1),
                GitLabGroupSecurityPoliciesFilterBuilder.builder()
                        .relationship(GitLabSecurityPolicyRelationType.DIRECT)
                        .includeUnscoped(true)
                        .type(GitLabPolicyType.APPROVAL_POLICY)
                        .enabled(true)
                        .build(),
                GitLabSecurityPolicyTypeSelector::csp));
        values.add(selector.securityPolicyLimits(
                child -> child.approval(GitLabSecurityPolicyTypeLimitsSelector::maxActiveReached)));
        values.add(selector.securityPolicyProject(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.securityPolicyProjectSuggestions(
                "x",
                Paging.first(1),
                GitLabGroupSecurityPolicyProjectSuggestionsFilterBuilder.builder()
                        .onlyLinked(true)
                        .build(),
                GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.securityPostureCounters(GitLabSecurityPostureCountersSelector::total));
        values.add(selector.shareWithGroupLock());
        values.add(selector.sharedGroups(
                Paging.first(1),
                GitLabGroupSharedGroupsFilterBuilder.builder()
                        .search("x")
                        .sort(GitLabGroupSort.SIMILARITY)
                        .build(),
                GitLabGroupSelector::achievementsPath));
        values.add(selector.sharedProjects(
                Paging.first(1),
                GitLabGroupSharedProjectsFilterBuilder.builder()
                        .search("x")
                        .sort("x")
                        .minAccessLevel(GitLabAccessLevelEnum.NO_ACCESS)
                        .programmingLanguageName("x")
                        .active(true)
                        .build(),
                GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.sharedRunnersSetting());
        values.add(selector.sidebar(GitLabNamespaceSidebarSelector::openEpicsCount));
        values.add(selector.standardRole(
                GitLabGroupStandardRoleFilterBuilder.builder()
                        .accessLevel(List.of(GitLabMemberAccessLevel.GUEST))
                        .build(),
                GitLabStandardRoleSelector::accessLevel));
        values.add(selector.standardRoles(
                Paging.first(1),
                GitLabGroupStandardRolesFilterBuilder.builder()
                        .accessLevel(List.of(GitLabMemberAccessLevel.GUEST))
                        .build(),
                GitLabStandardRoleSelector::accessLevel));
        values.add(selector.stats(child -> child.releaseStats(GitLabGroupReleaseStatsSelector::releasesCount)));
        values.add(selector.statuses(
                Paging.first(1),
                GitLabGroupStatusesFilterBuilder.builder().ids(List.of("x")).build(),
                GitLabWorkItemStatusSelector::category));
        values.add(selector.storageSizeLimit());
        values.add(selector.subgroupCreationLevel());
        values.add(selector.subscribedSavedViewLimit());
        values.add(selector.subscriptionHistory(Paging.first(1), GitLabSubscriptionHistorySelector::changeType));
        values.add(selector.timelogCategories(Paging.first(1), GitLabTimeTrackingTimelogCategorySelector::billable));
        values.add(selector.timelogs(
                Paging.first(1),
                GitLabGroupTimelogsFilterBuilder.builder()
                        .startDate(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .endDate(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .startTime(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .endTime(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .projectId("x")
                        .groupId("x")
                        .username("x")
                        .sort(GitLabTimelogSort.SPENT_AT_ASC)
                        .build(),
                GitLabTimelogSelector::id));
        values.add(selector.toolApprovalForSessionEnabled());
        values.add(selector.totalRepositorySize());
        values.add(selector.totalRepositorySizeExcess());
        values.add(selector.transferInProgress());
        values.add(selector.triageAndRemediationCoverageCounters(
                GitLabGroupTriageAndRemediationCoverageCountersFilterBuilder.builder()
                        .triggerType(GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE)
                        .build(),
                GitLabTriageAndRemediationCoverageCountersSelector::autoCount));
        values.add(selector.triageAndRemediationCreditEstimate(
                List.of(GitLabSecurityScanProfileTriggerInputBuilder.builder()
                        .triggerType(GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE)
                        .build()),
                GitLabGroupTriageAndRemediationCreditEstimateFilterBuilder.builder()
                        .projectIds(List.of("x"))
                        .build(),
                GitLabTriageAndRemediationCreditEstimateSelector::sampled));
        values.add(selector.triageAndRemediationFlowStatuses(
                GitLabTriageAndRemediationTriggerFlowStatusSelector::flowName));
        values.add(selector.twoFactorGracePeriod());
        values.add(selector.updatedAt());
        values.add(selector.userPermissions(GitLabGroupPermissionsSelector::adminAiCatalogItemConsumer));
        values.add(selector.valueStreamAnalytics(
                child -> child.aggregationStatus(GitLabAggregationStatusSelector::enabled)));
        values.add(selector.valueStreamDashboardUsageOverview(
                GitLabTimeframeBuilder.builder()
                        .start(LocalDate.of(2024, 5, 1))
                        .end(LocalDate.of(2024, 5, 1))
                        .build(),
                GitLabValueStreamDashboardMetric.PROJECTS,
                GitLabValueStreamDashboardCountSelector::count));
        values.add(selector.valueStreams(
                Paging.first(1),
                GitLabGroupValueStreamsFilterBuilder.builder().id("x").build(),
                GitLabValueStreamSelector::id));
        values.add(selector.virtualRegistriesCleanupPolicy(GitLabVirtualRegistryCleanupPolicySelector::cadence));
        values.add(selector.virtualRegistriesContainerRegistries(
                Paging.first(1), GitLabContainerRegistrySelector::description));
        values.add(selector.virtualRegistriesContainerUpstreams(
                Paging.first(1),
                GitLabGroupVirtualRegistriesContainerUpstreamsFilterBuilder.builder()
                        .upstreamName("x")
                        .build(),
                GitLabContainerUpstreamSelector::cacheValidityHours));
        values.add(selector.virtualRegistriesPackagesMavenRegistries(
                Paging.first(1), GitLabMavenRegistrySelector::description));
        values.add(selector.virtualRegistriesPackagesMavenUpstreams(
                Paging.first(1),
                GitLabGroupVirtualRegistriesPackagesMavenUpstreamsFilterBuilder.builder()
                        .upstreamName("x")
                        .build(),
                GitLabMavenUpstreamSelector::cacheValidityHours));
        values.add(selector.virtualRegistriesSetting(GitLabVirtualRegistriesSettingSelector::enabled));
        values.add(selector.visibility());
        values.add(selector.vulnerabilities(
                Paging.first(1),
                GitLabGroupVulnerabilitiesFilterBuilder.builder()
                        .projectId(List.of("x"))
                        .reportType(List.of(GitLabVulnerabilityReportType.SAST))
                        .severity(List.of(GitLabVulnerabilitySeverity.INFO))
                        .state(List.of(GitLabVulnerabilityState.CONFIRMED))
                        .owaspTopTen(List.of(GitLabVulnerabilityOwaspTop10.A1_2017))
                        .owaspTopTen2021(List.of(GitLabVulnerabilityOwasp2021Top10.A1_2021))
                        .owaspTopTen2025(List.of(GitLabVulnerabilityOwasp2025Top10.A01_2025))
                        .identifierName("x")
                        .scanner(List.of("x"))
                        .scannerId(List.of("x"))
                        .sort(GitLabVulnerabilitySort.SEVERITY_DESC)
                        .hasResolution(true)
                        .hasAiResolution(true)
                        .hasIssues(true)
                        .hasMergeRequest(true)
                        .image(List.of("x"))
                        .clusterId(List.of("x"))
                        .clusterAgentId(List.of("x"))
                        .dismissalReason(List.of(GitLabVulnerabilityDismissalReason.ACCEPTABLE_RISK))
                        .hasRemediations(true)
                        .reachability(GitLabReachabilityType.UNKNOWN)
                        .validityCheck(List.of(GitLabVulnerabilityFindingTokenStatusState.UNKNOWN))
                        .policyViolations(List.of(GitLabPolicyViolations.DISMISSED_IN_MR))
                        .policyAutoDismissed(true)
                        .falsePositive(true)
                        .malware(true)
                        .dueDateAfter(LocalDate.of(2024, 5, 1))
                        .dueDateBefore(LocalDate.of(2024, 5, 1))
                        .dueDateWildcard(GitLabVulnerabilityDueDateWildcardId.NONE)
                        .detectedAfter(LocalDate.of(2024, 5, 1))
                        .detectedBefore(LocalDate.of(2024, 5, 1))
                        .trackedRefIds(List.of("x"))
                        .trackedRefsScope(GitLabSecurityTrackedRefScope.DEFAULT_BRANCHES)
                        .securityAttributesFilters(List.of(GitLabAttributeFilterInputBuilder.builder()
                                .operator(GitLabAttributeFilterOperator.IS_ONE_OF)
                                .attributes(List.of("x"))
                                .build()))
                        .securityBoundary(List.of(GitLabVulnerabilitySecurityBoundaryFilter.NETWORK_ACCESS))
                        .authentication(List.of(GitLabVulnerabilityAuthenticationFilter.REQUIRED))
                        .authorization(List.of(GitLabVulnerabilityAuthorizationFilter.ELEVATED))
                        .sensitiveData(List.of(GitLabVulnerabilitySensitiveDataFilter.SENSITIVE))
                        .build(),
                GitLabVulnerabilitySelector::aiExplanationAvailable));
        values.add(selector.vulnerabilitiesCountByDay(
                LocalDate.of(2024, 5, 1),
                LocalDate.of(2024, 5, 1),
                Paging.first(1),
                GitLabVulnerabilitiesCountByDaySelector::critical));
        values.add(selector.vulnerabilityGrades(
                GitLabGroupVulnerabilityGradesFilterBuilder.builder()
                        .includeSubgroups(true)
                        .letterGrade(GitLabVulnerabilityGrade.A)
                        .build(),
                GitLabVulnerableProjectsByGradeSelector::count));
        values.add(selector.vulnerabilityIdentifierSearch("x"));
        values.add(selector.vulnerabilityManagementPolicies(
                Paging.first(1),
                GitLabGroupVulnerabilityManagementPoliciesFilterBuilder.builder()
                        .relationship(GitLabSecurityPolicyRelationType.DIRECT)
                        .includeUnscoped(true)
                        .deduplicatePolicies(true)
                        .build(),
                GitLabVulnerabilityManagementPolicySelector::csp));
        values.add(
                selector.vulnerabilityNamespaceStatistic(GitLabVulnerabilityNamespaceStatisticTypeSelector::critical));
        values.add(selector.vulnerabilityScanners(Paging.first(1), GitLabVulnerabilityScannerSelector::externalId));
        values.add(selector.vulnerabilitySeveritiesCount(
                GitLabGroupVulnerabilitySeveritiesCountFilterBuilder.builder()
                        .projectId(List.of("x"))
                        .reportType(List.of(GitLabVulnerabilityReportType.SAST))
                        .severity(List.of(GitLabVulnerabilitySeverity.INFO))
                        .state(List.of(GitLabVulnerabilityState.CONFIRMED))
                        .owaspTopTen(List.of(GitLabVulnerabilityOwaspTop10.A1_2017))
                        .owaspTopTen2021(List.of(GitLabVulnerabilityOwasp2021Top10.A1_2021))
                        .owaspTopTen2025(List.of(GitLabVulnerabilityOwasp2025Top10.A01_2025))
                        .scanner(List.of("x"))
                        .scannerId(List.of("x"))
                        .hasIssues(true)
                        .hasResolution(true)
                        .hasAiResolution(true)
                        .image(List.of("x"))
                        .clusterAgentId(List.of("x"))
                        .hasMergeRequest(true)
                        .dismissalReason(List.of(GitLabVulnerabilityDismissalReason.ACCEPTABLE_RISK))
                        .hasRemediations(true)
                        .capped(true)
                        .identifierName("x")
                        .reachability(GitLabReachabilityType.UNKNOWN)
                        .validityCheck(List.of(GitLabVulnerabilityFindingTokenStatusState.UNKNOWN))
                        .policyViolations(List.of(GitLabPolicyViolations.DISMISSED_IN_MR))
                        .policyAutoDismissed(true)
                        .falsePositive(true)
                        .trackedRefIds(List.of("x"))
                        .trackedRefsScope(GitLabSecurityTrackedRefScope.DEFAULT_BRANCHES)
                        .malware(true)
                        .dueDateAfter(LocalDate.of(2024, 5, 1))
                        .dueDateBefore(LocalDate.of(2024, 5, 1))
                        .dueDateWildcard(GitLabVulnerabilityDueDateWildcardId.NONE)
                        .detectedAfter(LocalDate.of(2024, 5, 1))
                        .detectedBefore(LocalDate.of(2024, 5, 1))
                        .securityAttributesFilters(List.of(GitLabAttributeFilterInputBuilder.builder()
                                .operator(GitLabAttributeFilterOperator.IS_ONE_OF)
                                .attributes(List.of("x"))
                                .build()))
                        .securityBoundary(List.of(GitLabVulnerabilitySecurityBoundaryFilter.NETWORK_ACCESS))
                        .authentication(List.of(GitLabVulnerabilityAuthenticationFilter.REQUIRED))
                        .authorization(List.of(GitLabVulnerabilityAuthorizationFilter.ELEVATED))
                        .sensitiveData(List.of(GitLabVulnerabilitySensitiveDataFilter.SENSITIVE))
                        .build(),
                GitLabVulnerabilitySeveritiesCountSelector::critical));
        values.add(selector.webBasedCommitSigningEnabled());
        values.add(selector.webPath());
        values.add(selector.webUrl());
        values.add(selector.webhook("x", GitLabGroupHookSelector::alertStatus));
        values.add(selector.wikiPages(
                Paging.first(1),
                GitLabGroupWikiPagesFilterBuilder.builder()
                        .sort(GitLabWikiPageSort.PATH_ASC)
                        .filter(GitLabWikiPageFilter.ALL)
                        .build(),
                GitLabWikiPageSelector::content));
        values.add(selector.workItem("x", GitLabWorkItemSelector::archived));
        values.add(selector.workItemDescriptionTemplates(
                Paging.first(1),
                GitLabGroupWorkItemDescriptionTemplatesFilterBuilder.builder()
                        .name("x")
                        .search("x")
                        .nameSearch("x")
                        .build(),
                GitLabWorkItemDescriptionTemplateSelector::category));
        values.add(selector.workItemMoveTargets(
                "x", List.of("x"), child -> child.sourceType(GitLabWorkItemTypeSelector::archived)));
        values.add(selector.workItemSettings(GitLabWorkItemSettingsSelector::customizableTypeVisibility));
        values.add(selector.workItemStateCounts(
                GitLabGroupWorkItemStateCountsFilterBuilder.builder()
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
                GitLabGroupWorkItemTypesFilterBuilder.builder()
                        .name(GitLabIssueType.ISSUE)
                        .onlyAvailable(true)
                        .build(),
                GitLabWorkItemTypeSelector::archived));
        values.add(selector.workItems(
                Paging.first(1),
                GitLabGroupWorkItemsFilterBuilder.builder()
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
                GitLabGroupWorkItemsWidgetsFilterBuilder.builder().union(true).build()));
        values.add(selector.workforceSyncDefects(
                Paging.first(1),
                GitLabGroupWorkforceSyncDefectsFilterBuilder.builder()
                        .subjectKind(GitLabWorkforceSyncDefectSubjectKind.PERSON)
                        .build(),
                GitLabWorkforceSyncDefectSelector::createdAt));
        values.add(selector.workforceSyncStatus(GitLabWorkforceSyncStatusSelector::lastSuccessfulSyncAt));
        values.add(selector.workspacesClusterAgents(
                GitLabNamespaceClusterAgentFilter.AVAILABLE, Paging.first(1), GitLabClusterAgentSelector::createdAt));
        return values;
    }

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithoutArguments(final GitLabGroupSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.achievements(Paging.first(1), GitLabAchievementSelector::avatarUrl));
        values.add(selector.addOnEligibleUsers(
                GitLabSubscriptionsAddOnType.DUO_CORE, List.of("x"), Paging.first(1), GitLabAddOnUserSelector::active));
        values.add(selector.aiAgentIdentities(Paging.first(1), GitLabAiAgentIdentitySelector::agentType));
        values.add(selector.aiCatalogItems(Paging.first(1), GitLabAiCatalogItemSelector::createdAt));
        values.add(selector.aiDomainSettings(GitLabAiDomainSettingType.ALLOWED, Paging.first(1)));
        values.add(selector.aiGovernanceMetrics(GitLabAiGovernanceMetricsSelector::violationsCount));
        values.add(selector.aiGovernanceSessions(Paging.first(1), GitLabAiGovernanceSessionSelector::agentType));
        values.add(selector.aiGovernanceToolCalls(GitLabAiGovernanceToolCallsReportSelector::approximate));
        values.add(selector.aiMetrics(GitLabAiMetricsSelector::codeContributorsCount));
        values.add(selector.aiUserMetrics(Paging.first(1), GitLabAiUserMetricsSelector::lastDuoActivityOn));
        values.add(selector.approvalPolicies(Paging.first(1), GitLabApprovalPolicySelector::csp));
        values.add(selector.autocompleteUsers(GitLabAutocompletedUserSelector::active));
        values.add(selector.availableSecurityScanProfiles(GitLabScanProfileTypeSelector::configuration));
        values.add(selector.billableMembersCount());
        values.add(selector.boards(Paging.first(1), GitLabBoardSelector::createdAt));
        values.add(selector.ciQueueingHistory(child -> child.timeSeries(GitLabQueueingHistoryTimeSeriesSelector::p50)));
        values.add(selector.ciVariables(Paging.first(1), GitLabCiGroupVariableSelector::description));
        values.add(selector.clusterAgents(Paging.first(1), GitLabClusterAgentSelector::createdAt));
        values.add(selector.complianceFrameworks(Paging.first(1), GitLabComplianceFrameworkSelector::color));
        values.add(selector.components(GitLabComponentSelector::id));
        values.add(selector.contactStateCounts(GitLabContactStateCountsSelector::active));
        values.add(selector.contacts(Paging.first(1), GitLabCustomerRelationsContactSelector::active));
        values.add(selector.containerRepositories(Paging.first(1), GitLabContainerRepositorySelector::createdAt));
        values.add(selector.customEmoji(Paging.first(1), GitLabCustomEmojiSelector::createdAt));
        values.add(selector.customFields(Paging.first(1), GitLabCustomFieldSelector::active));
        values.add(selector.customizableDashboardVisualizations(
                Paging.first(1), GitLabCustomizableDashboardVisualizationSelector::data));
        values.add(selector.customizableDashboards(Paging.first(1), GitLabCustomizableDashboardSelector::category));
        values.add(selector.dataTransfer(
                child -> child.egressNodes(Paging.first(1), GitLabEgressNodeSelector::artifactsEgress)));
        values.add(selector.dependencies(Paging.first(1), GitLabDependencySelector::hasDependencyPaths));
        values.add(selector.dependencyAggregations(Paging.first(1), GitLabDependencyAggregationSelector::id));
        values.add(selector.dependencyFirewallActivitySummary(
                GitLabDependencyFirewallActivitySummarySelector::activeRules));
        values.add(
                selector.dependencyFirewallRuleActivity(GitLabDependencyFirewallRuleActivitySelector::activityCount));
        values.add(selector.dependencyLocations(
                "x", Paging.first(1), GitLabDependencyLocationSelector::hasDependencyPaths));
        values.add(selector.descendantGroups(Paging.first(1), GitLabGroupSelector::achievementsPath));
        values.add(selector.doraPerformanceScoreCounts(
                Paging.first(1), GitLabDoraPerformanceScoreCountSelector::highProjectsCount));
        values.add(selector.duoWorkflowSessionArtifacts(
                Paging.first(1), GitLabDuoWorkflowSessionArtifactSelector::agentType));
        values.add(selector.duoWorkflowWorkflows(Paging.first(1), GitLabDuoWorkflowSelector::agentName));
        values.add(selector.environmentScopes(Paging.first(1), GitLabCiGroupEnvironmentScopeSelector::name));
        values.add(selector.epic(GitLabEpicSelector::blocked));
        values.add(selector.epics(Paging.first(1), GitLabEpicSelector::blocked));
        values.add(selector.gitlabSubscriptionsPreviewBillableUserChange(
                GitLabSubscriptionsUserRole.GUEST, GitLabPreviewBillableUserChangeSelector::newBillableUserCount));
        values.add(selector.groupMembers(Paging.first(1), GitLabGroupMemberSelector::createdAt));
        values.add(selector.groupMembersCount());
        values.add(selector.importSourceUsers(Paging.first(1), GitLabImportSourceUserSelector::createdAt));
        values.add(selector.issues(Paging.first(1), GitLabIssueSelector::blocked));
        values.add(selector.iterationCadences(Paging.first(1), GitLabIterationCadenceSelector::active));
        values.add(selector.iterations(Paging.first(1), GitLabIterationSelector::createdAt));
        values.add(selector.labels(Paging.first(1), GitLabLabelSelector::archived));
        values.add(selector.memberRoles(Paging.first(1), GitLabMemberRoleSelector::createdAt));
        values.add(selector.mergeRequests(Paging.first(1), GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.milestones(Paging.first(1), GitLabMilestoneSelector::createdAt));
        values.add(selector.organizationStateCounts(GitLabOrganizationStateCountsSelector::active));
        values.add(selector.organizations(Paging.first(1), GitLabCustomerRelationsOrganizationSelector::active));
        values.add(selector.packages(Paging.first(1), GitLabPackageSelector::createdAt));
        values.add(selector.pagesDeployments(Paging.first(1), GitLabPagesDeploymentSelector::active));
        values.add(selector.pipelineAnalytics(GitLabPipelineAnalyticsSelector::monthPipelinesLabels));
        values.add(selector.pipelineExecutionPolicies(Paging.first(1), GitLabPipelineExecutionPolicySelector::csp));
        values.add(selector.pipelineExecutionSchedulePolicies(
                Paging.first(1), GitLabPipelineExecutionSchedulePolicySelector::csp));
        values.add(selector.projectComplianceRequirementsStatus(
                Paging.first(1), GitLabProjectComplianceRequirementStatusSelector::failCount));
        values.add(selector.projectComplianceStandardsAdherence(
                Paging.first(1), GitLabComplianceStandardsAdherenceSelector::checkName));
        values.add(selector.projectComplianceViolations(
                Paging.first(1), GitLabProjectComplianceViolationSelector::aiAuditEventId));
        values.add(selector.projects(Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.releases(Paging.first(1), GitLabReleaseSelector::createdAt));
        values.add(selector.runners(Paging.first(1), GitLabCiRunnerSelector::accessLevel));
        values.add(selector.savedReplies(Paging.first(1), GitLabGroupSavedReplySelector::content));
        values.add(selector.savedViews(Paging.first(1), GitLabWorkItemSavedViewTypeSelector::description));
        values.add(selector.scanExecutionPolicies(Paging.first(1), GitLabScanExecutionPolicySelector::csp));
        values.add(selector.scanResultPolicies(Paging.first(1), GitLabScanResultPolicySelector::csp));
        values.add(selector.securityMetrics(child -> child.riskScore(GitLabRiskScoreSelector::projectCount)));
        values.add(selector.securityPolicies(Paging.first(1), GitLabSecurityPolicyTypeSelector::csp));
        values.add(selector.securityPolicyProjectSuggestions(
                "x", Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.sharedGroups(Paging.first(1), GitLabGroupSelector::achievementsPath));
        values.add(selector.sharedProjects(Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.standardRole(GitLabStandardRoleSelector::accessLevel));
        values.add(selector.standardRoles(Paging.first(1), GitLabStandardRoleSelector::accessLevel));
        values.add(selector.statuses(Paging.first(1), GitLabWorkItemStatusSelector::category));
        values.add(selector.timelogs(Paging.first(1), GitLabTimelogSelector::id));
        values.add(selector.triageAndRemediationCoverageCounters(
                GitLabTriageAndRemediationCoverageCountersSelector::autoCount));
        values.add(selector.triageAndRemediationCreditEstimate(
                List.of(GitLabSecurityScanProfileTriggerInputBuilder.builder()
                        .triggerType(GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE)
                        .build()),
                GitLabTriageAndRemediationCreditEstimateSelector::sampled));
        values.add(selector.valueStreams(Paging.first(1), GitLabValueStreamSelector::id));
        values.add(selector.virtualRegistriesContainerUpstreams(
                Paging.first(1), GitLabContainerUpstreamSelector::cacheValidityHours));
        values.add(selector.virtualRegistriesPackagesMavenUpstreams(
                Paging.first(1), GitLabMavenUpstreamSelector::cacheValidityHours));
        values.add(selector.vulnerabilities(Paging.first(1), GitLabVulnerabilitySelector::aiExplanationAvailable));
        values.add(selector.vulnerabilityGrades(GitLabVulnerableProjectsByGradeSelector::count));
        values.add(selector.vulnerabilityManagementPolicies(
                Paging.first(1), GitLabVulnerabilityManagementPolicySelector::csp));
        values.add(selector.vulnerabilitySeveritiesCount(GitLabVulnerabilitySeveritiesCountSelector::critical));
        values.add(selector.wikiPages(Paging.first(1), GitLabWikiPageSelector::content));
        values.add(selector.workItemDescriptionTemplates(
                Paging.first(1), GitLabWorkItemDescriptionTemplateSelector::category));
        values.add(selector.workItemStateCounts(GitLabWorkItemStateCountsTypeSelector::all));
        values.add(selector.workItemTypes(Paging.first(1), GitLabWorkItemTypeSelector::archived));
        values.add(selector.workItems(Paging.first(1), GitLabWorkItemSelector::archived));
        values.add(selector.workItemsWidgets(List.of("x")));
        values.add(selector.workforceSyncDefects(Paging.first(1), GitLabWorkforceSyncDefectSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGroupSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabGroupSelectorImpl::new, GitLabGroupSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        1.5,
                        1.5,
                        new Connection<>(List.of(true), false, null),
                        1.5,
                        "x",
                        "x",
                        new Connection<>(List.of(GitLabAiExternalAgentType.CLAUDE_CODE), false, null),
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        true,
                        true,
                        true,
                        1,
                        new Connection<>(List.of("x"), false, null),
                        true,
                        1,
                        true,
                        new Connection<>(List.of(GitLabAiUsageEventType.CODE_SUGGESTIONS_REQUESTED), false, null),
                        new Connection<>(List.of(LocalDate.of(2024, 5, 1)), false, null),
                        true,
                        new Connection<>(List.of("x"), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        List.of(GitLabAnalyzerTypeForStatus.DEPENDENCY_SCANNING_POST_PROCESSING),
                        GitLabAnthropicComplianceIntegrationDisabledReason.INVALID_KEY,
                        new Connection<>(List.of(true), false, null),
                        true,
                        true,
                        List.of(true),
                        true,
                        List.of(GitLabJson.of(TEXT)),
                        "x",
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        true,
                        "x",
                        List.of(1.5),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        1,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of("x"), false, null),
                        1,
                        1,
                        new Connection<>(List.of("x"), false, null),
                        List.of("x"),
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        true,
                        new Connection<>(List.of(1), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        List.of("x"),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitLabJson.of(TEXT)), false, null),
                        new Connection<>(List.of(GitLabCustomizableDashboardCategory.ANALYTICS), false, null),
                        new Connection<>(List.of(BigInteger.ONE), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        GitLabDependencyFirewallStatus.OFF,
                        1,
                        List.of(1),
                        new Connection<>(List.of(true), false, null),
                        1,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        "x",
                        BigInteger.ONE,
                        1,
                        new Connection<>(List.of("x"), false, null),
                        1,
                        "x",
                        "x",
                        true,
                        List.of(1.5),
                        new Connection<>(List.of(1), false, null),
                        true,
                        true,
                        List.of("x"),
                        "x",
                        true,
                        new Connection<>(List.of("x"), false, null),
                        List.of("x"),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        true,
                        true,
                        true,
                        new Connection<>(List.of("x"), false, null),
                        true,
                        true,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        "x",
                        true,
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        true,
                        true,
                        true,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        true,
                        true,
                        true,
                        List.of("x"),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        GitLabJson.of(TEXT),
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        true,
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        true,
                        1,
                        new Connection<>(List.of(true), false, null),
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        List.of("x"),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        true,
                        List.of("x"),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(
                                List.of(
                                        GitLabComplianceStandardsAdherenceCheckName
                                                .PREVENT_APPROVAL_BY_MERGE_REQUEST_AUTHOR),
                                false,
                                null),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        1.5,
                        new Connection<>(List.of(1.5), false, null),
                        1,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        true,
                        true,
                        "x",
                        1.5,
                        "x",
                        new Connection<>(List.of(GitLabCiRunnerAccessLevel.NOT_PROTECTED), false, null),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        true,
                        List.of("x"),
                        1,
                        new Connection<>(List.of(true), false, null),
                        true,
                        1.5,
                        new Connection<>(List.of(1.5), false, null),
                        1,
                        true,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        GitLabSharedRunnersSetting.DISABLED_AND_UNOVERRIDABLE,
                        1,
                        1,
                        new Connection<>(List.of(1), false, null),
                        1,
                        new Connection<>(List.of(GitLabWorkItemStatusCategoryEnum.TRIAGE), false, null),
                        1.5,
                        "x",
                        1,
                        new Connection<>(
                                List.of(GitLabSubscriptionHistoryChangeType.GITLAB_SUBSCRIPTION_UPDATED), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        true,
                        1.5,
                        1.5,
                        true,
                        1,
                        true,
                        List.of("x"),
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        true,
                        1,
                        new Connection<>(List.of("x"), false, null),
                        1,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(1), false, null),
                        true,
                        "x",
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(1), false, null),
                        List.of(1),
                        List.of("x"),
                        new Connection<>(List.of(true), false, null),
                        1,
                        new Connection<>(List.of("x"), false, null),
                        1,
                        true,
                        "x",
                        "x",
                        GitLabWebhookAlertStatus.EXECUTABLE,
                        new Connection<>(List.of("x"), false, null),
                        true,
                        new Connection<>(List.of("x"), false, null),
                        List.of(true),
                        true,
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        List.of("x"),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabGroupSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabGroupSelectorImpl::new, GitLabGroupSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitLabAiExternalAgentType.CLAUDE_CODE), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        1,
                        new Connection<>(List.of("x"), false, null),
                        true,
                        1,
                        new Connection<>(List.of(LocalDate.of(2024, 5, 1)), false, null),
                        new Connection<>(List.of(true), false, null),
                        List.of(true),
                        List.of(GitLabJson.of(TEXT)),
                        1,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        List.of(1.5),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        List.of("x"),
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitLabJson.of(TEXT)), false, null),
                        new Connection<>(List.of(GitLabCustomizableDashboardCategory.ANALYTICS), false, null),
                        new Connection<>(List.of(BigInteger.ONE), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        1,
                        List.of(1),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        1,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        List.of("x"),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(
                                List.of(
                                        GitLabComplianceStandardsAdherenceCheckName
                                                .PREVENT_APPROVAL_BY_MERGE_REQUEST_AUTHOR),
                                false,
                                null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(GitLabCiRunnerAccessLevel.NOT_PROTECTED), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        1,
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(GitLabWorkItemStatusCategoryEnum.TRIAGE), false, null),
                        new Connection<>(List.of("x"), false, null),
                        1,
                        true,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(true), false, null),
                        List.of(1),
                        new Connection<>(List.of(true), false, null),
                        1,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        List.of("x"),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
