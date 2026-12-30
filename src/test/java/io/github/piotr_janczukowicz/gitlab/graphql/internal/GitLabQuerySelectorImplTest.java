package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAbuseReportSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabActiveTrialSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnPurchaseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminDuoAvailabilityNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogBuiltInToolSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogConfiguredItemsSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogFlowConfigType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemsSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerAuthType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpToolSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiConversationsThreadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiConversationsThreadsConversationType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCreditsDenialReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiDomainSettingType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiDuoChatUnavailableReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFeatureSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowCapabilitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowsMetadataClientType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFoundationalChatAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiInstanceUsageEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMessageRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMessageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionNamespaceFeatureSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionOfferedModelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiSelfHostedModelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolActionType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerStatusEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRoleAssignmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRoleGroupImportPreviewSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAssigneeWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAttributeFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAttributeFilterOperator;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventDefinitionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBaseGroupsResolverNegatedParamsBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBlobSearchSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardIssueInputBuilder;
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
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerAccessLevel;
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
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComparisonOperator;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkTemplateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistryDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerUpstreamDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContextPresetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabControlExpressionSelector;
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
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignAtVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionEvent;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDevopsAdoptionEnabledNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoAvailability;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoLicensedFeature;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowBranchSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSourceType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatusGroup;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsWorkflowSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicFiltersBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicListSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFunctionalVerificationCheckType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFunctionalVerificationStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelector;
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
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIntegrationType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIntelligenceConfigSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSearchableField;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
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
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsResolverNegatedParamsBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlExperimentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNegatedIssueFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessSelector;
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
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAddOnPurchasesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAdminDuoAvailabilityNamespacesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAdminGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAdminMemberRoleFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAdminMemberRolesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAdminProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiCatalogConfiguredItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiCatalogCustomAndFoundationalItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiCatalogItemFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiCatalogItemVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiCatalogItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiChatAvailableModelsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiChatContextPresetsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiChatIncludedProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiConversationThreadsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiDomainSettingsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiFeatureSettingsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiFlowsMetadataFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiFoundationalChatAgentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiMessagesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiModelBoundaryFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiSelfHostedModelsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryAiToolRulesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryArtifactCentralRoleAssignmentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryArtifactCentralRoleGroupImportPreviewFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryArtifactRegistryRoleAssignmentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryBlobSearchFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryBoardListFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiCatalogBundledResourcesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiCatalogResourceFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiCatalogResourcesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiConfigFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiDedicatedHostedRunnerUsageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiMinutesProjectMonthlyUsageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiMinutesUsageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiQueueingHistoryFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCiVariablesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryComplexitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryComplianceFrameworkTemplatesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryCustomDashboardsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryDevopsAdoptionEnabledNamespacesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryDuoChatUnavailableReasonFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryDuoWorkflowWorkflowsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryEpicBoardListFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryFrecentGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryGeoNodeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryGitlabCreditsAvailableFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryGitlabCreditsUnavailableReasonFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryIssuesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryJobsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryMemberRoleFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryMemberRolesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryNamespaceSecurityProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryOrganizationFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryPackageMetadataAdvisoriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryPackageMetadataAdvisoryFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryRunnerSetupFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryRunnerUsageByProjectFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryRunnerUsageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryRunnersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuerySelfManagedAddOnEligibleUsersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuerySnippetsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryStandardRoleFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryStandardRolesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuerySubscriptionUsageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryTimelogsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryTopicsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryTrialUsageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryUsageTrendsMeasurementsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryUserFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryUsersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryVulnerabilitiesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryWikiPageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryWorkItemAllowedStatusesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryWorkItemsByReferenceFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryWorkspacesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueueingHistoryTimeSeriesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReachabilityType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReviewerWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRunnerPlatformSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRunnerSetupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagementAction;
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
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoActionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTopicSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedIssueFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedMergeRequestFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUsageTrendsMeasurementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityLevelsEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityScopesEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesCountByDaySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityAuthenticationFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityAuthorizationFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityCountFilterInputBuilder;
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
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDescriptionTemplateContentInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDescriptionTemplateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusCategoryEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeIconDefinitionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetStatusFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkflowEnvironment;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceHierarchySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspaceSelector;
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
class GitLabQuerySelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String TEXT = "text";

    private static final String RESPONSE = "{" + "\"abuseReport\":{\"id\": \"x\"}" + ","
            + "\"accessTokenPermissions\":[{\"action\": \"x\"}]" + ","
            + "\"addOnPurchases\":[{\"assignedQuantity\": 1}]" + ","
            + "\"adminDuoAvailabilityNamespaces\":{\"nodes\": [{\"adminLocked\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"adminGroups\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"adminMemberRole\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"adminMemberRolePermissions\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"adminMemberRoles\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"adminProjects\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"aiCatalogAgentFlowConfig\":\"x\"" + ","
            + "\"aiCatalogBuiltInTools\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"aiCatalogConfiguredItems\":{\"nodes\": [{\"consumerKind\": \"DIRECT\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"aiCatalogCustomAndFoundationalItems\":{\"nodes\": [{\"__typename\": \"AiCatalogAgent\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"aiCatalogItem\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"aiCatalogItemConsumer\":{\"consumerKind\": \"DIRECT\"}" + ","
            + "\"aiCatalogItemVersions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"aiCatalogItems\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"aiCatalogMcpServer\":{\"authType\": \"OAUTH\"}" + ","
            + "\"aiCatalogMcpServers\":{\"nodes\": [{\"authType\": \"OAUTH\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"aiCatalogMcpTools\":{\"nodes\": [{\"beta\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"aiChatAvailableModels\":{\"defaultModel\": {\"costIndicator\": \"x\"}}" + ","
            + "\"aiChatContextPresets\":{\"aiResourceData\": \"x\"}" + ","
            + "\"aiChatIncludedProjects\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"aiConversationThreads\":{\"nodes\": [{\"conversationType\": \"DUO_CHAT_LEGACY\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"aiDomainSettings\":{\"nodes\": [\"x\"], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"aiFeatureSettings\":{\"nodes\": [{\"compatibleLlms\": [\"x\"]}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"aiFlowsMetadata\":{\"capabilities\": [{\"metadata\": \"text\"}]}" + ","
            + "\"aiFoundationalChatAgent\":{\"avatarUrl\": \"x\"}" + ","
            + "\"aiFoundationalChatAgents\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"aiMessages\":{\"nodes\": [{\"chunkId\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"aiModelBoundary\":{\"policyVersion\": 1}" + ","
            + "\"aiModelSelectionNamespaceSettings\":{\"nodes\": [{\"feature\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"aiSelfHostedModels\":{\"nodes\": [{\"apiToken\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"aiSlashCommands\":[{\"description\": \"x\"}]" + ","
            + "\"aiToolRules\":{\"nodes\": [{\"actionType\": \"READ\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"aiUsageData\":{\"all\": {\"nodes\": [{\"event\": \"CODE_SUGGESTIONS_REQUESTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + ","
            + "\"artifactCentralRoleAssignments\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"artifactCentralRoleGroupImportPreview\":{\"assignmentCount\": 1}" + ","
            + "\"artifactRegistryRoleAssignments\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"auditEventDefinitions\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"auditEventsInstanceAmazonS3Configurations\":{\"nodes\": [{\"accessKeyXid\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"auditEventsInstanceStreamingDestinations\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"blobSearch\":{\"durationS\": 1.5}" + "," + "\"boardList\":{\"collapsed\": true}" + ","
            + "\"ciApplicationSettings\":{\"keepLatestArtifact\": true}" + ","
            + "\"ciCatalogBundledResource\":{\"description\": \"x\"}" + ","
            + "\"ciCatalogBundledResources\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"ciCatalogResource\":{\"archived\": true}" + ","
            + "\"ciCatalogResources\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"ciConfig\":{\"errors\": [\"x\"]}" + "," + "\"ciDedicatedHostedRunnerFilters\":{\"years\": [1]}"
            + ","
            + "\"ciDedicatedHostedRunnerUsage\":{\"nodes\": [{\"billingMonth\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"ciMinutesProjectMonthlyUsage\":{\"nodes\": [{\"minutes\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"ciMinutesUsage\":{\"nodes\": [{\"minutes\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"ciPipelineStage\":{\"id\": \"x\"}" + ","
            + "\"ciQueueingHistory\":{\"timeSeries\": [{\"p50\": 1.5}]}" + ","
            + "\"ciVariables\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"cloudConnectorStatus\":{\"success\": true}" + ","
            + "\"complianceFrameworkTemplates\":[{\"color\": \"x\"}]" + ","
            + "\"complianceRequirementControls\":{\"controlExpressions\": [{\"id\": \"x\"}]}" + ","
            + "\"containerRepository\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"currentLicense\":{\"activatedAt\": \"2024-05-01\"}" + "," + "\"currentUser\":{\"active\": true}" + ","
            + "\"customDashboard\":{\"config\": \"text\"}" + ","
            + "\"customDashboards\":{\"nodes\": [{\"config\": \"text\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"customField\":{\"active\": true}" + "," + "\"customSystemDashboard\":{\"config\": \"text\"}"
            + "," + "\"dependency\":{\"hasDependencyPaths\": true}" + ","
            + "\"designManagement\":{\"designAtVersion\": {\"event\": \"NONE\"}}" + ","
            + "\"devopsAdoptionEnabledNamespaces\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"duoChatUnavailableReason\":\"NONE\"" + ","
            + "\"duoDefaultNamespaceCandidates\":{\"nodes\": [{\"achievementsPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"duoSettings\":{\"aiGatewayTimeoutSeconds\": 1}" + ","
            + "\"duoWorkflowBranches\":[{\"forkThreadTs\": \"x\"}]" + ","
            + "\"duoWorkflowEvents\":{\"nodes\": [{\"checkpointNs\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"duoWorkflowRecentSessionProjects\":[{\"actualRepositorySizeLimit\": 1.5}]" + ","
            + "\"duoWorkflowWorkflows\":{\"nodes\": [{\"agentName\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"echo\":\"x\"" + "," + "\"epicBoardList\":{\"collapsed\": true}" + ","
            + "\"featureFlagEnabled\":true" + "," + "\"frecentGroups\":[{\"achievementsPath\": \"x\"}]" + ","
            + "\"frecentProjects\":[{\"actualRepositorySizeLimit\": 1.5}]" + ","
            + "\"functionalVerificationStatus\":{\"message\": \"x\"}" + ","
            + "\"geoNode\":{\"checksumMismatchReportThreshold\": 1}" + "," + "\"gitlabCreditsAvailable\":true" + ","
            + "\"gitlabCreditsUnavailableReason\":\"USAGE_BILLING_FORBIDDEN\"" + ","
            + "\"gitlabIntelligenceConfig\":{\"dataSourceClickhouse\": true}" + "," + "\"gitpodEnabled\":true" + ","
            + "\"googleCloudArtifactRegistryRepositoryArtifact\":{\"__typename\": \"GoogleCloudArtifactRegistryDockerImageDetails\", \"artifactRegistryImageUrl\": \"x\"}"
            + "," + "\"group\":{\"achievementsPath\": \"x\"}" + ","
            + "\"groupSecret\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"groupSecrets\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"groupSecretsCount\":1" + "," + "\"groupSecretsManager\":{\"readOnly\": true}" + ","
            + "\"groupSecretsNeedingRotation\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"groupSecretsPermissions\":{\"nodes\": [{\"actions\": [\"READ\"]}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"groups\":{\"nodes\": [{\"achievementsPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"instanceExternalAuditEventDestinations\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"instanceGoogleCloudLoggingConfigurations\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"instanceSecretsManagerEnrollment\":{\"beta\": true}" + ","
            + "\"instanceSecurityDashboard\":{\"clusterAgents\": {\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + ","
            + "\"integrationExclusions\":{\"nodes\": [{\"group\": {\"achievementsPath\": \"x\"}}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"issue\":{\"blocked\": true}" + ","
            + "\"issues\":{\"nodes\": [{\"blocked\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"iteration\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"jobs\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"ldapAdminRoleLinks\":{\"nodes\": [{\"cn\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"licenseHistoryEntries\":{\"nodes\": [{\"activatedAt\": \"2024-05-01\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"memberRole\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"memberRolePermissions\":{\"nodes\": [{\"availableFor\": [\"x\"]}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"memberRoles\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"mergeRequest\":{\"allowCollaboration\": true}" + ","
            + "\"mergeRequests\":{\"nodes\": [{\"allowCollaboration\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"metadata\":{\"enterprise\": true}" + ","
            + "\"milestone\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"mlCandidate\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"mlExperiment\":{\"candidateCount\": 1}" + "," + "\"mlModel\":{\"candidateCount\": 1}" + ","
            + "\"namespace\":{\"achievementsPath\": \"x\"}" + ","
            + "\"namespaceSecretsManagerEnrollment\":{\"beta\": true}" + ","
            + "\"namespaceSecurityProjects\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"note\":{\"agentSessionAction\": \"STARTED\"}" + "," + "\"openbaoHealth\":true" + ","
            + "\"orbit\":{\"access\": {\"reason\": \"FREE_PLAN\"}}" + "," + "\"organization\":{\"avatarUrl\": \"x\"}"
            + ","
            + "\"organizations\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"package\":{\"composerConfigRepositoryUrl\": \"x\"}" + ","
            + "\"packageMetadataAdvisories\":{\"nodes\": [{\"advisoryXid\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"packageMetadataAdvisory\":{\"advisoryXid\": \"x\"}" + ","
            + "\"packageMetadataAdvisorySyncStatus\":{\"syncedRecently\": true}" + ","
            + "\"pipelineExecutionSchedulePolicyTestRun\":{\"completed\": true}" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"projectComplianceViolation\":{\"aiAuditEventId\": \"x\"}" + ","
            + "\"projectSecret\":{\"branch\": \"x\"}" + ","
            + "\"projectSecrets\":{\"nodes\": [{\"branch\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"projectSecretsCount\":1" + "," + "\"projectSecretsManager\":{\"readOnly\": true}" + ","
            + "\"projectSecretsNeedingRotation\":{\"nodes\": [{\"branch\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"projectSecretsPermissions\":{\"nodes\": [{\"actions\": [\"READ\"]}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"projects\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"queryComplexity\":{\"limit\": 1}" + "," + "\"restrictedVisibilityLevels\":[\"private\"]" + ","
            + "\"runner\":{\"accessLevel\": \"NOT_PROTECTED\"}" + ","
            + "\"runnerPlatforms\":{\"nodes\": [{\"humanReadableName\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"runnerSetup\":{\"installInstructions\": \"x\"}" + ","
            + "\"runnerUsage\":[{\"ciBuildCount\": \"1\"}]" + ","
            + "\"runnerUsageByProject\":[{\"ciBuildCount\": \"1\"}]" + ","
            + "\"runners\":{\"nodes\": [{\"accessLevel\": \"NOT_PROTECTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"secretsManagerInstanceEntitlement\":{\"betaProgramEnded\": true}" + ","
            + "\"securityConfiguration\":{\"autoDevopsEnabled\": true}" + ","
            + "\"securityScanProfile\":{\"configuration\": \"text\"}" + ","
            + "\"securityScanProfileVariables\":[{\"ciKeyword\": \"x\"}]" + ","
            + "\"selfManagedAddOnEligibleUsers\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"selfManagedUsersQueuedForRolePromotion\":{\"nodes\": [{\"newAccessLevel\": {\"humanAccess\": \"x\"}}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"snippets\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"spdxLicenses\":[{\"name\": \"x\"}]" + "," + "\"standardRole\":{\"accessLevel\": 1}" + ","
            + "\"standardRoles\":{\"nodes\": [{\"accessLevel\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"subscriptionFutureEntries\":{\"nodes\": [{\"company\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"subscriptionUsage\":{\"creditsUsed\": 1.5}" + ","
            + "\"syntheticNote\":{\"agentSessionAction\": \"STARTED\"}" + ","
            + "\"timelogs\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"todo\":{\"action\": \"assigned\"}" + ","
            + "\"topics\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"trialUsage\":{\"activeTrial\": {\"endDate\": \"2024-05-01\"}}" + ","
            + "\"usageTrendsMeasurements\":{\"nodes\": [{\"count\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"user\":{\"active\": true}" + ","
            + "\"users\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"virtualRegistriesContainerRegistry\":{\"description\": \"x\"}" + ","
            + "\"virtualRegistriesContainerUpstream\":{\"cacheValidityHours\": 1}" + ","
            + "\"virtualRegistriesPackagesMavenRegistry\":{\"description\": \"x\"}" + ","
            + "\"virtualRegistriesPackagesMavenUpstream\":{\"cacheValidityHours\": 1}" + ","
            + "\"vulnerabilities\":{\"nodes\": [{\"aiExplanationAvailable\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"vulnerabilitiesCountByDay\":{\"nodes\": [{\"critical\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"vulnerability\":{\"aiExplanationAvailable\": true}" + "," + "\"wikiPage\":{\"content\": \"x\"}"
            + "," + "\"workItem\":{\"archived\": true}" + ","
            + "\"workItemAllowedStatuses\":{\"nodes\": [{\"category\": \"TRIAGE\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"workItemDescriptionTemplateContent\":{\"category\": \"x\"}" + ","
            + "\"workItemTypeIconDefinitions\":[{\"label\": \"x\"}]" + ","
            + "\"workItemsByReference\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"workforceHierarchies\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"workspace\":{\"actualState\": \"x\"}" + ","
            + "\"workspaces\":{\"nodes\": [{\"actualState\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitLabQuerySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.abuseReport("x", GitLabAbuseReportSelector::id));
        values.add(selector.accessTokenPermissions(GitLabAccessTokenPermissionSelector::action));
        values.add(selector.addOnPurchases(
                GitLabQueryAddOnPurchasesFilterBuilder.builder()
                        .namespaceId("x")
                        .build(),
                GitLabAddOnPurchaseSelector::assignedQuantity));
        values.add(selector.adminDuoAvailabilityNamespaces(
                Paging.first(1),
                GitLabQueryAdminDuoAvailabilityNamespacesFilterBuilder.builder()
                        .parentId("x")
                        .includeDescendants(true)
                        .adminLocked(true)
                        .duoAvailability(List.of(GitLabDuoAvailability.ALWAYS_ON))
                        .search("x")
                        .build(),
                GitLabAdminDuoAvailabilityNamespaceSelector::adminLocked));
        values.add(selector.adminGroups(
                Paging.first(1),
                GitLabQueryAdminGroupsFilterBuilder.builder()
                        .ids(List.of("x"))
                        .not(GitLabBaseGroupsResolverNegatedParamsBuilder.builder()
                                .build())
                        .topLevelOnly(true)
                        .ownedOnly(true)
                        .search("x")
                        .sort("x")
                        .parentPath("x")
                        .includeSubgroups(true)
                        .visibilityLevel(GitLabVisibilityLevelsEnum.PRIVATE)
                        .allAvailable(true)
                        .markedForDeletionOn(LocalDate.of(2024, 5, 1))
                        .active(true)
                        .aimedForDeletion(true)
                        .build(),
                GitLabGroupInterfaceSelector::avatarUrl));
        values.add(selector.adminMemberRole(
                GitLabQueryAdminMemberRoleFilterBuilder.builder()
                        .assignable(true)
                        .id("x")
                        .ids(List.of("x"))
                        .orderBy(GitLabMemberRolesOrderBy.NAME)
                        .sort(GitLabSortDirectionEnum.ASC)
                        .build(),
                GitLabAdminMemberRoleSelector::createdAt));
        values.add(selector.adminMemberRolePermissions(
                Paging.first(1), GitLabCustomizableAdminPermissionSelector::description));
        values.add(selector.adminMemberRoles(
                Paging.first(1),
                GitLabQueryAdminMemberRolesFilterBuilder.builder()
                        .assignable(true)
                        .id("x")
                        .ids(List.of("x"))
                        .orderBy(GitLabMemberRolesOrderBy.NAME)
                        .sort(GitLabSortDirectionEnum.ASC)
                        .build(),
                GitLabAdminMemberRoleSelector::createdAt));
        values.add(selector.adminProjects(
                Paging.first(1),
                GitLabQueryAdminProjectsFilterBuilder.builder()
                        .membership(true)
                        .search("x")
                        .searchNamespaces(true)
                        .topics(List.of("x"))
                        .personal(true)
                        .sort("x")
                        .namespacePath("x")
                        .ids(List.of("x"))
                        .fullPaths(List.of("x"))
                        .withIssuesEnabled(true)
                        .withMergeRequestsEnabled(true)
                        .archived(GitLabProjectArchived.ONLY)
                        .minAccessLevel(GitLabAccessLevelEnum.NO_ACCESS)
                        .programmingLanguageName("x")
                        .trending(true)
                        .aimedForDeletion(true)
                        .notAimedForDeletion(true)
                        .markedForDeletionOn(LocalDate.of(2024, 5, 1))
                        .active(true)
                        .visibilityLevel(GitLabVisibilityLevelsEnum.PRIVATE)
                        .lastRepositoryCheckFailed(true)
                        .includeHidden(true)
                        .duoLicensedFeature(GitLabDuoLicensedFeature.AGENTIC_CHAT)
                        .build(),
                GitLabProjectInterfaceSelector::avatarUrl));
        values.add(selector.aiCatalogAgentFlowConfig("x", GitLabAiCatalogFlowConfigType.CHAT));
        values.add(selector.aiCatalogBuiltInTools(Paging.first(1), GitLabAiCatalogBuiltInToolSelector::description));
        values.add(selector.aiCatalogConfiguredItems(
                Paging.first(1),
                GitLabQueryAiCatalogConfiguredItemsFilterBuilder.builder()
                        .groupId("x")
                        .includeInherited(true)
                        .includeFoundationalConsumers(true)
                        .itemId("x")
                        .projectId("x")
                        .configurableForProjectId("x")
                        .foundationalFlowReference("x")
                        .itemType(GitLabAiCatalogItemType.AGENT)
                        .itemTypes(List.of(GitLabAiCatalogItemType.AGENT))
                        .sort(GitLabAiCatalogConfiguredItemsSort.USAGE_COUNT_ASC)
                        .build(),
                GitLabAiCatalogItemConsumerSelector::consumerKind));
        values.add(selector.aiCatalogCustomAndFoundationalItems(
                Paging.first(1),
                GitLabQueryAiCatalogCustomAndFoundationalItemsFilterBuilder.builder()
                        .itemTypes(List.of(GitLabAiCatalogItemType.AGENT))
                        .search("x")
                        .sort(GitLabAiCatalogItemsSort.CATALOG_PRIORITY)
                        .build(),
                child -> child.on(GitLabAiCatalogAgentSelector.class, GitLabAiCatalogAgentSelector::createdAt)));
        values.add(selector.aiCatalogItem(
                "x",
                GitLabQueryAiCatalogItemFilterBuilder.builder()
                        .showSoftDeleted(true)
                        .build(),
                GitLabAiCatalogItemSelector::createdAt));
        values.add(selector.aiCatalogItemConsumer("x", GitLabAiCatalogItemConsumerSelector::consumerKind));
        values.add(selector.aiCatalogItemVersions(
                Paging.first(1),
                GitLabQueryAiCatalogItemVersionsFilterBuilder.builder()
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .excludeDeprecated(true)
                        .build(),
                GitLabAiCatalogItemVersionSelector::createdAt));
        values.add(selector.aiCatalogItems(
                Paging.first(1),
                GitLabQueryAiCatalogItemsFilterBuilder.builder()
                        .itemType(GitLabAiCatalogItemType.AGENT)
                        .itemTypes(List.of(GitLabAiCatalogItemType.AGENT))
                        .search("x")
                        .sort(GitLabAiCatalogItemsSort.CATALOG_PRIORITY)
                        .build(),
                GitLabAiCatalogItemSelector::createdAt));
        values.add(selector.aiCatalogMcpServer("x", GitLabAiCatalogMcpServerSelector::authType));
        values.add(selector.aiCatalogMcpServers(Paging.first(1), GitLabAiCatalogMcpServerSelector::authType));
        values.add(selector.aiCatalogMcpTools(Paging.first(1), GitLabAiCatalogMcpToolSelector::beta));
        values.add(selector.aiChatAvailableModels(
                GitLabQueryAiChatAvailableModelsFilterBuilder.builder()
                        .rootNamespaceId("x")
                        .namespaceId("x")
                        .projectId("x")
                        .build(),
                child -> child.defaultModel(GitLabAiModelSelectionOfferedModelSelector::costIndicator)));
        values.add(selector.aiChatContextPresets(
                GitLabQueryAiChatContextPresetsFilterBuilder.builder()
                        .questionCount(1)
                        .url("x")
                        .resourceId("x")
                        .projectId("x")
                        .namespaceId("x")
                        .foundationalAgentReference("x")
                        .build(),
                GitLabContextPresetSelector::aiResourceData));
        values.add(selector.aiChatIncludedProjects(
                Paging.first(1),
                GitLabQueryAiChatIncludedProjectsFilterBuilder.builder()
                        .search("x")
                        .build(),
                GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.aiConversationThreads(
                Paging.first(1),
                GitLabQueryAiConversationThreadsFilterBuilder.builder()
                        .conversationType(GitLabAiConversationsThreadsConversationType.DUO_CHAT_LEGACY)
                        .id("x")
                        .build(),
                GitLabAiConversationsThreadSelector::conversationType));
        values.add(selector.aiDomainSettings(
                GitLabAiDomainSettingType.ALLOWED,
                Paging.first(1),
                GitLabQueryAiDomainSettingsFilterBuilder.builder().search("x").build()));
        values.add(selector.aiFeatureSettings(
                Paging.first(1),
                GitLabQueryAiFeatureSettingsFilterBuilder.builder()
                        .selfHostedModelId("x")
                        .build(),
                GitLabAiFeatureSettingSelector::compatibleLlms));
        values.add(selector.aiFlowsMetadata(
                GitLabQueryAiFlowsMetadataFilterBuilder.builder()
                        .namespaceId("x")
                        .projectId("x")
                        .clientType(GitLabAiFlowsMetadataClientType.CLI)
                        .build(),
                child -> child.capabilities(GitLabAiFlowCapabilitySelector::metadata)));
        values.add(selector.aiFoundationalChatAgent("x", GitLabAiFoundationalChatAgentSelector::avatarUrl));
        values.add(selector.aiFoundationalChatAgents(
                Paging.first(1),
                GitLabQueryAiFoundationalChatAgentsFilterBuilder.builder()
                        .projectId("x")
                        .namespaceId("x")
                        .build(),
                GitLabAiFoundationalChatAgentSelector::avatarUrl));
        values.add(selector.aiMessages(
                Paging.first(1),
                GitLabQueryAiMessagesFilterBuilder.builder()
                        .requestIds(List.of("x"))
                        .roles(List.of(GitLabAiMessageRole.USER))
                        .conversationType(GitLabAiConversationsThreadsConversationType.DUO_CHAT_LEGACY)
                        .threadId("x")
                        .build(),
                GitLabAiMessageSelector::chunkId));
        values.add(selector.aiModelBoundary(
                GitLabQueryAiModelBoundaryFilterBuilder.builder()
                        .fullPath("x")
                        .instance(true)
                        .build(),
                GitLabAiModelBoundarySelector::policyVersion));
        values.add(selector.aiModelSelectionNamespaceSettings(
                "x", Paging.first(1), GitLabAiModelSelectionNamespaceFeatureSettingSelector::feature));
        values.add(selector.aiSelfHostedModels(
                Paging.first(1),
                GitLabQueryAiSelfHostedModelsFilterBuilder.builder().id("x").build(),
                GitLabAiSelfHostedModelSelector::apiToken));
        values.add(selector.aiSlashCommands("x", GitLabSlashCommandSelector::description));
        values.add(selector.aiToolRules(
                "x",
                Paging.first(1),
                GitLabQueryAiToolRulesFilterBuilder.builder()
                        .projectPath("x")
                        .search("x")
                        .actionType(GitLabAiToolActionType.READ)
                        .source(GitLabAiToolSource.GITLAB)
                        .build(),
                GitLabAiToolRuleSelector::actionType));
        values.add(
                selector.aiUsageData(child -> child.all(Paging.first(1), GitLabAiInstanceUsageEventSelector::event)));
        values.add(selector.artifactCentralRoleAssignments(
                Paging.first(1),
                GitLabQueryArtifactCentralRoleAssignmentsFilterBuilder.builder()
                        .resourceIds(List.of("x"))
                        .roles(List.of(GitLabArtifactCentralRole.ARTIFACT_VIEWER))
                        .assigneeIds(List.of("x"))
                        .build(),
                GitLabArtifactCentralRoleAssignmentSelector::createdAt));
        values.add(selector.artifactCentralRoleGroupImportPreview(
                "x",
                List.of("x"),
                GitLabQueryArtifactCentralRoleGroupImportPreviewFilterBuilder.builder()
                        .role(GitLabArtifactCentralRole.ARTIFACT_VIEWER)
                        .build(),
                GitLabArtifactCentralRoleGroupImportPreviewSelector::assignmentCount));
        values.add(selector.artifactRegistryRoleAssignments(
                Paging.first(1),
                GitLabQueryArtifactRegistryRoleAssignmentsFilterBuilder.builder()
                        .resourceIds(List.of("x"))
                        .roles(List.of(GitLabArtifactCentralRole.ARTIFACT_VIEWER))
                        .assigneeIds(List.of("x"))
                        .build(),
                GitLabArtifactCentralRoleAssignmentSelector::createdAt));
        values.add(selector.auditEventDefinitions(Paging.first(1), GitLabAuditEventDefinitionSelector::description));
        values.add(selector.auditEventsInstanceAmazonS3Configurations(
                Paging.first(1), GitLabInstanceAmazonS3ConfigurationTypeSelector::accessKeyXid));
        values.add(selector.auditEventsInstanceStreamingDestinations(
                Paging.first(1), GitLabInstanceAuditEventStreamingDestinationSelector::active));
        values.add(selector.blobSearch(
                "x",
                GitLabQueryBlobSearchFilterBuilder.builder()
                        .chunkCount(1)
                        .excludeForks(true)
                        .groupId("x")
                        .includeArchived(true)
                        .language(List.of("x"))
                        .page(1)
                        .perPage(1)
                        .projectId("x")
                        .regex(true)
                        .repositoryRef("x")
                        .build(),
                GitLabBlobSearchSelector::durationS));
        values.add(selector.boardList(
                "x",
                GitLabQueryBoardListFilterBuilder.builder()
                        .issueFilters(GitLabBoardIssueInputBuilder.builder().build())
                        .build(),
                GitLabBoardListSelector::collapsed));
        values.add(selector.ciApplicationSettings(GitLabCiApplicationSettingsSelector::keepLatestArtifact));
        values.add(selector.ciCatalogBundledResource("x", "x", GitLabCiCatalogBundledResourceSelector::description));
        values.add(selector.ciCatalogBundledResources(
                Paging.first(1),
                GitLabQueryCiCatalogBundledResourcesFilterBuilder.builder()
                        .search("x")
                        .sort(GitLabCiCatalogBundledResourceSort.NAME_ASC)
                        .build(),
                GitLabCiCatalogBundledResourceSelector::description));
        values.add(selector.ciCatalogResource(
                GitLabQueryCiCatalogResourceFilterBuilder.builder()
                        .id("x")
                        .fullPath("x")
                        .build(),
                GitLabCiCatalogResourceSelector::archived));
        values.add(selector.ciCatalogResources(
                Paging.first(1),
                GitLabQueryCiCatalogResourcesFilterBuilder.builder()
                        .scope(GitLabCiCatalogResourceScope.ALL)
                        .search("x")
                        .sort(GitLabCiCatalogResourceSort.NAME_ASC)
                        .verificationLevel(GitLabCiCatalogResourceVerificationLevel.GITLAB_MAINTAINED)
                        .excludeVerificationLevel(GitLabCiCatalogResourceVerificationLevel.GITLAB_MAINTAINED)
                        .topics(List.of("x"))
                        .minAccessLevel(GitLabAccessLevelEnum.NO_ACCESS)
                        .groupIds(List.of("x"))
                        .build(),
                GitLabCiCatalogResourceSelector::archived));
        values.add(selector.ciConfig(
                "x",
                "x",
                GitLabQueryCiConfigFilterBuilder.builder()
                        .sha("x")
                        .dryRun(true)
                        .skipVerifyProjectSha(true)
                        .build(),
                GitLabCiConfigSelector::errors));
        values.add(selector.ciDedicatedHostedRunnerFilters(GitLabCiDedicatedHostedRunnerFiltersSelector::years));
        values.add(selector.ciDedicatedHostedRunnerUsage(
                Paging.first(1),
                GitLabQueryCiDedicatedHostedRunnerUsageFilterBuilder.builder()
                        .billingMonth(LocalDate.of(2024, 5, 1))
                        .year(1)
                        .grouping(GitLabGroupingEnum.INSTANCE_AGGREGATE)
                        .runnerId("x")
                        .build(),
                GitLabCiDedicatedHostedRunnerUsageSelector::billingMonth));
        values.add(selector.ciMinutesProjectMonthlyUsage(
                Paging.first(1),
                GitLabQueryCiMinutesProjectMonthlyUsageFilterBuilder.builder()
                        .namespaceId("x")
                        .date(LocalDate.of(2024, 5, 1))
                        .build(),
                GitLabCiMinutesProjectMonthlyUsageSelector::minutes));
        values.add(selector.ciMinutesUsage(
                Paging.first(1),
                GitLabQueryCiMinutesUsageFilterBuilder.builder()
                        .namespaceId("x")
                        .date(LocalDate.of(2024, 5, 1))
                        .build(),
                GitLabCiMinutesNamespaceMonthlyUsageSelector::minutes));
        values.add(selector.ciPipelineStage("x", GitLabCiStageSelector::id));
        values.add(selector.ciQueueingHistory(
                GitLabQueryCiQueueingHistoryFilterBuilder.builder()
                        .fromTime(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .toTime(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .runnerType(GitLabCiRunnerType.INSTANCE_TYPE)
                        .build(),
                child -> child.timeSeries(GitLabQueueingHistoryTimeSeriesSelector::p50)));
        values.add(selector.ciVariables(
                Paging.first(1),
                GitLabQueryCiVariablesFilterBuilder.builder()
                        .sort(GitLabCiVariableSort.KEY_ASC)
                        .build(),
                GitLabCiInstanceVariableSelector::description));
        values.add(selector.cloudConnectorStatus(GitLabCloudConnectorStatusSelector::success));
        values.add(selector.complianceFrameworkTemplates(
                GitLabQueryComplianceFrameworkTemplatesFilterBuilder.builder()
                        .id("x")
                        .build(),
                GitLabComplianceFrameworkTemplateSelector::color));
        values.add(selector.complianceRequirementControls(
                child -> child.controlExpressions(GitLabControlExpressionSelector::id)));
        values.add(selector.containerRepository("x", GitLabContainerRepositoryDetailsSelector::createdAt));
        values.add(selector.currentLicense(GitLabCurrentLicenseSelector::activatedAt));
        values.add(selector.currentUser(GitLabCurrentUserSelector::active));
        values.add(selector.customDashboard("x", GitLabCustomDashboardSelector::config));
        values.add(selector.customDashboards(
                Paging.first(1),
                GitLabQueryCustomDashboardsFilterBuilder.builder()
                        .organizationId("x")
                        .namespaceId("x")
                        .createdById("x")
                        .search("x")
                        .scope(GitLabCustomDashboardScope.ALL)
                        .build(),
                GitLabCustomDashboardInterfaceSelector::config));
        values.add(selector.customField("x", GitLabCustomFieldSelector::active));
        values.add(selector.customSystemDashboard("x", GitLabCustomSystemDashboardSelector::config));
        values.add(selector.dependency("x", GitLabDependencySelector::hasDependencyPaths));
        values.add(
                selector.designManagement(child -> child.designAtVersion("x", GitLabDesignAtVersionSelector::event)));
        values.add(selector.devopsAdoptionEnabledNamespaces(
                Paging.first(1),
                GitLabQueryDevopsAdoptionEnabledNamespacesFilterBuilder.builder()
                        .displayNamespaceId("x")
                        .build(),
                GitLabDevopsAdoptionEnabledNamespaceSelector::id));
        values.add(selector.duoChatUnavailableReason(GitLabQueryDuoChatUnavailableReasonFilterBuilder.builder()
                .projectId("x")
                .groupId("x")
                .build()));
        values.add(selector.duoDefaultNamespaceCandidates(Paging.first(1), GitLabNamespaceSelector::achievementsPath));
        values.add(selector.duoSettings(GitLabDuoSettingsSelector::aiGatewayTimeoutSeconds));
        values.add(selector.duoWorkflowBranches("x", "x", GitLabDuoWorkflowBranchSelector::forkThreadTs));
        values.add(selector.duoWorkflowEvents("x", Paging.first(1), GitLabDuoWorkflowEventSelector::checkpointNs));
        values.add(selector.duoWorkflowRecentSessionProjects(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.duoWorkflowWorkflows(
                Paging.first(1),
                GitLabQueryDuoWorkflowWorkflowsFilterBuilder.builder()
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
        values.add(selector.echo("x"));
        values.add(selector.epicBoardList(
                "x",
                GitLabQueryEpicBoardListFilterBuilder.builder()
                        .epicFilters(GitLabEpicFiltersBuilder.builder().build())
                        .build(),
                GitLabEpicListSelector::collapsed));
        values.add(selector.featureFlagEnabled("x"));
        values.add(selector.frecentGroups(
                GitLabQueryFrecentGroupsFilterBuilder.builder()
                        .scopeToOrganization(true)
                        .build(),
                GitLabGroupSelector::achievementsPath));
        values.add(selector.frecentProjects(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.functionalVerificationStatus(
                GitLabFunctionalVerificationCheckType.AGENTIC_CHAT,
                GitLabFunctionalVerificationStatusSelector::message));
        values.add(selector.geoNode(
                GitLabQueryGeoNodeFilterBuilder.builder().name("x").build(),
                GitLabGeoNodeSelector::checksumMismatchReportThreshold));
        values.add(selector.gitlabCreditsAvailable(GitLabQueryGitlabCreditsAvailableFilterBuilder.builder()
                .namespaceId("x")
                .build()));
        values.add(
                selector.gitlabCreditsUnavailableReason(GitLabQueryGitlabCreditsUnavailableReasonFilterBuilder.builder()
                        .namespaceId("x")
                        .build()));
        values.add(selector.gitlabIntelligenceConfig(GitLabIntelligenceConfigSelector::dataSourceClickhouse));
        values.add(selector.gitpodEnabled());
        values.add(selector.googleCloudArtifactRegistryRepositoryArtifact(
                "x",
                "x",
                "x",
                "x",
                "x",
                child -> child.on(
                        GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelector.class,
                        GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelector::artifactRegistryImageUrl)));
        values.add(selector.group("x", GitLabGroupSelector::achievementsPath));
        values.add(selector.groupSecret("x", "x", GitLabGroupSecretSelector::createdAt));
        values.add(selector.groupSecrets("x", Paging.first(1), GitLabGroupSecretSelector::createdAt));
        values.add(selector.groupSecretsCount("x"));
        values.add(selector.groupSecretsManager("x", GitLabGroupSecretsManagerSelector::readOnly));
        values.add(selector.groupSecretsNeedingRotation("x", Paging.first(1), GitLabGroupSecretSelector::createdAt));
        values.add(
                selector.groupSecretsPermissions("x", Paging.first(1), GitLabGroupSecretsPermissionSelector::actions));
        values.add(selector.groups(
                Paging.first(1),
                GitLabQueryGroupsFilterBuilder.builder()
                        .ids(List.of("x"))
                        .not(GitLabBaseGroupsResolverNegatedParamsBuilder.builder()
                                .build())
                        .topLevelOnly(true)
                        .ownedOnly(true)
                        .search("x")
                        .sort("x")
                        .parentPath("x")
                        .includeSubgroups(true)
                        .visibilityLevel(GitLabVisibilityLevelsEnum.PRIVATE)
                        .allAvailable(true)
                        .markedForDeletionOn(LocalDate.of(2024, 5, 1))
                        .active(true)
                        .aimedForDeletion(true)
                        .withKnowledgeGraphEnabled(true)
                        .withDuoAgentPlatformEnabled(true)
                        .build(),
                GitLabGroupSelector::achievementsPath));
        values.add(selector.instanceExternalAuditEventDestinations(
                Paging.first(1), GitLabInstanceExternalAuditEventDestinationSelector::active));
        values.add(selector.instanceGoogleCloudLoggingConfigurations(
                Paging.first(1), GitLabInstanceGoogleCloudLoggingConfigurationTypeSelector::active));
        values.add(selector.instanceSecretsManagerEnrollment(GitLabSecretsManagerInstanceEnrollmentSelector::beta));
        values.add(selector.instanceSecurityDashboard(
                child -> child.clusterAgents(Paging.first(1), GitLabClusterAgentSelector::createdAt)));
        values.add(selector.integrationExclusions(
                GitLabIntegrationType.BEYOND_IDENTITY,
                Paging.first(1),
                child -> child.group(GitLabGroupSelector::achievementsPath)));
        values.add(selector.issue("x", GitLabIssueSelector::blocked));
        values.add(selector.issues(
                Paging.first(1),
                GitLabQueryIssuesFilterBuilder.builder()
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
                        .includeArchived(true)
                        .state(GitLabIssuableState.OPENED)
                        .build(),
                GitLabIssueSelector::blocked));
        values.add(selector.iteration("x", GitLabIterationSelector::createdAt));
        values.add(selector.jobs(
                Paging.first(1),
                GitLabQueryJobsFilterBuilder.builder()
                        .statuses(List.of(GitLabCiJobStatus.CREATED))
                        .runnerTypes(List.of(GitLabCiRunnerType.INSTANCE_TYPE))
                        .compatibleRunnerId("x")
                        .failureReason(GitLabCiJobFailureReason.UNKNOWN_FAILURE)
                        .build(),
                GitLabCiJobInterfaceSelector::active));
        values.add(selector.ldapAdminRoleLinks(Paging.first(1), GitLabLdapAdminRoleLinkSelector::cn));
        values.add(selector.licenseHistoryEntries(Paging.first(1), GitLabLicenseHistoryEntrySelector::activatedAt));
        values.add(selector.memberRole(
                GitLabQueryMemberRoleFilterBuilder.builder()
                        .assignable(true)
                        .id("x")
                        .ids(List.of("x"))
                        .orderBy(GitLabMemberRolesOrderBy.NAME)
                        .sort(GitLabSortDirectionEnum.ASC)
                        .build(),
                GitLabMemberRoleSelector::createdAt));
        values.add(selector.memberRolePermissions(
                Paging.first(1), GitLabCustomizableStandardPermissionSelector::availableFor));
        values.add(selector.memberRoles(
                Paging.first(1),
                GitLabQueryMemberRolesFilterBuilder.builder()
                        .assignable(true)
                        .id("x")
                        .ids(List.of("x"))
                        .orderBy(GitLabMemberRolesOrderBy.NAME)
                        .sort(GitLabSortDirectionEnum.ASC)
                        .build(),
                GitLabMemberRoleSelector::createdAt));
        values.add(selector.mergeRequest("x", GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.mergeRequests(
                Paging.first(1),
                GitLabQueryMergeRequestsFilterBuilder.builder()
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
                        .assigneeUsername("x")
                        .assigneeUsernames(List.of("x"))
                        .assigneeWildcardId(GitLabAssigneeWildcardId.NONE)
                        .authorUsername("x")
                        .reviewerUsername("x")
                        .reviewerWildcardId(GitLabReviewerWildcardId.NONE)
                        .includeArchived(true)
                        .build(),
                GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.metadata(GitLabMetadataSelector::enterprise));
        values.add(selector.milestone("x", GitLabMilestoneSelector::createdAt));
        values.add(selector.mlCandidate("x", GitLabMlCandidateSelector::createdAt));
        values.add(selector.mlExperiment("x", GitLabMlExperimentSelector::candidateCount));
        values.add(selector.mlModel("x", GitLabMlModelSelector::candidateCount));
        values.add(selector.namespace("x", GitLabNamespaceSelector::achievementsPath));
        values.add(selector.namespaceSecretsManagerEnrollment("x", GitLabSecretsManagerEnrollmentSelector::beta));
        values.add(selector.namespaceSecurityProjects(
                "x",
                Paging.first(1),
                GitLabQueryNamespaceSecurityProjectsFilterBuilder.builder()
                        .search("x")
                        .vulnerabilityCountFilters(List.of(GitLabVulnerabilityCountFilterInputBuilder.builder()
                                .severity(GitLabVulnerabilitySeverity.INFO)
                                .count(1)
                                .operator(GitLabComparisonOperator.LESS_THAN_OR_EQUAL_TO)
                                .build()))
                        .securityAnalyzerFilters(List.of(GitLabAnalyzerFilterInputBuilder.builder()
                                .analyzerType(GitLabAnalyzerTypeEnum.SAST)
                                .status(GitLabAnalyzerStatusEnum.SUCCESS)
                                .build()))
                        .attributeFilters(List.of(GitLabAttributeFilterInputBuilder.builder()
                                .operator(GitLabAttributeFilterOperator.IS_ONE_OF)
                                .attributes(List.of("x"))
                                .build()))
                        .hasScanners(true)
                        .hasFailedOrWarning(true)
                        .hasStale(true)
                        .includeSubgroups(true)
                        .sortBy(GitLabSortableAnalyzerType.SAST)
                        .triggerType(GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE)
                        .hasTriageCoverage(true)
                        .securityScanProfileId("x")
                        .build(),
                GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.note("x", GitLabNoteSelector::agentSessionAction));
        values.add(selector.openbaoHealth());
        values.add(selector.orbit(child -> child.access(GitLabOrbitAccessSelector::reason)));
        values.add(selector.organization(
                GitLabQueryOrganizationFilterBuilder.builder().id("x").build(), GitLabOrganizationSelector::avatarUrl));
        values.add(selector.organizations(
                Paging.first(1),
                GitLabQueryOrganizationsFilterBuilder.builder()
                        .search("x")
                        .excludeDefault(true)
                        .state(GitLabOrganizationState.UNCONFIRMED)
                        .build(),
                GitLabOrganizationSelector::avatarUrl));
        values.add(selector.packageValue("x", GitLabPackageDetailsTypeSelector::composerConfigRepositoryUrl));
        values.add(selector.packageMetadataAdvisories(
                List.of("x"),
                Paging.first(1),
                GitLabQueryPackageMetadataAdvisoriesFilterBuilder.builder()
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .updatedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                GitLabPackageMetadataAdvisorySelector::advisoryXid));
        values.add(selector.packageMetadataAdvisory(
                GitLabQueryPackageMetadataAdvisoryFilterBuilder.builder()
                        .id("x")
                        .identifier("x")
                        .build(),
                GitLabPackageMetadataAdvisorySelector::advisoryXid));
        values.add(selector.packageMetadataAdvisorySyncStatus(
                GitLabPackageMetadataAdvisorySyncStatusSelector::syncedRecently));
        values.add(
                selector.pipelineExecutionSchedulePolicyTestRun("x", GitLabPolicyScheduleTestRunSelector::completed));
        values.add(selector.project("x", GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.projectComplianceViolation("x", GitLabProjectComplianceViolationSelector::aiAuditEventId));
        values.add(selector.projectSecret("x", "x", GitLabProjectSecretSelector::branch));
        values.add(selector.projectSecrets("x", Paging.first(1), GitLabProjectSecretSelector::branch));
        values.add(selector.projectSecretsCount("x"));
        values.add(selector.projectSecretsManager("x", GitLabProjectSecretsManagerSelector::readOnly));
        values.add(selector.projectSecretsNeedingRotation("x", Paging.first(1), GitLabProjectSecretSelector::branch));
        values.add(selector.projectSecretsPermissions(
                "x", Paging.first(1), GitLabProjectSecretsPermissionSelector::actions));
        values.add(selector.projects(
                Paging.first(1),
                GitLabQueryProjectsFilterBuilder.builder()
                        .membership(true)
                        .search("x")
                        .searchNamespaces(true)
                        .topics(List.of("x"))
                        .personal(true)
                        .sort("x")
                        .namespacePath("x")
                        .ids(List.of("x"))
                        .fullPaths(List.of("x"))
                        .withIssuesEnabled(true)
                        .withMergeRequestsEnabled(true)
                        .archived(GitLabProjectArchived.ONLY)
                        .minAccessLevel(GitLabAccessLevelEnum.NO_ACCESS)
                        .programmingLanguageName("x")
                        .trending(true)
                        .aimedForDeletion(true)
                        .notAimedForDeletion(true)
                        .markedForDeletionOn(LocalDate.of(2024, 5, 1))
                        .active(true)
                        .visibilityLevel(GitLabVisibilityLevelsEnum.PRIVATE)
                        .lastRepositoryCheckFailed(true)
                        .includeHidden(true)
                        .duoLicensedFeature(GitLabDuoLicensedFeature.AGENTIC_CHAT)
                        .build(),
                GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.queryComplexity(GitLabQueryComplexitySelector::limit));
        values.add(selector.restrictedVisibilityLevels());
        values.add(selector.runner("x", GitLabCiRunnerSelector::accessLevel));
        values.add(selector.runnerPlatforms(Paging.first(1), GitLabRunnerPlatformSelector::humanReadableName));
        values.add(selector.runnerSetup(
                "x",
                "x",
                GitLabQueryRunnerSetupFilterBuilder.builder()
                        .projectId("x")
                        .groupId("x")
                        .build(),
                GitLabRunnerSetupSelector::installInstructions));
        values.add(selector.runnerUsage(
                GitLabQueryRunnerUsageFilterBuilder.builder()
                        .runnerType(GitLabCiRunnerType.INSTANCE_TYPE)
                        .fullPath("x")
                        .fromDate(LocalDate.of(2024, 5, 1))
                        .toDate(LocalDate.of(2024, 5, 1))
                        .runnersLimit(1)
                        .build(),
                GitLabCiRunnerUsageSelector::ciBuildCount));
        values.add(selector.runnerUsageByProject(
                GitLabQueryRunnerUsageByProjectFilterBuilder.builder()
                        .runnerType(GitLabCiRunnerType.INSTANCE_TYPE)
                        .fullPath("x")
                        .fromDate(LocalDate.of(2024, 5, 1))
                        .toDate(LocalDate.of(2024, 5, 1))
                        .projectsLimit(1)
                        .build(),
                GitLabCiRunnerUsageByProjectSelector::ciBuildCount));
        values.add(selector.runners(
                Paging.first(1),
                GitLabQueryRunnersFilterBuilder.builder()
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
                        .build(),
                GitLabCiRunnerSelector::accessLevel));
        values.add(
                selector.secretsManagerInstanceEntitlement(GitLabSecretsManagerEntitlementSelector::betaProgramEnded));
        values.add(selector.securityConfiguration("x", GitLabSecurityConfigurationSelector::autoDevopsEnabled));
        values.add(selector.securityScanProfile("x", GitLabScanProfileTypeSelector::configuration));
        values.add(selector.securityScanProfileVariables(
                GitLabSecurityScanProfileType.SAST, GitLabSecurityScanProfileVariableSelector::ciKeyword));
        values.add(selector.selfManagedAddOnEligibleUsers(
                GitLabSubscriptionsAddOnType.DUO_CORE,
                List.of("x"),
                Paging.first(1),
                GitLabQuerySelfManagedAddOnEligibleUsersFilterBuilder.builder()
                        .search("x")
                        .sort(GitLabSubscriptionsUserSort.ID_ASC)
                        .filterByAssignedSeat("x")
                        .build(),
                GitLabAddOnUserSelector::active));
        values.add(selector.selfManagedUsersQueuedForRolePromotion(
                Paging.first(1), child -> child.newAccessLevel(GitLabAccessLevelSelector::humanAccess)));
        values.add(selector.snippets(
                Paging.first(1),
                GitLabQuerySnippetsFilterBuilder.builder()
                        .ids(List.of("x"))
                        .visibility(GitLabVisibilityScopesEnum.PRIVATE)
                        .authorId("x")
                        .projectId("x")
                        .type(GitLabTypeEnum.PERSONAL)
                        .explore(true)
                        .build(),
                GitLabSnippetSelector::createdAt));
        values.add(selector.spdxLicenses(GitLabSpdxLicenseSelector::name));
        values.add(selector.standardRole(
                GitLabQueryStandardRoleFilterBuilder.builder()
                        .accessLevel(List.of(GitLabMemberAccessLevel.GUEST))
                        .build(),
                GitLabStandardRoleSelector::accessLevel));
        values.add(selector.standardRoles(
                Paging.first(1),
                GitLabQueryStandardRolesFilterBuilder.builder()
                        .accessLevel(List.of(GitLabMemberAccessLevel.GUEST))
                        .build(),
                GitLabStandardRoleSelector::accessLevel));
        values.add(selector.subscriptionFutureEntries(Paging.first(1), GitLabSubscriptionFutureEntrySelector::company));
        values.add(selector.subscriptionUsage(
                GitLabQuerySubscriptionUsageFilterBuilder.builder()
                        .namespacePath("x")
                        .organizationId("x")
                        .startDate(LocalDate.of(2024, 5, 1))
                        .endDate(LocalDate.of(2024, 5, 1))
                        .flowTypes(List.of("x"))
                        .build(),
                GitLabSubscriptionUsageSelector::creditsUsed));
        values.add(selector.syntheticNote("x", "x", GitLabNoteSelector::agentSessionAction));
        values.add(selector.timelogs(
                Paging.first(1),
                GitLabQueryTimelogsFilterBuilder.builder()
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
        values.add(selector.todo("x", GitLabTodoSelector::action));
        values.add(selector.topics(
                Paging.first(1),
                GitLabQueryTopicsFilterBuilder.builder()
                        .search("x")
                        .organizationId("x")
                        .build(),
                GitLabTopicSelector::avatarUrl));
        values.add(selector.trialUsage(
                GitLabQueryTrialUsageFilterBuilder.builder()
                        .namespacePath("x")
                        .organizationId("x")
                        .build(),
                child -> child.activeTrial(GitLabActiveTrialSelector::endDate)));
        values.add(selector.usageTrendsMeasurements(
                GitLabMeasurementIdentifier.PROJECTS,
                Paging.first(1),
                GitLabQueryUsageTrendsMeasurementsFilterBuilder.builder()
                        .recordedAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .recordedBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                GitLabUsageTrendsMeasurementSelector::count));
        values.add(selector.user(
                GitLabQueryUserFilterBuilder.builder().id("x").username("x").build(), GitLabUserCoreSelector::active));
        values.add(selector.users(
                Paging.first(1),
                GitLabQueryUsersFilterBuilder.builder()
                        .ids(List.of("x"))
                        .usernames(List.of("x"))
                        .sort(GitLabSort.UPDATED_DESC)
                        .search("x")
                        .admins(true)
                        .active(true)
                        .humans(true)
                        .groupId("x")
                        .userTypes(List.of(GitLabUserType.HUMAN))
                        .build(),
                GitLabUserCoreSelector::active));
        values.add(
                selector.virtualRegistriesContainerRegistry("x", GitLabContainerRegistryDetailsSelector::description));
        values.add(selector.virtualRegistriesContainerUpstream(
                "x", GitLabContainerUpstreamDetailsSelector::cacheValidityHours));
        values.add(
                selector.virtualRegistriesPackagesMavenRegistry("x", GitLabMavenRegistryDetailsSelector::description));
        values.add(selector.virtualRegistriesPackagesMavenUpstream(
                "x", GitLabMavenUpstreamDetailsSelector::cacheValidityHours));
        values.add(selector.vulnerabilities(
                Paging.first(1),
                GitLabQueryVulnerabilitiesFilterBuilder.builder()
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
        values.add(selector.vulnerability("x", GitLabVulnerabilitySelector::aiExplanationAvailable));
        values.add(selector.wikiPage(
                GitLabQueryWikiPageFilterBuilder.builder()
                        .slug("x")
                        .projectId("x")
                        .namespaceId("x")
                        .build(),
                GitLabWikiPageSelector::content));
        values.add(selector.workItem("x", GitLabWorkItemSelector::archived));
        values.add(selector.workItemAllowedStatuses(
                Paging.first(1),
                GitLabQueryWorkItemAllowedStatusesFilterBuilder.builder()
                        .name("x")
                        .build(),
                GitLabWorkItemStatusSelector::category));
        values.add(selector.workItemDescriptionTemplateContent(
                GitLabWorkItemDescriptionTemplateContentInputBuilder.builder()
                        .name("x")
                        .projectId(BigInteger.ONE)
                        .build(),
                GitLabWorkItemDescriptionTemplateSelector::category));
        values.add(selector.workItemTypeIconDefinitions(GitLabWorkItemTypeIconDefinitionSelector::label));
        values.add(selector.workItemsByReference(
                List.of("x"),
                Paging.first(1),
                GitLabQueryWorkItemsByReferenceFilterBuilder.builder()
                        .contextNamespacePath("x")
                        .build(),
                GitLabWorkItemSelector::archived));
        values.add(selector.workforceHierarchies(Paging.first(1), GitLabWorkforceHierarchySelector::id));
        values.add(selector.workspace("x", GitLabWorkspaceSelector::actualState));
        values.add(selector.workspaces(
                Paging.first(1),
                GitLabQueryWorkspacesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .projectIds(List.of("x"))
                        .actualStates(List.of("x"))
                        .userIds(List.of("x"))
                        .agentIds(List.of("x"))
                        .includeActualStates(List.of("x"))
                        .build(),
                GitLabWorkspaceSelector::actualState));
        return values;
    }

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithoutArguments(final GitLabQuerySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.addOnPurchases(GitLabAddOnPurchaseSelector::assignedQuantity));
        values.add(selector.adminDuoAvailabilityNamespaces(
                Paging.first(1), GitLabAdminDuoAvailabilityNamespaceSelector::adminLocked));
        values.add(selector.adminGroups(Paging.first(1), GitLabGroupInterfaceSelector::avatarUrl));
        values.add(selector.adminMemberRole(GitLabAdminMemberRoleSelector::createdAt));
        values.add(selector.adminMemberRoles(Paging.first(1), GitLabAdminMemberRoleSelector::createdAt));
        values.add(selector.adminProjects(Paging.first(1), GitLabProjectInterfaceSelector::avatarUrl));
        values.add(
                selector.aiCatalogConfiguredItems(Paging.first(1), GitLabAiCatalogItemConsumerSelector::consumerKind));
        values.add(selector.aiCatalogCustomAndFoundationalItems(
                Paging.first(1),
                child -> child.on(GitLabAiCatalogAgentSelector.class, GitLabAiCatalogAgentSelector::createdAt)));
        values.add(selector.aiCatalogItem("x", GitLabAiCatalogItemSelector::createdAt));
        values.add(selector.aiCatalogItemVersions(Paging.first(1), GitLabAiCatalogItemVersionSelector::createdAt));
        values.add(selector.aiCatalogItems(Paging.first(1), GitLabAiCatalogItemSelector::createdAt));
        values.add(selector.aiChatAvailableModels(
                child -> child.defaultModel(GitLabAiModelSelectionOfferedModelSelector::costIndicator)));
        values.add(selector.aiChatContextPresets(GitLabContextPresetSelector::aiResourceData));
        values.add(selector.aiChatIncludedProjects(Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(
                selector.aiConversationThreads(Paging.first(1), GitLabAiConversationsThreadSelector::conversationType));
        values.add(selector.aiDomainSettings(GitLabAiDomainSettingType.ALLOWED, Paging.first(1)));
        values.add(selector.aiFeatureSettings(Paging.first(1), GitLabAiFeatureSettingSelector::compatibleLlms));
        values.add(selector.aiFlowsMetadata(child -> child.capabilities(GitLabAiFlowCapabilitySelector::metadata)));
        values.add(
                selector.aiFoundationalChatAgents(Paging.first(1), GitLabAiFoundationalChatAgentSelector::avatarUrl));
        values.add(selector.aiMessages(Paging.first(1), GitLabAiMessageSelector::chunkId));
        values.add(selector.aiModelBoundary(GitLabAiModelBoundarySelector::policyVersion));
        values.add(selector.aiSelfHostedModels(Paging.first(1), GitLabAiSelfHostedModelSelector::apiToken));
        values.add(selector.aiToolRules("x", Paging.first(1), GitLabAiToolRuleSelector::actionType));
        values.add(selector.artifactCentralRoleAssignments(
                Paging.first(1), GitLabArtifactCentralRoleAssignmentSelector::createdAt));
        values.add(selector.artifactCentralRoleGroupImportPreview(
                "x", List.of("x"), GitLabArtifactCentralRoleGroupImportPreviewSelector::assignmentCount));
        values.add(selector.artifactRegistryRoleAssignments(
                Paging.first(1), GitLabArtifactCentralRoleAssignmentSelector::createdAt));
        values.add(selector.blobSearch("x", GitLabBlobSearchSelector::durationS));
        values.add(selector.boardList("x", GitLabBoardListSelector::collapsed));
        values.add(selector.ciCatalogBundledResources(
                Paging.first(1), GitLabCiCatalogBundledResourceSelector::description));
        values.add(selector.ciCatalogResource(GitLabCiCatalogResourceSelector::archived));
        values.add(selector.ciCatalogResources(Paging.first(1), GitLabCiCatalogResourceSelector::archived));
        values.add(selector.ciConfig("x", "x", GitLabCiConfigSelector::errors));
        values.add(selector.ciDedicatedHostedRunnerUsage(
                Paging.first(1), GitLabCiDedicatedHostedRunnerUsageSelector::billingMonth));
        values.add(selector.ciMinutesProjectMonthlyUsage(
                Paging.first(1), GitLabCiMinutesProjectMonthlyUsageSelector::minutes));
        values.add(selector.ciMinutesUsage(Paging.first(1), GitLabCiMinutesNamespaceMonthlyUsageSelector::minutes));
        values.add(selector.ciQueueingHistory(child -> child.timeSeries(GitLabQueueingHistoryTimeSeriesSelector::p50)));
        values.add(selector.ciVariables(Paging.first(1), GitLabCiInstanceVariableSelector::description));
        values.add(selector.complianceFrameworkTemplates(GitLabComplianceFrameworkTemplateSelector::color));
        values.add(selector.customDashboards(Paging.first(1), GitLabCustomDashboardInterfaceSelector::config));
        values.add(selector.devopsAdoptionEnabledNamespaces(
                Paging.first(1), GitLabDevopsAdoptionEnabledNamespaceSelector::id));
        values.add(selector.duoChatUnavailableReason());
        values.add(selector.duoWorkflowWorkflows(Paging.first(1), GitLabDuoWorkflowSelector::agentName));
        values.add(selector.epicBoardList("x", GitLabEpicListSelector::collapsed));
        values.add(selector.frecentGroups(GitLabGroupSelector::achievementsPath));
        values.add(selector.geoNode(GitLabGeoNodeSelector::checksumMismatchReportThreshold));
        values.add(selector.gitlabCreditsAvailable());
        values.add(selector.gitlabCreditsUnavailableReason());
        values.add(selector.groups(Paging.first(1), GitLabGroupSelector::achievementsPath));
        values.add(selector.issues(Paging.first(1), GitLabIssueSelector::blocked));
        values.add(selector.jobs(Paging.first(1), GitLabCiJobInterfaceSelector::active));
        values.add(selector.memberRole(GitLabMemberRoleSelector::createdAt));
        values.add(selector.memberRoles(Paging.first(1), GitLabMemberRoleSelector::createdAt));
        values.add(selector.mergeRequests(Paging.first(1), GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.namespaceSecurityProjects(
                "x", Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.organization(GitLabOrganizationSelector::avatarUrl));
        values.add(selector.organizations(Paging.first(1), GitLabOrganizationSelector::avatarUrl));
        values.add(selector.packageMetadataAdvisories(
                List.of("x"), Paging.first(1), GitLabPackageMetadataAdvisorySelector::advisoryXid));
        values.add(selector.packageMetadataAdvisory(GitLabPackageMetadataAdvisorySelector::advisoryXid));
        values.add(selector.projects(Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.runnerSetup("x", "x", GitLabRunnerSetupSelector::installInstructions));
        values.add(selector.runnerUsage(GitLabCiRunnerUsageSelector::ciBuildCount));
        values.add(selector.runnerUsageByProject(GitLabCiRunnerUsageByProjectSelector::ciBuildCount));
        values.add(selector.runners(Paging.first(1), GitLabCiRunnerSelector::accessLevel));
        values.add(selector.selfManagedAddOnEligibleUsers(
                GitLabSubscriptionsAddOnType.DUO_CORE, List.of("x"), Paging.first(1), GitLabAddOnUserSelector::active));
        values.add(selector.snippets(Paging.first(1), GitLabSnippetSelector::createdAt));
        values.add(selector.standardRole(GitLabStandardRoleSelector::accessLevel));
        values.add(selector.standardRoles(Paging.first(1), GitLabStandardRoleSelector::accessLevel));
        values.add(selector.subscriptionUsage(GitLabSubscriptionUsageSelector::creditsUsed));
        values.add(selector.timelogs(Paging.first(1), GitLabTimelogSelector::id));
        values.add(selector.topics(Paging.first(1), GitLabTopicSelector::avatarUrl));
        values.add(selector.trialUsage(child -> child.activeTrial(GitLabActiveTrialSelector::endDate)));
        values.add(selector.usageTrendsMeasurements(
                GitLabMeasurementIdentifier.PROJECTS, Paging.first(1), GitLabUsageTrendsMeasurementSelector::count));
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.users(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.vulnerabilities(Paging.first(1), GitLabVulnerabilitySelector::aiExplanationAvailable));
        values.add(selector.wikiPage(GitLabWikiPageSelector::content));
        values.add(selector.workItemAllowedStatuses(Paging.first(1), GitLabWorkItemStatusSelector::category));
        values.add(selector.workItemsByReference(List.of("x"), Paging.first(1), GitLabWorkItemSelector::archived));
        values.add(selector.workspaces(Paging.first(1), GitLabWorkspaceSelector::actualState));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabQuerySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabQuerySelectorImpl::new, GitLabQuerySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        List.of("x"),
                        List.of(1),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(GitLabAiCatalogItemConsumerKind.DIRECT), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabAiCatalogItemConsumerKind.DIRECT,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        GitLabAiCatalogMcpServerAuthType.OAUTH,
                        new Connection<>(List.of(GitLabAiCatalogMcpServerAuthType.OAUTH), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(
                                List.of(GitLabAiConversationsThreadsConversationType.DUO_CHAT_LEGACY), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(List.of("x")), false, null),
                        List.of(GitLabJson.of(TEXT)),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(1), false, null),
                        1,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        List.of("x"),
                        new Connection<>(List.of(GitLabAiToolActionType.READ), false, null),
                        new Connection<>(List.of(GitLabAiUsageEventType.CODE_SUGGESTIONS_REQUESTED), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        1.5,
                        true,
                        true,
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        List.of("x"),
                        List.of(1),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(1), false, null),
                        "x",
                        List.of(1.5),
                        new Connection<>(List.of("x"), false, null),
                        true,
                        List.of("x"),
                        List.of("x"),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        LocalDate.of(2024, 5, 1),
                        true,
                        GitLabJson.of(TEXT),
                        new Connection<>(List.of(GitLabJson.of(TEXT)), false, null),
                        true,
                        GitLabJson.of(TEXT),
                        true,
                        GitLabDesignVersionEvent.NONE,
                        new Connection<>(List.of("x"), false, null),
                        GitLabAiDuoChatUnavailableReason.NONE,
                        new Connection<>(List.of("x"), false, null),
                        1,
                        List.of("x"),
                        new Connection<>(List.of("x"), false, null),
                        List.of(1.5),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        true,
                        true,
                        List.of("x"),
                        List.of(1.5),
                        "x",
                        1,
                        true,
                        GitLabAiCreditsDenialReason.USAGE_BILLING_FORBIDDEN,
                        true,
                        true,
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(List.of(GitLabSecretsManagementAction.READ)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(LocalDate.of(2024, 5, 1)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(List.of("x")), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        1,
                        "x",
                        true,
                        new Connection<>(List.of(1.5), false, null),
                        GitLabDuoWorkflowAgentSessionAction.STARTED,
                        true,
                        GitLabOrbitAccessReason.FREE_PLAN,
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        true,
                        true,
                        1.5,
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        1,
                        true,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(List.of(GitLabSecretsManagementAction.READ)), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        1,
                        List.of(GitLabVisibilityLevelsEnum.PRIVATE),
                        GitLabCiRunnerAccessLevel.NOT_PROTECTED,
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        List.of(BigInteger.ONE),
                        List.of(BigInteger.ONE),
                        new Connection<>(List.of(GitLabCiRunnerAccessLevel.NOT_PROTECTED), false, null),
                        true,
                        true,
                        GitLabJson.of(TEXT),
                        List.of("x"),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        List.of("x"),
                        1,
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of("x"), false, null),
                        1.5,
                        GitLabDuoWorkflowAgentSessionAction.STARTED,
                        new Connection<>(List.of("x"), false, null),
                        GitLabTodoActionEnum.ASSIGNED,
                        new Connection<>(List.of("x"), false, null),
                        LocalDate.of(2024, 5, 1),
                        new Connection<>(List.of(1), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        "x",
                        1,
                        "x",
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(1), false, null),
                        true,
                        "x",
                        true,
                        new Connection<>(List.of(GitLabWorkItemStatusCategoryEnum.TRIAGE), false, null),
                        "x",
                        List.of("x"),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabQuerySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabQuerySelectorImpl::new, GitLabQuerySelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(1),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(GitLabAiCatalogItemConsumerKind.DIRECT), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(
                                List.of(GitLabAiConversationsThreadsConversationType.DUO_CHAT_LEGACY), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(List.of("x")), false, null),
                        List.of(GitLabJson.of(TEXT)),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(1), false, null),
                        1,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(GitLabAiToolActionType.READ), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1.5,
                        true,
                        new Connection<>(List.of("x"), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        List.of("x"),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(1), false, null),
                        List.of(1.5),
                        new Connection<>(List.of("x"), false, null),
                        List.of("x"),
                        new Connection<>(List.of(GitLabJson.of(TEXT)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        GitLabAiDuoChatUnavailableReason.NONE,
                        new Connection<>(List.of("x"), false, null),
                        true,
                        List.of("x"),
                        1,
                        true,
                        GitLabAiCreditsDenialReason.USAGE_BILLING_FORBIDDEN,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of(1.5), false, null),
                        "x",
                        List.of(BigInteger.ONE),
                        List.of(BigInteger.ONE),
                        new Connection<>(List.of(GitLabCiRunnerAccessLevel.NOT_PROTECTED), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        new Connection<>(List.of(1), false, null),
                        1.5,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        LocalDate.of(2024, 5, 1),
                        new Connection<>(List.of(1), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        new Connection<>(List.of(GitLabWorkItemStatusCategoryEnum.TRIAGE), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null));
    }
}
