package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAbuseReportSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnPurchaseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminDuoAvailabilityNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogBuiltInToolSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogConfiguredItemsSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogCustomAndFoundationalItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogFlowConfigType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemsSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpToolSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiConversationsThreadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiConversationsThreadsConversationType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCreditsDenialReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiDomainSettingType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiDuoChatUnavailableReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFeatureSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowsMetadataClientType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowsMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFoundationalChatAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiInstanceUsageDataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMessageRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMessageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionNamespaceFeatureSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiSelfHostedModelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolActionType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRoleAssignmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRoleGroupImportPreviewSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAssigneeWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAttributeFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventDefinitionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAvailableModelsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBaseGroupsResolverNegatedParams;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBlobSearchSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardIssueInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardListSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiApplicationSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogBundledResourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogBundledResourceSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceScope;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceVerificationLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiDedicatedHostedRunnerFiltersSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiDedicatedHostedRunnerUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInstanceVariableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobFailureReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiMinutesNamespaceMonthlyUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiMinutesProjectMonthlyUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerUpgradeStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerUsageByProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiStageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariableSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCloudConnectorStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkTemplateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceRequirementControlSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistryDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerUpstreamDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContextPresetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentLicenseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomDashboardInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomDashboardScope;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomDashboardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomSystemDashboardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableAdminPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableStandardPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignManagementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDevopsAdoptionEnabledNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoAvailability;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoLicensedFeature;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowBranchSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSourceType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatusGroup;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsWorkflowSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicFilters;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicListSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFunctionalVerificationCheckType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFunctionalVerificationStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryArtifactDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretsManagerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretsPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupingEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHealthStatusFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceAmazonS3ConfigurationTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceAuditEventStreamingDestinationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceExternalAuditEventDestinationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceGoogleCloudLoggingConfigurationTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceSecurityDashboardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIntegrationExclusionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIntegrationType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIntelligenceConfigSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSearchableField;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLdapAdminRoleLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLicenseHistoryEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenRegistryDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMeasurementIdentifier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRolesOrderBy;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestReviewState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsResolverNegatedParams;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlExperimentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNegatedIssueFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageDetailsTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySyncStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScheduleTestRunSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolations;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectArchived;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceViolationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretsManagerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretsPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAddOnPurchasesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAddOnPurchasesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAdminDuoAvailabilityNamespacesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAdminDuoAvailabilityNamespacesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAdminGroupsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAdminGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAdminMemberRoleFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAdminMemberRoleFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAdminMemberRolesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAdminMemberRolesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAdminProjectsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAdminProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiCatalogConfiguredItemsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiCatalogConfiguredItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiCatalogCustomAndFoundationalItemsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiCatalogCustomAndFoundationalItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiCatalogItemFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiCatalogItemFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiCatalogItemVersionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiCatalogItemVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiCatalogItemsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiCatalogItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiChatAvailableModelsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiChatAvailableModelsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiChatContextPresetsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiChatContextPresetsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiChatIncludedProjectsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiChatIncludedProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiConversationThreadsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiConversationThreadsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiDomainSettingsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiDomainSettingsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiFeatureSettingsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiFeatureSettingsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiFlowsMetadataFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiFlowsMetadataFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiFoundationalChatAgentsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiFoundationalChatAgentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiMessagesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiMessagesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiModelBoundaryFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiModelBoundaryFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiSelfHostedModelsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiSelfHostedModelsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiToolRulesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiToolRulesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryArtifactCentralRoleAssignmentsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryArtifactCentralRoleAssignmentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryArtifactCentralRoleGroupImportPreviewFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryArtifactCentralRoleGroupImportPreviewFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryArtifactRegistryRoleAssignmentsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryArtifactRegistryRoleAssignmentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryBlobSearchFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryBlobSearchFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryBoardListFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryBoardListFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiCatalogBundledResourcesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiCatalogBundledResourcesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiCatalogResourceFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiCatalogResourceFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiCatalogResourcesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiCatalogResourcesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiConfigFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiConfigFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiDedicatedHostedRunnerUsageFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiDedicatedHostedRunnerUsageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiMinutesProjectMonthlyUsageFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiMinutesProjectMonthlyUsageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiMinutesUsageFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiMinutesUsageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiQueueingHistoryFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiQueueingHistoryFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiVariablesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiVariablesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryComplexitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryComplianceFrameworkTemplatesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryComplianceFrameworkTemplatesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCustomDashboardsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCustomDashboardsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryDevopsAdoptionEnabledNamespacesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryDevopsAdoptionEnabledNamespacesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryDuoChatUnavailableReasonFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryDuoChatUnavailableReasonFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryDuoWorkflowWorkflowsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryDuoWorkflowWorkflowsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryEpicBoardListFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryEpicBoardListFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryFrecentGroupsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryFrecentGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryGeoNodeFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryGeoNodeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryGitlabCreditsAvailableFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryGitlabCreditsAvailableFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryGitlabCreditsUnavailableReasonFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryGitlabCreditsUnavailableReasonFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryGroupsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryIssuesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryIssuesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryJobsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryJobsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryMemberRoleFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryMemberRoleFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryMemberRolesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryMemberRolesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryMergeRequestsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryNamespaceSecurityProjectsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryNamespaceSecurityProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryOrganizationFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryOrganizationFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryOrganizationsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryPackageMetadataAdvisoriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryPackageMetadataAdvisoriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryPackageMetadataAdvisoryFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryPackageMetadataAdvisoryFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryProjectsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryRunnerSetupFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryRunnerSetupFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryRunnerUsageByProjectFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryRunnerUsageByProjectFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryRunnerUsageFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryRunnerUsageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryRunnersFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryRunnersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuerySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuerySelfManagedAddOnEligibleUsersFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuerySelfManagedAddOnEligibleUsersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuerySnippetsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuerySnippetsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryStandardRoleFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryStandardRoleFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryStandardRolesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryStandardRolesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuerySubscriptionUsageFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuerySubscriptionUsageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryTimelogsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryTimelogsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryTopicsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryTopicsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryTrialUsageFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryTrialUsageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryUsageTrendsMeasurementsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryUsageTrendsMeasurementsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryUserFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryUserFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryUsersFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryUsersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryVulnerabilitiesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryVulnerabilitiesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryWikiPageFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryWikiPageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryWorkItemAllowedStatusesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryWorkItemAllowedStatusesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryWorkItemsByReferenceFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryWorkItemsByReferenceFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryWorkspacesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryWorkspacesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueueingDelayHistorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReachabilityType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReviewerWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRunnerPlatformSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRunnerSetupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerEnrollmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerEntitlementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerInstanceEnrollmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileVariableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrackedRefScope;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSlashCommandSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSnippetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSortDirectionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSortableAnalyzerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSpdxLicenseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabStandardRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionFutureEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionsAddOnType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionsUserSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTopicSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrialUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedIssueFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedMergeRequestFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUsageTrendsMeasurementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUsersQueuedForRolePromotionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityLevelsEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityScopesEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesCountByDaySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityAuthenticationFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityAuthorizationFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityCountFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDismissalReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDueDateWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityFindingTokenStatusState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityOwasp2021Top10;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityOwasp2025Top10;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityOwaspTop10;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySecurityBoundaryFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySensitiveDataFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWeightWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWikiPageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDescriptionTemplateContentInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDescriptionTemplateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeIconDefinitionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCustomFieldFilterInputType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetStatusFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkflowEnvironment;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceHierarchySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspaceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabQuerySelectorImpl implements GitLabQuerySelector {

    private static final String TYPE_NAMESPACE_ID = "NamespaceID";
    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_GROUP_ID = "GroupID";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String TYPE_ID_NON_NULL_LIST = "[ID!]";
    private static final String TYPE_ID = "ID";
    private static final String TYPE_VISIBILITY_LEVELS_ENUM = "VisibilityLevelsEnum";
    private static final String TYPE_DATE = "Date";
    private static final String TYPE_MEMBER_ROLE_ID = "MemberRoleID";
    private static final String TYPE_MEMBER_ROLE_ID_NON_NULL_LIST = "[MemberRoleID!]";
    private static final String TYPE_MEMBER_ROLES_ORDER_BY = "MemberRolesOrderBy";
    private static final String TYPE_SORT_DIRECTION_ENUM = "SortDirectionEnum";
    private static final String TYPE_STRING_NON_NULL_LIST = "[String!]";
    private static final String TYPE_ACCESS_LEVEL_ENUM = "AccessLevelEnum";
    private static final String TYPE_PROJECT_ID = "ProjectID";
    private static final String TYPE_AI_CATALOG_ITEM_TYPE_NON_NULL_LIST = "[AiCatalogItemType!]";
    private static final String TYPE_TIME = "Time";
    private static final String TYPE_INT = "Int";
    private static final String TYPE_STRING_NON_NULL = "String!";
    private static final String TYPE_ID_NON_NULL = "ID!";
    private static final String TYPE_STRING_NON_NULL_LIST_NON_NULL = "[String!]!";
    private static final String TYPE_CI_RUNNER_TYPE = "CiRunnerType";
    private static final String TYPE_ORGANIZATIONS_ORGANIZATION_ID = "OrganizationsOrganizationID";
    private static final String TYPE_USER_ID = "UserID";
    private static final String TYPE_ISO_8601_DATE_TIME = "ISO8601DateTime";
    private static final String TYPE_STRING_LIST = "[String]";
    private static final String PARAM_ID = "id";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_NAMESPACE_ID = "namespaceId";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_SEARCH = "search";
    private static final String IDS = "ids";
    private static final String NOT = "not";
    private static final String SORT = "sort";
    private static final String INCLUDE_SUBGROUPS = "includeSubgroups";
    private static final String VISIBILITY_LEVEL = "visibilityLevel";
    private static final String MARKED_FOR_DELETION_ON = "markedForDeletionOn";
    private static final String ACTIVE = "active";
    private static final String AIMED_FOR_DELETION = "aimedForDeletion";
    private static final String ASSIGNABLE = "assignable";
    private static final String ORDER_BY = "orderBy";
    private static final String PARAM_TOPICS = "topics";
    private static final String PARAM_NAMESPACE_PATH = "namespacePath";
    private static final String MIN_ACCESS_LEVEL = "minAccessLevel";
    private static final String PARAM_GROUP_ID = "groupId";
    private static final String PARAM_PROJECT_ID = "projectId";
    private static final String ITEM_TYPES = "itemTypes";
    private static final String CREATED_AFTER = "createdAfter";
    private static final String PARAM_URL = "url";
    private static final String ROLES = "roles";
    private static final String PARAM_FULL_PATH = "fullPath";
    private static final String PARAM_PROJECT_PATH = "projectPath";
    private static final String PARAM_RESOURCE_IDS = "resourceIds";
    private static final String INCLUDE_ARCHIVED = "includeArchived";
    private static final String PARAM_SHA = "sha";
    private static final String RUNNER_TYPE = "runnerType";
    private static final String ORGANIZATION_ID = "organizationId";
    private static final String PARAM_SLUG = "slug";
    private static final String PARAM_WORKFLOW_ID = "workflowId";
    private static final String TYPE = "type";
    private static final String UPDATED_AFTER = "updatedAfter";
    private static final String PARAM_NAME = "name";
    private static final String PARAM_IMAGE = "image";
    private static final String PARAM_GROUP_PATH = "groupPath";
    private static final String STATE = "state";
    private static final String PARAM_IDENTIFIER = "identifier";
    private static final String PARAM_START_DATE = "startDate";
    private static final String PARAM_END_DATE = "endDate";

    private final Cursor cursor;

    GitLabQuerySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R abuseReport(
            final String id, final Function<GitLabAbuseReportSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "abuseReport",
                child -> selection.apply(new GitLabAbuseReportSelectorImpl(child)),
                Argument.of(PARAM_ID, "AbuseReportID!", id));
    }

    @Override
    public <R extends @Nullable Object> List<R> accessTokenPermissions(
            final Function<GitLabAccessTokenPermissionSelector, R> selection) {
        return cursor.requiredList(
                "accessTokenPermissions", child -> selection.apply(new GitLabAccessTokenPermissionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> addOnPurchases(
            final GitLabQueryAddOnPurchasesFilter filter, final Function<GitLabAddOnPurchaseSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.list(
                "addOnPurchases",
                child -> selection.apply(new GitLabAddOnPurchaseSelectorImpl(child)),
                Argument.of(PARAM_NAMESPACE_ID, TYPE_NAMESPACE_ID, filter.namespaceId()));
    }

    @Override
    public <R extends @Nullable Object> List<R> addOnPurchases(
            final Function<GitLabAddOnPurchaseSelector, R> selection) {
        return addOnPurchases(GitLabQueryAddOnPurchasesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> adminDuoAvailabilityNamespaces(
            final Paging paging,
            final GitLabQueryAdminDuoAvailabilityNamespacesFilter filter,
            final Function<GitLabAdminDuoAvailabilityNamespaceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "adminDuoAvailabilityNamespaces",
                child -> selection.apply(new GitLabAdminDuoAvailabilityNamespaceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("parentId", TYPE_GROUP_ID, filter.parentId()),
                Argument.of("includeDescendants", TYPE_BOOLEAN, filter.includeDescendants()),
                Argument.of("adminLocked", TYPE_BOOLEAN, filter.adminLocked()),
                Argument.of(
                        "duoAvailability",
                        "[DuoAvailability!]",
                        filter.duoAvailability(),
                        GitLabDuoAvailability::value),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> adminDuoAvailabilityNamespaces(
            final Paging paging, final Function<GitLabAdminDuoAvailabilityNamespaceSelector, R> selection) {
        return adminDuoAvailabilityNamespaces(
                paging,
                GitLabQueryAdminDuoAvailabilityNamespacesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> adminGroups(
            final Paging paging,
            final GitLabQueryAdminGroupsFilter filter,
            final Function<GitLabGroupInterfaceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "adminGroups",
                child -> selection.apply(new GitLabGroupInterfaceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, TYPE_ID_NON_NULL_LIST, filter.ids()),
                Argument.of(
                        NOT,
                        "BaseGroupsResolverNegatedParams",
                        filter.not(),
                        GitLabBaseGroupsResolverNegatedParams::toVariable),
                Argument.of("topLevelOnly", TYPE_BOOLEAN, filter.topLevelOnly()),
                Argument.of("ownedOnly", TYPE_BOOLEAN, filter.ownedOnly()),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of(SORT, TYPE_STRING, filter.sort()),
                Argument.of("parentPath", TYPE_ID, filter.parentPath()),
                Argument.of(INCLUDE_SUBGROUPS, TYPE_BOOLEAN, filter.includeSubgroups()),
                Argument.of(
                        VISIBILITY_LEVEL,
                        TYPE_VISIBILITY_LEVELS_ENUM,
                        filter.visibilityLevel(),
                        GitLabVisibilityLevelsEnum::value),
                Argument.of("allAvailable", TYPE_BOOLEAN, filter.allAvailable()),
                Argument.of(MARKED_FOR_DELETION_ON, TYPE_DATE, filter.markedForDeletionOn()),
                Argument.of(ACTIVE, TYPE_BOOLEAN, filter.active()),
                Argument.of(AIMED_FOR_DELETION, TYPE_BOOLEAN, filter.aimedForDeletion()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> adminGroups(
            final Paging paging, final Function<GitLabGroupInterfaceSelector, R> selection) {
        return adminGroups(paging, GitLabQueryAdminGroupsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R adminMemberRole(
            final GitLabQueryAdminMemberRoleFilter filter, final Function<GitLabAdminMemberRoleSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "adminMemberRole",
                child -> selection.apply(new GitLabAdminMemberRoleSelectorImpl(child)),
                Argument.of(ASSIGNABLE, TYPE_BOOLEAN, filter.assignable()),
                Argument.of(PARAM_ID, TYPE_MEMBER_ROLE_ID, filter.id()),
                Argument.of(IDS, TYPE_MEMBER_ROLE_ID_NON_NULL_LIST, filter.ids()),
                Argument.of(ORDER_BY, TYPE_MEMBER_ROLES_ORDER_BY, filter.orderBy(), GitLabMemberRolesOrderBy::value),
                Argument.of(SORT, TYPE_SORT_DIRECTION_ENUM, filter.sort(), GitLabSortDirectionEnum::value));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R adminMemberRole(
            final Function<GitLabAdminMemberRoleSelector, R> selection) {
        return adminMemberRole(GitLabQueryAdminMemberRoleFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> adminMemberRolePermissions(
            final Paging paging, final Function<GitLabCustomizableAdminPermissionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "adminMemberRolePermissions",
                child -> selection.apply(new GitLabCustomizableAdminPermissionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> adminMemberRoles(
            final Paging paging,
            final GitLabQueryAdminMemberRolesFilter filter,
            final Function<GitLabAdminMemberRoleSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "adminMemberRoles",
                child -> selection.apply(new GitLabAdminMemberRoleSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ASSIGNABLE, TYPE_BOOLEAN, filter.assignable()),
                Argument.of(PARAM_ID, TYPE_MEMBER_ROLE_ID, filter.id()),
                Argument.of(IDS, TYPE_MEMBER_ROLE_ID_NON_NULL_LIST, filter.ids()),
                Argument.of(ORDER_BY, TYPE_MEMBER_ROLES_ORDER_BY, filter.orderBy(), GitLabMemberRolesOrderBy::value),
                Argument.of(SORT, TYPE_SORT_DIRECTION_ENUM, filter.sort(), GitLabSortDirectionEnum::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> adminMemberRoles(
            final Paging paging, final Function<GitLabAdminMemberRoleSelector, R> selection) {
        return adminMemberRoles(
                paging, GitLabQueryAdminMemberRolesFilterBuilder.builder().build(), selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> adminProjects(
            final Paging paging,
            final GitLabQueryAdminProjectsFilter filter,
            final Function<GitLabProjectInterfaceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "adminProjects",
                child -> selection.apply(new GitLabProjectInterfaceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("membership", TYPE_BOOLEAN, filter.membership()),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of("searchNamespaces", TYPE_BOOLEAN, filter.searchNamespaces()),
                Argument.of(PARAM_TOPICS, TYPE_STRING_NON_NULL_LIST, filter.topics()),
                Argument.of("personal", TYPE_BOOLEAN, filter.personal()),
                Argument.of(SORT, TYPE_STRING, filter.sort()),
                Argument.of(PARAM_NAMESPACE_PATH, TYPE_ID, filter.namespacePath()),
                Argument.of(IDS, TYPE_ID_NON_NULL_LIST, filter.ids()),
                Argument.of("fullPaths", TYPE_STRING_NON_NULL_LIST, filter.fullPaths()),
                Argument.of("withIssuesEnabled", TYPE_BOOLEAN, filter.withIssuesEnabled()),
                Argument.of("withMergeRequestsEnabled", TYPE_BOOLEAN, filter.withMergeRequestsEnabled()),
                Argument.of("archived", "ProjectArchived", filter.archived(), GitLabProjectArchived::value),
                Argument.of(
                        MIN_ACCESS_LEVEL,
                        TYPE_ACCESS_LEVEL_ENUM,
                        filter.minAccessLevel(),
                        GitLabAccessLevelEnum::value),
                Argument.of("programmingLanguageName", TYPE_STRING, filter.programmingLanguageName()),
                Argument.of("trending", TYPE_BOOLEAN, filter.trending()),
                Argument.of(AIMED_FOR_DELETION, TYPE_BOOLEAN, filter.aimedForDeletion()),
                Argument.of("notAimedForDeletion", TYPE_BOOLEAN, filter.notAimedForDeletion()),
                Argument.of(MARKED_FOR_DELETION_ON, TYPE_DATE, filter.markedForDeletionOn()),
                Argument.of(ACTIVE, TYPE_BOOLEAN, filter.active()),
                Argument.of(
                        VISIBILITY_LEVEL,
                        TYPE_VISIBILITY_LEVELS_ENUM,
                        filter.visibilityLevel(),
                        GitLabVisibilityLevelsEnum::value),
                Argument.of("lastRepositoryCheckFailed", TYPE_BOOLEAN, filter.lastRepositoryCheckFailed()),
                Argument.of("includeHidden", TYPE_BOOLEAN, filter.includeHidden()),
                Argument.of(
                        "duoLicensedFeature",
                        "DuoLicensedFeature",
                        filter.duoLicensedFeature(),
                        GitLabDuoLicensedFeature::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> adminProjects(
            final Paging paging, final Function<GitLabProjectInterfaceSelector, R> selection) {
        return adminProjects(
                paging, GitLabQueryAdminProjectsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String aiCatalogAgentFlowConfig(
            final String agentVersionId, final GitLabAiCatalogFlowConfigType flowConfigType) {
        requireNonNull(agentVersionId, "agentVersionId");
        requireNonNull(flowConfigType, "flowConfigType");
        return cursor.scalar(
                "aiCatalogAgentFlowConfig",
                LeafType.STRING,
                Argument.of("agentVersionId", "AiCatalogItemVersionID!", agentVersionId),
                Argument.of(
                        "flowConfigType",
                        "AiCatalogFlowConfigType!",
                        flowConfigType,
                        GitLabAiCatalogFlowConfigType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiCatalogBuiltInTools(
            final Paging paging, final Function<GitLabAiCatalogBuiltInToolSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "aiCatalogBuiltInTools",
                child -> selection.apply(new GitLabAiCatalogBuiltInToolSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiCatalogConfiguredItems(
            final Paging paging,
            final GitLabQueryAiCatalogConfiguredItemsFilter filter,
            final Function<GitLabAiCatalogItemConsumerSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "aiCatalogConfiguredItems",
                child -> selection.apply(new GitLabAiCatalogItemConsumerSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_GROUP_ID, TYPE_GROUP_ID, filter.groupId()),
                Argument.of("includeInherited", TYPE_BOOLEAN, filter.includeInherited()),
                Argument.of("includeFoundationalConsumers", TYPE_BOOLEAN, filter.includeFoundationalConsumers()),
                Argument.of("itemId", "AiCatalogItemID", filter.itemId()),
                Argument.of(PARAM_PROJECT_ID, TYPE_PROJECT_ID, filter.projectId()),
                Argument.of("configurableForProjectId", TYPE_PROJECT_ID, filter.configurableForProjectId()),
                Argument.of("foundationalFlowReference", TYPE_STRING, filter.foundationalFlowReference()),
                Argument.of("itemType", "AiCatalogItemType", filter.itemType(), GitLabAiCatalogItemType::value),
                Argument.of(
                        ITEM_TYPES,
                        TYPE_AI_CATALOG_ITEM_TYPE_NON_NULL_LIST,
                        filter.itemTypes(),
                        GitLabAiCatalogItemType::value),
                Argument.of(
                        SORT,
                        "AiCatalogConfiguredItemsSort",
                        filter.sort(),
                        GitLabAiCatalogConfiguredItemsSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiCatalogConfiguredItems(
            final Paging paging, final Function<GitLabAiCatalogItemConsumerSelector, R> selection) {
        return aiCatalogConfiguredItems(
                paging,
                GitLabQueryAiCatalogConfiguredItemsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiCatalogCustomAndFoundationalItems(
            final Paging paging,
            final GitLabQueryAiCatalogCustomAndFoundationalItemsFilter filter,
            final Function<GitLabAiCatalogCustomAndFoundationalItemSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "aiCatalogCustomAndFoundationalItems",
                child -> selection.apply(new GitLabAiCatalogCustomAndFoundationalItemSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ITEM_TYPES,
                        TYPE_AI_CATALOG_ITEM_TYPE_NON_NULL_LIST,
                        filter.itemTypes(),
                        GitLabAiCatalogItemType::value),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of(SORT, "AiCatalogItemsSort", filter.sort(), GitLabAiCatalogItemsSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiCatalogCustomAndFoundationalItems(
            final Paging paging, final Function<GitLabAiCatalogCustomAndFoundationalItemSelector, R> selection) {
        return aiCatalogCustomAndFoundationalItems(
                paging,
                GitLabQueryAiCatalogCustomAndFoundationalItemsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiCatalogItem(
            final String id,
            final GitLabQueryAiCatalogItemFilter filter,
            final Function<GitLabAiCatalogItemSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "aiCatalogItem",
                child -> selection.apply(new GitLabAiCatalogItemSelectorImpl(child)),
                Argument.of(PARAM_ID, "AiCatalogItemID!", id),
                Argument.of("showSoftDeleted", TYPE_BOOLEAN, filter.showSoftDeleted()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiCatalogItem(
            final String id, final Function<GitLabAiCatalogItemSelector, R> selection) {
        return aiCatalogItem(id, GitLabQueryAiCatalogItemFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiCatalogItemConsumer(
            final String id, final Function<GitLabAiCatalogItemConsumerSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "aiCatalogItemConsumer",
                child -> selection.apply(new GitLabAiCatalogItemConsumerSelectorImpl(child)),
                Argument.of(PARAM_ID, "AiCatalogItemConsumerID!", id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiCatalogItemVersions(
            final Paging paging,
            final GitLabQueryAiCatalogItemVersionsFilter filter,
            final Function<GitLabAiCatalogItemVersionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "aiCatalogItemVersions",
                child -> selection.apply(new GitLabAiCatalogItemVersionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(CREATED_AFTER, TYPE_TIME, filter.createdAfter()),
                Argument.of("excludeDeprecated", TYPE_BOOLEAN, filter.excludeDeprecated()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiCatalogItemVersions(
            final Paging paging, final Function<GitLabAiCatalogItemVersionSelector, R> selection) {
        return aiCatalogItemVersions(
                paging, GitLabQueryAiCatalogItemVersionsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiCatalogItems(
            final Paging paging,
            final GitLabQueryAiCatalogItemsFilter filter,
            final Function<GitLabAiCatalogItemSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "aiCatalogItems",
                child -> selection.apply(new GitLabAiCatalogItemSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("itemType", "AiCatalogItemType", filter.itemType(), GitLabAiCatalogItemType::value),
                Argument.of(
                        ITEM_TYPES,
                        TYPE_AI_CATALOG_ITEM_TYPE_NON_NULL_LIST,
                        filter.itemTypes(),
                        GitLabAiCatalogItemType::value),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of(SORT, "AiCatalogItemsSort", filter.sort(), GitLabAiCatalogItemsSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiCatalogItems(
            final Paging paging, final Function<GitLabAiCatalogItemSelector, R> selection) {
        return aiCatalogItems(
                paging, GitLabQueryAiCatalogItemsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiCatalogMcpServer(
            final String id, final Function<GitLabAiCatalogMcpServerSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "aiCatalogMcpServer",
                child -> selection.apply(new GitLabAiCatalogMcpServerSelectorImpl(child)),
                Argument.of(PARAM_ID, "AiCatalogMcpServerID!", id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiCatalogMcpServers(
            final Paging paging, final Function<GitLabAiCatalogMcpServerSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "aiCatalogMcpServers",
                child -> selection.apply(new GitLabAiCatalogMcpServerSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiCatalogMcpTools(
            final Paging paging, final Function<GitLabAiCatalogMcpToolSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "aiCatalogMcpTools",
                child -> selection.apply(new GitLabAiCatalogMcpToolSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiChatAvailableModels(
            final GitLabQueryAiChatAvailableModelsFilter filter,
            final Function<GitLabAvailableModelsSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "aiChatAvailableModels",
                child -> selection.apply(new GitLabAvailableModelsSelectorImpl(child)),
                Argument.of("rootNamespaceId", TYPE_GROUP_ID, filter.rootNamespaceId()),
                Argument.of(PARAM_NAMESPACE_ID, TYPE_GROUP_ID, filter.namespaceId()),
                Argument.of(PARAM_PROJECT_ID, TYPE_PROJECT_ID, filter.projectId()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiChatAvailableModels(
            final Function<GitLabAvailableModelsSelector, R> selection) {
        return aiChatAvailableModels(
                GitLabQueryAiChatAvailableModelsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiChatContextPresets(
            final GitLabQueryAiChatContextPresetsFilter filter,
            final Function<GitLabContextPresetSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "aiChatContextPresets",
                child -> selection.apply(new GitLabContextPresetSelectorImpl(child)),
                Argument.of("questionCount", TYPE_INT, filter.questionCount()),
                Argument.of(PARAM_URL, TYPE_STRING, filter.url()),
                Argument.of("resourceId", "AiModelID", filter.resourceId()),
                Argument.of(PARAM_PROJECT_ID, TYPE_PROJECT_ID, filter.projectId()),
                Argument.of(PARAM_NAMESPACE_ID, TYPE_NAMESPACE_ID, filter.namespaceId()),
                Argument.of("foundationalAgentReference", TYPE_STRING, filter.foundationalAgentReference()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiChatContextPresets(
            final Function<GitLabContextPresetSelector, R> selection) {
        return aiChatContextPresets(
                GitLabQueryAiChatContextPresetsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiChatIncludedProjects(
            final Paging paging,
            final GitLabQueryAiChatIncludedProjectsFilter filter,
            final Function<GitLabProjectSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "aiChatIncludedProjects",
                child -> selection.apply(new GitLabProjectSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiChatIncludedProjects(
            final Paging paging, final Function<GitLabProjectSelector, R> selection) {
        return aiChatIncludedProjects(
                paging, GitLabQueryAiChatIncludedProjectsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiConversationThreads(
            final Paging paging,
            final GitLabQueryAiConversationThreadsFilter filter,
            final Function<GitLabAiConversationsThreadSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "aiConversationThreads",
                child -> selection.apply(new GitLabAiConversationsThreadSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "conversationType",
                        "AiConversationsThreadsConversationType",
                        filter.conversationType(),
                        GitLabAiConversationsThreadsConversationType::value),
                Argument.of(PARAM_ID, "AiConversationThreadID", filter.id()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiConversationThreads(
            final Paging paging, final Function<GitLabAiConversationsThreadSelector, R> selection) {
        return aiConversationThreads(
                paging, GitLabQueryAiConversationThreadsFilterBuilder.builder().build(), selection);
    }

    @Override
    public Connection<String> aiDomainSettings(
            final GitLabAiDomainSettingType domainSettingType,
            final Paging paging,
            final GitLabQueryAiDomainSettingsFilter filter) {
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
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()));
    }

    @Override
    public Connection<String> aiDomainSettings(final GitLabAiDomainSettingType domainSettingType, final Paging paging) {
        return aiDomainSettings(
                domainSettingType,
                paging,
                GitLabQueryAiDomainSettingsFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiFeatureSettings(
            final Paging paging,
            final GitLabQueryAiFeatureSettingsFilter filter,
            final Function<GitLabAiFeatureSettingSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "aiFeatureSettings",
                child -> selection.apply(new GitLabAiFeatureSettingSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("selfHostedModelId", "AiSelfHostedModelID", filter.selfHostedModelId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiFeatureSettings(
            final Paging paging, final Function<GitLabAiFeatureSettingSelector, R> selection) {
        return aiFeatureSettings(
                paging, GitLabQueryAiFeatureSettingsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiFlowsMetadata(
            final GitLabQueryAiFlowsMetadataFilter filter, final Function<GitLabAiFlowsMetadataSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "aiFlowsMetadata",
                child -> selection.apply(new GitLabAiFlowsMetadataSelectorImpl(child)),
                Argument.of(PARAM_NAMESPACE_ID, TYPE_NAMESPACE_ID, filter.namespaceId()),
                Argument.of(PARAM_PROJECT_ID, TYPE_PROJECT_ID, filter.projectId()),
                Argument.of(
                        "clientType",
                        "AiFlowsMetadataClientType",
                        filter.clientType(),
                        GitLabAiFlowsMetadataClientType::value));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiFlowsMetadata(
            final Function<GitLabAiFlowsMetadataSelector, R> selection) {
        return aiFlowsMetadata(GitLabQueryAiFlowsMetadataFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiFoundationalChatAgent(
            final String reference, final Function<GitLabAiFoundationalChatAgentSelector, R> selection) {
        requireNonNull(reference, "reference");
        return cursor.object(
                "aiFoundationalChatAgent",
                child -> selection.apply(new GitLabAiFoundationalChatAgentSelectorImpl(child)),
                Argument.of("reference", TYPE_STRING_NON_NULL, reference));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiFoundationalChatAgents(
            final Paging paging,
            final GitLabQueryAiFoundationalChatAgentsFilter filter,
            final Function<GitLabAiFoundationalChatAgentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "aiFoundationalChatAgents",
                child -> selection.apply(new GitLabAiFoundationalChatAgentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_PROJECT_ID, TYPE_PROJECT_ID, filter.projectId()),
                Argument.of(PARAM_NAMESPACE_ID, TYPE_NAMESPACE_ID, filter.namespaceId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiFoundationalChatAgents(
            final Paging paging, final Function<GitLabAiFoundationalChatAgentSelector, R> selection) {
        return aiFoundationalChatAgents(
                paging,
                GitLabQueryAiFoundationalChatAgentsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiMessages(
            final Paging paging,
            final GitLabQueryAiMessagesFilter filter,
            final Function<GitLabAiMessageSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "aiMessages",
                child -> selection.apply(new GitLabAiMessageSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("requestIds", TYPE_ID_NON_NULL_LIST, filter.requestIds()),
                Argument.of(ROLES, "[AiMessageRole!]", filter.roles(), GitLabAiMessageRole::value),
                Argument.of(
                        "conversationType",
                        "AiConversationsThreadsConversationType",
                        filter.conversationType(),
                        GitLabAiConversationsThreadsConversationType::value),
                Argument.of("threadId", "AiConversationThreadID", filter.threadId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiMessages(
            final Paging paging, final Function<GitLabAiMessageSelector, R> selection) {
        return aiMessages(paging, GitLabQueryAiMessagesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiModelBoundary(
            final GitLabQueryAiModelBoundaryFilter filter, final Function<GitLabAiModelBoundarySelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "aiModelBoundary",
                child -> selection.apply(new GitLabAiModelBoundarySelectorImpl(child)),
                Argument.of(PARAM_FULL_PATH, TYPE_ID, filter.fullPath()),
                Argument.of("instance", TYPE_BOOLEAN, filter.instance()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiModelBoundary(
            final Function<GitLabAiModelBoundarySelector, R> selection) {
        return aiModelBoundary(GitLabQueryAiModelBoundaryFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiModelSelectionNamespaceSettings(
            final String groupId,
            final Paging paging,
            final Function<GitLabAiModelSelectionNamespaceFeatureSettingSelector, R> selection) {
        requireNonNull(groupId, PARAM_GROUP_ID);
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "aiModelSelectionNamespaceSettings",
                child -> selection.apply(new GitLabAiModelSelectionNamespaceFeatureSettingSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_GROUP_ID, "GroupID!", groupId));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiSelfHostedModels(
            final Paging paging,
            final GitLabQueryAiSelfHostedModelsFilter filter,
            final Function<GitLabAiSelfHostedModelSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "aiSelfHostedModels",
                child -> selection.apply(new GitLabAiSelfHostedModelSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_ID, "AiSelfHostedModelID", filter.id()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiSelfHostedModels(
            final Paging paging, final Function<GitLabAiSelfHostedModelSelector, R> selection) {
        return aiSelfHostedModels(
                paging, GitLabQueryAiSelfHostedModelsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> aiSlashCommands(
            final String url, final Function<GitLabSlashCommandSelector, R> selection) {
        requireNonNull(url, PARAM_URL);
        return cursor.list(
                "aiSlashCommands",
                child -> selection.apply(new GitLabSlashCommandSelectorImpl(child)),
                Argument.of(PARAM_URL, TYPE_STRING_NON_NULL, url));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiToolRules(
            final String fullPath,
            final Paging paging,
            final GitLabQueryAiToolRulesFilter filter,
            final Function<GitLabAiToolRuleSelector, R> selection) {
        requireNonNull(fullPath, PARAM_FULL_PATH);
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "aiToolRules",
                child -> selection.apply(new GitLabAiToolRuleSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_FULL_PATH, TYPE_ID_NON_NULL, fullPath),
                Argument.of(PARAM_PROJECT_PATH, TYPE_ID, filter.projectPath()),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of("actionType", "AiToolActionType", filter.actionType(), GitLabAiToolActionType::value),
                Argument.of("source", "AiToolSource", filter.source(), GitLabAiToolSource::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> aiToolRules(
            final String fullPath, final Paging paging, final Function<GitLabAiToolRuleSelector, R> selection) {
        return aiToolRules(
                fullPath, paging, GitLabQueryAiToolRulesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiUsageData(
            final Function<GitLabAiInstanceUsageDataSelector, R> selection) {
        return cursor.object("aiUsageData", child -> selection.apply(new GitLabAiInstanceUsageDataSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> artifactCentralRoleAssignments(
            final Paging paging,
            final GitLabQueryArtifactCentralRoleAssignmentsFilter filter,
            final Function<GitLabArtifactCentralRoleAssignmentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "artifactCentralRoleAssignments",
                child -> selection.apply(new GitLabArtifactCentralRoleAssignmentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_RESOURCE_IDS, TYPE_STRING_NON_NULL_LIST, filter.resourceIds()),
                Argument.of(ROLES, "[ArtifactCentralRole!]", filter.roles(), GitLabArtifactCentralRole::value),
                Argument.of("assigneeIds", "[UserID!]", filter.assigneeIds()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> artifactCentralRoleAssignments(
            final Paging paging, final Function<GitLabArtifactCentralRoleAssignmentSelector, R> selection) {
        return artifactCentralRoleAssignments(
                paging,
                GitLabQueryArtifactCentralRoleAssignmentsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R artifactCentralRoleGroupImportPreview(
            final String groupId,
            final List<String> resourceIds,
            final GitLabQueryArtifactCentralRoleGroupImportPreviewFilter filter,
            final Function<GitLabArtifactCentralRoleGroupImportPreviewSelector, R> selection) {
        requireNonNull(groupId, PARAM_GROUP_ID);
        requireNonNull(resourceIds, PARAM_RESOURCE_IDS);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "artifactCentralRoleGroupImportPreview",
                child -> selection.apply(new GitLabArtifactCentralRoleGroupImportPreviewSelectorImpl(child)),
                Argument.of(PARAM_GROUP_ID, "GroupID!", groupId),
                Argument.of(PARAM_RESOURCE_IDS, TYPE_STRING_NON_NULL_LIST_NON_NULL, resourceIds),
                Argument.of("role", "ArtifactCentralRole", filter.role(), GitLabArtifactCentralRole::value));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R artifactCentralRoleGroupImportPreview(
            final String groupId,
            final List<String> resourceIds,
            final Function<GitLabArtifactCentralRoleGroupImportPreviewSelector, R> selection) {
        return artifactCentralRoleGroupImportPreview(
                groupId,
                resourceIds,
                GitLabQueryArtifactCentralRoleGroupImportPreviewFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> artifactRegistryRoleAssignments(
            final Paging paging,
            final GitLabQueryArtifactRegistryRoleAssignmentsFilter filter,
            final Function<GitLabArtifactCentralRoleAssignmentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "artifactRegistryRoleAssignments",
                child -> selection.apply(new GitLabArtifactCentralRoleAssignmentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_RESOURCE_IDS, TYPE_STRING_NON_NULL_LIST, filter.resourceIds()),
                Argument.of(ROLES, "[ArtifactCentralRole!]", filter.roles(), GitLabArtifactCentralRole::value),
                Argument.of("assigneeIds", "[UserID!]", filter.assigneeIds()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> artifactRegistryRoleAssignments(
            final Paging paging, final Function<GitLabArtifactCentralRoleAssignmentSelector, R> selection) {
        return artifactRegistryRoleAssignments(
                paging,
                GitLabQueryArtifactRegistryRoleAssignmentsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> auditEventDefinitions(
            final Paging paging, final Function<GitLabAuditEventDefinitionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "auditEventDefinitions",
                child -> selection.apply(new GitLabAuditEventDefinitionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Deprecated(since = "18.10")
    @Override
    public <R extends @Nullable Object> Connection<R> auditEventsInstanceAmazonS3Configurations(
            final Paging paging, final Function<GitLabInstanceAmazonS3ConfigurationTypeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "auditEventsInstanceAmazonS3Configurations",
                child -> selection.apply(new GitLabInstanceAmazonS3ConfigurationTypeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> auditEventsInstanceStreamingDestinations(
            final Paging paging, final Function<GitLabInstanceAuditEventStreamingDestinationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "auditEventsInstanceStreamingDestinations",
                child -> selection.apply(new GitLabInstanceAuditEventStreamingDestinationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R blobSearch(
            final String search,
            final GitLabQueryBlobSearchFilter filter,
            final Function<GitLabBlobSearchSelector, R> selection) {
        requireNonNull(search, PARAM_SEARCH);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "blobSearch",
                child -> selection.apply(new GitLabBlobSearchSelectorImpl(child)),
                Argument.of("chunkCount", TYPE_INT, filter.chunkCount()),
                Argument.of("excludeForks", TYPE_BOOLEAN, filter.excludeForks()),
                Argument.of(PARAM_GROUP_ID, TYPE_GROUP_ID, filter.groupId()),
                Argument.of(INCLUDE_ARCHIVED, TYPE_BOOLEAN, filter.includeArchived()),
                Argument.of("language", TYPE_STRING_NON_NULL_LIST, filter.language()),
                Argument.of("page", TYPE_INT, filter.page()),
                Argument.of("perPage", TYPE_INT, filter.perPage()),
                Argument.of(PARAM_PROJECT_ID, TYPE_PROJECT_ID, filter.projectId()),
                Argument.of("regex", TYPE_BOOLEAN, filter.regex()),
                Argument.of("repositoryRef", TYPE_STRING, filter.repositoryRef()),
                Argument.of(PARAM_SEARCH, TYPE_STRING_NON_NULL, search));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R blobSearch(
            final String search, final Function<GitLabBlobSearchSelector, R> selection) {
        return blobSearch(search, GitLabQueryBlobSearchFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R boardList(
            final String id,
            final GitLabQueryBoardListFilter filter,
            final Function<GitLabBoardListSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "boardList",
                child -> selection.apply(new GitLabBoardListSelectorImpl(child)),
                Argument.of(PARAM_ID, "ListID!", id),
                Argument.of(
                        "issueFilters", "BoardIssueInput", filter.issueFilters(), GitLabBoardIssueInput::toVariable));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R boardList(
            final String id, final Function<GitLabBoardListSelector, R> selection) {
        return boardList(id, GitLabQueryBoardListFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ciApplicationSettings(
            final Function<GitLabCiApplicationSettingsSelector, R> selection) {
        return cursor.object(
                "ciApplicationSettings", child -> selection.apply(new GitLabCiApplicationSettingsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ciCatalogBundledResource(
            final String serverFqdn,
            final String fullPath,
            final Function<GitLabCiCatalogBundledResourceSelector, R> selection) {
        requireNonNull(serverFqdn, "serverFqdn");
        requireNonNull(fullPath, PARAM_FULL_PATH);
        return cursor.object(
                "ciCatalogBundledResource",
                child -> selection.apply(new GitLabCiCatalogBundledResourceSelectorImpl(child)),
                Argument.of("serverFqdn", TYPE_STRING_NON_NULL, serverFqdn),
                Argument.of(PARAM_FULL_PATH, TYPE_ID_NON_NULL, fullPath));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ciCatalogBundledResources(
            final Paging paging,
            final GitLabQueryCiCatalogBundledResourcesFilter filter,
            final Function<GitLabCiCatalogBundledResourceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "ciCatalogBundledResources",
                child -> selection.apply(new GitLabCiCatalogBundledResourceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of(
                        SORT,
                        "CiCatalogBundledResourceSort",
                        filter.sort(),
                        GitLabCiCatalogBundledResourceSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ciCatalogBundledResources(
            final Paging paging, final Function<GitLabCiCatalogBundledResourceSelector, R> selection) {
        return ciCatalogBundledResources(
                paging,
                GitLabQueryCiCatalogBundledResourcesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ciCatalogResource(
            final GitLabQueryCiCatalogResourceFilter filter,
            final Function<GitLabCiCatalogResourceSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "ciCatalogResource",
                child -> selection.apply(new GitLabCiCatalogResourceSelectorImpl(child)),
                Argument.of(PARAM_ID, "CiCatalogResourceID", filter.id()),
                Argument.of(PARAM_FULL_PATH, TYPE_ID, filter.fullPath()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ciCatalogResource(
            final Function<GitLabCiCatalogResourceSelector, R> selection) {
        return ciCatalogResource(
                GitLabQueryCiCatalogResourceFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ciCatalogResources(
            final Paging paging,
            final GitLabQueryCiCatalogResourcesFilter filter,
            final Function<GitLabCiCatalogResourceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "ciCatalogResources",
                child -> selection.apply(new GitLabCiCatalogResourceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("scope", "CiCatalogResourceScope", filter.scope(), GitLabCiCatalogResourceScope::value),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of(SORT, "CiCatalogResourceSort", filter.sort(), GitLabCiCatalogResourceSort::value),
                Argument.of(
                        "verificationLevel",
                        "CiCatalogResourceVerificationLevel",
                        filter.verificationLevel(),
                        GitLabCiCatalogResourceVerificationLevel::value),
                Argument.of(
                        "excludeVerificationLevel",
                        "CiCatalogResourceVerificationLevel",
                        filter.excludeVerificationLevel(),
                        GitLabCiCatalogResourceVerificationLevel::value),
                Argument.of(PARAM_TOPICS, TYPE_STRING_NON_NULL_LIST, filter.topics()),
                Argument.of(
                        MIN_ACCESS_LEVEL,
                        TYPE_ACCESS_LEVEL_ENUM,
                        filter.minAccessLevel(),
                        GitLabAccessLevelEnum::value),
                Argument.of("groupIds", "[GroupID!]", filter.groupIds()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ciCatalogResources(
            final Paging paging, final Function<GitLabCiCatalogResourceSelector, R> selection) {
        return ciCatalogResources(
                paging, GitLabQueryCiCatalogResourcesFilterBuilder.builder().build(), selection);
    }

    @Deprecated(since = "18.1")
    @Override
    public <R extends @Nullable Object> @Nullable R ciConfig(
            final String projectPath,
            final String content,
            final GitLabQueryCiConfigFilter filter,
            final Function<GitLabCiConfigSelector, R> selection) {
        requireNonNull(projectPath, PARAM_PROJECT_PATH);
        requireNonNull(content, "content");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "ciConfig",
                child -> selection.apply(new GitLabCiConfigSelectorImpl(child)),
                Argument.of(PARAM_PROJECT_PATH, TYPE_ID_NON_NULL, projectPath),
                Argument.of(PARAM_SHA, TYPE_STRING, filter.sha()),
                Argument.of("content", TYPE_STRING_NON_NULL, content),
                Argument.of("dryRun", TYPE_BOOLEAN, filter.dryRun()),
                Argument.of("skipVerifyProjectSha", TYPE_BOOLEAN, filter.skipVerifyProjectSha()));
    }

    @Deprecated(since = "18.1")
    @Override
    public <R extends @Nullable Object> @Nullable R ciConfig(
            final String projectPath, final String content, final Function<GitLabCiConfigSelector, R> selection) {
        return ciConfig(
                projectPath, content, GitLabQueryCiConfigFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ciDedicatedHostedRunnerFilters(
            final Function<GitLabCiDedicatedHostedRunnerFiltersSelector, R> selection) {
        return cursor.object(
                "ciDedicatedHostedRunnerFilters",
                child -> selection.apply(new GitLabCiDedicatedHostedRunnerFiltersSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ciDedicatedHostedRunnerUsage(
            final Paging paging,
            final GitLabQueryCiDedicatedHostedRunnerUsageFilter filter,
            final Function<GitLabCiDedicatedHostedRunnerUsageSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "ciDedicatedHostedRunnerUsage",
                child -> selection.apply(new GitLabCiDedicatedHostedRunnerUsageSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("billingMonth", TYPE_DATE, filter.billingMonth()),
                Argument.of("year", TYPE_INT, filter.year()),
                Argument.of("grouping", "GroupingEnum", filter.grouping(), GitLabGroupingEnum::value),
                Argument.of("runnerId", "CiRunnerID", filter.runnerId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ciDedicatedHostedRunnerUsage(
            final Paging paging, final Function<GitLabCiDedicatedHostedRunnerUsageSelector, R> selection) {
        return ciDedicatedHostedRunnerUsage(
                paging,
                GitLabQueryCiDedicatedHostedRunnerUsageFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ciMinutesProjectMonthlyUsage(
            final Paging paging,
            final GitLabQueryCiMinutesProjectMonthlyUsageFilter filter,
            final Function<GitLabCiMinutesProjectMonthlyUsageSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "ciMinutesProjectMonthlyUsage",
                child -> selection.apply(new GitLabCiMinutesProjectMonthlyUsageSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_NAMESPACE_ID, TYPE_NAMESPACE_ID, filter.namespaceId()),
                Argument.of("date", TYPE_DATE, filter.date()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ciMinutesProjectMonthlyUsage(
            final Paging paging, final Function<GitLabCiMinutesProjectMonthlyUsageSelector, R> selection) {
        return ciMinutesProjectMonthlyUsage(
                paging,
                GitLabQueryCiMinutesProjectMonthlyUsageFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ciMinutesUsage(
            final Paging paging,
            final GitLabQueryCiMinutesUsageFilter filter,
            final Function<GitLabCiMinutesNamespaceMonthlyUsageSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "ciMinutesUsage",
                child -> selection.apply(new GitLabCiMinutesNamespaceMonthlyUsageSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_NAMESPACE_ID, TYPE_NAMESPACE_ID, filter.namespaceId()),
                Argument.of("date", TYPE_DATE, filter.date()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ciMinutesUsage(
            final Paging paging, final Function<GitLabCiMinutesNamespaceMonthlyUsageSelector, R> selection) {
        return ciMinutesUsage(
                paging, GitLabQueryCiMinutesUsageFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ciPipelineStage(
            final String id, final Function<GitLabCiStageSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "ciPipelineStage",
                child -> selection.apply(new GitLabCiStageSelectorImpl(child)),
                Argument.of(PARAM_ID, "CiStageID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ciQueueingHistory(
            final GitLabQueryCiQueueingHistoryFilter filter,
            final Function<GitLabQueueingDelayHistorySelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "ciQueueingHistory",
                child -> selection.apply(new GitLabQueueingDelayHistorySelectorImpl(child)),
                Argument.of("fromTime", TYPE_TIME, filter.fromTime()),
                Argument.of("toTime", TYPE_TIME, filter.toTime()),
                Argument.of(RUNNER_TYPE, TYPE_CI_RUNNER_TYPE, filter.runnerType(), GitLabCiRunnerType::value));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ciQueueingHistory(
            final Function<GitLabQueueingDelayHistorySelector, R> selection) {
        return ciQueueingHistory(
                GitLabQueryCiQueueingHistoryFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ciVariables(
            final Paging paging,
            final GitLabQueryCiVariablesFilter filter,
            final Function<GitLabCiInstanceVariableSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "ciVariables",
                child -> selection.apply(new GitLabCiInstanceVariableSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(SORT, "CiVariableSort", filter.sort(), GitLabCiVariableSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ciVariables(
            final Paging paging, final Function<GitLabCiInstanceVariableSelector, R> selection) {
        return ciVariables(paging, GitLabQueryCiVariablesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R cloudConnectorStatus(
            final Function<GitLabCloudConnectorStatusSelector, R> selection) {
        return cursor.object(
                "cloudConnectorStatus", child -> selection.apply(new GitLabCloudConnectorStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> complianceFrameworkTemplates(
            final GitLabQueryComplianceFrameworkTemplatesFilter filter,
            final Function<GitLabComplianceFrameworkTemplateSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.list(
                "complianceFrameworkTemplates",
                child -> selection.apply(new GitLabComplianceFrameworkTemplateSelectorImpl(child)),
                Argument.of(PARAM_ID, "ComplianceManagementFrameworksTemplateRegistryTemplateID", filter.id()));
    }

    @Override
    public <R extends @Nullable Object> List<R> complianceFrameworkTemplates(
            final Function<GitLabComplianceFrameworkTemplateSelector, R> selection) {
        return complianceFrameworkTemplates(
                GitLabQueryComplianceFrameworkTemplatesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R complianceRequirementControls(
            final Function<GitLabComplianceRequirementControlSelector, R> selection) {
        return cursor.object(
                "complianceRequirementControls",
                child -> selection.apply(new GitLabComplianceRequirementControlSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R containerRepository(
            final String id, final Function<GitLabContainerRepositoryDetailsSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "containerRepository",
                child -> selection.apply(new GitLabContainerRepositoryDetailsSelectorImpl(child)),
                Argument.of(PARAM_ID, "ContainerRepositoryID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R currentLicense(
            final Function<GitLabCurrentLicenseSelector, R> selection) {
        return cursor.object("currentLicense", child -> selection.apply(new GitLabCurrentLicenseSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R currentUser(
            final Function<GitLabCurrentUserSelector, R> selection) {
        return cursor.object("currentUser", child -> selection.apply(new GitLabCurrentUserSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R customDashboard(
            final String id, final Function<GitLabCustomDashboardSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "customDashboard",
                child -> selection.apply(new GitLabCustomDashboardSelectorImpl(child)),
                Argument.of(PARAM_ID, "AnalyticsCustomDashboardsDashboardID!", id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> customDashboards(
            final Paging paging,
            final GitLabQueryCustomDashboardsFilter filter,
            final Function<GitLabCustomDashboardInterfaceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "customDashboards",
                child -> selection.apply(new GitLabCustomDashboardInterfaceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORGANIZATION_ID, TYPE_ORGANIZATIONS_ORGANIZATION_ID, filter.organizationId()),
                Argument.of(PARAM_NAMESPACE_ID, TYPE_NAMESPACE_ID, filter.namespaceId()),
                Argument.of("createdById", TYPE_USER_ID, filter.createdById()),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of("scope", "CustomDashboardScope", filter.scope(), GitLabCustomDashboardScope::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> customDashboards(
            final Paging paging, final Function<GitLabCustomDashboardInterfaceSelector, R> selection) {
        return customDashboards(
                paging, GitLabQueryCustomDashboardsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R customField(
            final String id, final Function<GitLabCustomFieldSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "customField",
                child -> selection.apply(new GitLabCustomFieldSelectorImpl(child)),
                Argument.of(PARAM_ID, "IssuablesCustomFieldID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R customSystemDashboard(
            final String slug, final Function<GitLabCustomSystemDashboardSelector, R> selection) {
        requireNonNull(slug, PARAM_SLUG);
        return cursor.object(
                "customSystemDashboard",
                child -> selection.apply(new GitLabCustomSystemDashboardSelectorImpl(child)),
                Argument.of(PARAM_SLUG, TYPE_STRING_NON_NULL, slug));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dependency(
            final String id, final Function<GitLabDependencySelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "dependency",
                child -> selection.apply(new GitLabDependencySelectorImpl(child)),
                Argument.of(PARAM_ID, "SbomOccurrenceID!", id));
    }

    @Override
    public <R extends @Nullable Object> R designManagement(
            final Function<GitLabDesignManagementSelector, R> selection) {
        return cursor.requiredObject(
                "designManagement", child -> selection.apply(new GitLabDesignManagementSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> devopsAdoptionEnabledNamespaces(
            final Paging paging,
            final GitLabQueryDevopsAdoptionEnabledNamespacesFilter filter,
            final Function<GitLabDevopsAdoptionEnabledNamespaceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "devopsAdoptionEnabledNamespaces",
                child -> selection.apply(new GitLabDevopsAdoptionEnabledNamespaceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("displayNamespaceId", TYPE_NAMESPACE_ID, filter.displayNamespaceId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> devopsAdoptionEnabledNamespaces(
            final Paging paging, final Function<GitLabDevopsAdoptionEnabledNamespaceSelector, R> selection) {
        return devopsAdoptionEnabledNamespaces(
                paging,
                GitLabQueryDevopsAdoptionEnabledNamespacesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable GitLabAiDuoChatUnavailableReason duoChatUnavailableReason(
            final GitLabQueryDuoChatUnavailableReasonFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "duoChatUnavailableReason",
                LeafType.ofEnum(GitLabAiDuoChatUnavailableReason::of, GitLabAiDuoChatUnavailableReason.NONE),
                Argument.of(PARAM_PROJECT_ID, TYPE_PROJECT_ID, filter.projectId()),
                Argument.of(PARAM_GROUP_ID, TYPE_GROUP_ID, filter.groupId()));
    }

    @Override
    public @Nullable GitLabAiDuoChatUnavailableReason duoChatUnavailableReason() {
        return duoChatUnavailableReason(
                GitLabQueryDuoChatUnavailableReasonFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> Connection<R> duoDefaultNamespaceCandidates(
            final Paging paging, final Function<GitLabNamespaceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "duoDefaultNamespaceCandidates",
                child -> selection.apply(new GitLabNamespaceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duoSettings(
            final Function<GitLabDuoSettingsSelector, R> selection) {
        return cursor.object("duoSettings", child -> selection.apply(new GitLabDuoSettingsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> duoWorkflowBranches(
            final String workflowId,
            final String threadTs,
            final Function<GitLabDuoWorkflowBranchSelector, R> selection) {
        requireNonNull(workflowId, PARAM_WORKFLOW_ID);
        requireNonNull(threadTs, "threadTs");
        return cursor.list(
                "duoWorkflowBranches",
                child -> selection.apply(new GitLabDuoWorkflowBranchSelectorImpl(child)),
                Argument.of(PARAM_WORKFLOW_ID, "AiDuoWorkflowsWorkflowID!", workflowId),
                Argument.of("threadTs", TYPE_STRING_NON_NULL, threadTs));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> duoWorkflowEvents(
            final String workflowId, final Paging paging, final Function<GitLabDuoWorkflowEventSelector, R> selection) {
        requireNonNull(workflowId, PARAM_WORKFLOW_ID);
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "duoWorkflowEvents",
                child -> selection.apply(new GitLabDuoWorkflowEventSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_WORKFLOW_ID, "AiDuoWorkflowsWorkflowID!", workflowId));
    }

    @Override
    public <R extends @Nullable Object> List<R> duoWorkflowRecentSessionProjects(
            final Function<GitLabProjectSelector, R> selection) {
        return cursor.list(
                "duoWorkflowRecentSessionProjects", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> duoWorkflowWorkflows(
            final Paging paging,
            final GitLabQueryDuoWorkflowWorkflowsFilter filter,
            final Function<GitLabDuoWorkflowSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "duoWorkflowWorkflows",
                child -> selection.apply(new GitLabDuoWorkflowSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_PROJECT_PATH, TYPE_ID, filter.projectPath()),
                Argument.of(PARAM_PROJECT_ID, TYPE_PROJECT_ID, filter.projectId()),
                Argument.of(PARAM_NAMESPACE_ID, TYPE_NAMESPACE_ID, filter.namespaceId()),
                Argument.of("mergeRequestIid", TYPE_STRING, filter.mergeRequestIid()),
                Argument.of(TYPE, TYPE_STRING, filter.type()),
                Argument.of("excludeTypes", TYPE_STRING_NON_NULL_LIST, filter.excludeTypes()),
                Argument.of(
                        "excludeSourceTypes",
                        "[DuoWorkflowSourceType!]",
                        filter.excludeSourceTypes(),
                        GitLabDuoWorkflowSourceType::value),
                Argument.of(
                        "excludeCreatedInteractiveCliSessions",
                        TYPE_BOOLEAN,
                        filter.excludeCreatedInteractiveCliSessions()),
                Argument.of(SORT, "DuoWorkflowsWorkflowSort", filter.sort(), GitLabDuoWorkflowsWorkflowSort::value),
                Argument.of(
                        "environment", "WorkflowEnvironment", filter.environment(), GitLabWorkflowEnvironment::value),
                Argument.of(PARAM_WORKFLOW_ID, "AiDuoWorkflowsWorkflowID", filter.workflowId()),
                Argument.of(IDS, "[AiDuoWorkflowsWorkflowID!]", filter.ids()),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of(
                        "statusGroup",
                        "DuoWorkflowStatusGroup",
                        filter.statusGroup(),
                        GitLabDuoWorkflowStatusGroup::value),
                Argument.of("statuses", "[DuoWorkflowStatus!]", filter.statuses(), GitLabDuoWorkflowStatus::value),
                Argument.of(UPDATED_AFTER, TYPE_ISO_8601_DATE_TIME, filter.updatedAfter()),
                Argument.of("workItemIid", TYPE_STRING, filter.workItemIid()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> duoWorkflowWorkflows(
            final Paging paging, final Function<GitLabDuoWorkflowSelector, R> selection) {
        return duoWorkflowWorkflows(
                paging, GitLabQueryDuoWorkflowWorkflowsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String echo(final String text) {
        requireNonNull(text, "text");
        return cursor.requiredScalar("echo", LeafType.STRING, Argument.of("text", TYPE_STRING_NON_NULL, text));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R epicBoardList(
            final String id,
            final GitLabQueryEpicBoardListFilter filter,
            final Function<GitLabEpicListSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "epicBoardList",
                child -> selection.apply(new GitLabEpicListSelectorImpl(child)),
                Argument.of(PARAM_ID, "BoardsEpicListID!", id),
                Argument.of("epicFilters", "EpicFilters", filter.epicFilters(), GitLabEpicFilters::toVariable));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R epicBoardList(
            final String id, final Function<GitLabEpicListSelector, R> selection) {
        return epicBoardList(id, GitLabQueryEpicBoardListFilterBuilder.builder().build(), selection);
    }

    @Deprecated(since = "17.4")
    @Override
    public boolean featureFlagEnabled(final String name) {
        requireNonNull(name, PARAM_NAME);
        return cursor.requiredScalar(
                "featureFlagEnabled", LeafType.BOOLEAN, Argument.of(PARAM_NAME, TYPE_STRING_NON_NULL, name));
    }

    @Override
    public <R extends @Nullable Object> List<R> frecentGroups(
            final GitLabQueryFrecentGroupsFilter filter, final Function<GitLabGroupSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.list(
                "frecentGroups",
                child -> selection.apply(new GitLabGroupSelectorImpl(child)),
                Argument.of("scopeToOrganization", TYPE_BOOLEAN, filter.scopeToOrganization()));
    }

    @Override
    public <R extends @Nullable Object> List<R> frecentGroups(final Function<GitLabGroupSelector, R> selection) {
        return frecentGroups(GitLabQueryFrecentGroupsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> frecentProjects(final Function<GitLabProjectSelector, R> selection) {
        return cursor.list("frecentProjects", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R functionalVerificationStatus(
            final GitLabFunctionalVerificationCheckType checkType,
            final Function<GitLabFunctionalVerificationStatusSelector, R> selection) {
        requireNonNull(checkType, "checkType");
        return cursor.object(
                "functionalVerificationStatus",
                child -> selection.apply(new GitLabFunctionalVerificationStatusSelectorImpl(child)),
                Argument.of(
                        "checkType",
                        "FunctionalVerificationCheckType!",
                        checkType,
                        GitLabFunctionalVerificationCheckType::value));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R geoNode(
            final GitLabQueryGeoNodeFilter filter, final Function<GitLabGeoNodeSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "geoNode",
                child -> selection.apply(new GitLabGeoNodeSelectorImpl(child)),
                Argument.of(PARAM_NAME, TYPE_STRING, filter.name()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R geoNode(final Function<GitLabGeoNodeSelector, R> selection) {
        return geoNode(GitLabQueryGeoNodeFilterBuilder.builder().build(), selection);
    }

    @Override
    public boolean gitlabCreditsAvailable(final GitLabQueryGitlabCreditsAvailableFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar(
                "gitlabCreditsAvailable",
                LeafType.BOOLEAN,
                Argument.of(PARAM_NAMESPACE_ID, TYPE_NAMESPACE_ID, filter.namespaceId()));
    }

    @Override
    public boolean gitlabCreditsAvailable() {
        return gitlabCreditsAvailable(
                GitLabQueryGitlabCreditsAvailableFilterBuilder.builder().build());
    }

    @Override
    public @Nullable GitLabAiCreditsDenialReason gitlabCreditsUnavailableReason(
            final GitLabQueryGitlabCreditsUnavailableReasonFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "gitlabCreditsUnavailableReason",
                LeafType.ofEnum(GitLabAiCreditsDenialReason::of, GitLabAiCreditsDenialReason.USAGE_BILLING_FORBIDDEN),
                Argument.of(PARAM_NAMESPACE_ID, TYPE_NAMESPACE_ID, filter.namespaceId()));
    }

    @Override
    public @Nullable GitLabAiCreditsDenialReason gitlabCreditsUnavailableReason() {
        return gitlabCreditsUnavailableReason(
                GitLabQueryGitlabCreditsUnavailableReasonFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R gitlabIntelligenceConfig(
            final Function<GitLabIntelligenceConfigSelector, R> selection) {
        return cursor.object(
                "gitlabIntelligenceConfig", child -> selection.apply(new GitLabIntelligenceConfigSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean gitpodEnabled() {
        return cursor.scalar("gitpodEnabled", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R googleCloudArtifactRegistryRepositoryArtifact(
            final String googleCloudProjectId,
            final String location,
            final String repository,
            final String image,
            final String projectPath,
            final Function<GitLabGoogleCloudArtifactRegistryArtifactDetailsSelector, R> selection) {
        requireNonNull(googleCloudProjectId, "googleCloudProjectId");
        requireNonNull(location, "location");
        requireNonNull(repository, "repository");
        requireNonNull(image, PARAM_IMAGE);
        requireNonNull(projectPath, PARAM_PROJECT_PATH);
        return cursor.object(
                "googleCloudArtifactRegistryRepositoryArtifact",
                child -> selection.apply(new GitLabGoogleCloudArtifactRegistryArtifactDetailsSelectorImpl(child)),
                Argument.of("googleCloudProjectId", TYPE_STRING_NON_NULL, googleCloudProjectId),
                Argument.of("location", TYPE_STRING_NON_NULL, location),
                Argument.of("repository", TYPE_STRING_NON_NULL, repository),
                Argument.of(PARAM_IMAGE, TYPE_STRING_NON_NULL, image),
                Argument.of(PARAM_PROJECT_PATH, TYPE_ID_NON_NULL, projectPath));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(
            final String fullPath, final Function<GitLabGroupSelector, R> selection) {
        requireNonNull(fullPath, PARAM_FULL_PATH);
        return cursor.object(
                "group",
                child -> selection.apply(new GitLabGroupSelectorImpl(child)),
                Argument.of(PARAM_FULL_PATH, TYPE_ID_NON_NULL, fullPath));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R groupSecret(
            final String groupPath, final String name, final Function<GitLabGroupSecretSelector, R> selection) {
        requireNonNull(groupPath, PARAM_GROUP_PATH);
        requireNonNull(name, PARAM_NAME);
        return cursor.object(
                "groupSecret",
                child -> selection.apply(new GitLabGroupSecretSelectorImpl(child)),
                Argument.of(PARAM_GROUP_PATH, TYPE_ID_NON_NULL, groupPath),
                Argument.of(PARAM_NAME, TYPE_STRING_NON_NULL, name));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groupSecrets(
            final String groupPath, final Paging paging, final Function<GitLabGroupSecretSelector, R> selection) {
        requireNonNull(groupPath, PARAM_GROUP_PATH);
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "groupSecrets",
                child -> selection.apply(new GitLabGroupSecretSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_GROUP_PATH, TYPE_ID_NON_NULL, groupPath));
    }

    @Override
    public @Nullable Integer groupSecretsCount(final String groupPath) {
        requireNonNull(groupPath, PARAM_GROUP_PATH);
        return cursor.scalar(
                "groupSecretsCount", LeafType.INT, Argument.of(PARAM_GROUP_PATH, TYPE_ID_NON_NULL, groupPath));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R groupSecretsManager(
            final String groupPath, final Function<GitLabGroupSecretsManagerSelector, R> selection) {
        requireNonNull(groupPath, PARAM_GROUP_PATH);
        return cursor.object(
                "groupSecretsManager",
                child -> selection.apply(new GitLabGroupSecretsManagerSelectorImpl(child)),
                Argument.of(PARAM_GROUP_PATH, TYPE_ID_NON_NULL, groupPath));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groupSecretsNeedingRotation(
            final String groupPath, final Paging paging, final Function<GitLabGroupSecretSelector, R> selection) {
        requireNonNull(groupPath, PARAM_GROUP_PATH);
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "groupSecretsNeedingRotation",
                child -> selection.apply(new GitLabGroupSecretSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_GROUP_PATH, TYPE_ID_NON_NULL, groupPath));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groupSecretsPermissions(
            final String groupPath,
            final Paging paging,
            final Function<GitLabGroupSecretsPermissionSelector, R> selection) {
        requireNonNull(groupPath, PARAM_GROUP_PATH);
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "groupSecretsPermissions",
                child -> selection.apply(new GitLabGroupSecretsPermissionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_GROUP_PATH, TYPE_ID_NON_NULL, groupPath));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groups(
            final Paging paging,
            final GitLabQueryGroupsFilter filter,
            final Function<GitLabGroupSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "groups",
                child -> selection.apply(new GitLabGroupSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, TYPE_ID_NON_NULL_LIST, filter.ids()),
                Argument.of(
                        NOT,
                        "BaseGroupsResolverNegatedParams",
                        filter.not(),
                        GitLabBaseGroupsResolverNegatedParams::toVariable),
                Argument.of("topLevelOnly", TYPE_BOOLEAN, filter.topLevelOnly()),
                Argument.of("ownedOnly", TYPE_BOOLEAN, filter.ownedOnly()),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of(SORT, TYPE_STRING, filter.sort()),
                Argument.of("parentPath", TYPE_ID, filter.parentPath()),
                Argument.of(INCLUDE_SUBGROUPS, TYPE_BOOLEAN, filter.includeSubgroups()),
                Argument.of(
                        VISIBILITY_LEVEL,
                        TYPE_VISIBILITY_LEVELS_ENUM,
                        filter.visibilityLevel(),
                        GitLabVisibilityLevelsEnum::value),
                Argument.of("allAvailable", TYPE_BOOLEAN, filter.allAvailable()),
                Argument.of(MARKED_FOR_DELETION_ON, TYPE_DATE, filter.markedForDeletionOn()),
                Argument.of(ACTIVE, TYPE_BOOLEAN, filter.active()),
                Argument.of(AIMED_FOR_DELETION, TYPE_BOOLEAN, filter.aimedForDeletion()),
                Argument.of("withKnowledgeGraphEnabled", TYPE_BOOLEAN, filter.withKnowledgeGraphEnabled()),
                Argument.of("withDuoAgentPlatformEnabled", TYPE_BOOLEAN, filter.withDuoAgentPlatformEnabled()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groups(
            final Paging paging, final Function<GitLabGroupSelector, R> selection) {
        return groups(paging, GitLabQueryGroupsFilterBuilder.builder().build(), selection);
    }

    @Deprecated(since = "18.10")
    @Override
    public <R extends @Nullable Object> Connection<R> instanceExternalAuditEventDestinations(
            final Paging paging, final Function<GitLabInstanceExternalAuditEventDestinationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "instanceExternalAuditEventDestinations",
                child -> selection.apply(new GitLabInstanceExternalAuditEventDestinationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Deprecated(since = "18.10")
    @Override
    public <R extends @Nullable Object> Connection<R> instanceGoogleCloudLoggingConfigurations(
            final Paging paging,
            final Function<GitLabInstanceGoogleCloudLoggingConfigurationTypeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "instanceGoogleCloudLoggingConfigurations",
                child -> selection.apply(new GitLabInstanceGoogleCloudLoggingConfigurationTypeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R instanceSecretsManagerEnrollment(
            final Function<GitLabSecretsManagerInstanceEnrollmentSelector, R> selection) {
        return cursor.object(
                "instanceSecretsManagerEnrollment",
                child -> selection.apply(new GitLabSecretsManagerInstanceEnrollmentSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R instanceSecurityDashboard(
            final Function<GitLabInstanceSecurityDashboardSelector, R> selection) {
        return cursor.object(
                "instanceSecurityDashboard",
                child -> selection.apply(new GitLabInstanceSecurityDashboardSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> integrationExclusions(
            final GitLabIntegrationType integrationName,
            final Paging paging,
            final Function<GitLabIntegrationExclusionSelector, R> selection) {
        requireNonNull(integrationName, "integrationName");
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "integrationExclusions",
                child -> selection.apply(new GitLabIntegrationExclusionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("integrationName", "IntegrationType!", integrationName, GitLabIntegrationType::value));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issue(
            final String id, final Function<GitLabIssueSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "issue",
                child -> selection.apply(new GitLabIssueSelectorImpl(child)),
                Argument.of(PARAM_ID, "IssueID!", id));
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> issues(
            final Paging paging,
            final GitLabQueryIssuesFilter filter,
            final Function<GitLabIssueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "issues",
                child -> selection.apply(new GitLabIssueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of("in", "[IssuableSearchableField!]", filter.in(), GitLabIssuableSearchableField::value),
                Argument.of("assigneeId", TYPE_STRING, filter.assigneeId()),
                Argument.of("assigneeUsername", TYPE_STRING, filter.assigneeUsername()),
                Argument.of("assigneeUsernames", TYPE_STRING_NON_NULL_LIST, filter.assigneeUsernames()),
                Argument.of(
                        "assigneeWildcardId",
                        "AssigneeWildcardId",
                        filter.assigneeWildcardId(),
                        GitLabAssigneeWildcardId::value),
                Argument.of("authorUsername", TYPE_STRING, filter.authorUsername()),
                Argument.of("closedAfter", TYPE_TIME, filter.closedAfter()),
                Argument.of("closedBefore", TYPE_TIME, filter.closedBefore()),
                Argument.of("confidential", TYPE_BOOLEAN, filter.confidential()),
                Argument.of(CREATED_AFTER, TYPE_TIME, filter.createdAfter()),
                Argument.of("createdBefore", TYPE_TIME, filter.createdBefore()),
                Argument.of("crmContactId", TYPE_STRING, filter.crmContactId()),
                Argument.of("crmOrganizationId", TYPE_STRING, filter.crmOrganizationId()),
                Argument.of("dueAfter", TYPE_TIME, filter.dueAfter()),
                Argument.of("dueBefore", TYPE_TIME, filter.dueBefore()),
                Argument.of("iid", TYPE_STRING, filter.iid()),
                Argument.of("iids", TYPE_STRING_NON_NULL_LIST, filter.iids()),
                Argument.of("labelName", TYPE_STRING_LIST, filter.labelName()),
                Argument.of("milestoneTitle", TYPE_STRING_LIST, filter.milestoneTitle()),
                Argument.of(
                        "milestoneWildcardId",
                        "MilestoneWildcardId",
                        filter.milestoneWildcardId(),
                        GitLabMilestoneWildcardId::value),
                Argument.of("myReactionEmoji", TYPE_STRING, filter.myReactionEmoji()),
                Argument.of(NOT, "NegatedIssueFilterInput", filter.not(), GitLabNegatedIssueFilterInput::toVariable),
                Argument.of("or", "UnionedIssueFilterInput", filter.or(), GitLabUnionedIssueFilterInput::toVariable),
                Argument.of("subscribed", "SubscriptionStatus", filter.subscribed(), GitLabSubscriptionStatus::value),
                Argument.of("types", "[IssueType!]", filter.types(), GitLabIssueType::value),
                Argument.of(UPDATED_AFTER, TYPE_TIME, filter.updatedAfter()),
                Argument.of("updatedBefore", TYPE_TIME, filter.updatedBefore()),
                Argument.of("workItemTypeIds", "[WorkItemsTypeID!]", filter.workItemTypeIds()),
                Argument.of(
                        "customField",
                        "[WorkItemWidgetCustomFieldFilterInputType!]",
                        filter.customField(),
                        GitLabWorkItemWidgetCustomFieldFilterInputType::toVariable),
                Argument.of("epicId", TYPE_STRING, filter.epicId()),
                Argument.of("epicWildcardId", "EpicWildcardId", filter.epicWildcardId(), GitLabEpicWildcardId::value),
                Argument.of("includeSubepics", TYPE_BOOLEAN, filter.includeSubepics()),
                Argument.of("iterationId", "[ID]", filter.iterationId()),
                Argument.of("iterationTitle", TYPE_STRING, filter.iterationTitle()),
                Argument.of(
                        "iterationWildcardId",
                        "IterationWildcardId",
                        filter.iterationWildcardId(),
                        GitLabIterationWildcardId::value),
                Argument.of("iterationCadenceId", "[IterationsCadenceID!]", filter.iterationCadenceId()),
                Argument.of("weight", TYPE_STRING, filter.weight()),
                Argument.of(
                        "weightWildcardId",
                        "WeightWildcardId",
                        filter.weightWildcardId(),
                        GitLabWeightWildcardId::value),
                Argument.of(
                        "healthStatusFilter",
                        "HealthStatusFilter",
                        filter.healthStatusFilter(),
                        GitLabHealthStatusFilter::value),
                Argument.of(
                        "status",
                        "WorkItemWidgetStatusFilterInput",
                        filter.status(),
                        GitLabWorkItemWidgetStatusFilterInput::toVariable),
                Argument.of(SORT, "IssueSort", filter.sort(), GitLabIssueSort::value),
                Argument.of(INCLUDE_ARCHIVED, TYPE_BOOLEAN, filter.includeArchived()),
                Argument.of(STATE, "IssuableState", filter.state(), GitLabIssuableState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issues(
            final Paging paging, final Function<GitLabIssueSelector, R> selection) {
        return issues(paging, GitLabQueryIssuesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R iteration(
            final String id, final Function<GitLabIterationSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "iteration",
                child -> selection.apply(new GitLabIterationSelectorImpl(child)),
                Argument.of(PARAM_ID, "IterationID!", id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> jobs(
            final Paging paging,
            final GitLabQueryJobsFilter filter,
            final Function<GitLabCiJobInterfaceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "jobs",
                child -> selection.apply(new GitLabCiJobInterfaceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("statuses", "[CiJobStatus!]", filter.statuses(), GitLabCiJobStatus::value),
                Argument.of("runnerTypes", "[CiRunnerType!]", filter.runnerTypes(), GitLabCiRunnerType::value),
                Argument.of("compatibleRunnerId", "CiRunnerID", filter.compatibleRunnerId()),
                Argument.of(
                        "failureReason",
                        "CiJobFailureReason",
                        filter.failureReason(),
                        GitLabCiJobFailureReason::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> jobs(
            final Paging paging, final Function<GitLabCiJobInterfaceSelector, R> selection) {
        return jobs(paging, GitLabQueryJobsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ldapAdminRoleLinks(
            final Paging paging, final Function<GitLabLdapAdminRoleLinkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "ldapAdminRoleLinks",
                child -> selection.apply(new GitLabLdapAdminRoleLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> licenseHistoryEntries(
            final Paging paging, final Function<GitLabLicenseHistoryEntrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "licenseHistoryEntries",
                child -> selection.apply(new GitLabLicenseHistoryEntrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R memberRole(
            final GitLabQueryMemberRoleFilter filter, final Function<GitLabMemberRoleSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "memberRole",
                child -> selection.apply(new GitLabMemberRoleSelectorImpl(child)),
                Argument.of(ASSIGNABLE, TYPE_BOOLEAN, filter.assignable()),
                Argument.of(PARAM_ID, TYPE_MEMBER_ROLE_ID, filter.id()),
                Argument.of(IDS, TYPE_MEMBER_ROLE_ID_NON_NULL_LIST, filter.ids()),
                Argument.of(ORDER_BY, TYPE_MEMBER_ROLES_ORDER_BY, filter.orderBy(), GitLabMemberRolesOrderBy::value),
                Argument.of(SORT, TYPE_SORT_DIRECTION_ENUM, filter.sort(), GitLabSortDirectionEnum::value));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R memberRole(final Function<GitLabMemberRoleSelector, R> selection) {
        return memberRole(GitLabQueryMemberRoleFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> memberRolePermissions(
            final Paging paging, final Function<GitLabCustomizableStandardPermissionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "memberRolePermissions",
                child -> selection.apply(new GitLabCustomizableStandardPermissionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> memberRoles(
            final Paging paging,
            final GitLabQueryMemberRolesFilter filter,
            final Function<GitLabMemberRoleSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "memberRoles",
                child -> selection.apply(new GitLabMemberRoleSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ASSIGNABLE, TYPE_BOOLEAN, filter.assignable()),
                Argument.of(PARAM_ID, TYPE_MEMBER_ROLE_ID, filter.id()),
                Argument.of(IDS, TYPE_MEMBER_ROLE_ID_NON_NULL_LIST, filter.ids()),
                Argument.of(ORDER_BY, TYPE_MEMBER_ROLES_ORDER_BY, filter.orderBy(), GitLabMemberRolesOrderBy::value),
                Argument.of(SORT, TYPE_SORT_DIRECTION_ENUM, filter.sort(), GitLabSortDirectionEnum::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> memberRoles(
            final Paging paging, final Function<GitLabMemberRoleSelector, R> selection) {
        return memberRoles(paging, GitLabQueryMemberRolesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeRequest(
            final String id, final Function<GitLabMergeRequestSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "mergeRequest",
                child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)),
                Argument.of(PARAM_ID, "MergeRequestID!", id));
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> mergeRequests(
            final Paging paging,
            final GitLabQueryMergeRequestsFilter filter,
            final Function<GitLabMergeRequestSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "mergeRequests",
                child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("approver", TYPE_STRING_NON_NULL_LIST, filter.approver()),
                Argument.of("approvedBy", TYPE_STRING_NON_NULL_LIST, filter.approvedBy()),
                Argument.of("releaseTag", TYPE_STRING, filter.releaseTag()),
                Argument.of("iids", TYPE_STRING_NON_NULL_LIST, filter.iids()),
                Argument.of("mergedBy", TYPE_STRING, filter.mergedBy()),
                Argument.of("myReactionEmoji", TYPE_STRING, filter.myReactionEmoji()),
                Argument.of(
                        "or",
                        "UnionedMergeRequestFilterInput",
                        filter.or(),
                        GitLabUnionedMergeRequestFilterInput::toVariable),
                Argument.of("sourceBranches", TYPE_STRING_NON_NULL_LIST, filter.sourceBranches()),
                Argument.of("targetBranches", TYPE_STRING_NON_NULL_LIST, filter.targetBranches()),
                Argument.of(STATE, "MergeRequestState", filter.state(), GitLabMergeRequestState::value),
                Argument.of("draft", TYPE_BOOLEAN, filter.draft()),
                Argument.of("blobPath", TYPE_STRING, filter.blobPath()),
                Argument.of("closedAfter", TYPE_TIME, filter.closedAfter()),
                Argument.of("closedBefore", TYPE_TIME, filter.closedBefore()),
                Argument.of(CREATED_AFTER, TYPE_TIME, filter.createdAfter()),
                Argument.of("createdBefore", TYPE_TIME, filter.createdBefore()),
                Argument.of("deployedAfter", TYPE_TIME, filter.deployedAfter()),
                Argument.of("deployedBefore", TYPE_TIME, filter.deployedBefore()),
                Argument.of("deploymentId", TYPE_STRING, filter.deploymentId()),
                Argument.of("environmentName", TYPE_STRING, filter.environmentName()),
                Argument.of(UPDATED_AFTER, TYPE_TIME, filter.updatedAfter()),
                Argument.of("updatedBefore", TYPE_TIME, filter.updatedBefore()),
                Argument.of("ignoredReviewerUsername", TYPE_STRING, filter.ignoredReviewerUsername()),
                Argument.of("labelName", TYPE_STRING_LIST, filter.labelName()),
                Argument.of("labels", TYPE_STRING_NON_NULL_LIST, filter.labels()),
                Argument.of("mergedAfter", TYPE_TIME, filter.mergedAfter()),
                Argument.of("mergedBefore", TYPE_TIME, filter.mergedBefore()),
                Argument.of("milestoneTitle", TYPE_STRING, filter.milestoneTitle()),
                Argument.of(
                        "milestoneWildcardId",
                        "MilestoneWildcardId",
                        filter.milestoneWildcardId(),
                        GitLabMilestoneWildcardId::value),
                Argument.of(
                        "reviewState",
                        "MergeRequestReviewState",
                        filter.reviewState(),
                        GitLabMergeRequestReviewState::value),
                Argument.of(
                        "reviewStates",
                        "[MergeRequestReviewState!]",
                        filter.reviewStates(),
                        GitLabMergeRequestReviewState::value),
                Argument.of("subscribed", "SubscriptionStatus", filter.subscribed(), GitLabSubscriptionStatus::value),
                Argument.of(
                        NOT,
                        "MergeRequestsResolverNegatedParams",
                        filter.not(),
                        GitLabMergeRequestsResolverNegatedParams::toVariable),
                Argument.of(SORT, "MergeRequestSort", filter.sort(), GitLabMergeRequestSort::value),
                Argument.of("assigneeUsername", TYPE_STRING, filter.assigneeUsername()),
                Argument.of("assigneeUsernames", TYPE_STRING_NON_NULL_LIST, filter.assigneeUsernames()),
                Argument.of(
                        "assigneeWildcardId",
                        "AssigneeWildcardId",
                        filter.assigneeWildcardId(),
                        GitLabAssigneeWildcardId::value),
                Argument.of("authorUsername", TYPE_STRING, filter.authorUsername()),
                Argument.of("reviewerUsername", TYPE_STRING, filter.reviewerUsername()),
                Argument.of(
                        "reviewerWildcardId",
                        "ReviewerWildcardId",
                        filter.reviewerWildcardId(),
                        GitLabReviewerWildcardId::value),
                Argument.of(INCLUDE_ARCHIVED, TYPE_BOOLEAN, filter.includeArchived()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> mergeRequests(
            final Paging paging, final Function<GitLabMergeRequestSelector, R> selection) {
        return mergeRequests(
                paging, GitLabQueryMergeRequestsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R metadata(final Function<GitLabMetadataSelector, R> selection) {
        return cursor.object("metadata", child -> selection.apply(new GitLabMetadataSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R milestone(
            final String id, final Function<GitLabMilestoneSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "milestone",
                child -> selection.apply(new GitLabMilestoneSelectorImpl(child)),
                Argument.of(PARAM_ID, "MilestoneID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mlCandidate(
            final String id, final Function<GitLabMlCandidateSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "mlCandidate",
                child -> selection.apply(new GitLabMlCandidateSelectorImpl(child)),
                Argument.of(PARAM_ID, "MlCandidateID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mlExperiment(
            final String id, final Function<GitLabMlExperimentSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "mlExperiment",
                child -> selection.apply(new GitLabMlExperimentSelectorImpl(child)),
                Argument.of(PARAM_ID, "MlExperimentID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mlModel(
            final String id, final Function<GitLabMlModelSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "mlModel",
                child -> selection.apply(new GitLabMlModelSelectorImpl(child)),
                Argument.of(PARAM_ID, "MlModelID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R namespace(
            final String fullPath, final Function<GitLabNamespaceSelector, R> selection) {
        requireNonNull(fullPath, PARAM_FULL_PATH);
        return cursor.object(
                "namespace",
                child -> selection.apply(new GitLabNamespaceSelectorImpl(child)),
                Argument.of(PARAM_FULL_PATH, TYPE_ID_NON_NULL, fullPath));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R namespaceSecretsManagerEnrollment(
            final String namespacePath, final Function<GitLabSecretsManagerEnrollmentSelector, R> selection) {
        requireNonNull(namespacePath, PARAM_NAMESPACE_PATH);
        return cursor.object(
                "namespaceSecretsManagerEnrollment",
                child -> selection.apply(new GitLabSecretsManagerEnrollmentSelectorImpl(child)),
                Argument.of(PARAM_NAMESPACE_PATH, TYPE_ID_NON_NULL, namespacePath));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> namespaceSecurityProjects(
            final String namespaceId,
            final Paging paging,
            final GitLabQueryNamespaceSecurityProjectsFilter filter,
            final Function<GitLabProjectSelector, R> selection) {
        requireNonNull(namespaceId, PARAM_NAMESPACE_ID);
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "namespaceSecurityProjects",
                child -> selection.apply(new GitLabProjectSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_NAMESPACE_ID, "NamespaceID!", namespaceId),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of(
                        "vulnerabilityCountFilters",
                        "[VulnerabilityCountFilterInput!]",
                        filter.vulnerabilityCountFilters(),
                        GitLabVulnerabilityCountFilterInput::toVariable),
                Argument.of(
                        "securityAnalyzerFilters",
                        "[AnalyzerFilterInput!]",
                        filter.securityAnalyzerFilters(),
                        GitLabAnalyzerFilterInput::toVariable),
                Argument.of(
                        "attributeFilters",
                        "[AttributeFilterInput!]",
                        filter.attributeFilters(),
                        GitLabAttributeFilterInput::toVariable),
                Argument.of("hasScanners", TYPE_BOOLEAN, filter.hasScanners()),
                Argument.of("hasFailedOrWarning", TYPE_BOOLEAN, filter.hasFailedOrWarning()),
                Argument.of("hasStale", TYPE_BOOLEAN, filter.hasStale()),
                Argument.of(INCLUDE_SUBGROUPS, TYPE_BOOLEAN, filter.includeSubgroups()),
                Argument.of("sortBy", "SortableAnalyzerType", filter.sortBy(), GitLabSortableAnalyzerType::value),
                Argument.of(
                        "triggerType",
                        "ScanProfileTriggerType",
                        filter.triggerType(),
                        GitLabScanProfileTriggerType::value),
                Argument.of("hasTriageCoverage", TYPE_BOOLEAN, filter.hasTriageCoverage()),
                Argument.of("securityScanProfileId", "SecurityScanProfileID", filter.securityScanProfileId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> namespaceSecurityProjects(
            final String namespaceId, final Paging paging, final Function<GitLabProjectSelector, R> selection) {
        return namespaceSecurityProjects(
                namespaceId,
                paging,
                GitLabQueryNamespaceSecurityProjectsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R note(
            final String id, final Function<GitLabNoteSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "note",
                child -> selection.apply(new GitLabNoteSelectorImpl(child)),
                Argument.of(PARAM_ID, "NoteID!", id));
    }

    @Override
    public boolean openbaoHealth() {
        return cursor.requiredScalar("openbaoHealth", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R orbit(final Function<GitLabOrbitSelector, R> selection) {
        return cursor.object("orbit", child -> selection.apply(new GitLabOrbitSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R organization(
            final GitLabQueryOrganizationFilter filter, final Function<GitLabOrganizationSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "organization",
                child -> selection.apply(new GitLabOrganizationSelectorImpl(child)),
                Argument.of(PARAM_ID, TYPE_ORGANIZATIONS_ORGANIZATION_ID, filter.id()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R organization(
            final Function<GitLabOrganizationSelector, R> selection) {
        return organization(GitLabQueryOrganizationFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> organizations(
            final Paging paging,
            final GitLabQueryOrganizationsFilter filter,
            final Function<GitLabOrganizationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "organizations",
                child -> selection.apply(new GitLabOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of("excludeDefault", TYPE_BOOLEAN, filter.excludeDefault()),
                Argument.of(STATE, "OrganizationState", filter.state(), GitLabOrganizationState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> organizations(
            final Paging paging, final Function<GitLabOrganizationSelector, R> selection) {
        return organizations(
                paging, GitLabQueryOrganizationsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R packageValue(
            final String id, final Function<GitLabPackageDetailsTypeSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "package",
                child -> selection.apply(new GitLabPackageDetailsTypeSelectorImpl(child)),
                Argument.of(PARAM_ID, "PackagesPackageID!", id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> packageMetadataAdvisories(
            final List<String> identifiers,
            final Paging paging,
            final GitLabQueryPackageMetadataAdvisoriesFilter filter,
            final Function<GitLabPackageMetadataAdvisorySelector, R> selection) {
        requireNonNull(identifiers, "identifiers");
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "packageMetadataAdvisories",
                child -> selection.apply(new GitLabPackageMetadataAdvisorySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("identifiers", TYPE_STRING_NON_NULL_LIST_NON_NULL, identifiers),
                Argument.of(CREATED_AFTER, TYPE_ISO_8601_DATE_TIME, filter.createdAfter()),
                Argument.of(UPDATED_AFTER, TYPE_ISO_8601_DATE_TIME, filter.updatedAfter()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> packageMetadataAdvisories(
            final List<String> identifiers,
            final Paging paging,
            final Function<GitLabPackageMetadataAdvisorySelector, R> selection) {
        return packageMetadataAdvisories(
                identifiers,
                paging,
                GitLabQueryPackageMetadataAdvisoriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R packageMetadataAdvisory(
            final GitLabQueryPackageMetadataAdvisoryFilter filter,
            final Function<GitLabPackageMetadataAdvisorySelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "packageMetadataAdvisory",
                child -> selection.apply(new GitLabPackageMetadataAdvisorySelectorImpl(child)),
                Argument.of(PARAM_ID, "PackageMetadataAdvisoryID", filter.id()),
                Argument.of(PARAM_IDENTIFIER, TYPE_STRING, filter.identifier()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R packageMetadataAdvisory(
            final Function<GitLabPackageMetadataAdvisorySelector, R> selection) {
        return packageMetadataAdvisory(
                GitLabQueryPackageMetadataAdvisoryFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R packageMetadataAdvisorySyncStatus(
            final Function<GitLabPackageMetadataAdvisorySyncStatusSelector, R> selection) {
        return cursor.object(
                "packageMetadataAdvisorySyncStatus",
                child -> selection.apply(new GitLabPackageMetadataAdvisorySyncStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pipelineExecutionSchedulePolicyTestRun(
            final String id, final Function<GitLabPolicyScheduleTestRunSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "pipelineExecutionSchedulePolicyTestRun",
                child -> selection.apply(new GitLabPolicyScheduleTestRunSelectorImpl(child)),
                Argument.of(PARAM_ID, "SecurityScheduledPipelineExecutionPolicyTestRunID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(
            final String fullPath, final Function<GitLabProjectSelector, R> selection) {
        requireNonNull(fullPath, PARAM_FULL_PATH);
        return cursor.object(
                "project",
                child -> selection.apply(new GitLabProjectSelectorImpl(child)),
                Argument.of(PARAM_FULL_PATH, TYPE_ID_NON_NULL, fullPath));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R projectComplianceViolation(
            final String id, final Function<GitLabProjectComplianceViolationSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "projectComplianceViolation",
                child -> selection.apply(new GitLabProjectComplianceViolationSelectorImpl(child)),
                Argument.of(PARAM_ID, "ComplianceManagementProjectsComplianceViolationID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R projectSecret(
            final String projectPath, final String name, final Function<GitLabProjectSecretSelector, R> selection) {
        requireNonNull(projectPath, PARAM_PROJECT_PATH);
        requireNonNull(name, PARAM_NAME);
        return cursor.object(
                "projectSecret",
                child -> selection.apply(new GitLabProjectSecretSelectorImpl(child)),
                Argument.of(PARAM_PROJECT_PATH, TYPE_ID_NON_NULL, projectPath),
                Argument.of(PARAM_NAME, TYPE_STRING_NON_NULL, name));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectSecrets(
            final String projectPath, final Paging paging, final Function<GitLabProjectSecretSelector, R> selection) {
        requireNonNull(projectPath, PARAM_PROJECT_PATH);
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "projectSecrets",
                child -> selection.apply(new GitLabProjectSecretSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_PROJECT_PATH, TYPE_ID_NON_NULL, projectPath));
    }

    @Override
    public @Nullable Integer projectSecretsCount(final String projectPath) {
        requireNonNull(projectPath, PARAM_PROJECT_PATH);
        return cursor.scalar(
                "projectSecretsCount", LeafType.INT, Argument.of(PARAM_PROJECT_PATH, TYPE_ID_NON_NULL, projectPath));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R projectSecretsManager(
            final String projectPath, final Function<GitLabProjectSecretsManagerSelector, R> selection) {
        requireNonNull(projectPath, PARAM_PROJECT_PATH);
        return cursor.object(
                "projectSecretsManager",
                child -> selection.apply(new GitLabProjectSecretsManagerSelectorImpl(child)),
                Argument.of(PARAM_PROJECT_PATH, TYPE_ID_NON_NULL, projectPath));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectSecretsNeedingRotation(
            final String projectPath, final Paging paging, final Function<GitLabProjectSecretSelector, R> selection) {
        requireNonNull(projectPath, PARAM_PROJECT_PATH);
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "projectSecretsNeedingRotation",
                child -> selection.apply(new GitLabProjectSecretSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_PROJECT_PATH, TYPE_ID_NON_NULL, projectPath));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectSecretsPermissions(
            final String projectPath,
            final Paging paging,
            final Function<GitLabProjectSecretsPermissionSelector, R> selection) {
        requireNonNull(projectPath, PARAM_PROJECT_PATH);
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "projectSecretsPermissions",
                child -> selection.apply(new GitLabProjectSecretsPermissionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_PROJECT_PATH, TYPE_ID_NON_NULL, projectPath));
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging,
            final GitLabQueryProjectsFilter filter,
            final Function<GitLabProjectSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "projects",
                child -> selection.apply(new GitLabProjectSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("membership", TYPE_BOOLEAN, filter.membership()),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of("searchNamespaces", TYPE_BOOLEAN, filter.searchNamespaces()),
                Argument.of(PARAM_TOPICS, TYPE_STRING_NON_NULL_LIST, filter.topics()),
                Argument.of("personal", TYPE_BOOLEAN, filter.personal()),
                Argument.of(SORT, TYPE_STRING, filter.sort()),
                Argument.of(PARAM_NAMESPACE_PATH, TYPE_ID, filter.namespacePath()),
                Argument.of(IDS, TYPE_ID_NON_NULL_LIST, filter.ids()),
                Argument.of("fullPaths", TYPE_STRING_NON_NULL_LIST, filter.fullPaths()),
                Argument.of("withIssuesEnabled", TYPE_BOOLEAN, filter.withIssuesEnabled()),
                Argument.of("withMergeRequestsEnabled", TYPE_BOOLEAN, filter.withMergeRequestsEnabled()),
                Argument.of("archived", "ProjectArchived", filter.archived(), GitLabProjectArchived::value),
                Argument.of(
                        MIN_ACCESS_LEVEL,
                        TYPE_ACCESS_LEVEL_ENUM,
                        filter.minAccessLevel(),
                        GitLabAccessLevelEnum::value),
                Argument.of("programmingLanguageName", TYPE_STRING, filter.programmingLanguageName()),
                Argument.of("trending", TYPE_BOOLEAN, filter.trending()),
                Argument.of(AIMED_FOR_DELETION, TYPE_BOOLEAN, filter.aimedForDeletion()),
                Argument.of("notAimedForDeletion", TYPE_BOOLEAN, filter.notAimedForDeletion()),
                Argument.of(MARKED_FOR_DELETION_ON, TYPE_DATE, filter.markedForDeletionOn()),
                Argument.of(ACTIVE, TYPE_BOOLEAN, filter.active()),
                Argument.of(
                        VISIBILITY_LEVEL,
                        TYPE_VISIBILITY_LEVELS_ENUM,
                        filter.visibilityLevel(),
                        GitLabVisibilityLevelsEnum::value),
                Argument.of("lastRepositoryCheckFailed", TYPE_BOOLEAN, filter.lastRepositoryCheckFailed()),
                Argument.of("includeHidden", TYPE_BOOLEAN, filter.includeHidden()),
                Argument.of(
                        "duoLicensedFeature",
                        "DuoLicensedFeature",
                        filter.duoLicensedFeature(),
                        GitLabDuoLicensedFeature::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging, final Function<GitLabProjectSelector, R> selection) {
        return projects(paging, GitLabQueryProjectsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R queryComplexity(
            final Function<GitLabQueryComplexitySelector, R> selection) {
        return cursor.object("queryComplexity", child -> selection.apply(new GitLabQueryComplexitySelectorImpl(child)));
    }

    @Override
    public List<GitLabVisibilityLevelsEnum> restrictedVisibilityLevels() {
        return cursor.scalarList(
                "restrictedVisibilityLevels",
                LeafType.ofEnum(GitLabVisibilityLevelsEnum::of, GitLabVisibilityLevelsEnum.PRIVATE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R runner(
            final String id, final Function<GitLabCiRunnerSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "runner",
                child -> selection.apply(new GitLabCiRunnerSelectorImpl(child)),
                Argument.of(PARAM_ID, "CiRunnerID!", id));
    }

    @Deprecated(since = "15.9")
    @Override
    public <R extends @Nullable Object> Connection<R> runnerPlatforms(
            final Paging paging, final Function<GitLabRunnerPlatformSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "runnerPlatforms",
                child -> selection.apply(new GitLabRunnerPlatformSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Deprecated(since = "15.9")
    @Override
    public <R extends @Nullable Object> @Nullable R runnerSetup(
            final String platform,
            final String architecture,
            final GitLabQueryRunnerSetupFilter filter,
            final Function<GitLabRunnerSetupSelector, R> selection) {
        requireNonNull(platform, "platform");
        requireNonNull(architecture, "architecture");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "runnerSetup",
                child -> selection.apply(new GitLabRunnerSetupSelectorImpl(child)),
                Argument.of("platform", TYPE_STRING_NON_NULL, platform),
                Argument.of("architecture", TYPE_STRING_NON_NULL, architecture),
                Argument.of(PARAM_PROJECT_ID, TYPE_PROJECT_ID, filter.projectId()),
                Argument.of(PARAM_GROUP_ID, TYPE_GROUP_ID, filter.groupId()));
    }

    @Deprecated(since = "15.9")
    @Override
    public <R extends @Nullable Object> @Nullable R runnerSetup(
            final String platform, final String architecture, final Function<GitLabRunnerSetupSelector, R> selection) {
        return runnerSetup(
                platform,
                architecture,
                GitLabQueryRunnerSetupFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> runnerUsage(
            final GitLabQueryRunnerUsageFilter filter, final Function<GitLabCiRunnerUsageSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.list(
                "runnerUsage",
                child -> selection.apply(new GitLabCiRunnerUsageSelectorImpl(child)),
                Argument.of(RUNNER_TYPE, TYPE_CI_RUNNER_TYPE, filter.runnerType(), GitLabCiRunnerType::value),
                Argument.of(PARAM_FULL_PATH, TYPE_ID, filter.fullPath()),
                Argument.of("fromDate", TYPE_DATE, filter.fromDate()),
                Argument.of("toDate", TYPE_DATE, filter.toDate()),
                Argument.of("runnersLimit", TYPE_INT, filter.runnersLimit()));
    }

    @Override
    public <R extends @Nullable Object> List<R> runnerUsage(final Function<GitLabCiRunnerUsageSelector, R> selection) {
        return runnerUsage(GitLabQueryRunnerUsageFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> runnerUsageByProject(
            final GitLabQueryRunnerUsageByProjectFilter filter,
            final Function<GitLabCiRunnerUsageByProjectSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.list(
                "runnerUsageByProject",
                child -> selection.apply(new GitLabCiRunnerUsageByProjectSelectorImpl(child)),
                Argument.of(RUNNER_TYPE, TYPE_CI_RUNNER_TYPE, filter.runnerType(), GitLabCiRunnerType::value),
                Argument.of(PARAM_FULL_PATH, TYPE_ID, filter.fullPath()),
                Argument.of("fromDate", TYPE_DATE, filter.fromDate()),
                Argument.of("toDate", TYPE_DATE, filter.toDate()),
                Argument.of("projectsLimit", TYPE_INT, filter.projectsLimit()));
    }

    @Override
    public <R extends @Nullable Object> List<R> runnerUsageByProject(
            final Function<GitLabCiRunnerUsageByProjectSelector, R> selection) {
        return runnerUsageByProject(
                GitLabQueryRunnerUsageByProjectFilterBuilder.builder().build(), selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> runners(
            final Paging paging,
            final GitLabQueryRunnersFilter filter,
            final Function<GitLabCiRunnerSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "runners",
                child -> selection.apply(new GitLabCiRunnerSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ACTIVE, TYPE_BOOLEAN, filter.active()),
                Argument.of("paused", TYPE_BOOLEAN, filter.paused()),
                Argument.of("status", "CiRunnerStatus", filter.status(), GitLabCiRunnerStatus::value),
                Argument.of(TYPE, TYPE_CI_RUNNER_TYPE, filter.type(), GitLabCiRunnerType::value),
                Argument.of("tagList", TYPE_STRING_NON_NULL_LIST, filter.tagList()),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of(SORT, "CiRunnerSort", filter.sort(), GitLabCiRunnerSort::value),
                Argument.of(
                        "upgradeStatus",
                        "CiRunnerUpgradeStatus",
                        filter.upgradeStatus(),
                        GitLabCiRunnerUpgradeStatus::value),
                Argument.of("creatorId", TYPE_USER_ID, filter.creatorId()),
                Argument.of("creatorUsername", TYPE_STRING, filter.creatorUsername()),
                Argument.of("versionPrefix", TYPE_STRING, filter.versionPrefix()),
                Argument.of("ownerFullPath", TYPE_STRING, filter.ownerFullPath()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> runners(
            final Paging paging, final Function<GitLabCiRunnerSelector, R> selection) {
        return runners(paging, GitLabQueryRunnersFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R secretsManagerInstanceEntitlement(
            final Function<GitLabSecretsManagerEntitlementSelector, R> selection) {
        return cursor.object(
                "secretsManagerInstanceEntitlement",
                child -> selection.apply(new GitLabSecretsManagerEntitlementSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R securityConfiguration(
            final String projectId, final Function<GitLabSecurityConfigurationSelector, R> selection) {
        requireNonNull(projectId, PARAM_PROJECT_ID);
        return cursor.object(
                "securityConfiguration",
                child -> selection.apply(new GitLabSecurityConfigurationSelectorImpl(child)),
                Argument.of(PARAM_PROJECT_ID, "ProjectID!", projectId));
    }

    @Override
    public <R extends @Nullable Object> R securityScanProfile(
            final String id, final Function<GitLabScanProfileTypeSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.requiredObject(
                "securityScanProfile",
                child -> selection.apply(new GitLabScanProfileTypeSelectorImpl(child)),
                Argument.of(PARAM_ID, "SecurityScanProfileID!", id));
    }

    @Override
    public <R extends @Nullable Object> List<R> securityScanProfileVariables(
            final GitLabSecurityScanProfileType scanType,
            final Function<GitLabSecurityScanProfileVariableSelector, R> selection) {
        requireNonNull(scanType, "scanType");
        return cursor.list(
                "securityScanProfileVariables",
                child -> selection.apply(new GitLabSecurityScanProfileVariableSelectorImpl(child)),
                Argument.of("scanType", "SecurityScanProfileType!", scanType, GitLabSecurityScanProfileType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> selfManagedAddOnEligibleUsers(
            final GitLabSubscriptionsAddOnType addOnType,
            final List<String> addOnPurchaseIds,
            final Paging paging,
            final GitLabQuerySelfManagedAddOnEligibleUsersFilter filter,
            final Function<GitLabAddOnUserSelector, R> selection) {
        requireNonNull(addOnType, "addOnType");
        requireNonNull(addOnPurchaseIds, "addOnPurchaseIds");
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "selfManagedAddOnEligibleUsers",
                child -> selection.apply(new GitLabAddOnUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of(SORT, "GitlabSubscriptionsUserSort", filter.sort(), GitLabSubscriptionsUserSort::value),
                Argument.of(
                        "addOnType", "GitlabSubscriptionsAddOnType!", addOnType, GitLabSubscriptionsAddOnType::value),
                Argument.of("addOnPurchaseIds", "[GitlabSubscriptionsAddOnPurchaseID!]!", addOnPurchaseIds),
                Argument.of("filterByAssignedSeat", TYPE_STRING, filter.filterByAssignedSeat()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> selfManagedAddOnEligibleUsers(
            final GitLabSubscriptionsAddOnType addOnType,
            final List<String> addOnPurchaseIds,
            final Paging paging,
            final Function<GitLabAddOnUserSelector, R> selection) {
        return selfManagedAddOnEligibleUsers(
                addOnType,
                addOnPurchaseIds,
                paging,
                GitLabQuerySelfManagedAddOnEligibleUsersFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> selfManagedUsersQueuedForRolePromotion(
            final Paging paging, final Function<GitLabUsersQueuedForRolePromotionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "selfManagedUsersQueuedForRolePromotion",
                child -> selection.apply(new GitLabUsersQueuedForRolePromotionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> snippets(
            final Paging paging,
            final GitLabQuerySnippetsFilter filter,
            final Function<GitLabSnippetSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "snippets",
                child -> selection.apply(new GitLabSnippetSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[SnippetID!]", filter.ids()),
                Argument.of(
                        "visibility", "VisibilityScopesEnum", filter.visibility(), GitLabVisibilityScopesEnum::value),
                Argument.of("authorId", TYPE_USER_ID, filter.authorId()),
                Argument.of(PARAM_PROJECT_ID, TYPE_PROJECT_ID, filter.projectId()),
                Argument.of(TYPE, "TypeEnum", filter.type(), GitLabTypeEnum::value),
                Argument.of("explore", TYPE_BOOLEAN, filter.explore()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> snippets(
            final Paging paging, final Function<GitLabSnippetSelector, R> selection) {
        return snippets(paging, GitLabQuerySnippetsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> spdxLicenses(final Function<GitLabSpdxLicenseSelector, R> selection) {
        return cursor.list("spdxLicenses", child -> selection.apply(new GitLabSpdxLicenseSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R standardRole(
            final GitLabQueryStandardRoleFilter filter, final Function<GitLabStandardRoleSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "standardRole",
                child -> selection.apply(new GitLabStandardRoleSelectorImpl(child)),
                Argument.of(
                        "accessLevel", "[MemberAccessLevel!]", filter.accessLevel(), GitLabMemberAccessLevel::value));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R standardRole(
            final Function<GitLabStandardRoleSelector, R> selection) {
        return standardRole(GitLabQueryStandardRoleFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> standardRoles(
            final Paging paging,
            final GitLabQueryStandardRolesFilter filter,
            final Function<GitLabStandardRoleSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "standardRoles",
                child -> selection.apply(new GitLabStandardRoleSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "accessLevel", "[MemberAccessLevel!]", filter.accessLevel(), GitLabMemberAccessLevel::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> standardRoles(
            final Paging paging, final Function<GitLabStandardRoleSelector, R> selection) {
        return standardRoles(
                paging, GitLabQueryStandardRolesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> subscriptionFutureEntries(
            final Paging paging, final Function<GitLabSubscriptionFutureEntrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "subscriptionFutureEntries",
                child -> selection.apply(new GitLabSubscriptionFutureEntrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R subscriptionUsage(
            final GitLabQuerySubscriptionUsageFilter filter,
            final Function<GitLabSubscriptionUsageSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "subscriptionUsage",
                child -> selection.apply(new GitLabSubscriptionUsageSelectorImpl(child)),
                Argument.of(PARAM_NAMESPACE_PATH, TYPE_ID, filter.namespacePath()),
                Argument.of(ORGANIZATION_ID, TYPE_ORGANIZATIONS_ORGANIZATION_ID, filter.organizationId()),
                Argument.of(PARAM_START_DATE, "ISO8601Date", filter.startDate()),
                Argument.of(PARAM_END_DATE, "ISO8601Date", filter.endDate()),
                Argument.of("flowTypes", TYPE_STRING_NON_NULL_LIST, filter.flowTypes()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R subscriptionUsage(
            final Function<GitLabSubscriptionUsageSelector, R> selection) {
        return subscriptionUsage(
                GitLabQuerySubscriptionUsageFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R syntheticNote(
            final String sha, final String noteableId, final Function<GitLabNoteSelector, R> selection) {
        requireNonNull(sha, PARAM_SHA);
        requireNonNull(noteableId, "noteableId");
        return cursor.object(
                "syntheticNote",
                child -> selection.apply(new GitLabNoteSelectorImpl(child)),
                Argument.of(PARAM_SHA, TYPE_STRING_NON_NULL, sha),
                Argument.of("noteableId", "NoteableID!", noteableId));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> timelogs(
            final Paging paging,
            final GitLabQueryTimelogsFilter filter,
            final Function<GitLabTimelogSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "timelogs",
                child -> selection.apply(new GitLabTimelogSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_START_DATE, TYPE_TIME, filter.startDate()),
                Argument.of(PARAM_END_DATE, TYPE_TIME, filter.endDate()),
                Argument.of("startTime", TYPE_TIME, filter.startTime()),
                Argument.of("endTime", TYPE_TIME, filter.endTime()),
                Argument.of(PARAM_PROJECT_ID, TYPE_PROJECT_ID, filter.projectId()),
                Argument.of(PARAM_GROUP_ID, TYPE_GROUP_ID, filter.groupId()),
                Argument.of("username", TYPE_STRING, filter.username()),
                Argument.of(SORT, "TimelogSort", filter.sort(), GitLabTimelogSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> timelogs(
            final Paging paging, final Function<GitLabTimelogSelector, R> selection) {
        return timelogs(paging, GitLabQueryTimelogsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R todo(
            final String id, final Function<GitLabTodoSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "todo",
                child -> selection.apply(new GitLabTodoSelectorImpl(child)),
                Argument.of(PARAM_ID, "TodoID!", id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> topics(
            final Paging paging,
            final GitLabQueryTopicsFilter filter,
            final Function<GitLabTopicSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                PARAM_TOPICS,
                child -> selection.apply(new GitLabTopicSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of(ORGANIZATION_ID, TYPE_ORGANIZATIONS_ORGANIZATION_ID, filter.organizationId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> topics(
            final Paging paging, final Function<GitLabTopicSelector, R> selection) {
        return topics(paging, GitLabQueryTopicsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R trialUsage(
            final GitLabQueryTrialUsageFilter filter, final Function<GitLabTrialUsageSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "trialUsage",
                child -> selection.apply(new GitLabTrialUsageSelectorImpl(child)),
                Argument.of(PARAM_NAMESPACE_PATH, TYPE_ID, filter.namespacePath()),
                Argument.of(ORGANIZATION_ID, TYPE_ORGANIZATIONS_ORGANIZATION_ID, filter.organizationId()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R trialUsage(final Function<GitLabTrialUsageSelector, R> selection) {
        return trialUsage(GitLabQueryTrialUsageFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> usageTrendsMeasurements(
            final GitLabMeasurementIdentifier identifier,
            final Paging paging,
            final GitLabQueryUsageTrendsMeasurementsFilter filter,
            final Function<GitLabUsageTrendsMeasurementSelector, R> selection) {
        requireNonNull(identifier, PARAM_IDENTIFIER);
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "usageTrendsMeasurements",
                child -> selection.apply(new GitLabUsageTrendsMeasurementSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_IDENTIFIER, "MeasurementIdentifier!", identifier, GitLabMeasurementIdentifier::value),
                Argument.of("recordedAfter", TYPE_TIME, filter.recordedAfter()),
                Argument.of("recordedBefore", TYPE_TIME, filter.recordedBefore()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> usageTrendsMeasurements(
            final GitLabMeasurementIdentifier identifier,
            final Paging paging,
            final Function<GitLabUsageTrendsMeasurementSelector, R> selection) {
        return usageTrendsMeasurements(
                identifier,
                paging,
                GitLabQueryUsageTrendsMeasurementsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(
            final GitLabQueryUserFilter filter, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "user",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(PARAM_ID, TYPE_USER_ID, filter.id()),
                Argument.of("username", TYPE_STRING, filter.username()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return user(GitLabQueryUserFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> users(
            final Paging paging,
            final GitLabQueryUsersFilter filter,
            final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "users",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, TYPE_ID_NON_NULL_LIST, filter.ids()),
                Argument.of("usernames", TYPE_STRING_NON_NULL_LIST, filter.usernames()),
                Argument.of(SORT, "Sort", filter.sort(), GitLabSort::value),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of("admins", TYPE_BOOLEAN, filter.admins()),
                Argument.of(ACTIVE, TYPE_BOOLEAN, filter.active()),
                Argument.of("humans", TYPE_BOOLEAN, filter.humans()),
                Argument.of(PARAM_GROUP_ID, TYPE_GROUP_ID, filter.groupId()),
                Argument.of("userTypes", "[UserType!]", filter.userTypes(), GitLabUserType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> users(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        return users(paging, GitLabQueryUsersFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R virtualRegistriesContainerRegistry(
            final String id, final Function<GitLabContainerRegistryDetailsSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "virtualRegistriesContainerRegistry",
                child -> selection.apply(new GitLabContainerRegistryDetailsSelectorImpl(child)),
                Argument.of(PARAM_ID, "VirtualRegistriesContainerRegistryID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R virtualRegistriesContainerUpstream(
            final String id, final Function<GitLabContainerUpstreamDetailsSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "virtualRegistriesContainerUpstream",
                child -> selection.apply(new GitLabContainerUpstreamDetailsSelectorImpl(child)),
                Argument.of(PARAM_ID, "VirtualRegistriesContainerUpstreamID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R virtualRegistriesPackagesMavenRegistry(
            final String id, final Function<GitLabMavenRegistryDetailsSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "virtualRegistriesPackagesMavenRegistry",
                child -> selection.apply(new GitLabMavenRegistryDetailsSelectorImpl(child)),
                Argument.of(PARAM_ID, "VirtualRegistriesPackagesMavenRegistryID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R virtualRegistriesPackagesMavenUpstream(
            final String id, final Function<GitLabMavenUpstreamDetailsSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "virtualRegistriesPackagesMavenUpstream",
                child -> selection.apply(new GitLabMavenUpstreamDetailsSelectorImpl(child)),
                Argument.of(PARAM_ID, "VirtualRegistriesPackagesMavenUpstreamID!", id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilities(
            final Paging paging,
            final GitLabQueryVulnerabilitiesFilter filter,
            final Function<GitLabVulnerabilitySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "vulnerabilities",
                child -> selection.apply(new GitLabVulnerabilitySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_PROJECT_ID, TYPE_ID_NON_NULL_LIST, filter.projectId()),
                Argument.of(
                        "reportType",
                        "[VulnerabilityReportType!]",
                        filter.reportType(),
                        GitLabVulnerabilityReportType::value),
                Argument.of(
                        "severity", "[VulnerabilitySeverity!]", filter.severity(), GitLabVulnerabilitySeverity::value),
                Argument.of(STATE, "[VulnerabilityState!]", filter.state(), GitLabVulnerabilityState::value),
                Argument.of(
                        "owaspTopTen",
                        "[VulnerabilityOwaspTop10!]",
                        filter.owaspTopTen(),
                        GitLabVulnerabilityOwaspTop10::value),
                Argument.of(
                        "owaspTopTen2021",
                        "[VulnerabilityOwasp2021Top10!]",
                        filter.owaspTopTen2021(),
                        GitLabVulnerabilityOwasp2021Top10::value),
                Argument.of(
                        "owaspTopTen2025",
                        "[VulnerabilityOwasp2025Top10!]",
                        filter.owaspTopTen2025(),
                        GitLabVulnerabilityOwasp2025Top10::value),
                Argument.of("identifierName", TYPE_STRING, filter.identifierName()),
                Argument.of("scanner", TYPE_STRING_NON_NULL_LIST, filter.scanner()),
                Argument.of("scannerId", "[VulnerabilitiesScannerID!]", filter.scannerId()),
                Argument.of(SORT, "VulnerabilitySort", filter.sort(), GitLabVulnerabilitySort::value),
                Argument.of("hasResolution", TYPE_BOOLEAN, filter.hasResolution()),
                Argument.of("hasAiResolution", TYPE_BOOLEAN, filter.hasAiResolution()),
                Argument.of("hasIssues", TYPE_BOOLEAN, filter.hasIssues()),
                Argument.of("hasMergeRequest", TYPE_BOOLEAN, filter.hasMergeRequest()),
                Argument.of(PARAM_IMAGE, TYPE_STRING_NON_NULL_LIST, filter.image()),
                Argument.of("clusterId", "[ClustersClusterID!]", filter.clusterId()),
                Argument.of("clusterAgentId", "[ClustersAgentID!]", filter.clusterAgentId()),
                Argument.of(
                        "dismissalReason",
                        "[VulnerabilityDismissalReason!]",
                        filter.dismissalReason(),
                        GitLabVulnerabilityDismissalReason::value),
                Argument.of("hasRemediations", TYPE_BOOLEAN, filter.hasRemediations()),
                Argument.of("reachability", "ReachabilityType", filter.reachability(), GitLabReachabilityType::value),
                Argument.of(
                        "validityCheck",
                        "[VulnerabilityFindingTokenStatusState!]",
                        filter.validityCheck(),
                        GitLabVulnerabilityFindingTokenStatusState::value),
                Argument.of(
                        "policyViolations",
                        "[PolicyViolations!]",
                        filter.policyViolations(),
                        GitLabPolicyViolations::value),
                Argument.of("policyAutoDismissed", TYPE_BOOLEAN, filter.policyAutoDismissed()),
                Argument.of("falsePositive", TYPE_BOOLEAN, filter.falsePositive()),
                Argument.of("malware", TYPE_BOOLEAN, filter.malware()),
                Argument.of("dueDateAfter", TYPE_DATE, filter.dueDateAfter()),
                Argument.of("dueDateBefore", TYPE_DATE, filter.dueDateBefore()),
                Argument.of(
                        "dueDateWildcard",
                        "VulnerabilityDueDateWildcardId",
                        filter.dueDateWildcard(),
                        GitLabVulnerabilityDueDateWildcardId::value),
                Argument.of("detectedAfter", TYPE_DATE, filter.detectedAfter()),
                Argument.of("detectedBefore", TYPE_DATE, filter.detectedBefore()),
                Argument.of("trackedRefIds", "[SecurityProjectTrackedContextID!]", filter.trackedRefIds()),
                Argument.of(
                        "trackedRefsScope",
                        "SecurityTrackedRefScope",
                        filter.trackedRefsScope(),
                        GitLabSecurityTrackedRefScope::value),
                Argument.of(
                        "securityAttributesFilters",
                        "[AttributeFilterInput!]",
                        filter.securityAttributesFilters(),
                        GitLabAttributeFilterInput::toVariable),
                Argument.of(
                        "securityBoundary",
                        "[VulnerabilitySecurityBoundaryFilter!]",
                        filter.securityBoundary(),
                        GitLabVulnerabilitySecurityBoundaryFilter::value),
                Argument.of(
                        "authentication",
                        "[VulnerabilityAuthenticationFilter!]",
                        filter.authentication(),
                        GitLabVulnerabilityAuthenticationFilter::value),
                Argument.of(
                        "authorization",
                        "[VulnerabilityAuthorizationFilter!]",
                        filter.authorization(),
                        GitLabVulnerabilityAuthorizationFilter::value),
                Argument.of(
                        "sensitiveData",
                        "[VulnerabilitySensitiveDataFilter!]",
                        filter.sensitiveData(),
                        GitLabVulnerabilitySensitiveDataFilter::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilities(
            final Paging paging, final Function<GitLabVulnerabilitySelector, R> selection) {
        return vulnerabilities(
                paging, GitLabQueryVulnerabilitiesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilitiesCountByDay(
            final LocalDate startDate,
            final LocalDate endDate,
            final Paging paging,
            final Function<GitLabVulnerabilitiesCountByDaySelector, R> selection) {
        requireNonNull(startDate, PARAM_START_DATE);
        requireNonNull(endDate, PARAM_END_DATE);
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "vulnerabilitiesCountByDay",
                child -> selection.apply(new GitLabVulnerabilitiesCountByDaySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_START_DATE, "ISO8601Date!", startDate),
                Argument.of(PARAM_END_DATE, "ISO8601Date!", endDate));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R vulnerability(
            final String id, final Function<GitLabVulnerabilitySelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "vulnerability",
                child -> selection.apply(new GitLabVulnerabilitySelectorImpl(child)),
                Argument.of(PARAM_ID, "VulnerabilityID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R wikiPage(
            final GitLabQueryWikiPageFilter filter, final Function<GitLabWikiPageSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "wikiPage",
                child -> selection.apply(new GitLabWikiPageSelectorImpl(child)),
                Argument.of(PARAM_SLUG, TYPE_STRING, filter.slug()),
                Argument.of(PARAM_PROJECT_ID, TYPE_PROJECT_ID, filter.projectId()),
                Argument.of(PARAM_NAMESPACE_ID, TYPE_NAMESPACE_ID, filter.namespaceId()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R wikiPage(final Function<GitLabWikiPageSelector, R> selection) {
        return wikiPage(GitLabQueryWikiPageFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workItem(
            final String id, final Function<GitLabWorkItemSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "workItem",
                child -> selection.apply(new GitLabWorkItemSelectorImpl(child)),
                Argument.of(PARAM_ID, "WorkItemID!", id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workItemAllowedStatuses(
            final Paging paging,
            final GitLabQueryWorkItemAllowedStatusesFilter filter,
            final Function<GitLabWorkItemStatusSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "workItemAllowedStatuses",
                child -> selection.apply(new GitLabWorkItemStatusSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_NAME, TYPE_STRING, filter.name()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workItemAllowedStatuses(
            final Paging paging, final Function<GitLabWorkItemStatusSelector, R> selection) {
        return workItemAllowedStatuses(
                paging,
                GitLabQueryWorkItemAllowedStatusesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workItemDescriptionTemplateContent(
            final GitLabWorkItemDescriptionTemplateContentInput templateContentInput,
            final Function<GitLabWorkItemDescriptionTemplateSelector, R> selection) {
        requireNonNull(templateContentInput, "templateContentInput");
        return cursor.object(
                "workItemDescriptionTemplateContent",
                child -> selection.apply(new GitLabWorkItemDescriptionTemplateSelectorImpl(child)),
                Argument.of(
                        "templateContentInput",
                        "WorkItemDescriptionTemplateContentInput!",
                        templateContentInput,
                        GitLabWorkItemDescriptionTemplateContentInput::toVariable));
    }

    @Override
    public <R extends @Nullable Object> List<R> workItemTypeIconDefinitions(
            final Function<GitLabWorkItemTypeIconDefinitionSelector, R> selection) {
        return cursor.requiredList(
                "workItemTypeIconDefinitions",
                child -> selection.apply(new GitLabWorkItemTypeIconDefinitionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workItemsByReference(
            final List<String> refs,
            final Paging paging,
            final GitLabQueryWorkItemsByReferenceFilter filter,
            final Function<GitLabWorkItemSelector, R> selection) {
        requireNonNull(refs, "refs");
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "workItemsByReference",
                child -> selection.apply(new GitLabWorkItemSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("contextNamespacePath", TYPE_ID, filter.contextNamespacePath()),
                Argument.of("refs", TYPE_STRING_NON_NULL_LIST_NON_NULL, refs));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workItemsByReference(
            final List<String> refs, final Paging paging, final Function<GitLabWorkItemSelector, R> selection) {
        return workItemsByReference(
                refs,
                paging,
                GitLabQueryWorkItemsByReferenceFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workforceHierarchies(
            final Paging paging, final Function<GitLabWorkforceHierarchySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "workforceHierarchies",
                child -> selection.apply(new GitLabWorkforceHierarchySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workspace(
            final String id, final Function<GitLabWorkspaceSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "workspace",
                child -> selection.apply(new GitLabWorkspaceSelectorImpl(child)),
                Argument.of(PARAM_ID, "RemoteDevelopmentWorkspaceID!", id));
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> workspaces(
            final Paging paging,
            final GitLabQueryWorkspacesFilter filter,
            final Function<GitLabWorkspaceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "workspaces",
                child -> selection.apply(new GitLabWorkspaceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[RemoteDevelopmentWorkspaceID!]", filter.ids()),
                Argument.of("projectIds", "[ProjectID!]", filter.projectIds()),
                Argument.of("actualStates", TYPE_STRING_NON_NULL_LIST, filter.actualStates()),
                Argument.of("userIds", "[ProjectID!]", filter.userIds()),
                Argument.of("agentIds", "[ClustersAgentID!]", filter.agentIds()),
                Argument.of("includeActualStates", TYPE_STRING_NON_NULL_LIST, filter.includeActualStates()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workspaces(
            final Paging paging, final Function<GitLabWorkspaceSelector, R> selection) {
        return workspaces(paging, GitLabQueryWorkspacesFilterBuilder.builder().build(), selection);
    }
}
