package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAbuseReportUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenGranularScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenLegacyScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAchievementUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogAgentVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogCustomAndFoundationalItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogFlowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogFlowVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogSkillSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogSkillVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogSoftwareFactorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogSoftwareFactoryVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogThirdPartyFlowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogThirdPartyFlowVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFoundationalChatAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementHttpIntegrationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementIntegrationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementMetricImageUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPrometheusIntegrationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAppearanceUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalPolicyAttributesTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianPackageDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianPackageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralGoPackageDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralGoPackageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralMavenPackageDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralMavenPackageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralMavenVersionFileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralNpmPackageDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralNpmPackageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralNpmVersionFileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralPackageDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralPackageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmPackageDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmPackageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralVersionFileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAutoRemediationConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAutocompletedUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBaseServiceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBooleanExpressionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBulkImportExportUploadUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBusinessLogicConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiBuildNeedSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiDeletedNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobMinimalAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenAccessibleGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenAccessibleProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenScopeTargetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerCloudProvisioningSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerGkeProvisioningSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerGoogleCloudProvisioningSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiSecureFileRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSignatureSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComposerMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabConanFileMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabConanMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCountableVulnerabilitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomDashboardInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomDashboardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomSystemDashboardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallPolicyAttributesTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyLinkMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyListExportPartUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyListExportUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxyBlobRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxyManifestRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyScanningConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignManagementActionUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignManagementRepositoryRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsSessionFileRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEventTargetTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExpressionValueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryArtifactDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryArtifactSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryDockerImageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGpgSignatureSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupMinimalAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupNamespaceLinksSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupNamespaceMarkdownPathsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupNamespaceMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupWikiRepositoryRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHelmFileMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportExportUploadUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIntegerExpressionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableMetricImageUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJiraServiceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJobArtifactRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJobNeedUnionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabKeySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLfsObjectRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMarkdownPathsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenLocalUpstreamSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenTargetUpstreamSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestAssigneeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestAuthorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestDiffRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestParticipantSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestReviewerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMutationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceUnionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacesLinkPathsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteableTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNugetDependencyLinkMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNugetMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationDetailUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageFileMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageFileRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesDebianProjectComponentFileRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesHelmMetadataCacheRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesNugetSymbolRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPagesDeploymentRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPendingGroupMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPendingMemberInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPendingProjectMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPersonalAccessTokenScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPersonalSnippetUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineArtifactRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionPolicyAttributesTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionScheduledPolicyAttributesTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineMinimalAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyAttributesUnionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceViolationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectImportExportRelationExportUploadUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectMinimalAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectNamespaceLinksSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectNamespaceMarkdownPathsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectNamespaceMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectRepositoryRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectTopicUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectWikiRepositoryRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPypiMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuerySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRecentlyViewedItemUnionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRegistrableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastFalsePositiveConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastVulnerabilityResolutionConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanExecutionPolicyAttributesTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretDetectionConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretDetectionFalsePositiveConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabServiceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSnippetRepositoryRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSnippetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSshSignatureSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabStringExpressionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageEventLocationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateVersionRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserNamespaceLinksSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserNamespaceMarkdownPathsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserNamespaceMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserPermissionExportUploadUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityArchiveExportUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailBaseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailBooleanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailCodeFlowsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailCodeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailDiffSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailFileLocationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailIntSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailListSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailMarkdownSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailModuleLocationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailNamedListSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailTableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailTextSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailUrlSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityEnrichmentConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityExportPartUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityExportUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityLocationClusterImageScanningSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityLocationContainerScanningSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityLocationCoverageFuzzingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityLocationDastSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityLocationDependencyScanningSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityLocationGenericSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityLocationSastSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityLocationSecretDetectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityLocationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityManagementPolicyAttributesTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityRemediationUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWikiPageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemCustomFieldValueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDateFieldValueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemNumberFieldValueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelectFieldValueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTextFieldValueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetAgentPlanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetAiSessionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetAssigneesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetAwardEmojiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetColorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCrmContactsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCurrentUserTodosSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCustomFieldsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDecisionLogSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionAssigneesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionCustomFieldsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionGenericSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionHierarchySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionLabelsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionProgressSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionStartAndDueDateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionWeightSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDescriptionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDesignsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDevelopmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetEmailParticipantsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetErrorTrackingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetEscalationPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetEscalationStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetHealthStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetHierarchySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetIterationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetLabelsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetLinkedItemsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetLinkedResourcesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetNotesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetNotificationsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetParticipantsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetProgressSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetRequesterSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetRequirementLegacySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetSeveritySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetStartAndDueDateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetTestReportsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetTimeTrackingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetVerificationStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetVulnerabilitiesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetWeightSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabX509SignatureSelector;
import io.github.piotr_janczukowicz.graphql.internal.Branch;
import io.github.piotr_janczukowicz.graphql.internal.Branches;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.OperationPlanner;
import java.util.Map;
import java.util.Set;

/** The root selectors, the branch table and the planner of the schema. */
public final class Selectors {

    /** Plans a query or mutation over the root selectors. */
    public static final OperationPlanner<GitLabQuerySelector, GitLabMutationSelector> PLANNER =
            OperationPlanner.of(Selectors::query, Selectors::mutation);

    static final Branches BRANCHES = Branches.of(
            Map.ofEntries(
                    Map.entry(
                            GitLabAbuseReportUploadRegistrySelector.class,
                            new Branch("AbuseReportUploadRegistry", GitLabAbuseReportUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabAccessTokenGranularScopeSelector.class,
                            new Branch("AccessTokenGranularScope", GitLabAccessTokenGranularScopeSelectorImpl::new)),
                    Map.entry(
                            GitLabAccessTokenLegacyScopeSelector.class,
                            new Branch("AccessTokenLegacyScope", GitLabAccessTokenLegacyScopeSelectorImpl::new)),
                    Map.entry(
                            GitLabAchievementUploadRegistrySelector.class,
                            new Branch("AchievementUploadRegistry", GitLabAchievementUploadRegistrySelectorImpl::new)),
                    Map.entry(GitLabAddOnUserSelector.class, new Branch("AddOnUser", GitLabAddOnUserSelectorImpl::new)),
                    Map.entry(
                            GitLabAiCatalogAgentSelector.class,
                            new Branch("AiCatalogAgent", GitLabAiCatalogAgentSelectorImpl::new)),
                    Map.entry(
                            GitLabAiCatalogAgentVersionSelector.class,
                            new Branch("AiCatalogAgentVersion", GitLabAiCatalogAgentVersionSelectorImpl::new)),
                    Map.entry(
                            GitLabAiCatalogFlowSelector.class,
                            new Branch("AiCatalogFlow", GitLabAiCatalogFlowSelectorImpl::new)),
                    Map.entry(
                            GitLabAiCatalogFlowVersionSelector.class,
                            new Branch("AiCatalogFlowVersion", GitLabAiCatalogFlowVersionSelectorImpl::new)),
                    Map.entry(
                            GitLabAiCatalogSkillSelector.class,
                            new Branch("AiCatalogSkill", GitLabAiCatalogSkillSelectorImpl::new)),
                    Map.entry(
                            GitLabAiCatalogSkillVersionSelector.class,
                            new Branch("AiCatalogSkillVersion", GitLabAiCatalogSkillVersionSelectorImpl::new)),
                    Map.entry(
                            GitLabAiCatalogSoftwareFactorySelector.class,
                            new Branch("AiCatalogSoftwareFactory", GitLabAiCatalogSoftwareFactorySelectorImpl::new)),
                    Map.entry(
                            GitLabAiCatalogSoftwareFactoryVersionSelector.class,
                            new Branch(
                                    "AiCatalogSoftwareFactoryVersion",
                                    GitLabAiCatalogSoftwareFactoryVersionSelectorImpl::new)),
                    Map.entry(
                            GitLabAiCatalogThirdPartyFlowSelector.class,
                            new Branch("AiCatalogThirdPartyFlow", GitLabAiCatalogThirdPartyFlowSelectorImpl::new)),
                    Map.entry(
                            GitLabAiCatalogThirdPartyFlowVersionSelector.class,
                            new Branch(
                                    "AiCatalogThirdPartyFlowVersion",
                                    GitLabAiCatalogThirdPartyFlowVersionSelectorImpl::new)),
                    Map.entry(
                            GitLabAiFoundationalChatAgentSelector.class,
                            new Branch("AiFoundationalChatAgent", GitLabAiFoundationalChatAgentSelectorImpl::new)),
                    Map.entry(
                            GitLabAlertManagementAlertSelector.class,
                            new Branch("AlertManagementAlert", GitLabAlertManagementAlertSelectorImpl::new)),
                    Map.entry(
                            GitLabAlertManagementHttpIntegrationSelector.class,
                            new Branch(
                                    "AlertManagementHttpIntegration",
                                    GitLabAlertManagementHttpIntegrationSelectorImpl::new)),
                    Map.entry(
                            GitLabAlertManagementMetricImageUploadRegistrySelector.class,
                            new Branch(
                                    "AlertManagementMetricImageUploadRegistry",
                                    GitLabAlertManagementMetricImageUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabAlertManagementPrometheusIntegrationSelector.class,
                            new Branch(
                                    "AlertManagementPrometheusIntegration",
                                    GitLabAlertManagementPrometheusIntegrationSelectorImpl::new)),
                    Map.entry(
                            GitLabAppearanceUploadRegistrySelector.class,
                            new Branch("AppearanceUploadRegistry", GitLabAppearanceUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabApprovalPolicyAttributesTypeSelector.class,
                            new Branch(
                                    "ApprovalPolicyAttributesType",
                                    GitLabApprovalPolicyAttributesTypeSelectorImpl::new)),
                    Map.entry(
                            GitLabArtifactCentralDebianPackageSelector.class,
                            new Branch(
                                    "ArtifactCentralDebianPackage",
                                    GitLabArtifactCentralDebianPackageSelectorImpl::new)),
                    Map.entry(
                            GitLabArtifactCentralDebianPackageDetailsSelector.class,
                            new Branch(
                                    "ArtifactCentralDebianPackageDetails",
                                    GitLabArtifactCentralDebianPackageDetailsSelectorImpl::new)),
                    Map.entry(
                            GitLabArtifactCentralGoPackageSelector.class,
                            new Branch("ArtifactCentralGoPackage", GitLabArtifactCentralGoPackageSelectorImpl::new)),
                    Map.entry(
                            GitLabArtifactCentralGoPackageDetailsSelector.class,
                            new Branch(
                                    "ArtifactCentralGoPackageDetails",
                                    GitLabArtifactCentralGoPackageDetailsSelectorImpl::new)),
                    Map.entry(
                            GitLabArtifactCentralMavenPackageSelector.class,
                            new Branch(
                                    "ArtifactCentralMavenPackage", GitLabArtifactCentralMavenPackageSelectorImpl::new)),
                    Map.entry(
                            GitLabArtifactCentralMavenPackageDetailsSelector.class,
                            new Branch(
                                    "ArtifactCentralMavenPackageDetails",
                                    GitLabArtifactCentralMavenPackageDetailsSelectorImpl::new)),
                    Map.entry(
                            GitLabArtifactCentralMavenVersionFileSelector.class,
                            new Branch(
                                    "ArtifactCentralMavenVersionFile",
                                    GitLabArtifactCentralMavenVersionFileSelectorImpl::new)),
                    Map.entry(
                            GitLabArtifactCentralNpmPackageSelector.class,
                            new Branch("ArtifactCentralNpmPackage", GitLabArtifactCentralNpmPackageSelectorImpl::new)),
                    Map.entry(
                            GitLabArtifactCentralNpmPackageDetailsSelector.class,
                            new Branch(
                                    "ArtifactCentralNpmPackageDetails",
                                    GitLabArtifactCentralNpmPackageDetailsSelectorImpl::new)),
                    Map.entry(
                            GitLabArtifactCentralNpmVersionFileSelector.class,
                            new Branch(
                                    "ArtifactCentralNpmVersionFile",
                                    GitLabArtifactCentralNpmVersionFileSelectorImpl::new)),
                    Map.entry(
                            GitLabArtifactCentralRpmPackageSelector.class,
                            new Branch("ArtifactCentralRpmPackage", GitLabArtifactCentralRpmPackageSelectorImpl::new)),
                    Map.entry(
                            GitLabArtifactCentralRpmPackageDetailsSelector.class,
                            new Branch(
                                    "ArtifactCentralRpmPackageDetails",
                                    GitLabArtifactCentralRpmPackageDetailsSelectorImpl::new)),
                    Map.entry(
                            GitLabAutoRemediationConfigurationSelector.class,
                            new Branch(
                                    "AutoRemediationConfiguration",
                                    GitLabAutoRemediationConfigurationSelectorImpl::new)),
                    Map.entry(
                            GitLabAutocompletedUserSelector.class,
                            new Branch("AutocompletedUser", GitLabAutocompletedUserSelectorImpl::new)),
                    Map.entry(
                            GitLabBaseServiceSelector.class,
                            new Branch("BaseService", GitLabBaseServiceSelectorImpl::new)),
                    Map.entry(GitLabBoardEpicSelector.class, new Branch("BoardEpic", GitLabBoardEpicSelectorImpl::new)),
                    Map.entry(
                            GitLabBooleanExpressionSelector.class,
                            new Branch("BooleanExpression", GitLabBooleanExpressionSelectorImpl::new)),
                    Map.entry(
                            GitLabBulkImportExportUploadUploadRegistrySelector.class,
                            new Branch(
                                    "BulkImportExportUploadUploadRegistry",
                                    GitLabBulkImportExportUploadUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabBusinessLogicConfigurationSelector.class,
                            new Branch(
                                    "BusinessLogicConfiguration", GitLabBusinessLogicConfigurationSelectorImpl::new)),
                    Map.entry(
                            GitLabCiBuildNeedSelector.class,
                            new Branch("CiBuildNeed", GitLabCiBuildNeedSelectorImpl::new)),
                    Map.entry(
                            GitLabCiDeletedNamespaceSelector.class,
                            new Branch("CiDeletedNamespace", GitLabCiDeletedNamespaceSelectorImpl::new)),
                    Map.entry(GitLabCiJobSelector.class, new Branch("CiJob", GitLabCiJobSelectorImpl::new)),
                    Map.entry(
                            GitLabCiJobMinimalAccessSelector.class,
                            new Branch("CiJobMinimalAccess", GitLabCiJobMinimalAccessSelectorImpl::new)),
                    Map.entry(
                            GitLabCiJobTokenAccessibleGroupSelector.class,
                            new Branch("CiJobTokenAccessibleGroup", GitLabCiJobTokenAccessibleGroupSelectorImpl::new)),
                    Map.entry(
                            GitLabCiJobTokenAccessibleProjectSelector.class,
                            new Branch(
                                    "CiJobTokenAccessibleProject", GitLabCiJobTokenAccessibleProjectSelectorImpl::new)),
                    Map.entry(
                            GitLabCiRunnerGkeProvisioningSelector.class,
                            new Branch("CiRunnerGkeProvisioning", GitLabCiRunnerGkeProvisioningSelectorImpl::new)),
                    Map.entry(
                            GitLabCiRunnerGoogleCloudProvisioningSelector.class,
                            new Branch(
                                    "CiRunnerGoogleCloudProvisioning",
                                    GitLabCiRunnerGoogleCloudProvisioningSelectorImpl::new)),
                    Map.entry(
                            GitLabCiSecureFileRegistrySelector.class,
                            new Branch("CiSecureFileRegistry", GitLabCiSecureFileRegistrySelectorImpl::new)),
                    Map.entry(GitLabCommitSelector.class, new Branch("Commit", GitLabCommitSelectorImpl::new)),
                    Map.entry(
                            GitLabComposerMetadataSelector.class,
                            new Branch("ComposerMetadata", GitLabComposerMetadataSelectorImpl::new)),
                    Map.entry(
                            GitLabConanFileMetadataSelector.class,
                            new Branch("ConanFileMetadata", GitLabConanFileMetadataSelectorImpl::new)),
                    Map.entry(
                            GitLabConanMetadataSelector.class,
                            new Branch("ConanMetadata", GitLabConanMetadataSelectorImpl::new)),
                    Map.entry(
                            GitLabContainerRepositoryRegistrySelector.class,
                            new Branch(
                                    "ContainerRepositoryRegistry", GitLabContainerRepositoryRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabCountableVulnerabilitySelector.class,
                            new Branch("CountableVulnerability", GitLabCountableVulnerabilitySelectorImpl::new)),
                    Map.entry(
                            GitLabCurrentUserSelector.class,
                            new Branch("CurrentUser", GitLabCurrentUserSelectorImpl::new)),
                    Map.entry(
                            GitLabCustomDashboardSelector.class,
                            new Branch("CustomDashboard", GitLabCustomDashboardSelectorImpl::new)),
                    Map.entry(
                            GitLabCustomSystemDashboardSelector.class,
                            new Branch("CustomSystemDashboard", GitLabCustomSystemDashboardSelectorImpl::new)),
                    Map.entry(
                            GitLabDependencyFirewallPolicyAttributesTypeSelector.class,
                            new Branch(
                                    "DependencyFirewallPolicyAttributesType",
                                    GitLabDependencyFirewallPolicyAttributesTypeSelectorImpl::new)),
                    Map.entry(
                            GitLabDependencyListExportPartUploadRegistrySelector.class,
                            new Branch(
                                    "DependencyListExportPartUploadRegistry",
                                    GitLabDependencyListExportPartUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabDependencyListExportUploadRegistrySelector.class,
                            new Branch(
                                    "DependencyListExportUploadRegistry",
                                    GitLabDependencyListExportUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabDependencyProxyBlobRegistrySelector.class,
                            new Branch(
                                    "DependencyProxyBlobRegistry", GitLabDependencyProxyBlobRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabDependencyProxyManifestRegistrySelector.class,
                            new Branch(
                                    "DependencyProxyManifestRegistry",
                                    GitLabDependencyProxyManifestRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabDependencyScanningConfigurationSelector.class,
                            new Branch(
                                    "DependencyScanningConfiguration",
                                    GitLabDependencyScanningConfigurationSelectorImpl::new)),
                    Map.entry(GitLabDesignSelector.class, new Branch("Design", GitLabDesignSelectorImpl::new)),
                    Map.entry(
                            GitLabDesignManagementActionUploadRegistrySelector.class,
                            new Branch(
                                    "DesignManagementActionUploadRegistry",
                                    GitLabDesignManagementActionUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabDesignManagementRepositoryRegistrySelector.class,
                            new Branch(
                                    "DesignManagementRepositoryRegistry",
                                    GitLabDesignManagementRepositoryRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabDuoWorkflowSelector.class,
                            new Branch("DuoWorkflow", GitLabDuoWorkflowSelectorImpl::new)),
                    Map.entry(
                            GitLabDuoWorkflowsSessionFileRegistrySelector.class,
                            new Branch(
                                    "DuoWorkflowsSessionFileRegistry",
                                    GitLabDuoWorkflowsSessionFileRegistrySelectorImpl::new)),
                    Map.entry(GitLabEpicSelector.class, new Branch("Epic", GitLabEpicSelectorImpl::new)),
                    Map.entry(GitLabEpicIssueSelector.class, new Branch("EpicIssue", GitLabEpicIssueSelectorImpl::new)),
                    Map.entry(
                            GitLabGoogleCloudArtifactRegistryDockerImageSelector.class,
                            new Branch(
                                    "GoogleCloudArtifactRegistryDockerImage",
                                    GitLabGoogleCloudArtifactRegistryDockerImageSelectorImpl::new)),
                    Map.entry(
                            GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelector.class,
                            new Branch(
                                    "GoogleCloudArtifactRegistryDockerImageDetails",
                                    GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelectorImpl::new)),
                    Map.entry(
                            GitLabGpgSignatureSelector.class,
                            new Branch("GpgSignature", GitLabGpgSignatureSelectorImpl::new)),
                    Map.entry(GitLabGroupSelector.class, new Branch("Group", GitLabGroupSelectorImpl::new)),
                    Map.entry(
                            GitLabGroupMemberSelector.class,
                            new Branch("GroupMember", GitLabGroupMemberSelectorImpl::new)),
                    Map.entry(
                            GitLabGroupMinimalAccessSelector.class,
                            new Branch("GroupMinimalAccess", GitLabGroupMinimalAccessSelectorImpl::new)),
                    Map.entry(
                            GitLabGroupNamespaceLinksSelector.class,
                            new Branch("GroupNamespaceLinks", GitLabGroupNamespaceLinksSelectorImpl::new)),
                    Map.entry(
                            GitLabGroupNamespaceMarkdownPathsSelector.class,
                            new Branch(
                                    "GroupNamespaceMarkdownPaths", GitLabGroupNamespaceMarkdownPathsSelectorImpl::new)),
                    Map.entry(
                            GitLabGroupNamespaceMetadataSelector.class,
                            new Branch("GroupNamespaceMetadata", GitLabGroupNamespaceMetadataSelectorImpl::new)),
                    Map.entry(
                            GitLabGroupSecurityPolicySourceSelector.class,
                            new Branch("GroupSecurityPolicySource", GitLabGroupSecurityPolicySourceSelectorImpl::new)),
                    Map.entry(
                            GitLabGroupUploadRegistrySelector.class,
                            new Branch("GroupUploadRegistry", GitLabGroupUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabGroupWikiRepositoryRegistrySelector.class,
                            new Branch(
                                    "GroupWikiRepositoryRegistry", GitLabGroupWikiRepositoryRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabHelmFileMetadataSelector.class,
                            new Branch("HelmFileMetadata", GitLabHelmFileMetadataSelectorImpl::new)),
                    Map.entry(
                            GitLabImportExportUploadUploadRegistrySelector.class,
                            new Branch(
                                    "ImportExportUploadUploadRegistry",
                                    GitLabImportExportUploadUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabIntegerExpressionSelector.class,
                            new Branch("IntegerExpression", GitLabIntegerExpressionSelectorImpl::new)),
                    Map.entry(
                            GitLabIssuableMetricImageUploadRegistrySelector.class,
                            new Branch(
                                    "IssuableMetricImageUploadRegistry",
                                    GitLabIssuableMetricImageUploadRegistrySelectorImpl::new)),
                    Map.entry(GitLabIssueSelector.class, new Branch("Issue", GitLabIssueSelectorImpl::new)),
                    Map.entry(
                            GitLabJiraServiceSelector.class,
                            new Branch("JiraService", GitLabJiraServiceSelectorImpl::new)),
                    Map.entry(
                            GitLabJobArtifactRegistrySelector.class,
                            new Branch("JobArtifactRegistry", GitLabJobArtifactRegistrySelectorImpl::new)),
                    Map.entry(GitLabKeySelector.class, new Branch("Key", GitLabKeySelectorImpl::new)),
                    Map.entry(
                            GitLabLfsObjectRegistrySelector.class,
                            new Branch("LfsObjectRegistry", GitLabLfsObjectRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabMavenLocalUpstreamSelector.class,
                            new Branch("MavenLocalUpstream", GitLabMavenLocalUpstreamSelectorImpl::new)),
                    Map.entry(
                            GitLabMavenMetadataSelector.class,
                            new Branch("MavenMetadata", GitLabMavenMetadataSelectorImpl::new)),
                    Map.entry(
                            GitLabMavenUpstreamSelector.class,
                            new Branch("MavenUpstream", GitLabMavenUpstreamSelectorImpl::new)),
                    Map.entry(
                            GitLabMergeRequestSelector.class,
                            new Branch("MergeRequest", GitLabMergeRequestSelectorImpl::new)),
                    Map.entry(
                            GitLabMergeRequestAssigneeSelector.class,
                            new Branch("MergeRequestAssignee", GitLabMergeRequestAssigneeSelectorImpl::new)),
                    Map.entry(
                            GitLabMergeRequestAuthorSelector.class,
                            new Branch("MergeRequestAuthor", GitLabMergeRequestAuthorSelectorImpl::new)),
                    Map.entry(
                            GitLabMergeRequestDiffRegistrySelector.class,
                            new Branch("MergeRequestDiffRegistry", GitLabMergeRequestDiffRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabMergeRequestParticipantSelector.class,
                            new Branch("MergeRequestParticipant", GitLabMergeRequestParticipantSelectorImpl::new)),
                    Map.entry(
                            GitLabMergeRequestReviewerSelector.class,
                            new Branch("MergeRequestReviewer", GitLabMergeRequestReviewerSelectorImpl::new)),
                    Map.entry(GitLabMilestoneSelector.class, new Branch("Milestone", GitLabMilestoneSelectorImpl::new)),
                    Map.entry(GitLabNamespaceSelector.class, new Branch("Namespace", GitLabNamespaceSelectorImpl::new)),
                    Map.entry(GitLabNoteSelector.class, new Branch("Note", GitLabNoteSelectorImpl::new)),
                    Map.entry(
                            GitLabNugetDependencyLinkMetadataSelector.class,
                            new Branch(
                                    "NugetDependencyLinkMetadata", GitLabNugetDependencyLinkMetadataSelectorImpl::new)),
                    Map.entry(
                            GitLabNugetMetadataSelector.class,
                            new Branch("NugetMetadata", GitLabNugetMetadataSelectorImpl::new)),
                    Map.entry(
                            GitLabOrganizationDetailUploadRegistrySelector.class,
                            new Branch(
                                    "OrganizationDetailUploadRegistry",
                                    GitLabOrganizationDetailUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabPackageFileRegistrySelector.class,
                            new Branch("PackageFileRegistry", GitLabPackageFileRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabPackagesDebianProjectComponentFileRegistrySelector.class,
                            new Branch(
                                    "PackagesDebianProjectComponentFileRegistry",
                                    GitLabPackagesDebianProjectComponentFileRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabPackagesHelmMetadataCacheRegistrySelector.class,
                            new Branch(
                                    "PackagesHelmMetadataCacheRegistry",
                                    GitLabPackagesHelmMetadataCacheRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabPackagesNugetSymbolRegistrySelector.class,
                            new Branch(
                                    "PackagesNugetSymbolRegistry", GitLabPackagesNugetSymbolRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabPagesDeploymentRegistrySelector.class,
                            new Branch("PagesDeploymentRegistry", GitLabPagesDeploymentRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabPendingGroupMemberSelector.class,
                            new Branch("PendingGroupMember", GitLabPendingGroupMemberSelectorImpl::new)),
                    Map.entry(
                            GitLabPendingProjectMemberSelector.class,
                            new Branch("PendingProjectMember", GitLabPendingProjectMemberSelectorImpl::new)),
                    Map.entry(
                            GitLabPersonalSnippetUploadRegistrySelector.class,
                            new Branch(
                                    "PersonalSnippetUploadRegistry",
                                    GitLabPersonalSnippetUploadRegistrySelectorImpl::new)),
                    Map.entry(GitLabPipelineSelector.class, new Branch("Pipeline", GitLabPipelineSelectorImpl::new)),
                    Map.entry(
                            GitLabPipelineArtifactRegistrySelector.class,
                            new Branch("PipelineArtifactRegistry", GitLabPipelineArtifactRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabPipelineExecutionPolicyAttributesTypeSelector.class,
                            new Branch(
                                    "PipelineExecutionPolicyAttributesType",
                                    GitLabPipelineExecutionPolicyAttributesTypeSelectorImpl::new)),
                    Map.entry(
                            GitLabPipelineExecutionScheduledPolicyAttributesTypeSelector.class,
                            new Branch(
                                    "PipelineExecutionScheduledPolicyAttributesType",
                                    GitLabPipelineExecutionScheduledPolicyAttributesTypeSelectorImpl::new)),
                    Map.entry(
                            GitLabPipelineMinimalAccessSelector.class,
                            new Branch("PipelineMinimalAccess", GitLabPipelineMinimalAccessSelectorImpl::new)),
                    Map.entry(GitLabProjectSelector.class, new Branch("Project", GitLabProjectSelectorImpl::new)),
                    Map.entry(
                            GitLabProjectComplianceViolationSelector.class,
                            new Branch(
                                    "ProjectComplianceViolation", GitLabProjectComplianceViolationSelectorImpl::new)),
                    Map.entry(
                            GitLabProjectImportExportRelationExportUploadUploadRegistrySelector.class,
                            new Branch(
                                    "ProjectImportExportRelationExportUploadUploadRegistry",
                                    GitLabProjectImportExportRelationExportUploadUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabProjectMemberSelector.class,
                            new Branch("ProjectMember", GitLabProjectMemberSelectorImpl::new)),
                    Map.entry(
                            GitLabProjectMinimalAccessSelector.class,
                            new Branch("ProjectMinimalAccess", GitLabProjectMinimalAccessSelectorImpl::new)),
                    Map.entry(
                            GitLabProjectNamespaceLinksSelector.class,
                            new Branch("ProjectNamespaceLinks", GitLabProjectNamespaceLinksSelectorImpl::new)),
                    Map.entry(
                            GitLabProjectNamespaceMarkdownPathsSelector.class,
                            new Branch(
                                    "ProjectNamespaceMarkdownPaths",
                                    GitLabProjectNamespaceMarkdownPathsSelectorImpl::new)),
                    Map.entry(
                            GitLabProjectNamespaceMetadataSelector.class,
                            new Branch("ProjectNamespaceMetadata", GitLabProjectNamespaceMetadataSelectorImpl::new)),
                    Map.entry(
                            GitLabProjectRepositoryRegistrySelector.class,
                            new Branch("ProjectRepositoryRegistry", GitLabProjectRepositoryRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabProjectSecurityPolicySourceSelector.class,
                            new Branch(
                                    "ProjectSecurityPolicySource", GitLabProjectSecurityPolicySourceSelectorImpl::new)),
                    Map.entry(
                            GitLabProjectTopicUploadRegistrySelector.class,
                            new Branch(
                                    "ProjectTopicUploadRegistry", GitLabProjectTopicUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabProjectUploadRegistrySelector.class,
                            new Branch("ProjectUploadRegistry", GitLabProjectUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabProjectWikiRepositoryRegistrySelector.class,
                            new Branch(
                                    "ProjectWikiRepositoryRegistry",
                                    GitLabProjectWikiRepositoryRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabPypiMetadataSelector.class,
                            new Branch("PypiMetadata", GitLabPypiMetadataSelectorImpl::new)),
                    Map.entry(
                            GitLabSastConfigurationSelector.class,
                            new Branch("SastConfiguration", GitLabSastConfigurationSelectorImpl::new)),
                    Map.entry(
                            GitLabSastFalsePositiveConfigurationSelector.class,
                            new Branch(
                                    "SastFalsePositiveConfiguration",
                                    GitLabSastFalsePositiveConfigurationSelectorImpl::new)),
                    Map.entry(
                            GitLabSastVulnerabilityResolutionConfigurationSelector.class,
                            new Branch(
                                    "SastVulnerabilityResolutionConfiguration",
                                    GitLabSastVulnerabilityResolutionConfigurationSelectorImpl::new)),
                    Map.entry(
                            GitLabScanExecutionPolicyAttributesTypeSelector.class,
                            new Branch(
                                    "ScanExecutionPolicyAttributesType",
                                    GitLabScanExecutionPolicyAttributesTypeSelectorImpl::new)),
                    Map.entry(
                            GitLabSecretDetectionConfigurationSelector.class,
                            new Branch(
                                    "SecretDetectionConfiguration",
                                    GitLabSecretDetectionConfigurationSelectorImpl::new)),
                    Map.entry(
                            GitLabSecretDetectionFalsePositiveConfigurationSelector.class,
                            new Branch(
                                    "SecretDetectionFalsePositiveConfiguration",
                                    GitLabSecretDetectionFalsePositiveConfigurationSelectorImpl::new)),
                    Map.entry(GitLabSnippetSelector.class, new Branch("Snippet", GitLabSnippetSelectorImpl::new)),
                    Map.entry(
                            GitLabSnippetRepositoryRegistrySelector.class,
                            new Branch("SnippetRepositoryRegistry", GitLabSnippetRepositoryRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabSshSignatureSelector.class,
                            new Branch("SshSignature", GitLabSshSignatureSelectorImpl::new)),
                    Map.entry(
                            GitLabStringExpressionSelector.class,
                            new Branch("StringExpression", GitLabStringExpressionSelectorImpl::new)),
                    Map.entry(
                            GitLabTerraformModuleMetadataSelector.class,
                            new Branch("TerraformModuleMetadata", GitLabTerraformModuleMetadataSelectorImpl::new)),
                    Map.entry(
                            GitLabTerraformStateVersionRegistrySelector.class,
                            new Branch(
                                    "TerraformStateVersionRegistry",
                                    GitLabTerraformStateVersionRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabUploadRegistrySelector.class,
                            new Branch("UploadRegistry", GitLabUploadRegistrySelectorImpl::new)),
                    Map.entry(GitLabUserCoreSelector.class, new Branch("UserCore", GitLabUserCoreSelectorImpl::new)),
                    Map.entry(
                            GitLabUserNamespaceLinksSelector.class,
                            new Branch("UserNamespaceLinks", GitLabUserNamespaceLinksSelectorImpl::new)),
                    Map.entry(
                            GitLabUserNamespaceMarkdownPathsSelector.class,
                            new Branch(
                                    "UserNamespaceMarkdownPaths", GitLabUserNamespaceMarkdownPathsSelectorImpl::new)),
                    Map.entry(
                            GitLabUserNamespaceMetadataSelector.class,
                            new Branch("UserNamespaceMetadata", GitLabUserNamespaceMetadataSelectorImpl::new)),
                    Map.entry(
                            GitLabUserPermissionExportUploadUploadRegistrySelector.class,
                            new Branch(
                                    "UserPermissionExportUploadUploadRegistry",
                                    GitLabUserPermissionExportUploadUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabUserUploadRegistrySelector.class,
                            new Branch("UserUploadRegistry", GitLabUserUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilitySelector.class,
                            new Branch("Vulnerability", GitLabVulnerabilitySelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityArchiveExportUploadRegistrySelector.class,
                            new Branch(
                                    "VulnerabilityArchiveExportUploadRegistry",
                                    GitLabVulnerabilityArchiveExportUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityDetailBaseSelector.class,
                            new Branch("VulnerabilityDetailBase", GitLabVulnerabilityDetailBaseSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityDetailBooleanSelector.class,
                            new Branch(
                                    "VulnerabilityDetailBoolean", GitLabVulnerabilityDetailBooleanSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityDetailCodeSelector.class,
                            new Branch("VulnerabilityDetailCode", GitLabVulnerabilityDetailCodeSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityDetailCodeFlowsSelector.class,
                            new Branch(
                                    "VulnerabilityDetailCodeFlows",
                                    GitLabVulnerabilityDetailCodeFlowsSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityDetailCommitSelector.class,
                            new Branch("VulnerabilityDetailCommit", GitLabVulnerabilityDetailCommitSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityDetailDiffSelector.class,
                            new Branch("VulnerabilityDetailDiff", GitLabVulnerabilityDetailDiffSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityDetailFileLocationSelector.class,
                            new Branch(
                                    "VulnerabilityDetailFileLocation",
                                    GitLabVulnerabilityDetailFileLocationSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityDetailIntSelector.class,
                            new Branch("VulnerabilityDetailInt", GitLabVulnerabilityDetailIntSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityDetailListSelector.class,
                            new Branch("VulnerabilityDetailList", GitLabVulnerabilityDetailListSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityDetailMarkdownSelector.class,
                            new Branch(
                                    "VulnerabilityDetailMarkdown", GitLabVulnerabilityDetailMarkdownSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityDetailModuleLocationSelector.class,
                            new Branch(
                                    "VulnerabilityDetailModuleLocation",
                                    GitLabVulnerabilityDetailModuleLocationSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityDetailNamedListSelector.class,
                            new Branch(
                                    "VulnerabilityDetailNamedList",
                                    GitLabVulnerabilityDetailNamedListSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityDetailTableSelector.class,
                            new Branch("VulnerabilityDetailTable", GitLabVulnerabilityDetailTableSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityDetailTextSelector.class,
                            new Branch("VulnerabilityDetailText", GitLabVulnerabilityDetailTextSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityDetailUrlSelector.class,
                            new Branch("VulnerabilityDetailUrl", GitLabVulnerabilityDetailUrlSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityEnrichmentConfigurationSelector.class,
                            new Branch(
                                    "VulnerabilityEnrichmentConfiguration",
                                    GitLabVulnerabilityEnrichmentConfigurationSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityExportPartUploadRegistrySelector.class,
                            new Branch(
                                    "VulnerabilityExportPartUploadRegistry",
                                    GitLabVulnerabilityExportPartUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityExportUploadRegistrySelector.class,
                            new Branch(
                                    "VulnerabilityExportUploadRegistry",
                                    GitLabVulnerabilityExportUploadRegistrySelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityLocationClusterImageScanningSelector.class,
                            new Branch(
                                    "VulnerabilityLocationClusterImageScanning",
                                    GitLabVulnerabilityLocationClusterImageScanningSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityLocationContainerScanningSelector.class,
                            new Branch(
                                    "VulnerabilityLocationContainerScanning",
                                    GitLabVulnerabilityLocationContainerScanningSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityLocationCoverageFuzzingSelector.class,
                            new Branch(
                                    "VulnerabilityLocationCoverageFuzzing",
                                    GitLabVulnerabilityLocationCoverageFuzzingSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityLocationDastSelector.class,
                            new Branch("VulnerabilityLocationDast", GitLabVulnerabilityLocationDastSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityLocationDependencyScanningSelector.class,
                            new Branch(
                                    "VulnerabilityLocationDependencyScanning",
                                    GitLabVulnerabilityLocationDependencyScanningSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityLocationGenericSelector.class,
                            new Branch(
                                    "VulnerabilityLocationGeneric",
                                    GitLabVulnerabilityLocationGenericSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityLocationSastSelector.class,
                            new Branch("VulnerabilityLocationSast", GitLabVulnerabilityLocationSastSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityLocationSecretDetectionSelector.class,
                            new Branch(
                                    "VulnerabilityLocationSecretDetection",
                                    GitLabVulnerabilityLocationSecretDetectionSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityManagementPolicyAttributesTypeSelector.class,
                            new Branch(
                                    "VulnerabilityManagementPolicyAttributesType",
                                    GitLabVulnerabilityManagementPolicyAttributesTypeSelectorImpl::new)),
                    Map.entry(
                            GitLabVulnerabilityRemediationUploadRegistrySelector.class,
                            new Branch(
                                    "VulnerabilityRemediationUploadRegistry",
                                    GitLabVulnerabilityRemediationUploadRegistrySelectorImpl::new)),
                    Map.entry(GitLabWikiPageSelector.class, new Branch("WikiPage", GitLabWikiPageSelectorImpl::new)),
                    Map.entry(GitLabWorkItemSelector.class, new Branch("WorkItem", GitLabWorkItemSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemDateFieldValueSelector.class,
                            new Branch("WorkItemDateFieldValue", GitLabWorkItemDateFieldValueSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemNumberFieldValueSelector.class,
                            new Branch("WorkItemNumberFieldValue", GitLabWorkItemNumberFieldValueSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemSelectFieldValueSelector.class,
                            new Branch("WorkItemSelectFieldValue", GitLabWorkItemSelectFieldValueSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemTextFieldValueSelector.class,
                            new Branch("WorkItemTextFieldValue", GitLabWorkItemTextFieldValueSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetAgentPlanSelector.class,
                            new Branch("WorkItemWidgetAgentPlan", GitLabWorkItemWidgetAgentPlanSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetAiSessionSelector.class,
                            new Branch("WorkItemWidgetAiSession", GitLabWorkItemWidgetAiSessionSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetAssigneesSelector.class,
                            new Branch("WorkItemWidgetAssignees", GitLabWorkItemWidgetAssigneesSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetAwardEmojiSelector.class,
                            new Branch("WorkItemWidgetAwardEmoji", GitLabWorkItemWidgetAwardEmojiSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetColorSelector.class,
                            new Branch("WorkItemWidgetColor", GitLabWorkItemWidgetColorSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetCrmContactsSelector.class,
                            new Branch("WorkItemWidgetCrmContacts", GitLabWorkItemWidgetCrmContactsSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetCurrentUserTodosSelector.class,
                            new Branch(
                                    "WorkItemWidgetCurrentUserTodos",
                                    GitLabWorkItemWidgetCurrentUserTodosSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetCustomFieldsSelector.class,
                            new Branch(
                                    "WorkItemWidgetCustomFields", GitLabWorkItemWidgetCustomFieldsSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetDecisionLogSelector.class,
                            new Branch("WorkItemWidgetDecisionLog", GitLabWorkItemWidgetDecisionLogSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetDefinitionAssigneesSelector.class,
                            new Branch(
                                    "WorkItemWidgetDefinitionAssignees",
                                    GitLabWorkItemWidgetDefinitionAssigneesSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetDefinitionCustomFieldsSelector.class,
                            new Branch(
                                    "WorkItemWidgetDefinitionCustomFields",
                                    GitLabWorkItemWidgetDefinitionCustomFieldsSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetDefinitionGenericSelector.class,
                            new Branch(
                                    "WorkItemWidgetDefinitionGeneric",
                                    GitLabWorkItemWidgetDefinitionGenericSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetDefinitionHierarchySelector.class,
                            new Branch(
                                    "WorkItemWidgetDefinitionHierarchy",
                                    GitLabWorkItemWidgetDefinitionHierarchySelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetDefinitionLabelsSelector.class,
                            new Branch(
                                    "WorkItemWidgetDefinitionLabels",
                                    GitLabWorkItemWidgetDefinitionLabelsSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetDefinitionProgressSelector.class,
                            new Branch(
                                    "WorkItemWidgetDefinitionProgress",
                                    GitLabWorkItemWidgetDefinitionProgressSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetDefinitionStartAndDueDateSelector.class,
                            new Branch(
                                    "WorkItemWidgetDefinitionStartAndDueDate",
                                    GitLabWorkItemWidgetDefinitionStartAndDueDateSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetDefinitionStatusSelector.class,
                            new Branch(
                                    "WorkItemWidgetDefinitionStatus",
                                    GitLabWorkItemWidgetDefinitionStatusSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetDefinitionWeightSelector.class,
                            new Branch(
                                    "WorkItemWidgetDefinitionWeight",
                                    GitLabWorkItemWidgetDefinitionWeightSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetDescriptionSelector.class,
                            new Branch("WorkItemWidgetDescription", GitLabWorkItemWidgetDescriptionSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetDesignsSelector.class,
                            new Branch("WorkItemWidgetDesigns", GitLabWorkItemWidgetDesignsSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetDevelopmentSelector.class,
                            new Branch("WorkItemWidgetDevelopment", GitLabWorkItemWidgetDevelopmentSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetEmailParticipantsSelector.class,
                            new Branch(
                                    "WorkItemWidgetEmailParticipants",
                                    GitLabWorkItemWidgetEmailParticipantsSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetErrorTrackingSelector.class,
                            new Branch(
                                    "WorkItemWidgetErrorTracking", GitLabWorkItemWidgetErrorTrackingSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetEscalationPolicySelector.class,
                            new Branch(
                                    "WorkItemWidgetEscalationPolicy",
                                    GitLabWorkItemWidgetEscalationPolicySelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetEscalationStatusSelector.class,
                            new Branch(
                                    "WorkItemWidgetEscalationStatus",
                                    GitLabWorkItemWidgetEscalationStatusSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetHealthStatusSelector.class,
                            new Branch(
                                    "WorkItemWidgetHealthStatus", GitLabWorkItemWidgetHealthStatusSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetHierarchySelector.class,
                            new Branch("WorkItemWidgetHierarchy", GitLabWorkItemWidgetHierarchySelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetIterationSelector.class,
                            new Branch("WorkItemWidgetIteration", GitLabWorkItemWidgetIterationSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetLabelsSelector.class,
                            new Branch("WorkItemWidgetLabels", GitLabWorkItemWidgetLabelsSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetLinkedItemsSelector.class,
                            new Branch("WorkItemWidgetLinkedItems", GitLabWorkItemWidgetLinkedItemsSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetLinkedResourcesSelector.class,
                            new Branch(
                                    "WorkItemWidgetLinkedResources",
                                    GitLabWorkItemWidgetLinkedResourcesSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetMilestoneSelector.class,
                            new Branch("WorkItemWidgetMilestone", GitLabWorkItemWidgetMilestoneSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetNotesSelector.class,
                            new Branch("WorkItemWidgetNotes", GitLabWorkItemWidgetNotesSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetNotificationsSelector.class,
                            new Branch(
                                    "WorkItemWidgetNotifications", GitLabWorkItemWidgetNotificationsSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetParticipantsSelector.class,
                            new Branch(
                                    "WorkItemWidgetParticipants", GitLabWorkItemWidgetParticipantsSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetProgressSelector.class,
                            new Branch("WorkItemWidgetProgress", GitLabWorkItemWidgetProgressSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetRequesterSelector.class,
                            new Branch("WorkItemWidgetRequester", GitLabWorkItemWidgetRequesterSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetRequirementLegacySelector.class,
                            new Branch(
                                    "WorkItemWidgetRequirementLegacy",
                                    GitLabWorkItemWidgetRequirementLegacySelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetSeveritySelector.class,
                            new Branch("WorkItemWidgetSeverity", GitLabWorkItemWidgetSeveritySelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetStartAndDueDateSelector.class,
                            new Branch(
                                    "WorkItemWidgetStartAndDueDate",
                                    GitLabWorkItemWidgetStartAndDueDateSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetStatusSelector.class,
                            new Branch("WorkItemWidgetStatus", GitLabWorkItemWidgetStatusSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetTestReportsSelector.class,
                            new Branch("WorkItemWidgetTestReports", GitLabWorkItemWidgetTestReportsSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetTimeTrackingSelector.class,
                            new Branch(
                                    "WorkItemWidgetTimeTracking", GitLabWorkItemWidgetTimeTrackingSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetVerificationStatusSelector.class,
                            new Branch(
                                    "WorkItemWidgetVerificationStatus",
                                    GitLabWorkItemWidgetVerificationStatusSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetVulnerabilitiesSelector.class,
                            new Branch(
                                    "WorkItemWidgetVulnerabilities",
                                    GitLabWorkItemWidgetVulnerabilitiesSelectorImpl::new)),
                    Map.entry(
                            GitLabWorkItemWidgetWeightSelector.class,
                            new Branch("WorkItemWidgetWeight", GitLabWorkItemWidgetWeightSelectorImpl::new)),
                    Map.entry(
                            GitLabX509SignatureSelector.class,
                            new Branch("X509Signature", GitLabX509SignatureSelectorImpl::new))),
            Map.ofEntries(
                    Map.entry(
                            GitLabAiCatalogCustomAndFoundationalItemSelector.class,
                            Set.<Class<?>>of(
                                    GitLabAiCatalogAgentSelector.class,
                                    GitLabAiCatalogFlowSelector.class,
                                    GitLabAiCatalogSkillSelector.class,
                                    GitLabAiCatalogSoftwareFactorySelector.class,
                                    GitLabAiCatalogThirdPartyFlowSelector.class,
                                    GitLabAiFoundationalChatAgentSelector.class)),
                    Map.entry(
                            GitLabAiCatalogItemSelector.class,
                            Set.<Class<?>>of(
                                    GitLabAiCatalogAgentSelector.class,
                                    GitLabAiCatalogFlowSelector.class,
                                    GitLabAiCatalogSkillSelector.class,
                                    GitLabAiCatalogSoftwareFactorySelector.class,
                                    GitLabAiCatalogThirdPartyFlowSelector.class)),
                    Map.entry(
                            GitLabAiCatalogItemVersionSelector.class,
                            Set.<Class<?>>of(
                                    GitLabAiCatalogAgentVersionSelector.class,
                                    GitLabAiCatalogFlowVersionSelector.class,
                                    GitLabAiCatalogSkillVersionSelector.class,
                                    GitLabAiCatalogSoftwareFactoryVersionSelector.class,
                                    GitLabAiCatalogThirdPartyFlowVersionSelector.class)),
                    Map.entry(
                            GitLabAlertManagementIntegrationSelector.class,
                            Set.<Class<?>>of(
                                    GitLabAlertManagementHttpIntegrationSelector.class,
                                    GitLabAlertManagementPrometheusIntegrationSelector.class)),
                    Map.entry(
                            GitLabArtifactCentralPackageSelector.class,
                            Set.<Class<?>>of(
                                    GitLabArtifactCentralDebianPackageSelector.class,
                                    GitLabArtifactCentralGoPackageSelector.class,
                                    GitLabArtifactCentralMavenPackageSelector.class,
                                    GitLabArtifactCentralNpmPackageSelector.class,
                                    GitLabArtifactCentralRpmPackageSelector.class)),
                    Map.entry(
                            GitLabArtifactCentralPackageDetailsSelector.class,
                            Set.<Class<?>>of(
                                    GitLabArtifactCentralDebianPackageDetailsSelector.class,
                                    GitLabArtifactCentralGoPackageDetailsSelector.class,
                                    GitLabArtifactCentralMavenPackageDetailsSelector.class,
                                    GitLabArtifactCentralNpmPackageDetailsSelector.class,
                                    GitLabArtifactCentralRpmPackageDetailsSelector.class)),
                    Map.entry(
                            GitLabArtifactCentralVersionFileSelector.class,
                            Set.<Class<?>>of(
                                    GitLabArtifactCentralMavenVersionFileSelector.class,
                                    GitLabArtifactCentralNpmVersionFileSelector.class)),
                    Map.entry(
                            GitLabCiJobInterfaceSelector.class,
                            Set.<Class<?>>of(GitLabCiJobSelector.class, GitLabCiJobMinimalAccessSelector.class)),
                    Map.entry(
                            GitLabCiJobTokenScopeTargetSelector.class,
                            Set.<Class<?>>of(
                                    GitLabCiJobTokenAccessibleGroupSelector.class,
                                    GitLabCiJobTokenAccessibleProjectSelector.class)),
                    Map.entry(
                            GitLabCiRunnerCloudProvisioningSelector.class,
                            Set.<Class<?>>of(
                                    GitLabCiRunnerGkeProvisioningSelector.class,
                                    GitLabCiRunnerGoogleCloudProvisioningSelector.class)),
                    Map.entry(
                            GitLabCommitSignatureSelector.class,
                            Set.<Class<?>>of(
                                    GitLabGpgSignatureSelector.class,
                                    GitLabSshSignatureSelector.class,
                                    GitLabX509SignatureSelector.class)),
                    Map.entry(
                            GitLabCustomDashboardInterfaceSelector.class,
                            Set.<Class<?>>of(
                                    GitLabCustomDashboardSelector.class, GitLabCustomSystemDashboardSelector.class)),
                    Map.entry(
                            GitLabDependencyLinkMetadataSelector.class,
                            Set.<Class<?>>of(GitLabNugetDependencyLinkMetadataSelector.class)),
                    Map.entry(
                            GitLabEventTargetTypeSelector.class,
                            Set.<Class<?>>of(
                                    GitLabDesignSelector.class,
                                    GitLabIssueSelector.class,
                                    GitLabMergeRequestSelector.class,
                                    GitLabMilestoneSelector.class,
                                    GitLabNoteSelector.class,
                                    GitLabProjectSelector.class,
                                    GitLabSnippetSelector.class,
                                    GitLabUserCoreSelector.class,
                                    GitLabWikiPageSelector.class)),
                    Map.entry(
                            GitLabExpressionValueSelector.class,
                            Set.<Class<?>>of(
                                    GitLabBooleanExpressionSelector.class,
                                    GitLabIntegerExpressionSelector.class,
                                    GitLabStringExpressionSelector.class)),
                    Map.entry(
                            GitLabSubscriptionUsageEventLocationSelector.class,
                            Set.<Class<?>>of(GitLabGroupSelector.class, GitLabProjectSelector.class)),
                    Map.entry(
                            GitLabGoogleCloudArtifactRegistryArtifactSelector.class,
                            Set.<Class<?>>of(GitLabGoogleCloudArtifactRegistryDockerImageSelector.class)),
                    Map.entry(
                            GitLabGoogleCloudArtifactRegistryArtifactDetailsSelector.class,
                            Set.<Class<?>>of(GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelector.class)),
                    Map.entry(
                            GitLabGroupInterfaceSelector.class,
                            Set.<Class<?>>of(GitLabGroupSelector.class, GitLabGroupMinimalAccessSelector.class)),
                    Map.entry(
                            GitLabIssuableSelector.class,
                            Set.<Class<?>>of(
                                    GitLabEpicSelector.class,
                                    GitLabIssueSelector.class,
                                    GitLabMergeRequestSelector.class,
                                    GitLabWorkItemSelector.class)),
                    Map.entry(
                            GitLabJobNeedUnionSelector.class,
                            Set.<Class<?>>of(GitLabCiBuildNeedSelector.class, GitLabCiJobSelector.class)),
                    Map.entry(
                            GitLabMarkdownPathsSelector.class,
                            Set.<Class<?>>of(
                                    GitLabGroupNamespaceMarkdownPathsSelector.class,
                                    GitLabProjectNamespaceMarkdownPathsSelector.class,
                                    GitLabUserNamespaceMarkdownPathsSelector.class)),
                    Map.entry(
                            GitLabMavenTargetUpstreamSelector.class,
                            Set.<Class<?>>of(
                                    GitLabMavenLocalUpstreamSelector.class, GitLabMavenUpstreamSelector.class)),
                    Map.entry(
                            GitLabMemberInterfaceSelector.class,
                            Set.<Class<?>>of(
                                    GitLabGroupMemberSelector.class,
                                    GitLabPendingGroupMemberSelector.class,
                                    GitLabPendingProjectMemberSelector.class,
                                    GitLabProjectMemberSelector.class)),
                    Map.entry(
                            GitLabNamespaceMetadataSelector.class,
                            Set.<Class<?>>of(
                                    GitLabGroupNamespaceMetadataSelector.class,
                                    GitLabProjectNamespaceMetadataSelector.class,
                                    GitLabUserNamespaceMetadataSelector.class)),
                    Map.entry(
                            GitLabNamespaceUnionSelector.class,
                            Set.<Class<?>>of(GitLabCiDeletedNamespaceSelector.class, GitLabNamespaceSelector.class)),
                    Map.entry(
                            GitLabNamespacesLinkPathsSelector.class,
                            Set.<Class<?>>of(
                                    GitLabGroupNamespaceLinksSelector.class,
                                    GitLabProjectNamespaceLinksSelector.class,
                                    GitLabUserNamespaceLinksSelector.class)),
                    Map.entry(
                            GitLabNoteableTypeSelector.class,
                            Set.<Class<?>>of(
                                    GitLabAlertManagementAlertSelector.class,
                                    GitLabCommitSelector.class,
                                    GitLabDesignSelector.class,
                                    GitLabEpicSelector.class,
                                    GitLabIssueSelector.class,
                                    GitLabMergeRequestSelector.class,
                                    GitLabProjectComplianceViolationSelector.class,
                                    GitLabSnippetSelector.class,
                                    GitLabVulnerabilitySelector.class,
                                    GitLabWikiPageSelector.class)),
                    Map.entry(
                            GitLabPackageFileMetadataSelector.class,
                            Set.<Class<?>>of(
                                    GitLabConanFileMetadataSelector.class, GitLabHelmFileMetadataSelector.class)),
                    Map.entry(
                            GitLabPackageMetadataSelector.class,
                            Set.<Class<?>>of(
                                    GitLabComposerMetadataSelector.class,
                                    GitLabConanMetadataSelector.class,
                                    GitLabMavenMetadataSelector.class,
                                    GitLabNugetMetadataSelector.class,
                                    GitLabPypiMetadataSelector.class,
                                    GitLabTerraformModuleMetadataSelector.class)),
                    Map.entry(
                            GitLabPendingMemberInterfaceSelector.class,
                            Set.<Class<?>>of(
                                    GitLabPendingGroupMemberSelector.class, GitLabPendingProjectMemberSelector.class)),
                    Map.entry(
                            GitLabPersonalAccessTokenScopeSelector.class,
                            Set.<Class<?>>of(
                                    GitLabAccessTokenGranularScopeSelector.class,
                                    GitLabAccessTokenLegacyScopeSelector.class)),
                    Map.entry(
                            GitLabPipelineInterfaceSelector.class,
                            Set.<Class<?>>of(GitLabPipelineSelector.class, GitLabPipelineMinimalAccessSelector.class)),
                    Map.entry(
                            GitLabPolicyAttributesUnionSelector.class,
                            Set.<Class<?>>of(
                                    GitLabApprovalPolicyAttributesTypeSelector.class,
                                    GitLabDependencyFirewallPolicyAttributesTypeSelector.class,
                                    GitLabPipelineExecutionPolicyAttributesTypeSelector.class,
                                    GitLabPipelineExecutionScheduledPolicyAttributesTypeSelector.class,
                                    GitLabScanExecutionPolicyAttributesTypeSelector.class,
                                    GitLabVulnerabilityManagementPolicyAttributesTypeSelector.class)),
                    Map.entry(
                            GitLabProjectInterfaceSelector.class,
                            Set.<Class<?>>of(GitLabProjectSelector.class, GitLabProjectMinimalAccessSelector.class)),
                    Map.entry(
                            GitLabRecentlyViewedItemUnionSelector.class,
                            Set.<Class<?>>of(
                                    GitLabEpicSelector.class,
                                    GitLabIssueSelector.class,
                                    GitLabMergeRequestSelector.class,
                                    GitLabWikiPageSelector.class,
                                    GitLabWorkItemSelector.class)),
                    Map.entry(
                            GitLabRegistrableSelector.class,
                            Set.<Class<?>>of(
                                    GitLabAbuseReportUploadRegistrySelector.class,
                                    GitLabAchievementUploadRegistrySelector.class,
                                    GitLabAlertManagementMetricImageUploadRegistrySelector.class,
                                    GitLabAppearanceUploadRegistrySelector.class,
                                    GitLabBulkImportExportUploadUploadRegistrySelector.class,
                                    GitLabCiSecureFileRegistrySelector.class,
                                    GitLabContainerRepositoryRegistrySelector.class,
                                    GitLabDependencyListExportPartUploadRegistrySelector.class,
                                    GitLabDependencyListExportUploadRegistrySelector.class,
                                    GitLabDependencyProxyBlobRegistrySelector.class,
                                    GitLabDependencyProxyManifestRegistrySelector.class,
                                    GitLabDesignManagementActionUploadRegistrySelector.class,
                                    GitLabDesignManagementRepositoryRegistrySelector.class,
                                    GitLabDuoWorkflowsSessionFileRegistrySelector.class,
                                    GitLabGroupUploadRegistrySelector.class,
                                    GitLabGroupWikiRepositoryRegistrySelector.class,
                                    GitLabImportExportUploadUploadRegistrySelector.class,
                                    GitLabIssuableMetricImageUploadRegistrySelector.class,
                                    GitLabJobArtifactRegistrySelector.class,
                                    GitLabLfsObjectRegistrySelector.class,
                                    GitLabMergeRequestDiffRegistrySelector.class,
                                    GitLabOrganizationDetailUploadRegistrySelector.class,
                                    GitLabPackageFileRegistrySelector.class,
                                    GitLabPackagesDebianProjectComponentFileRegistrySelector.class,
                                    GitLabPackagesHelmMetadataCacheRegistrySelector.class,
                                    GitLabPackagesNugetSymbolRegistrySelector.class,
                                    GitLabPagesDeploymentRegistrySelector.class,
                                    GitLabPersonalSnippetUploadRegistrySelector.class,
                                    GitLabPipelineArtifactRegistrySelector.class,
                                    GitLabProjectImportExportRelationExportUploadUploadRegistrySelector.class,
                                    GitLabProjectRepositoryRegistrySelector.class,
                                    GitLabProjectTopicUploadRegistrySelector.class,
                                    GitLabProjectUploadRegistrySelector.class,
                                    GitLabProjectWikiRepositoryRegistrySelector.class,
                                    GitLabSnippetRepositoryRegistrySelector.class,
                                    GitLabTerraformStateVersionRegistrySelector.class,
                                    GitLabUploadRegistrySelector.class,
                                    GitLabUserPermissionExportUploadUploadRegistrySelector.class,
                                    GitLabUserUploadRegistrySelector.class,
                                    GitLabVulnerabilityArchiveExportUploadRegistrySelector.class,
                                    GitLabVulnerabilityExportPartUploadRegistrySelector.class,
                                    GitLabVulnerabilityExportUploadRegistrySelector.class,
                                    GitLabVulnerabilityRemediationUploadRegistrySelector.class)),
                    Map.entry(
                            GitLabScanProfileConfigurationSelector.class,
                            Set.<Class<?>>of(
                                    GitLabAutoRemediationConfigurationSelector.class,
                                    GitLabBusinessLogicConfigurationSelector.class,
                                    GitLabDependencyScanningConfigurationSelector.class,
                                    GitLabSastConfigurationSelector.class,
                                    GitLabSastFalsePositiveConfigurationSelector.class,
                                    GitLabSastVulnerabilityResolutionConfigurationSelector.class,
                                    GitLabSecretDetectionConfigurationSelector.class,
                                    GitLabSecretDetectionFalsePositiveConfigurationSelector.class,
                                    GitLabVulnerabilityEnrichmentConfigurationSelector.class)),
                    Map.entry(
                            GitLabSecurityPolicySourceSelector.class,
                            Set.<Class<?>>of(
                                    GitLabGroupSecurityPolicySourceSelector.class,
                                    GitLabProjectSecurityPolicySourceSelector.class)),
                    Map.entry(
                            GitLabServiceSelector.class,
                            Set.<Class<?>>of(GitLabBaseServiceSelector.class, GitLabJiraServiceSelector.class)),
                    Map.entry(
                            GitLabTodoableSelector.class,
                            Set.<Class<?>>of(
                                    GitLabAddOnUserSelector.class,
                                    GitLabAlertManagementAlertSelector.class,
                                    GitLabAutocompletedUserSelector.class,
                                    GitLabBoardEpicSelector.class,
                                    GitLabCommitSelector.class,
                                    GitLabCountableVulnerabilitySelector.class,
                                    GitLabCurrentUserSelector.class,
                                    GitLabDesignSelector.class,
                                    GitLabDuoWorkflowSelector.class,
                                    GitLabEpicSelector.class,
                                    GitLabEpicIssueSelector.class,
                                    GitLabGroupSelector.class,
                                    GitLabIssueSelector.class,
                                    GitLabKeySelector.class,
                                    GitLabMergeRequestSelector.class,
                                    GitLabMergeRequestAssigneeSelector.class,
                                    GitLabMergeRequestAuthorSelector.class,
                                    GitLabMergeRequestParticipantSelector.class,
                                    GitLabMergeRequestReviewerSelector.class,
                                    GitLabNamespaceSelector.class,
                                    GitLabProjectSelector.class,
                                    GitLabProjectComplianceViolationSelector.class,
                                    GitLabUserCoreSelector.class,
                                    GitLabVulnerabilitySelector.class,
                                    GitLabWikiPageSelector.class,
                                    GitLabWorkItemSelector.class)),
                    Map.entry(
                            GitLabVulnerabilityDetailSelector.class,
                            Set.<Class<?>>of(
                                    GitLabVulnerabilityDetailBaseSelector.class,
                                    GitLabVulnerabilityDetailBooleanSelector.class,
                                    GitLabVulnerabilityDetailCodeSelector.class,
                                    GitLabVulnerabilityDetailCodeFlowsSelector.class,
                                    GitLabVulnerabilityDetailCommitSelector.class,
                                    GitLabVulnerabilityDetailDiffSelector.class,
                                    GitLabVulnerabilityDetailFileLocationSelector.class,
                                    GitLabVulnerabilityDetailIntSelector.class,
                                    GitLabVulnerabilityDetailListSelector.class,
                                    GitLabVulnerabilityDetailMarkdownSelector.class,
                                    GitLabVulnerabilityDetailModuleLocationSelector.class,
                                    GitLabVulnerabilityDetailNamedListSelector.class,
                                    GitLabVulnerabilityDetailTableSelector.class,
                                    GitLabVulnerabilityDetailTextSelector.class,
                                    GitLabVulnerabilityDetailUrlSelector.class)),
                    Map.entry(
                            GitLabVulnerabilityLocationSelector.class,
                            Set.<Class<?>>of(
                                    GitLabVulnerabilityLocationClusterImageScanningSelector.class,
                                    GitLabVulnerabilityLocationContainerScanningSelector.class,
                                    GitLabVulnerabilityLocationCoverageFuzzingSelector.class,
                                    GitLabVulnerabilityLocationDastSelector.class,
                                    GitLabVulnerabilityLocationDependencyScanningSelector.class,
                                    GitLabVulnerabilityLocationGenericSelector.class,
                                    GitLabVulnerabilityLocationSastSelector.class,
                                    GitLabVulnerabilityLocationSecretDetectionSelector.class)),
                    Map.entry(
                            GitLabWorkItemCustomFieldValueSelector.class,
                            Set.<Class<?>>of(
                                    GitLabWorkItemDateFieldValueSelector.class,
                                    GitLabWorkItemNumberFieldValueSelector.class,
                                    GitLabWorkItemSelectFieldValueSelector.class,
                                    GitLabWorkItemTextFieldValueSelector.class)),
                    Map.entry(
                            GitLabWorkItemWidgetSelector.class,
                            Set.<Class<?>>of(
                                    GitLabWorkItemWidgetAgentPlanSelector.class,
                                    GitLabWorkItemWidgetAiSessionSelector.class,
                                    GitLabWorkItemWidgetAssigneesSelector.class,
                                    GitLabWorkItemWidgetAwardEmojiSelector.class,
                                    GitLabWorkItemWidgetColorSelector.class,
                                    GitLabWorkItemWidgetCrmContactsSelector.class,
                                    GitLabWorkItemWidgetCurrentUserTodosSelector.class,
                                    GitLabWorkItemWidgetCustomFieldsSelector.class,
                                    GitLabWorkItemWidgetDecisionLogSelector.class,
                                    GitLabWorkItemWidgetDescriptionSelector.class,
                                    GitLabWorkItemWidgetDesignsSelector.class,
                                    GitLabWorkItemWidgetDevelopmentSelector.class,
                                    GitLabWorkItemWidgetEmailParticipantsSelector.class,
                                    GitLabWorkItemWidgetErrorTrackingSelector.class,
                                    GitLabWorkItemWidgetEscalationPolicySelector.class,
                                    GitLabWorkItemWidgetEscalationStatusSelector.class,
                                    GitLabWorkItemWidgetHealthStatusSelector.class,
                                    GitLabWorkItemWidgetHierarchySelector.class,
                                    GitLabWorkItemWidgetIterationSelector.class,
                                    GitLabWorkItemWidgetLabelsSelector.class,
                                    GitLabWorkItemWidgetLinkedItemsSelector.class,
                                    GitLabWorkItemWidgetLinkedResourcesSelector.class,
                                    GitLabWorkItemWidgetMilestoneSelector.class,
                                    GitLabWorkItemWidgetNotesSelector.class,
                                    GitLabWorkItemWidgetNotificationsSelector.class,
                                    GitLabWorkItemWidgetParticipantsSelector.class,
                                    GitLabWorkItemWidgetProgressSelector.class,
                                    GitLabWorkItemWidgetRequesterSelector.class,
                                    GitLabWorkItemWidgetRequirementLegacySelector.class,
                                    GitLabWorkItemWidgetSeveritySelector.class,
                                    GitLabWorkItemWidgetStartAndDueDateSelector.class,
                                    GitLabWorkItemWidgetStatusSelector.class,
                                    GitLabWorkItemWidgetTestReportsSelector.class,
                                    GitLabWorkItemWidgetTimeTrackingSelector.class,
                                    GitLabWorkItemWidgetVerificationStatusSelector.class,
                                    GitLabWorkItemWidgetVulnerabilitiesSelector.class,
                                    GitLabWorkItemWidgetWeightSelector.class)),
                    Map.entry(
                            GitLabWorkItemWidgetDefinitionSelector.class,
                            Set.<Class<?>>of(
                                    GitLabWorkItemWidgetDefinitionAssigneesSelector.class,
                                    GitLabWorkItemWidgetDefinitionCustomFieldsSelector.class,
                                    GitLabWorkItemWidgetDefinitionGenericSelector.class,
                                    GitLabWorkItemWidgetDefinitionHierarchySelector.class,
                                    GitLabWorkItemWidgetDefinitionLabelsSelector.class,
                                    GitLabWorkItemWidgetDefinitionProgressSelector.class,
                                    GitLabWorkItemWidgetDefinitionStartAndDueDateSelector.class,
                                    GitLabWorkItemWidgetDefinitionStatusSelector.class,
                                    GitLabWorkItemWidgetDefinitionWeightSelector.class))));

    private Selectors() {}

    static GitLabQuerySelector query(final Cursor cursor) {
        return new GitLabQuerySelectorImpl(cursor);
    }

    static GitLabMutationSelector mutation(final Cursor cursor) {
        return new GitLabMutationSelectorImpl(cursor);
    }
}
