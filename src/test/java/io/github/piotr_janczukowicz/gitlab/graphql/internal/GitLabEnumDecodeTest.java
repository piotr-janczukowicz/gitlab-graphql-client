package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenGranularScopeAccess;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentTokenStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAdditionalContextCategory;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAgentIdentityStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiBackgroundToolPermission;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVerificationLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerAuthType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerBlockStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerTransport;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiConversationsThreadsConversationType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCreditsDenialReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiDuoChatUnavailableReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiExternalAgentType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerRunStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionTriggerEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionUsageStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionUsageUnavailableReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceToolRisk;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMessageRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMessageType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryBlockReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryModelStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionErrorCode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiSelfHostedModelProvider;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiSelfHostedModelReleaseState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolActionType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolPermission;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementIntegrationType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPayloadAlertFieldName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPayloadAlertFieldType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementSeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerSourceEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerStatusEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerTypeForStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnthropicComplianceIntegrationDisabledReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnthropicComplianceIntegrationErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApiFuzzingScanMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleBlockageReasonKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralArtifactFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianSigningKeyAlgorithm;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralHealthStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRoleGroupImportSkipReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmSigningKeyAlgorithm;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralTrialNotEligibleReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralTrialState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralUpstreamRepositoryKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpScanType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpSecurityBoundary;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpSeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAutoStopSetting;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAvailabilityEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBlobViewersType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCarStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDeploymentState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDeploymentTransitionState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentTier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutEnvironmentState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutGateState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutStepState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutTransitionState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceHealth;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceVerificationLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigIncludeType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiFreezePeriodStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenScopePolicies;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiPipelineCreationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerCreationMethod;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerCreationState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerJobExecutionStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerUpgradeStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablePotentialSecretReasonKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariableType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationDuoSessionErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationFailureReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationItemState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationRunState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationScanStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationStartErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeFlowNodeType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeQualityDegradationSeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerReportGenerationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceStandardsAdherenceCheckName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceStandardsAdherenceStandard;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceStandardsAdherenceStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceViolationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabConanMetadatumFileTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerExpirationPolicyCadenceEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerExpirationPolicyKeepEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerExpirationPolicyOlderThanEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerProtectionRepositoryRuleAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerProtectionTagRuleAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryCleanupStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardCategory;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardGridHeight;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCvssSeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactorySyncStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryTriggersBuildStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastPreScanVerificationCheckType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastPreScanVerificationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastProfileCadenceUnit;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastScanMethodType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastScanTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfileValidationStatusEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastTargetTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallEnforcementState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallMonitoringReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallRuleType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxyManifestStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentApprovalSummaryStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentTier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsApprovalStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionCopyState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionEvent;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDetailedMergeStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffPositionType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoAvailability;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeReviewLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoMessageKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowDropReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowFailureCategory;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowMergeRequestLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowNoteLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowPipelineLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSourceType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatusGroup;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolCallApprovalMatchType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowTriggerSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkItemLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkflowLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsModelHosting;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEmojiSkinTone;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEntryType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabErrorTrackingStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEscalationRuleStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEventAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExclusionScannerEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExclusionTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExtensionsMarketplaceOptInStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFindingReportsComparerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFunctionalVerificationState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoRegistryClass;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoRegistryLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationTriggerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationVerdict;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyImpactUnavailableReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernSettingPreviewState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretsManagerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHealthStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSourceUserStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableResourceLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueEscalationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJobArtifactFileType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLdapAdminRoleSyncStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabListLimitMetric;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamPatternType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamTargetCoordinate;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMeasurementIdentifier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberAccessLevelName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleAdminPermission;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleStandardPermission;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestConflictStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestReviewState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskAreaResultStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskAssessmentStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskCriteriaLayer;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestWorkItemLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsDashboardListType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeTrainEnforcement;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeabilityCheckIdentifier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeabilityCheckStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOncallRotationUnitEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingPhase;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitServiceState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitTrialState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitTurnOnDenialReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationGroupProjectDisplay;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationGroupProjectSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationUserAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageDependencyType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageManager;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySyncState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesProtectionRuleAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesProtectionRuleAccessLevelForDelete;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesProtectionRulePackageType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPermissionBoundary;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineConfigSourceEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineMergeRequestEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineStatusEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyEnforcementType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScheduleTestRunState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScopeMatchMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolationErrorType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolations;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPrincipalType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceControlStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectFeatureAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretsManagerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPromptInjectionProtectionLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReachabilityType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRegistryState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseAssetLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabResourceGroupsProcessMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabResourceLabelEventAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRiskRating;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastUiComponentSize;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretRotationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagementAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerEntitlementBlockedReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerEntitlementState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategoryEditableState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategoryTemplateType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyRelationType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPreferredLicenseSourceConfiguration;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanEstimateState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileAdvancedSastPartialScan;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileDependencyResolutionJob;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileFalsePositiveConfidence;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileGssMinConfidence;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileImageSuffix;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileRunMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileSecureLogLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileUpgradePolicy;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileVariableValueType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScannerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrackedRefState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrackedRefType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabServiceType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSharedRunnersSetting;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSidebarNavigationMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionHistoryChangeType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMemberErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageBlockedCapType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateProtectionRuleAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateProtectionRuleAllowedFrom;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestCaseStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestReportState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeboxReportErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoActionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoTargetEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrainingUrlRequestStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationFlowStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCalloutFeatureNameEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserFirstDayOfWeek;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserGroupCalloutFeatureName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserPromotionStatusType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamDashboardMetric;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageEvent;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVerificationStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVerificationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityLevelsEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityPipelineIdType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityAutoRemediationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDismissalReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDuoWorkflow;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityExternalIssueLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityFalsePositiveDetectionStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityFindingTokenStatusState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityFunnelFeatureName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityFunnelStepKey;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityFunnelStepStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityGrade;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityIssueLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityManagementBundleTrialState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityResolutionSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityValidityDisplayState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityWorkflowErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityWorkflowItemState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityWorkflowName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityWorkflowStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookAlertStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookBranchFilterStrategy;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemAgentPlanGenerationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemAgentPlanReadinessScoreStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemAiSessionBuildState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDecisionState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusCategoryEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkflowEnvironment;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceLastSyncStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceSyncDefectReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceSyncDefectSubjectKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspaceVariableType;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import tools.jackson.databind.json.JsonMapper;

@UnitTest
class GitLabEnumDecodeTest {

    private static Stream<Arguments> openEnums() {
        return Stream.of(
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum",
                        LeafType.ofEnum(GitLabAccessLevelEnum::of, GitLabAccessLevelEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAccessLevelEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenGranularScopeAccess",
                        LeafType.ofEnum(
                                GitLabAccessTokenGranularScopeAccess::of,
                                GitLabAccessTokenGranularScopeAccess.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAccessTokenGranularScopeAccess.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentTokenStatus",
                        LeafType.ofEnum(GitLabAgentTokenStatus::of, GitLabAgentTokenStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAgentTokenStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAdditionalContextCategory",
                        LeafType.ofEnum(
                                GitLabAiAdditionalContextCategory::of, GitLabAiAdditionalContextCategory.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiAdditionalContextCategory.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAgentIdentityStatus",
                        LeafType.ofEnum(GitLabAiAgentIdentityStatus::of, GitLabAiAgentIdentityStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiAgentIdentityStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiBackgroundToolPermission",
                        LeafType.ofEnum(
                                GitLabAiBackgroundToolPermission::of, GitLabAiBackgroundToolPermission.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiBackgroundToolPermission.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerKind",
                        LeafType.ofEnum(
                                GitLabAiCatalogItemConsumerKind::of, GitLabAiCatalogItemConsumerKind.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiCatalogItemConsumerKind.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemType",
                        LeafType.ofEnum(GitLabAiCatalogItemType::of, GitLabAiCatalogItemType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiCatalogItemType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVerificationLevel",
                        LeafType.ofEnum(
                                GitLabAiCatalogItemVerificationLevel::of,
                                GitLabAiCatalogItemVerificationLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiCatalogItemVerificationLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVisibility",
                        LeafType.ofEnum(GitLabAiCatalogItemVisibility::of, GitLabAiCatalogItemVisibility.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiCatalogItemVisibility.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerAuthType",
                        LeafType.ofEnum(
                                GitLabAiCatalogMcpServerAuthType::of, GitLabAiCatalogMcpServerAuthType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiCatalogMcpServerAuthType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerBlockStatus",
                        LeafType.ofEnum(
                                GitLabAiCatalogMcpServerBlockStatus::of,
                                GitLabAiCatalogMcpServerBlockStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiCatalogMcpServerBlockStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerTransport",
                        LeafType.ofEnum(
                                GitLabAiCatalogMcpServerTransport::of, GitLabAiCatalogMcpServerTransport.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiCatalogMcpServerTransport.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiConversationsThreadsConversationType",
                        LeafType.ofEnum(
                                GitLabAiConversationsThreadsConversationType::of,
                                GitLabAiConversationsThreadsConversationType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiConversationsThreadsConversationType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCreditsDenialReason",
                        LeafType.ofEnum(GitLabAiCreditsDenialReason::of, GitLabAiCreditsDenialReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiCreditsDenialReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiDuoChatUnavailableReason",
                        LeafType.ofEnum(
                                GitLabAiDuoChatUnavailableReason::of, GitLabAiDuoChatUnavailableReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiDuoChatUnavailableReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiExternalAgentType",
                        LeafType.ofEnum(GitLabAiExternalAgentType::of, GitLabAiExternalAgentType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiExternalAgentType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerErrorReason",
                        LeafType.ofEnum(
                                GitLabAiFlowTriggerErrorReason::of, GitLabAiFlowTriggerErrorReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiFlowTriggerErrorReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerEventType",
                        LeafType.ofEnum(GitLabAiFlowTriggerEventType::of, GitLabAiFlowTriggerEventType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiFlowTriggerEventType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerRunStatus",
                        LeafType.ofEnum(GitLabAiFlowTriggerRunStatus::of, GitLabAiFlowTriggerRunStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiFlowTriggerRunStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionSource",
                        LeafType.ofEnum(
                                GitLabAiGovernanceSessionSource::of, GitLabAiGovernanceSessionSource.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiGovernanceSessionSource.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionTriggerEventType",
                        LeafType.ofEnum(
                                GitLabAiGovernanceSessionTriggerEventType::of,
                                GitLabAiGovernanceSessionTriggerEventType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiGovernanceSessionTriggerEventType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionUsageStatus",
                        LeafType.ofEnum(
                                GitLabAiGovernanceSessionUsageStatus::of,
                                GitLabAiGovernanceSessionUsageStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiGovernanceSessionUsageStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionUsageUnavailableReason",
                        LeafType.ofEnum(
                                GitLabAiGovernanceSessionUsageUnavailableReason::of,
                                GitLabAiGovernanceSessionUsageUnavailableReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiGovernanceSessionUsageUnavailableReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceToolRisk",
                        LeafType.ofEnum(GitLabAiGovernanceToolRisk::of, GitLabAiGovernanceToolRisk.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiGovernanceToolRisk.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMessageRole",
                        LeafType.ofEnum(GitLabAiMessageRole::of, GitLabAiMessageRole.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiMessageRole.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMessageType",
                        LeafType.ofEnum(GitLabAiMessageType::of, GitLabAiMessageType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiMessageType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryBlockReason",
                        LeafType.ofEnum(
                                GitLabAiModelBoundaryBlockReason::of, GitLabAiModelBoundaryBlockReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiModelBoundaryBlockReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryModelStatus",
                        LeafType.ofEnum(
                                GitLabAiModelBoundaryModelStatus::of, GitLabAiModelBoundaryModelStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiModelBoundaryModelStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionErrorCode",
                        LeafType.ofEnum(
                                GitLabAiModelSelectionErrorCode::of, GitLabAiModelSelectionErrorCode.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiModelSelectionErrorCode.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiSelfHostedModelProvider",
                        LeafType.ofEnum(
                                GitLabAiSelfHostedModelProvider::of, GitLabAiSelfHostedModelProvider.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiSelfHostedModelProvider.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiSelfHostedModelReleaseState",
                        LeafType.ofEnum(
                                GitLabAiSelfHostedModelReleaseState::of,
                                GitLabAiSelfHostedModelReleaseState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiSelfHostedModelReleaseState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolActionType",
                        LeafType.ofEnum(GitLabAiToolActionType::of, GitLabAiToolActionType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiToolActionType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolPermission",
                        LeafType.ofEnum(GitLabAiToolPermission::of, GitLabAiToolPermission.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiToolPermission.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolSource",
                        LeafType.ofEnum(GitLabAiToolSource::of, GitLabAiToolSource.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiToolSource.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageEventType",
                        LeafType.ofEnum(GitLabAiUsageEventType::of, GitLabAiUsageEventType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAiUsageEventType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementIntegrationType",
                        LeafType.ofEnum(
                                GitLabAlertManagementIntegrationType::of,
                                GitLabAlertManagementIntegrationType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAlertManagementIntegrationType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPayloadAlertFieldName",
                        LeafType.ofEnum(
                                GitLabAlertManagementPayloadAlertFieldName::of,
                                GitLabAlertManagementPayloadAlertFieldName.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAlertManagementPayloadAlertFieldName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPayloadAlertFieldType",
                        LeafType.ofEnum(
                                GitLabAlertManagementPayloadAlertFieldType::of,
                                GitLabAlertManagementPayloadAlertFieldType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAlertManagementPayloadAlertFieldType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementSeverity",
                        LeafType.ofEnum(GitLabAlertManagementSeverity::of, GitLabAlertManagementSeverity.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAlertManagementSeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementStatus",
                        LeafType.ofEnum(GitLabAlertManagementStatus::of, GitLabAlertManagementStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAlertManagementStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerSourceEnum",
                        LeafType.ofEnum(GitLabAnalyzerSourceEnum::of, GitLabAnalyzerSourceEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAnalyzerSourceEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerStatusEnum",
                        LeafType.ofEnum(GitLabAnalyzerStatusEnum::of, GitLabAnalyzerStatusEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAnalyzerStatusEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerTypeForStatus",
                        LeafType.ofEnum(GitLabAnalyzerTypeForStatus::of, GitLabAnalyzerTypeForStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAnalyzerTypeForStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnthropicComplianceIntegrationDisabledReason",
                        LeafType.ofEnum(
                                GitLabAnthropicComplianceIntegrationDisabledReason::of,
                                GitLabAnthropicComplianceIntegrationDisabledReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAnthropicComplianceIntegrationDisabledReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnthropicComplianceIntegrationErrorReason",
                        LeafType.ofEnum(
                                GitLabAnthropicComplianceIntegrationErrorReason::of,
                                GitLabAnthropicComplianceIntegrationErrorReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAnthropicComplianceIntegrationErrorReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApiFuzzingScanMode",
                        LeafType.ofEnum(GitLabApiFuzzingScanMode::of, GitLabApiFuzzingScanMode.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabApiFuzzingScanMode.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalReportType",
                        LeafType.ofEnum(GitLabApprovalReportType::of, GitLabApprovalReportType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabApprovalReportType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleBlockageReasonKind",
                        LeafType.ofEnum(
                                GitLabApprovalRuleBlockageReasonKind::of,
                                GitLabApprovalRuleBlockageReasonKind.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabApprovalRuleBlockageReasonKind.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleType",
                        LeafType.ofEnum(GitLabApprovalRuleType::of, GitLabApprovalRuleType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabApprovalRuleType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralArtifactFilter",
                        LeafType.ofEnum(
                                GitLabArtifactCentralArtifactFilter::of,
                                GitLabArtifactCentralArtifactFilter.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabArtifactCentralArtifactFilter.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianSigningKeyAlgorithm",
                        LeafType.ofEnum(
                                GitLabArtifactCentralDebianSigningKeyAlgorithm::of,
                                GitLabArtifactCentralDebianSigningKeyAlgorithm.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabArtifactCentralDebianSigningKeyAlgorithm.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralHealthStatus",
                        LeafType.ofEnum(
                                GitLabArtifactCentralHealthStatus::of, GitLabArtifactCentralHealthStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabArtifactCentralHealthStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryFormat",
                        LeafType.ofEnum(
                                GitLabArtifactCentralRepositoryFormat::of,
                                GitLabArtifactCentralRepositoryFormat.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabArtifactCentralRepositoryFormat.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryKind",
                        LeafType.ofEnum(
                                GitLabArtifactCentralRepositoryKind::of,
                                GitLabArtifactCentralRepositoryKind.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabArtifactCentralRepositoryKind.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryVisibility",
                        LeafType.ofEnum(
                                GitLabArtifactCentralRepositoryVisibility::of,
                                GitLabArtifactCentralRepositoryVisibility.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabArtifactCentralRepositoryVisibility.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRole",
                        LeafType.ofEnum(GitLabArtifactCentralRole::of, GitLabArtifactCentralRole.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabArtifactCentralRole.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRoleGroupImportSkipReason",
                        LeafType.ofEnum(
                                GitLabArtifactCentralRoleGroupImportSkipReason::of,
                                GitLabArtifactCentralRoleGroupImportSkipReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabArtifactCentralRoleGroupImportSkipReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmSigningKeyAlgorithm",
                        LeafType.ofEnum(
                                GitLabArtifactCentralRpmSigningKeyAlgorithm::of,
                                GitLabArtifactCentralRpmSigningKeyAlgorithm.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabArtifactCentralRpmSigningKeyAlgorithm.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralTrialNotEligibleReason",
                        LeafType.ofEnum(
                                GitLabArtifactCentralTrialNotEligibleReason::of,
                                GitLabArtifactCentralTrialNotEligibleReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabArtifactCentralTrialNotEligibleReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralTrialState",
                        LeafType.ofEnum(
                                GitLabArtifactCentralTrialState::of, GitLabArtifactCentralTrialState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabArtifactCentralTrialState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralUpstreamRepositoryKind",
                        LeafType.ofEnum(
                                GitLabArtifactCentralUpstreamRepositoryKind::of,
                                GitLabArtifactCentralUpstreamRepositoryKind.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabArtifactCentralUpstreamRepositoryKind.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpScanType",
                        LeafType.ofEnum(GitLabAscpScanType::of, GitLabAscpScanType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAscpScanType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpSecurityBoundary",
                        LeafType.ofEnum(GitLabAscpSecurityBoundary::of, GitLabAscpSecurityBoundary.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAscpSecurityBoundary.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpSeverity",
                        LeafType.ofEnum(GitLabAscpSeverity::of, GitLabAscpSeverity.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAscpSeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAutoStopSetting",
                        LeafType.ofEnum(GitLabAutoStopSetting::of, GitLabAutoStopSetting.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAutoStopSetting.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAvailabilityEnum",
                        LeafType.ofEnum(GitLabAvailabilityEnum::of, GitLabAvailabilityEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabAvailabilityEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBlobViewersType",
                        LeafType.ofEnum(GitLabBlobViewersType::of, GitLabBlobViewersType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabBlobViewersType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCarStatus",
                        LeafType.ofEnum(GitLabCarStatus::of, GitLabCarStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCarStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationLinkType",
                        LeafType.ofEnum(GitLabCdApplicationLinkType::of, GitLabCdApplicationLinkType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCdApplicationLinkType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationStatus",
                        LeafType.ofEnum(GitLabCdApplicationStatus::of, GitLabCdApplicationStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCdApplicationStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDeploymentState",
                        LeafType.ofEnum(GitLabCdDeploymentState::of, GitLabCdDeploymentState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCdDeploymentState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDeploymentTransitionState",
                        LeafType.ofEnum(
                                GitLabCdDeploymentTransitionState::of, GitLabCdDeploymentTransitionState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCdDeploymentTransitionState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentTier",
                        LeafType.ofEnum(GitLabCdEnvironmentTier::of, GitLabCdEnvironmentTier.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCdEnvironmentTier.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutEnvironmentState",
                        LeafType.ofEnum(
                                GitLabCdRolloutEnvironmentState::of, GitLabCdRolloutEnvironmentState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCdRolloutEnvironmentState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutGateState",
                        LeafType.ofEnum(GitLabCdRolloutGateState::of, GitLabCdRolloutGateState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCdRolloutGateState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutState",
                        LeafType.ofEnum(GitLabCdRolloutState::of, GitLabCdRolloutState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCdRolloutState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutStepState",
                        LeafType.ofEnum(GitLabCdRolloutStepState::of, GitLabCdRolloutStepState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCdRolloutStepState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutTransitionState",
                        LeafType.ofEnum(
                                GitLabCdRolloutTransitionState::of, GitLabCdRolloutTransitionState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCdRolloutTransitionState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceHealth",
                        LeafType.ofEnum(GitLabCdServiceHealth::of, GitLabCdServiceHealth.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCdServiceHealth.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetStatus",
                        LeafType.ofEnum(GitLabCdVersionSetStatus::of, GitLabCdVersionSetStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCdVersionSetStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceVerificationLevel",
                        LeafType.ofEnum(
                                GitLabCiCatalogResourceVerificationLevel::of,
                                GitLabCiCatalogResourceVerificationLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiCatalogResourceVerificationLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigIncludeType",
                        LeafType.ofEnum(GitLabCiConfigIncludeType::of, GitLabCiConfigIncludeType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiConfigIncludeType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigStatus",
                        LeafType.ofEnum(GitLabCiConfigStatus::of, GitLabCiConfigStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiConfigStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiFreezePeriodStatus",
                        LeafType.ofEnum(GitLabCiFreezePeriodStatus::of, GitLabCiFreezePeriodStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiFreezePeriodStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsType",
                        LeafType.ofEnum(GitLabCiInputsType::of, GitLabCiInputsType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiInputsType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobKind",
                        LeafType.ofEnum(GitLabCiJobKind::of, GitLabCiJobKind.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiJobKind.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobStatus",
                        LeafType.ofEnum(GitLabCiJobStatus::of, GitLabCiJobStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiJobStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenScopePolicies",
                        LeafType.ofEnum(GitLabCiJobTokenScopePolicies::of, GitLabCiJobTokenScopePolicies.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiJobTokenScopePolicies.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiPipelineCreationStatus",
                        LeafType.ofEnum(
                                GitLabCiPipelineCreationStatus::of, GitLabCiPipelineCreationStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiPipelineCreationStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerAccessLevel",
                        LeafType.ofEnum(GitLabCiRunnerAccessLevel::of, GitLabCiRunnerAccessLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiRunnerAccessLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerCreationMethod",
                        LeafType.ofEnum(GitLabCiRunnerCreationMethod::of, GitLabCiRunnerCreationMethod.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiRunnerCreationMethod.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerCreationState",
                        LeafType.ofEnum(GitLabCiRunnerCreationState::of, GitLabCiRunnerCreationState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiRunnerCreationState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerJobExecutionStatus",
                        LeafType.ofEnum(
                                GitLabCiRunnerJobExecutionStatus::of, GitLabCiRunnerJobExecutionStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiRunnerJobExecutionStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerStatus",
                        LeafType.ofEnum(GitLabCiRunnerStatus::of, GitLabCiRunnerStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiRunnerStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerType",
                        LeafType.ofEnum(GitLabCiRunnerType::of, GitLabCiRunnerType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiRunnerType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerUpgradeStatus",
                        LeafType.ofEnum(GitLabCiRunnerUpgradeStatus::of, GitLabCiRunnerUpgradeStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiRunnerUpgradeStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablePotentialSecretReasonKind",
                        LeafType.ofEnum(
                                GitLabCiVariablePotentialSecretReasonKind::of,
                                GitLabCiVariablePotentialSecretReasonKind.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiVariablePotentialSecretReasonKind.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariableType",
                        LeafType.ofEnum(GitLabCiVariableType::of, GitLabCiVariableType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiVariableType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationDuoSessionErrorReason",
                        LeafType.ofEnum(
                                GitLabCiVariablesSecretsMigrationDuoSessionErrorReason::of,
                                GitLabCiVariablesSecretsMigrationDuoSessionErrorReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiVariablesSecretsMigrationDuoSessionErrorReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationFailureReason",
                        LeafType.ofEnum(
                                GitLabCiVariablesSecretsMigrationFailureReason::of,
                                GitLabCiVariablesSecretsMigrationFailureReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiVariablesSecretsMigrationFailureReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationItemState",
                        LeafType.ofEnum(
                                GitLabCiVariablesSecretsMigrationItemState::of,
                                GitLabCiVariablesSecretsMigrationItemState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiVariablesSecretsMigrationItemState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationRunState",
                        LeafType.ofEnum(
                                GitLabCiVariablesSecretsMigrationRunState::of,
                                GitLabCiVariablesSecretsMigrationRunState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiVariablesSecretsMigrationRunState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationScanStatus",
                        LeafType.ofEnum(
                                GitLabCiVariablesSecretsMigrationScanStatus::of,
                                GitLabCiVariablesSecretsMigrationScanStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiVariablesSecretsMigrationScanStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationStartErrorReason",
                        LeafType.ofEnum(
                                GitLabCiVariablesSecretsMigrationStartErrorReason::of,
                                GitLabCiVariablesSecretsMigrationStartErrorReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCiVariablesSecretsMigrationStartErrorReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeFlowNodeType",
                        LeafType.ofEnum(GitLabCodeFlowNodeType::of, GitLabCodeFlowNodeType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCodeFlowNodeType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeQualityDegradationSeverity",
                        LeafType.ofEnum(
                                GitLabCodeQualityDegradationSeverity::of,
                                GitLabCodeQualityDegradationSeverity.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCodeQualityDegradationSeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerReportGenerationStatus",
                        LeafType.ofEnum(
                                GitLabCodequalityReportsComparerReportGenerationStatus::of,
                                GitLabCodequalityReportsComparerReportGenerationStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCodequalityReportsComparerReportGenerationStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerStatus",
                        LeafType.ofEnum(
                                GitLabCodequalityReportsComparerStatus::of,
                                GitLabCodequalityReportsComparerStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCodequalityReportsComparerStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceStandardsAdherenceCheckName",
                        LeafType.ofEnum(
                                GitLabComplianceStandardsAdherenceCheckName::of,
                                GitLabComplianceStandardsAdherenceCheckName.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabComplianceStandardsAdherenceCheckName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceStandardsAdherenceStandard",
                        LeafType.ofEnum(
                                GitLabComplianceStandardsAdherenceStandard::of,
                                GitLabComplianceStandardsAdherenceStandard.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabComplianceStandardsAdherenceStandard.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceStandardsAdherenceStatus",
                        LeafType.ofEnum(
                                GitLabComplianceStandardsAdherenceStatus::of,
                                GitLabComplianceStandardsAdherenceStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabComplianceStandardsAdherenceStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceViolationStatus",
                        LeafType.ofEnum(
                                GitLabComplianceViolationStatus::of, GitLabComplianceViolationStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabComplianceViolationStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabConanMetadatumFileTypeEnum",
                        LeafType.ofEnum(
                                GitLabConanMetadatumFileTypeEnum::of, GitLabConanMetadatumFileTypeEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabConanMetadatumFileTypeEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerExpirationPolicyCadenceEnum",
                        LeafType.ofEnum(
                                GitLabContainerExpirationPolicyCadenceEnum::of,
                                GitLabContainerExpirationPolicyCadenceEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabContainerExpirationPolicyCadenceEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerExpirationPolicyKeepEnum",
                        LeafType.ofEnum(
                                GitLabContainerExpirationPolicyKeepEnum::of,
                                GitLabContainerExpirationPolicyKeepEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabContainerExpirationPolicyKeepEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerExpirationPolicyOlderThanEnum",
                        LeafType.ofEnum(
                                GitLabContainerExpirationPolicyOlderThanEnum::of,
                                GitLabContainerExpirationPolicyOlderThanEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabContainerExpirationPolicyOlderThanEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerProtectionRepositoryRuleAccessLevel",
                        LeafType.ofEnum(
                                GitLabContainerProtectionRepositoryRuleAccessLevel::of,
                                GitLabContainerProtectionRepositoryRuleAccessLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabContainerProtectionRepositoryRuleAccessLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerProtectionTagRuleAccessLevel",
                        LeafType.ofEnum(
                                GitLabContainerProtectionTagRuleAccessLevel::of,
                                GitLabContainerProtectionTagRuleAccessLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabContainerProtectionTagRuleAccessLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryCleanupStatus",
                        LeafType.ofEnum(
                                GitLabContainerRepositoryCleanupStatus::of,
                                GitLabContainerRepositoryCleanupStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabContainerRepositoryCleanupStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryStatus",
                        LeafType.ofEnum(
                                GitLabContainerRepositoryStatus::of, GitLabContainerRepositoryStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabContainerRepositoryStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldType",
                        LeafType.ofEnum(GitLabCustomFieldType::of, GitLabCustomFieldType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCustomFieldType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardCategory",
                        LeafType.ofEnum(
                                GitLabCustomizableDashboardCategory::of,
                                GitLabCustomizableDashboardCategory.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCustomizableDashboardCategory.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardGridHeight",
                        LeafType.ofEnum(
                                GitLabCustomizableDashboardGridHeight::of,
                                GitLabCustomizableDashboardGridHeight.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCustomizableDashboardGridHeight.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCvssSeverity",
                        LeafType.ofEnum(GitLabCvssSeverity::of, GitLabCvssSeverity.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabCvssSeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactorySyncStatus",
                        LeafType.ofEnum(GitLabDapFactorySyncStatus::of, GitLabDapFactorySyncStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDapFactorySyncStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryTriggersBuildStatus",
                        LeafType.ofEnum(
                                GitLabDapFactoryTriggersBuildStatus::of,
                                GitLabDapFactoryTriggersBuildStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDapFactoryTriggersBuildStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastPreScanVerificationCheckType",
                        LeafType.ofEnum(
                                GitLabDastPreScanVerificationCheckType::of,
                                GitLabDastPreScanVerificationCheckType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDastPreScanVerificationCheckType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastPreScanVerificationStatus",
                        LeafType.ofEnum(
                                GitLabDastPreScanVerificationStatus::of,
                                GitLabDastPreScanVerificationStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDastPreScanVerificationStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastProfileCadenceUnit",
                        LeafType.ofEnum(GitLabDastProfileCadenceUnit::of, GitLabDastProfileCadenceUnit.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDastProfileCadenceUnit.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastScanMethodType",
                        LeafType.ofEnum(GitLabDastScanMethodType::of, GitLabDastScanMethodType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDastScanMethodType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastScanTypeEnum",
                        LeafType.ofEnum(GitLabDastScanTypeEnum::of, GitLabDastScanTypeEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDastScanTypeEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfileValidationStatusEnum",
                        LeafType.ofEnum(
                                GitLabDastSiteProfileValidationStatusEnum::of,
                                GitLabDastSiteProfileValidationStatusEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDastSiteProfileValidationStatusEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastTargetTypeEnum",
                        LeafType.ofEnum(GitLabDastTargetTypeEnum::of, GitLabDastTargetTypeEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDastTargetTypeEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallEnforcementState",
                        LeafType.ofEnum(
                                GitLabDependencyFirewallEnforcementState::of,
                                GitLabDependencyFirewallEnforcementState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDependencyFirewallEnforcementState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallMonitoringReason",
                        LeafType.ofEnum(
                                GitLabDependencyFirewallMonitoringReason::of,
                                GitLabDependencyFirewallMonitoringReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDependencyFirewallMonitoringReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallRuleType",
                        LeafType.ofEnum(
                                GitLabDependencyFirewallRuleType::of, GitLabDependencyFirewallRuleType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDependencyFirewallRuleType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallStatus",
                        LeafType.ofEnum(
                                GitLabDependencyFirewallStatus::of, GitLabDependencyFirewallStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDependencyFirewallStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxyManifestStatus",
                        LeafType.ofEnum(
                                GitLabDependencyProxyManifestStatus::of,
                                GitLabDependencyProxyManifestStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDependencyProxyManifestStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentApprovalSummaryStatus",
                        LeafType.ofEnum(
                                GitLabDeploymentApprovalSummaryStatus::of,
                                GitLabDeploymentApprovalSummaryStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDeploymentApprovalSummaryStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentStatus",
                        LeafType.ofEnum(GitLabDeploymentStatus::of, GitLabDeploymentStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDeploymentStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentTier",
                        LeafType.ofEnum(GitLabDeploymentTier::of, GitLabDeploymentTier.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDeploymentTier.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsApprovalStatus",
                        LeafType.ofEnum(
                                GitLabDeploymentsApprovalStatus::of, GitLabDeploymentsApprovalStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDeploymentsApprovalStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionCopyState",
                        LeafType.ofEnum(
                                GitLabDesignCollectionCopyState::of, GitLabDesignCollectionCopyState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDesignCollectionCopyState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionEvent",
                        LeafType.ofEnum(GitLabDesignVersionEvent::of, GitLabDesignVersionEvent.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDesignVersionEvent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDetailedMergeStatus",
                        LeafType.ofEnum(GitLabDetailedMergeStatus::of, GitLabDetailedMergeStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDetailedMergeStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffPositionType",
                        LeafType.ofEnum(GitLabDiffPositionType::of, GitLabDiffPositionType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDiffPositionType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoAvailability",
                        LeafType.ofEnum(GitLabDuoAvailability::of, GitLabDuoAvailability.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDuoAvailability.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeReviewLevel",
                        LeafType.ofEnum(GitLabDuoCodeReviewLevel::of, GitLabDuoCodeReviewLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDuoCodeReviewLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoMessageKind",
                        LeafType.ofEnum(GitLabDuoMessageKind::of, GitLabDuoMessageKind.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDuoMessageKind.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction",
                        LeafType.ofEnum(
                                GitLabDuoWorkflowAgentSessionAction::of,
                                GitLabDuoWorkflowAgentSessionAction.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDuoWorkflowAgentSessionAction.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowDropReason",
                        LeafType.ofEnum(GitLabDuoWorkflowDropReason::of, GitLabDuoWorkflowDropReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDuoWorkflowDropReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowFailureCategory",
                        LeafType.ofEnum(
                                GitLabDuoWorkflowFailureCategory::of, GitLabDuoWorkflowFailureCategory.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDuoWorkflowFailureCategory.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowMergeRequestLinkType",
                        LeafType.ofEnum(
                                GitLabDuoWorkflowMergeRequestLinkType::of,
                                GitLabDuoWorkflowMergeRequestLinkType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDuoWorkflowMergeRequestLinkType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowNoteLinkType",
                        LeafType.ofEnum(GitLabDuoWorkflowNoteLinkType::of, GitLabDuoWorkflowNoteLinkType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDuoWorkflowNoteLinkType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowPipelineLinkType",
                        LeafType.ofEnum(
                                GitLabDuoWorkflowPipelineLinkType::of, GitLabDuoWorkflowPipelineLinkType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDuoWorkflowPipelineLinkType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSourceType",
                        LeafType.ofEnum(GitLabDuoWorkflowSourceType::of, GitLabDuoWorkflowSourceType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDuoWorkflowSourceType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatus",
                        LeafType.ofEnum(GitLabDuoWorkflowStatus::of, GitLabDuoWorkflowStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDuoWorkflowStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatusGroup",
                        LeafType.ofEnum(GitLabDuoWorkflowStatusGroup::of, GitLabDuoWorkflowStatusGroup.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDuoWorkflowStatusGroup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolCallApprovalMatchType",
                        LeafType.ofEnum(
                                GitLabDuoWorkflowToolCallApprovalMatchType::of,
                                GitLabDuoWorkflowToolCallApprovalMatchType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDuoWorkflowToolCallApprovalMatchType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowTriggerSource",
                        LeafType.ofEnum(
                                GitLabDuoWorkflowTriggerSource::of, GitLabDuoWorkflowTriggerSource.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDuoWorkflowTriggerSource.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkItemLinkType",
                        LeafType.ofEnum(
                                GitLabDuoWorkflowWorkItemLinkType::of, GitLabDuoWorkflowWorkItemLinkType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDuoWorkflowWorkItemLinkType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkflowLinkType",
                        LeafType.ofEnum(
                                GitLabDuoWorkflowWorkflowLinkType::of, GitLabDuoWorkflowWorkflowLinkType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDuoWorkflowWorkflowLinkType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsModelHosting",
                        LeafType.ofEnum(
                                GitLabDuoWorkflowsModelHosting::of, GitLabDuoWorkflowsModelHosting.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabDuoWorkflowsModelHosting.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEmojiSkinTone",
                        LeafType.ofEnum(GitLabEmojiSkinTone::of, GitLabEmojiSkinTone.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabEmojiSkinTone.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEntryType",
                        LeafType.ofEnum(GitLabEntryType::of, GitLabEntryType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabEntryType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicState",
                        LeafType.ofEnum(GitLabEpicState::of, GitLabEpicState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabEpicState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabErrorTrackingStatus",
                        LeafType.ofEnum(GitLabErrorTrackingStatus::of, GitLabErrorTrackingStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabErrorTrackingStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEscalationRuleStatus",
                        LeafType.ofEnum(GitLabEscalationRuleStatus::of, GitLabEscalationRuleStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabEscalationRuleStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEventAction",
                        LeafType.ofEnum(GitLabEventAction::of, GitLabEventAction.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabEventAction.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExclusionScannerEnum",
                        LeafType.ofEnum(GitLabExclusionScannerEnum::of, GitLabExclusionScannerEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabExclusionScannerEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExclusionTypeEnum",
                        LeafType.ofEnum(GitLabExclusionTypeEnum::of, GitLabExclusionTypeEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabExclusionTypeEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExtensionsMarketplaceOptInStatus",
                        LeafType.ofEnum(
                                GitLabExtensionsMarketplaceOptInStatus::of,
                                GitLabExtensionsMarketplaceOptInStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabExtensionsMarketplaceOptInStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFindingReportsComparerStatus",
                        LeafType.ofEnum(
                                GitLabFindingReportsComparerStatus::of,
                                GitLabFindingReportsComparerStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabFindingReportsComparerStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFunctionalVerificationState",
                        LeafType.ofEnum(
                                GitLabFunctionalVerificationState::of, GitLabFunctionalVerificationState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabFunctionalVerificationState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoRegistryClass",
                        LeafType.ofEnum(GitLabGeoRegistryClass::of, GitLabGeoRegistryClass.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabGeoRegistryClass.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoRegistryLinkType",
                        LeafType.ofEnum(GitLabGeoRegistryLinkType::of, GitLabGeoRegistryLinkType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabGeoRegistryLinkType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationMode",
                        LeafType.ofEnum(
                                GitLabGovernPolicyEvaluationMode::of, GitLabGovernPolicyEvaluationMode.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabGovernPolicyEvaluationMode.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationTriggerType",
                        LeafType.ofEnum(
                                GitLabGovernPolicyEvaluationTriggerType::of,
                                GitLabGovernPolicyEvaluationTriggerType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabGovernPolicyEvaluationTriggerType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationVerdict",
                        LeafType.ofEnum(
                                GitLabGovernPolicyEvaluationVerdict::of,
                                GitLabGovernPolicyEvaluationVerdict.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabGovernPolicyEvaluationVerdict.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyImpactUnavailableReason",
                        LeafType.ofEnum(
                                GitLabGovernPolicyImpactUnavailableReason::of,
                                GitLabGovernPolicyImpactUnavailableReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabGovernPolicyImpactUnavailableReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernSettingPreviewState",
                        LeafType.ofEnum(
                                GitLabGovernSettingPreviewState::of, GitLabGovernSettingPreviewState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabGovernSettingPreviewState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretsManagerStatus",
                        LeafType.ofEnum(
                                GitLabGroupSecretsManagerStatus::of, GitLabGroupSecretsManagerStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabGroupSecretsManagerStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHealthStatus",
                        LeafType.ofEnum(GitLabHealthStatus::of, GitLabHealthStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabHealthStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSource",
                        LeafType.ofEnum(GitLabImportSource::of, GitLabImportSource.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabImportSource.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSourceUserStatus",
                        LeafType.ofEnum(GitLabImportSourceUserStatus::of, GitLabImportSourceUserStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabImportSourceUserStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableResourceLinkType",
                        LeafType.ofEnum(
                                GitLabIssuableResourceLinkType::of, GitLabIssuableResourceLinkType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabIssuableResourceLinkType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSeverity",
                        LeafType.ofEnum(GitLabIssuableSeverity::of, GitLabIssuableSeverity.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabIssuableSeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueEscalationStatus",
                        LeafType.ofEnum(GitLabIssueEscalationStatus::of, GitLabIssueEscalationStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabIssueEscalationStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSort",
                        LeafType.ofEnum(GitLabIssueSort::of, GitLabIssueSort.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabIssueSort.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueState",
                        LeafType.ofEnum(GitLabIssueState::of, GitLabIssueState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabIssueState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueType",
                        LeafType.ofEnum(GitLabIssueType::of, GitLabIssueType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabIssueType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationState",
                        LeafType.ofEnum(GitLabIterationState::of, GitLabIterationState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabIterationState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJobArtifactFileType",
                        LeafType.ofEnum(GitLabJobArtifactFileType::of, GitLabJobArtifactFileType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabJobArtifactFileType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLdapAdminRoleSyncStatus",
                        LeafType.ofEnum(GitLabLdapAdminRoleSyncStatus::of, GitLabLdapAdminRoleSyncStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabLdapAdminRoleSyncStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabListLimitMetric",
                        LeafType.ofEnum(GitLabListLimitMetric::of, GitLabListLimitMetric.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabListLimitMetric.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamPatternType",
                        LeafType.ofEnum(
                                GitLabMavenUpstreamPatternType::of, GitLabMavenUpstreamPatternType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMavenUpstreamPatternType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamTargetCoordinate",
                        LeafType.ofEnum(
                                GitLabMavenUpstreamTargetCoordinate::of,
                                GitLabMavenUpstreamTargetCoordinate.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMavenUpstreamTargetCoordinate.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMeasurementIdentifier",
                        LeafType.ofEnum(GitLabMeasurementIdentifier::of, GitLabMeasurementIdentifier.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMeasurementIdentifier.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberAccessLevelName",
                        LeafType.ofEnum(GitLabMemberAccessLevelName::of, GitLabMemberAccessLevelName.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMemberAccessLevelName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleAdminPermission",
                        LeafType.ofEnum(
                                GitLabMemberRoleAdminPermission::of, GitLabMemberRoleAdminPermission.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMemberRoleAdminPermission.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleStandardPermission",
                        LeafType.ofEnum(
                                GitLabMemberRoleStandardPermission::of,
                                GitLabMemberRoleStandardPermission.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMemberRoleStandardPermission.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestConflictStatus",
                        LeafType.ofEnum(
                                GitLabMergeRequestConflictStatus::of, GitLabMergeRequestConflictStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMergeRequestConflictStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestReviewState",
                        LeafType.ofEnum(GitLabMergeRequestReviewState::of, GitLabMergeRequestReviewState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMergeRequestReviewState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskAreaResultStatus",
                        LeafType.ofEnum(
                                GitLabMergeRequestRiskAreaResultStatus::of,
                                GitLabMergeRequestRiskAreaResultStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMergeRequestRiskAreaResultStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskAssessmentStatus",
                        LeafType.ofEnum(
                                GitLabMergeRequestRiskAssessmentStatus::of,
                                GitLabMergeRequestRiskAssessmentStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMergeRequestRiskAssessmentStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskCriteriaLayer",
                        LeafType.ofEnum(
                                GitLabMergeRequestRiskCriteriaLayer::of,
                                GitLabMergeRequestRiskCriteriaLayer.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMergeRequestRiskCriteriaLayer.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskLevel",
                        LeafType.ofEnum(GitLabMergeRequestRiskLevel::of, GitLabMergeRequestRiskLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMergeRequestRiskLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestState",
                        LeafType.ofEnum(GitLabMergeRequestState::of, GitLabMergeRequestState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMergeRequestState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestWorkItemLinkType",
                        LeafType.ofEnum(
                                GitLabMergeRequestWorkItemLinkType::of,
                                GitLabMergeRequestWorkItemLinkType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMergeRequestWorkItemLinkType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsDashboardListType",
                        LeafType.ofEnum(
                                GitLabMergeRequestsDashboardListType::of,
                                GitLabMergeRequestsDashboardListType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMergeRequestsDashboardListType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeStatus",
                        LeafType.ofEnum(GitLabMergeStatus::of, GitLabMergeStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMergeStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeTrainEnforcement",
                        LeafType.ofEnum(GitLabMergeTrainEnforcement::of, GitLabMergeTrainEnforcement.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMergeTrainEnforcement.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeabilityCheckIdentifier",
                        LeafType.ofEnum(
                                GitLabMergeabilityCheckIdentifier::of, GitLabMergeabilityCheckIdentifier.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMergeabilityCheckIdentifier.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeabilityCheckStatus",
                        LeafType.ofEnum(GitLabMergeabilityCheckStatus::of, GitLabMergeabilityCheckStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMergeabilityCheckStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneStateEnum",
                        LeafType.ofEnum(GitLabMilestoneStateEnum::of, GitLabMilestoneStateEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabMilestoneStateEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOncallRotationUnitEnum",
                        LeafType.ofEnum(GitLabOncallRotationUnitEnum::of, GitLabOncallRotationUnitEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabOncallRotationUnitEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessReason",
                        LeafType.ofEnum(GitLabOrbitAccessReason::of, GitLabOrbitAccessReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabOrbitAccessReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessState",
                        LeafType.ofEnum(GitLabOrbitAccessState::of, GitLabOrbitAccessState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabOrbitAccessState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingPhase",
                        LeafType.ofEnum(GitLabOrbitIndexingPhase::of, GitLabOrbitIndexingPhase.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabOrbitIndexingPhase.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingState",
                        LeafType.ofEnum(GitLabOrbitIndexingState::of, GitLabOrbitIndexingState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabOrbitIndexingState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitServiceState",
                        LeafType.ofEnum(GitLabOrbitServiceState::of, GitLabOrbitServiceState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabOrbitServiceState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitTrialState",
                        LeafType.ofEnum(GitLabOrbitTrialState::of, GitLabOrbitTrialState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabOrbitTrialState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitTurnOnDenialReason",
                        LeafType.ofEnum(GitLabOrbitTurnOnDenialReason::of, GitLabOrbitTurnOnDenialReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabOrbitTurnOnDenialReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationGroupProjectDisplay",
                        LeafType.ofEnum(
                                GitLabOrganizationGroupProjectDisplay::of,
                                GitLabOrganizationGroupProjectDisplay.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabOrganizationGroupProjectDisplay.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationGroupProjectSort",
                        LeafType.ofEnum(
                                GitLabOrganizationGroupProjectSort::of,
                                GitLabOrganizationGroupProjectSort.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabOrganizationGroupProjectSort.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationState",
                        LeafType.ofEnum(GitLabOrganizationState::of, GitLabOrganizationState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabOrganizationState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationUserAccessLevel",
                        LeafType.ofEnum(
                                GitLabOrganizationUserAccessLevel::of, GitLabOrganizationUserAccessLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabOrganizationUserAccessLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationVisibility",
                        LeafType.ofEnum(GitLabOrganizationVisibility::of, GitLabOrganizationVisibility.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabOrganizationVisibility.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageDependencyType",
                        LeafType.ofEnum(GitLabPackageDependencyType::of, GitLabPackageDependencyType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPackageDependencyType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageManager",
                        LeafType.ofEnum(GitLabPackageManager::of, GitLabPackageManager.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPackageManager.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySource",
                        LeafType.ofEnum(
                                GitLabPackageMetadataAdvisorySource::of,
                                GitLabPackageMetadataAdvisorySource.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPackageMetadataAdvisorySource.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySyncState",
                        LeafType.ofEnum(
                                GitLabPackageMetadataAdvisorySyncState::of,
                                GitLabPackageMetadataAdvisorySyncState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPackageMetadataAdvisorySyncState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageStatus",
                        LeafType.ofEnum(GitLabPackageStatus::of, GitLabPackageStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPackageStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageTypeEnum",
                        LeafType.ofEnum(GitLabPackageTypeEnum::of, GitLabPackageTypeEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPackageTypeEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum",
                        LeafType.ofEnum(
                                GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum::of,
                                GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesProtectionRuleAccessLevel",
                        LeafType.ofEnum(
                                GitLabPackagesProtectionRuleAccessLevel::of,
                                GitLabPackagesProtectionRuleAccessLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPackagesProtectionRuleAccessLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesProtectionRuleAccessLevelForDelete",
                        LeafType.ofEnum(
                                GitLabPackagesProtectionRuleAccessLevelForDelete::of,
                                GitLabPackagesProtectionRuleAccessLevelForDelete.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPackagesProtectionRuleAccessLevelForDelete.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesProtectionRulePackageType",
                        LeafType.ofEnum(
                                GitLabPackagesProtectionRulePackageType::of,
                                GitLabPackagesProtectionRulePackageType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPackagesProtectionRulePackageType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPermissionBoundary",
                        LeafType.ofEnum(GitLabPermissionBoundary::of, GitLabPermissionBoundary.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPermissionBoundary.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineConfigSourceEnum",
                        LeafType.ofEnum(
                                GitLabPipelineConfigSourceEnum::of, GitLabPipelineConfigSourceEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPipelineConfigSourceEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineMergeRequestEventType",
                        LeafType.ofEnum(
                                GitLabPipelineMergeRequestEventType::of,
                                GitLabPipelineMergeRequestEventType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPipelineMergeRequestEventType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineStatusEnum",
                        LeafType.ofEnum(GitLabPipelineStatusEnum::of, GitLabPipelineStatusEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPipelineStatusEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyEnforcementType",
                        LeafType.ofEnum(GitLabPolicyEnforcementType::of, GitLabPolicyEnforcementType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPolicyEnforcementType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScheduleTestRunState",
                        LeafType.ofEnum(
                                GitLabPolicyScheduleTestRunState::of, GitLabPolicyScheduleTestRunState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPolicyScheduleTestRunState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScopeMatchMode",
                        LeafType.ofEnum(GitLabPolicyScopeMatchMode::of, GitLabPolicyScopeMatchMode.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPolicyScopeMatchMode.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStatus",
                        LeafType.ofEnum(GitLabPolicyStatus::of, GitLabPolicyStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPolicyStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolationErrorType",
                        LeafType.ofEnum(
                                GitLabPolicyViolationErrorType::of, GitLabPolicyViolationErrorType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPolicyViolationErrorType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolationStatus",
                        LeafType.ofEnum(GitLabPolicyViolationStatus::of, GitLabPolicyViolationStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPolicyViolationStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolations",
                        LeafType.ofEnum(GitLabPolicyViolations::of, GitLabPolicyViolations.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPolicyViolations.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPrincipalType",
                        LeafType.ofEnum(GitLabPrincipalType::of, GitLabPrincipalType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPrincipalType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceControlStatus",
                        LeafType.ofEnum(
                                GitLabProjectComplianceControlStatus::of,
                                GitLabProjectComplianceControlStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabProjectComplianceControlStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectFeatureAccessLevel",
                        LeafType.ofEnum(
                                GitLabProjectFeatureAccessLevel::of, GitLabProjectFeatureAccessLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabProjectFeatureAccessLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretsManagerStatus",
                        LeafType.ofEnum(
                                GitLabProjectSecretsManagerStatus::of, GitLabProjectSecretsManagerStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabProjectSecretsManagerStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSort",
                        LeafType.ofEnum(GitLabProjectSort::of, GitLabProjectSort.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabProjectSort.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPromptInjectionProtectionLevel",
                        LeafType.ofEnum(
                                GitLabPromptInjectionProtectionLevel::of,
                                GitLabPromptInjectionProtectionLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabPromptInjectionProtectionLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReachabilityType",
                        LeafType.ofEnum(GitLabReachabilityType::of, GitLabReachabilityType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabReachabilityType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRegistryState",
                        LeafType.ofEnum(GitLabRegistryState::of, GitLabRegistryState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabRegistryState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseAssetLinkType",
                        LeafType.ofEnum(GitLabReleaseAssetLinkType::of, GitLabReleaseAssetLinkType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabReleaseAssetLinkType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementState",
                        LeafType.ofEnum(GitLabRequirementState::of, GitLabRequirementState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabRequirementState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabResourceGroupsProcessMode",
                        LeafType.ofEnum(
                                GitLabResourceGroupsProcessMode::of, GitLabResourceGroupsProcessMode.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabResourceGroupsProcessMode.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabResourceLabelEventAction",
                        LeafType.ofEnum(
                                GitLabResourceLabelEventAction::of, GitLabResourceLabelEventAction.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabResourceLabelEventAction.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRiskRating",
                        LeafType.ofEnum(GitLabRiskRating::of, GitLabRiskRating.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabRiskRating.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastUiComponentSize",
                        LeafType.ofEnum(GitLabSastUiComponentSize::of, GitLabSastUiComponentSize.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSastUiComponentSize.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileStatus",
                        LeafType.ofEnum(GitLabScanProfileStatus::of, GitLabScanProfileStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabScanProfileStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerType",
                        LeafType.ofEnum(GitLabScanProfileTriggerType::of, GitLabScanProfileTriggerType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabScanProfileTriggerType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanStatus",
                        LeafType.ofEnum(GitLabScanStatus::of, GitLabScanStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabScanStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchLevel",
                        LeafType.ofEnum(GitLabSearchLevel::of, GitLabSearchLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSearchLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchType",
                        LeafType.ofEnum(GitLabSearchType::of, GitLabSearchType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSearchType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretRotationStatus",
                        LeafType.ofEnum(GitLabSecretRotationStatus::of, GitLabSecretRotationStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecretRotationStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretStatus",
                        LeafType.ofEnum(GitLabSecretStatus::of, GitLabSecretStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecretStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagementAction",
                        LeafType.ofEnum(GitLabSecretsManagementAction::of, GitLabSecretsManagementAction.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecretsManagementAction.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerEntitlementBlockedReason",
                        LeafType.ofEnum(
                                GitLabSecretsManagerEntitlementBlockedReason::of,
                                GitLabSecretsManagerEntitlementBlockedReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecretsManagerEntitlementBlockedReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerEntitlementState",
                        LeafType.ofEnum(
                                GitLabSecretsManagerEntitlementState::of,
                                GitLabSecretsManagerEntitlementState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecretsManagerEntitlementState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason",
                        LeafType.ofEnum(
                                GitLabSecretsManagerWriteDenialReason::of,
                                GitLabSecretsManagerWriteDenialReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecretsManagerWriteDenialReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategoryEditableState",
                        LeafType.ofEnum(
                                GitLabSecurityCategoryEditableState::of,
                                GitLabSecurityCategoryEditableState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityCategoryEditableState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategoryTemplateType",
                        LeafType.ofEnum(
                                GitLabSecurityCategoryTemplateType::of,
                                GitLabSecurityCategoryTemplateType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityCategoryTemplateType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyRelationType",
                        LeafType.ofEnum(
                                GitLabSecurityPolicyRelationType::of, GitLabSecurityPolicyRelationType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityPolicyRelationType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPreferredLicenseSourceConfiguration",
                        LeafType.ofEnum(
                                GitLabSecurityPreferredLicenseSourceConfiguration::of,
                                GitLabSecurityPreferredLicenseSourceConfiguration.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityPreferredLicenseSourceConfiguration.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanEstimateState",
                        LeafType.ofEnum(
                                GitLabSecurityScanEstimateState::of, GitLabSecurityScanEstimateState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityScanEstimateState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileAdvancedSastPartialScan",
                        LeafType.ofEnum(
                                GitLabSecurityScanProfileAdvancedSastPartialScan::of,
                                GitLabSecurityScanProfileAdvancedSastPartialScan.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityScanProfileAdvancedSastPartialScan.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileDependencyResolutionJob",
                        LeafType.ofEnum(
                                GitLabSecurityScanProfileDependencyResolutionJob::of,
                                GitLabSecurityScanProfileDependencyResolutionJob.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityScanProfileDependencyResolutionJob.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileFalsePositiveConfidence",
                        LeafType.ofEnum(
                                GitLabSecurityScanProfileFalsePositiveConfidence::of,
                                GitLabSecurityScanProfileFalsePositiveConfidence.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityScanProfileFalsePositiveConfidence.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileGssMinConfidence",
                        LeafType.ofEnum(
                                GitLabSecurityScanProfileGssMinConfidence::of,
                                GitLabSecurityScanProfileGssMinConfidence.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityScanProfileGssMinConfidence.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileImageSuffix",
                        LeafType.ofEnum(
                                GitLabSecurityScanProfileImageSuffix::of,
                                GitLabSecurityScanProfileImageSuffix.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityScanProfileImageSuffix.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileRunMode",
                        LeafType.ofEnum(
                                GitLabSecurityScanProfileRunMode::of, GitLabSecurityScanProfileRunMode.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityScanProfileRunMode.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileSecureLogLevel",
                        LeafType.ofEnum(
                                GitLabSecurityScanProfileSecureLogLevel::of,
                                GitLabSecurityScanProfileSecureLogLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityScanProfileSecureLogLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileType",
                        LeafType.ofEnum(GitLabSecurityScanProfileType::of, GitLabSecurityScanProfileType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityScanProfileType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileUpgradePolicy",
                        LeafType.ofEnum(
                                GitLabSecurityScanProfileUpgradePolicy::of,
                                GitLabSecurityScanProfileUpgradePolicy.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityScanProfileUpgradePolicy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileVariableValueType",
                        LeafType.ofEnum(
                                GitLabSecurityScanProfileVariableValueType::of,
                                GitLabSecurityScanProfileVariableValueType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityScanProfileVariableValueType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScannerType",
                        LeafType.ofEnum(GitLabSecurityScannerType::of, GitLabSecurityScannerType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityScannerType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrackedRefState",
                        LeafType.ofEnum(GitLabSecurityTrackedRefState::of, GitLabSecurityTrackedRefState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityTrackedRefState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrackedRefType",
                        LeafType.ofEnum(GitLabSecurityTrackedRefType::of, GitLabSecurityTrackedRefType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSecurityTrackedRefType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorStatus",
                        LeafType.ofEnum(GitLabSentryErrorStatus::of, GitLabSentryErrorStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSentryErrorStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabServiceType",
                        LeafType.ofEnum(GitLabServiceType::of, GitLabServiceType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabServiceType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSharedRunnersSetting",
                        LeafType.ofEnum(GitLabSharedRunnersSetting::of, GitLabSharedRunnersSetting.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSharedRunnersSetting.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSidebarNavigationMode",
                        LeafType.ofEnum(GitLabSidebarNavigationMode::of, GitLabSidebarNavigationMode.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSidebarNavigationMode.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionHistoryChangeType",
                        LeafType.ofEnum(
                                GitLabSubscriptionHistoryChangeType::of,
                                GitLabSubscriptionHistoryChangeType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSubscriptionHistoryChangeType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMemberErrorReason",
                        LeafType.ofEnum(
                                GitLabSubscriptionSpendProfileMemberErrorReason::of,
                                GitLabSubscriptionSpendProfileMemberErrorReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSubscriptionSpendProfileMemberErrorReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageBlockedCapType",
                        LeafType.ofEnum(
                                GitLabSubscriptionUsageBlockedCapType::of,
                                GitLabSubscriptionUsageBlockedCapType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabSubscriptionUsageBlockedCapType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateProtectionRuleAccessLevel",
                        LeafType.ofEnum(
                                GitLabTerraformStateProtectionRuleAccessLevel::of,
                                GitLabTerraformStateProtectionRuleAccessLevel.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabTerraformStateProtectionRuleAccessLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateProtectionRuleAllowedFrom",
                        LeafType.ofEnum(
                                GitLabTerraformStateProtectionRuleAllowedFrom::of,
                                GitLabTerraformStateProtectionRuleAllowedFrom.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabTerraformStateProtectionRuleAllowedFrom.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestCaseStatus",
                        LeafType.ofEnum(GitLabTestCaseStatus::of, GitLabTestCaseStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabTestCaseStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestReportState",
                        LeafType.ofEnum(GitLabTestReportState::of, GitLabTestReportState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabTestReportState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeboxReportErrorReason",
                        LeafType.ofEnum(
                                GitLabTimeboxReportErrorReason::of, GitLabTimeboxReportErrorReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabTimeboxReportErrorReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoActionEnum",
                        LeafType.ofEnum(GitLabTodoActionEnum::of, GitLabTodoActionEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabTodoActionEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum",
                        LeafType.ofEnum(GitLabTodoStateEnum::of, GitLabTodoStateEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabTodoStateEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoTargetEnum",
                        LeafType.ofEnum(GitLabTodoTargetEnum::of, GitLabTodoTargetEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabTodoTargetEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrainingUrlRequestStatus",
                        LeafType.ofEnum(
                                GitLabTrainingUrlRequestStatus::of, GitLabTrainingUrlRequestStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabTrainingUrlRequestStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationFlowStatus",
                        LeafType.ofEnum(
                                GitLabTriageAndRemediationFlowStatus::of,
                                GitLabTriageAndRemediationFlowStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabTriageAndRemediationFlowStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCalloutFeatureNameEnum",
                        LeafType.ofEnum(
                                GitLabUserCalloutFeatureNameEnum::of, GitLabUserCalloutFeatureNameEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabUserCalloutFeatureNameEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserFirstDayOfWeek",
                        LeafType.ofEnum(GitLabUserFirstDayOfWeek::of, GitLabUserFirstDayOfWeek.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabUserFirstDayOfWeek.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserGroupCalloutFeatureName",
                        LeafType.ofEnum(
                                GitLabUserGroupCalloutFeatureName::of, GitLabUserGroupCalloutFeatureName.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabUserGroupCalloutFeatureName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserPromotionStatusType",
                        LeafType.ofEnum(GitLabUserPromotionStatusType::of, GitLabUserPromotionStatusType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabUserPromotionStatusType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserState",
                        LeafType.ofEnum(GitLabUserState::of, GitLabUserState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabUserState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserType",
                        LeafType.ofEnum(GitLabUserType::of, GitLabUserType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabUserType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamDashboardMetric",
                        LeafType.ofEnum(
                                GitLabValueStreamDashboardMetric::of, GitLabValueStreamDashboardMetric.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabValueStreamDashboardMetric.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageEvent",
                        LeafType.ofEnum(GitLabValueStreamStageEvent::of, GitLabValueStreamStageEvent.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabValueStreamStageEvent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVerificationStateEnum",
                        LeafType.ofEnum(GitLabVerificationStateEnum::of, GitLabVerificationStateEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVerificationStateEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVerificationStatus",
                        LeafType.ofEnum(GitLabVerificationStatus::of, GitLabVerificationStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVerificationStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityLevelsEnum",
                        LeafType.ofEnum(GitLabVisibilityLevelsEnum::of, GitLabVisibilityLevelsEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVisibilityLevelsEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityPipelineIdType",
                        LeafType.ofEnum(
                                GitLabVisibilityPipelineIdType::of, GitLabVisibilityPipelineIdType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVisibilityPipelineIdType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityAutoRemediationStatus",
                        LeafType.ofEnum(
                                GitLabVulnerabilityAutoRemediationStatus::of,
                                GitLabVulnerabilityAutoRemediationStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityAutoRemediationStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDismissalReason",
                        LeafType.ofEnum(
                                GitLabVulnerabilityDismissalReason::of,
                                GitLabVulnerabilityDismissalReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityDismissalReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDuoWorkflow",
                        LeafType.ofEnum(
                                GitLabVulnerabilityDuoWorkflow::of, GitLabVulnerabilityDuoWorkflow.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityDuoWorkflow.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityExternalIssueLinkType",
                        LeafType.ofEnum(
                                GitLabVulnerabilityExternalIssueLinkType::of,
                                GitLabVulnerabilityExternalIssueLinkType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityExternalIssueLinkType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityFalsePositiveDetectionStatus",
                        LeafType.ofEnum(
                                GitLabVulnerabilityFalsePositiveDetectionStatus::of,
                                GitLabVulnerabilityFalsePositiveDetectionStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityFalsePositiveDetectionStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityFindingTokenStatusState",
                        LeafType.ofEnum(
                                GitLabVulnerabilityFindingTokenStatusState::of,
                                GitLabVulnerabilityFindingTokenStatusState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityFindingTokenStatusState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityFunnelFeatureName",
                        LeafType.ofEnum(
                                GitLabVulnerabilityFunnelFeatureName::of,
                                GitLabVulnerabilityFunnelFeatureName.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityFunnelFeatureName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityFunnelStepKey",
                        LeafType.ofEnum(
                                GitLabVulnerabilityFunnelStepKey::of, GitLabVulnerabilityFunnelStepKey.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityFunnelStepKey.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityFunnelStepStatus",
                        LeafType.ofEnum(
                                GitLabVulnerabilityFunnelStepStatus::of,
                                GitLabVulnerabilityFunnelStepStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityFunnelStepStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityGrade",
                        LeafType.ofEnum(GitLabVulnerabilityGrade::of, GitLabVulnerabilityGrade.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityGrade.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityIssueLinkType",
                        LeafType.ofEnum(
                                GitLabVulnerabilityIssueLinkType::of, GitLabVulnerabilityIssueLinkType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityIssueLinkType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityManagementBundleTrialState",
                        LeafType.ofEnum(
                                GitLabVulnerabilityManagementBundleTrialState::of,
                                GitLabVulnerabilityManagementBundleTrialState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityManagementBundleTrialState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityReportType",
                        LeafType.ofEnum(GitLabVulnerabilityReportType::of, GitLabVulnerabilityReportType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityReportType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityResolutionSource",
                        LeafType.ofEnum(
                                GitLabVulnerabilityResolutionSource::of,
                                GitLabVulnerabilityResolutionSource.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityResolutionSource.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity",
                        LeafType.ofEnum(GitLabVulnerabilitySeverity::of, GitLabVulnerabilitySeverity.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilitySeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityState",
                        LeafType.ofEnum(GitLabVulnerabilityState::of, GitLabVulnerabilityState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityValidityDisplayState",
                        LeafType.ofEnum(
                                GitLabVulnerabilityValidityDisplayState::of,
                                GitLabVulnerabilityValidityDisplayState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityValidityDisplayState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityWorkflowErrorReason",
                        LeafType.ofEnum(
                                GitLabVulnerabilityWorkflowErrorReason::of,
                                GitLabVulnerabilityWorkflowErrorReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityWorkflowErrorReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityWorkflowItemState",
                        LeafType.ofEnum(
                                GitLabVulnerabilityWorkflowItemState::of,
                                GitLabVulnerabilityWorkflowItemState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityWorkflowItemState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityWorkflowName",
                        LeafType.ofEnum(
                                GitLabVulnerabilityWorkflowName::of, GitLabVulnerabilityWorkflowName.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityWorkflowName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityWorkflowStatus",
                        LeafType.ofEnum(
                                GitLabVulnerabilityWorkflowStatus::of, GitLabVulnerabilityWorkflowStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabVulnerabilityWorkflowStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookAlertStatus",
                        LeafType.ofEnum(GitLabWebhookAlertStatus::of, GitLabWebhookAlertStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabWebhookAlertStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookBranchFilterStrategy",
                        LeafType.ofEnum(
                                GitLabWebhookBranchFilterStrategy::of, GitLabWebhookBranchFilterStrategy.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabWebhookBranchFilterStrategy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemAgentPlanGenerationStatus",
                        LeafType.ofEnum(
                                GitLabWorkItemAgentPlanGenerationStatus::of,
                                GitLabWorkItemAgentPlanGenerationStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabWorkItemAgentPlanGenerationStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemAgentPlanReadinessScoreStatus",
                        LeafType.ofEnum(
                                GitLabWorkItemAgentPlanReadinessScoreStatus::of,
                                GitLabWorkItemAgentPlanReadinessScoreStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabWorkItemAgentPlanReadinessScoreStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemAiSessionBuildState",
                        LeafType.ofEnum(
                                GitLabWorkItemAiSessionBuildState::of, GitLabWorkItemAiSessionBuildState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabWorkItemAiSessionBuildState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDecisionState",
                        LeafType.ofEnum(GitLabWorkItemDecisionState::of, GitLabWorkItemDecisionState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabWorkItemDecisionState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSort",
                        LeafType.ofEnum(GitLabWorkItemSort::of, GitLabWorkItemSort.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabWorkItemSort.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemState",
                        LeafType.ofEnum(GitLabWorkItemState::of, GitLabWorkItemState.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabWorkItemState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusCategoryEnum",
                        LeafType.ofEnum(
                                GitLabWorkItemStatusCategoryEnum::of, GitLabWorkItemStatusCategoryEnum.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabWorkItemStatusCategoryEnum.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType",
                        LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabWorkItemWidgetType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkflowEnvironment",
                        LeafType.ofEnum(GitLabWorkflowEnvironment::of, GitLabWorkflowEnvironment.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabWorkflowEnvironment.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceLastSyncStatus",
                        LeafType.ofEnum(GitLabWorkforceLastSyncStatus::of, GitLabWorkforceLastSyncStatus.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabWorkforceLastSyncStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceSyncDefectReason",
                        LeafType.ofEnum(
                                GitLabWorkforceSyncDefectReason::of, GitLabWorkforceSyncDefectReason.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabWorkforceSyncDefectReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceSyncDefectSubjectKind",
                        LeafType.ofEnum(
                                GitLabWorkforceSyncDefectSubjectKind::of,
                                GitLabWorkforceSyncDefectSubjectKind.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabWorkforceSyncDefectSubjectKind.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspaceVariableType",
                        LeafType.ofEnum(GitLabWorkspaceVariableType::of, GitLabWorkspaceVariableType.UNRECOGNIZED),
                        "\"__unknown__\"",
                        GitLabWorkspaceVariableType.UNRECOGNIZED));
    }

    @MethodSource("openEnums")
    @ParameterizedTest(name = "{0}")
    void decode_shouldReturnUnrecognized_whenTheValueIsUnknown(
            final String name, final LeafType<?> type, final String json, final Object unrecognized) {
        final Object decoded = type.read(JsonMapper.builder().build().readTree(json));

        assertThat(decoded).isEqualTo(unrecognized);
    }
}
