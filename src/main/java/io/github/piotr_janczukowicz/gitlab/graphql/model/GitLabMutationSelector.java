package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@SuppressWarnings("PMD.LinguisticNaming")
public interface GitLabMutationSelector {

    <R extends @Nullable Object> @Nullable R achievementsAward(
            GitLabAchievementsAwardInput input, Function<GitLabAchievementsAwardPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R achievementsCreate(
            GitLabAchievementsCreateInput input, Function<GitLabAchievementsCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R achievementsDelete(
            GitLabAchievementsDeleteInput input, Function<GitLabAchievementsDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R achievementsRevoke(
            GitLabAchievementsRevokeInput input, Function<GitLabAchievementsRevokePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R achievementsUpdate(
            GitLabAchievementsUpdateInput input, Function<GitLabAchievementsUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R addProjectToSecurityDashboard(
            GitLabAddProjectToSecurityDashboardInput input,
            Function<GitLabAddProjectToSecurityDashboardPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R adminClearDuoAvailability(
            GitLabAdminClearDuoAvailabilityInput input,
            Function<GitLabAdminClearDuoAvailabilityPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R adminRolesLdapSync(
            GitLabAdminRolesLdapSyncInput input, Function<GitLabAdminRolesLdapSyncPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R adminSetDuoAvailability(
            GitLabAdminSetDuoAvailabilityInput input,
            Function<GitLabAdminSetDuoAvailabilityPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R adminSidekiqQueuesDeleteJobs(
            GitLabAdminSidekiqQueuesDeleteJobsInput input,
            Function<GitLabAdminSidekiqQueuesDeleteJobsPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiAction(
            GitLabAiActionInput input, Function<GitLabAiActionPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogAgentCreate(
            GitLabAiCatalogAgentCreateInput input, Function<GitLabAiCatalogAgentCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogAgentDelete(
            GitLabAiCatalogAgentDeleteInput input, Function<GitLabAiCatalogAgentDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogAgentUpdate(
            GitLabAiCatalogAgentUpdateInput input, Function<GitLabAiCatalogAgentUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogFlowCreate(
            GitLabAiCatalogFlowCreateInput input, Function<GitLabAiCatalogFlowCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogFlowDelete(
            GitLabAiCatalogFlowDeleteInput input, Function<GitLabAiCatalogFlowDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogFlowUpdate(
            GitLabAiCatalogFlowUpdateInput input, Function<GitLabAiCatalogFlowUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogItemConsumerBulkCreate(
            GitLabAiCatalogItemConsumerBulkCreateInput input,
            Function<GitLabAiCatalogItemConsumerBulkCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogItemConsumerCreate(
            GitLabAiCatalogItemConsumerCreateInput input,
            Function<GitLabAiCatalogItemConsumerCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogItemConsumerDelete(
            GitLabAiCatalogItemConsumerDeleteInput input,
            Function<GitLabAiCatalogItemConsumerDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogItemConsumerUpdate(
            GitLabAiCatalogItemConsumerUpdateInput input,
            Function<GitLabAiCatalogItemConsumerUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogItemReport(
            GitLabAiCatalogItemReportInput input, Function<GitLabAiCatalogItemReportPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogItemStar(
            GitLabAiCatalogItemStarInput input, Function<GitLabAiCatalogItemStarPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogItemVersionRestore(
            GitLabAiCatalogItemVersionRestoreInput input,
            Function<GitLabAiCatalogItemVersionRestorePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogMcpServerCreate(
            GitLabAiCatalogMcpServerCreateInput input,
            Function<GitLabAiCatalogMcpServerCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogMcpServerSetBlock(
            GitLabAiCatalogMcpServerSetBlockInput input,
            Function<GitLabAiCatalogMcpServerSetBlockPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogMcpServerUpdate(
            GitLabAiCatalogMcpServerUpdateInput input,
            Function<GitLabAiCatalogMcpServerUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogThirdPartyFlowCreate(
            GitLabAiCatalogThirdPartyFlowCreateInput input,
            Function<GitLabAiCatalogThirdPartyFlowCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogThirdPartyFlowDelete(
            GitLabAiCatalogThirdPartyFlowDeleteInput input,
            Function<GitLabAiCatalogThirdPartyFlowDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiCatalogThirdPartyFlowUpdate(
            GitLabAiCatalogThirdPartyFlowUpdateInput input,
            Function<GitLabAiCatalogThirdPartyFlowUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiDomainSettingsInstanceUpdate(
            GitLabAiDomainSettingsInstanceUpdateInput input,
            Function<GitLabAiDomainSettingsInstanceUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiDomainSettingsNamespaceUpdate(
            GitLabAiDomainSettingsNamespaceUpdateInput input,
            Function<GitLabAiDomainSettingsNamespaceUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiDuoWorkflowCreate(
            GitLabAiDuoWorkflowCreateInput input, Function<GitLabAiDuoWorkflowCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiFeatureSettingModelAllowlistUpdate(
            GitLabAiFeatureSettingModelAllowlistUpdateInput input,
            Function<GitLabAiFeatureSettingModelAllowlistUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiFeatureSettingUpdate(
            GitLabAiFeatureSettingUpdateInput input,
            Function<GitLabAiFeatureSettingUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiFlowScheduleCreate(
            GitLabAiFlowScheduleCreateInput input, Function<GitLabAiFlowScheduleCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiFlowScheduleDelete(
            GitLabAiFlowScheduleDeleteInput input, Function<GitLabAiFlowScheduleDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiFlowScheduleUpdate(
            GitLabAiFlowScheduleUpdateInput input, Function<GitLabAiFlowScheduleUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiFlowTriggerCreate(
            GitLabAiFlowTriggerCreateInput input, Function<GitLabAiFlowTriggerCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiFlowTriggerDelete(
            GitLabAiFlowTriggerDeleteInput input, Function<GitLabAiFlowTriggerDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiFlowTriggerUpdate(
            GitLabAiFlowTriggerUpdateInput input, Function<GitLabAiFlowTriggerUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiModelBoundaryUpdate(
            GitLabAiModelBoundaryUpdateInput input, Function<GitLabAiModelBoundaryUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiModelSelectionNamespaceModelAllowlistUpdate(
            GitLabAiModelSelectionNamespaceModelAllowlistUpdateInput input,
            Function<GitLabAiModelSelectionNamespaceModelAllowlistUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiModelSelectionNamespaceUpdate(
            GitLabAiModelSelectionNamespaceUpdateInput input,
            Function<GitLabAiModelSelectionNamespaceUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiProjectMemoryDelete(
            GitLabAiProjectMemoryDeleteInput input, Function<GitLabAiProjectMemoryDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiProjectMemorySave(
            GitLabAiProjectMemorySaveInput input, Function<GitLabAiProjectMemorySavePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiSelfHostedModelConnectionCheck(
            GitLabAiSelfHostedModelConnectionCheckInput input,
            Function<GitLabAiSelfHostedModelConnectionCheckPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiSelfHostedModelCreate(
            GitLabAiSelfHostedModelCreateInput input,
            Function<GitLabAiSelfHostedModelCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiSelfHostedModelDelete(
            GitLabAiSelfHostedModelDeleteInput input,
            Function<GitLabAiSelfHostedModelDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiSelfHostedModelUpdate(
            GitLabAiSelfHostedModelUpdateInput input,
            Function<GitLabAiSelfHostedModelUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiUserMemoryUpdate(
            GitLabAiUserMemoryUpdateInput input, Function<GitLabAiUserMemoryUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R alertSetAssignees(
            GitLabAlertSetAssigneesInput input, Function<GitLabAlertSetAssigneesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R alertTodoCreate(
            GitLabAlertTodoCreateInput input, Function<GitLabAlertTodoCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R anthropicComplianceIntegrationCreate(
            GitLabAnthropicComplianceIntegrationCreateInput input,
            Function<GitLabAnthropicComplianceIntegrationCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R anthropicComplianceIntegrationDelete(
            GitLabAnthropicComplianceIntegrationDeleteInput input,
            Function<GitLabAnthropicComplianceIntegrationDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R anthropicComplianceIntegrationUpdate(
            GitLabAnthropicComplianceIntegrationUpdateInput input,
            Function<GitLabAnthropicComplianceIntegrationUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R approvalProjectRuleDelete(
            GitLabApprovalProjectRuleDeleteInput input,
            Function<GitLabApprovalProjectRuleDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R approvalProjectRuleUpdate(
            GitLabApprovalProjectRuleUpdateInput input,
            Function<GitLabApprovalProjectRuleUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R approveDeployment(
            GitLabApproveDeploymentInput input, Function<GitLabApproveDeploymentPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralActivate(
            GitLabArtifactCentralActivateInput input,
            Function<GitLabArtifactCentralActivatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralArtifactDelete(
            GitLabArtifactCentralArtifactDeleteInput input,
            Function<GitLabArtifactCentralArtifactDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralContainerTagDelete(
            GitLabArtifactCentralContainerTagDeleteInput input,
            Function<GitLabArtifactCentralContainerTagDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralDebianSigningKeyCreate(
            GitLabArtifactCentralDebianSigningKeyCreateInput input,
            Function<GitLabArtifactCentralDebianSigningKeyCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralDebianSigningKeyDelete(
            GitLabArtifactCentralDebianSigningKeyDeleteInput input,
            Function<GitLabArtifactCentralDebianSigningKeyDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralDebianSigningKeySetDefault(
            GitLabArtifactCentralDebianSigningKeySetDefaultInput input,
            Function<GitLabArtifactCentralDebianSigningKeySetDefaultPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralDisable(
            GitLabArtifactCentralDisableInput input,
            Function<GitLabArtifactCentralDisablePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralEnable(
            GitLabArtifactCentralEnableInput input, Function<GitLabArtifactCentralEnablePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralManifestDelete(
            GitLabArtifactCentralManifestDeleteInput input,
            Function<GitLabArtifactCentralManifestDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralManifestsBulkDelete(
            GitLabArtifactCentralManifestsBulkDeleteInput input,
            Function<GitLabArtifactCentralManifestsBulkDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralNpmDistTagDelete(
            GitLabArtifactCentralNpmDistTagDeleteInput input,
            Function<GitLabArtifactCentralNpmDistTagDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralRepositoryArtifactsDelete(
            GitLabArtifactCentralRepositoryArtifactsDeleteInput input,
            Function<GitLabArtifactCentralRepositoryArtifactsDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralRepositoryCreate(
            GitLabArtifactCentralRepositoryCreateInput input,
            Function<GitLabArtifactCentralRepositoryCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralRepositoryDelete(
            GitLabArtifactCentralRepositoryDeleteInput input,
            Function<GitLabArtifactCentralRepositoryDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralRepositoryTestConnection(
            GitLabArtifactCentralRepositoryTestConnectionInput input,
            Function<GitLabArtifactCentralRepositoryTestConnectionPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralRepositoryUpdate(
            GitLabArtifactCentralRepositoryUpdateInput input,
            Function<GitLabArtifactCentralRepositoryUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralRoleBulkGrant(
            GitLabArtifactCentralRoleBulkGrantInput input,
            Function<GitLabArtifactCentralRoleBulkGrantPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralRoleBulkRevoke(
            GitLabArtifactCentralRoleBulkRevokeInput input,
            Function<GitLabArtifactCentralRoleBulkRevokePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralRoleGrant(
            GitLabArtifactCentralRoleGrantInput input,
            Function<GitLabArtifactCentralRoleGrantPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralRoleRevoke(
            GitLabArtifactCentralRoleRevokeInput input,
            Function<GitLabArtifactCentralRoleRevokePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralRpmSigningKeyCreate(
            GitLabArtifactCentralRpmSigningKeyCreateInput input,
            Function<GitLabArtifactCentralRpmSigningKeyCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralRpmSigningKeyDelete(
            GitLabArtifactCentralRpmSigningKeyDeleteInput input,
            Function<GitLabArtifactCentralRpmSigningKeyDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralRpmSigningKeySetDefault(
            GitLabArtifactCentralRpmSigningKeySetDefaultInput input,
            Function<GitLabArtifactCentralRpmSigningKeySetDefaultPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralStartTrial(
            GitLabArtifactCentralStartTrialInput input,
            Function<GitLabArtifactCentralStartTrialPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralUpstreamRepositoryDissociate(
            GitLabArtifactCentralUpstreamRepositoryDissociateInput input,
            Function<GitLabArtifactCentralUpstreamRepositoryDissociatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralUpstreamTestConnection(
            GitLabArtifactCentralUpstreamTestConnectionInput input,
            Function<GitLabArtifactCentralUpstreamTestConnectionPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralVersionDelete(
            GitLabArtifactCentralVersionDeleteInput input,
            Function<GitLabArtifactCentralVersionDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralVersionsBulkDelete(
            GitLabArtifactCentralVersionsBulkDeleteInput input,
            Function<GitLabArtifactCentralVersionsBulkDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R artifactDestroy(
            GitLabArtifactDestroyInput input, Function<GitLabArtifactDestroyPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryActivate(
            GitLabArtifactRegistryActivateInput input,
            Function<GitLabArtifactRegistryActivatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryArtifactDelete(
            GitLabArtifactRegistryArtifactDeleteInput input,
            Function<GitLabArtifactRegistryArtifactDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryContainerTagDelete(
            GitLabArtifactRegistryContainerTagDeleteInput input,
            Function<GitLabArtifactRegistryContainerTagDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryDebianSigningKeyCreate(
            GitLabArtifactRegistryDebianSigningKeyCreateInput input,
            Function<GitLabArtifactRegistryDebianSigningKeyCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryDisable(
            GitLabArtifactRegistryDisableInput input,
            Function<GitLabArtifactRegistryDisablePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryEnable(
            GitLabArtifactRegistryEnableInput input,
            Function<GitLabArtifactRegistryEnablePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryManifestDelete(
            GitLabArtifactRegistryManifestDeleteInput input,
            Function<GitLabArtifactRegistryManifestDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryManifestsBulkDelete(
            GitLabArtifactRegistryManifestsBulkDeleteInput input,
            Function<GitLabArtifactRegistryManifestsBulkDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryNpmDistTagDelete(
            GitLabArtifactRegistryNpmDistTagDeleteInput input,
            Function<GitLabArtifactRegistryNpmDistTagDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryRepositoryArtifactsDelete(
            GitLabArtifactRegistryRepositoryArtifactsDeleteInput input,
            Function<GitLabArtifactRegistryRepositoryArtifactsDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryRepositoryCreate(
            GitLabArtifactRegistryRepositoryCreateInput input,
            Function<GitLabArtifactRegistryRepositoryCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryRepositoryDelete(
            GitLabArtifactRegistryRepositoryDeleteInput input,
            Function<GitLabArtifactRegistryRepositoryDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryRepositoryTestConnection(
            GitLabArtifactRegistryRepositoryTestConnectionInput input,
            Function<GitLabArtifactRegistryRepositoryTestConnectionPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryRepositoryUpdate(
            GitLabArtifactRegistryRepositoryUpdateInput input,
            Function<GitLabArtifactRegistryRepositoryUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryRoleBulkGrant(
            GitLabArtifactRegistryRoleBulkGrantInput input,
            Function<GitLabArtifactRegistryRoleBulkGrantPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryRoleBulkRevoke(
            GitLabArtifactRegistryRoleBulkRevokeInput input,
            Function<GitLabArtifactRegistryRoleBulkRevokePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryRoleGrant(
            GitLabArtifactRegistryRoleGrantInput input,
            Function<GitLabArtifactRegistryRoleGrantPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryRoleRevoke(
            GitLabArtifactRegistryRoleRevokeInput input,
            Function<GitLabArtifactRegistryRoleRevokePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryRpmSigningKeyCreate(
            GitLabArtifactRegistryRpmSigningKeyCreateInput input,
            Function<GitLabArtifactRegistryRpmSigningKeyCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryRpmSigningKeyDelete(
            GitLabArtifactRegistryRpmSigningKeyDeleteInput input,
            Function<GitLabArtifactRegistryRpmSigningKeyDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryRpmSigningKeySetDefault(
            GitLabArtifactRegistryRpmSigningKeySetDefaultInput input,
            Function<GitLabArtifactRegistryRpmSigningKeySetDefaultPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryStartTrial(
            GitLabArtifactRegistryStartTrialInput input,
            Function<GitLabArtifactRegistryStartTrialPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryUpstreamRepositoryDissociate(
            GitLabArtifactRegistryUpstreamRepositoryDissociateInput input,
            Function<GitLabArtifactRegistryUpstreamRepositoryDissociatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryUpstreamTestConnection(
            GitLabArtifactRegistryUpstreamTestConnectionInput input,
            Function<GitLabArtifactRegistryUpstreamTestConnectionPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryVersionDelete(
            GitLabArtifactRegistryVersionDeleteInput input,
            Function<GitLabArtifactRegistryVersionDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryVersionsBulkDelete(
            GitLabArtifactRegistryVersionsBulkDeleteInput input,
            Function<GitLabArtifactRegistryVersionsBulkDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ascpComponentCreate(
            GitLabAscpComponentCreateInput input, Function<GitLabAscpComponentCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ascpScanCreate(
            GitLabAscpScanCreateInput input, Function<GitLabAscpScanCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ascpSecurityContextCreate(
            GitLabAscpSecurityContextCreateInput input,
            Function<GitLabAscpSecurityContextCreatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsAmazonS3ConfigurationCreate(
            GitLabAuditEventsAmazonS3ConfigurationCreateInput input,
            Function<GitLabAuditEventsAmazonS3ConfigurationCreatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsAmazonS3ConfigurationDelete(
            GitLabAuditEventsAmazonS3ConfigurationDeleteInput input,
            Function<GitLabAuditEventsAmazonS3ConfigurationDeletePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsAmazonS3ConfigurationUpdate(
            GitLabAuditEventsAmazonS3ConfigurationUpdateInput input,
            Function<GitLabAuditEventsAmazonS3ConfigurationUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R auditEventsGroupDestinationDenylistEventsAdd(
            GitLabAuditEventsGroupDestinationDenylistEventsAddInput input,
            Function<GitLabAuditEventsGroupDestinationDenylistEventsAddPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R auditEventsGroupDestinationDenylistEventsDelete(
            GitLabAuditEventsGroupDestinationDenylistEventsDeleteInput input,
            Function<GitLabAuditEventsGroupDestinationDenylistEventsDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R auditEventsGroupDestinationEventsAdd(
            GitLabAuditEventsGroupDestinationEventsAddInput input,
            Function<GitLabAuditEventsGroupDestinationEventsAddPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R auditEventsGroupDestinationEventsDelete(
            GitLabAuditEventsGroupDestinationEventsDeleteInput input,
            Function<GitLabAuditEventsGroupDestinationEventsDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R auditEventsGroupDestinationNamespaceFilterCreate(
            GitLabAuditEventsGroupDestinationNamespaceFilterCreateInput input,
            Function<GitLabAuditEventsGroupDestinationNamespaceFilterCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R auditEventsGroupDestinationNamespaceFilterDelete(
            GitLabAuditEventsGroupDestinationNamespaceFilterDeleteInput input,
            Function<GitLabAuditEventsGroupDestinationNamespaceFilterDeletePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsInstanceAmazonS3ConfigurationCreate(
            GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInput input,
            Function<GitLabAuditEventsInstanceAmazonS3ConfigurationCreatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsInstanceAmazonS3ConfigurationDelete(
            GitLabAuditEventsInstanceAmazonS3ConfigurationDeleteInput input,
            Function<GitLabAuditEventsInstanceAmazonS3ConfigurationDeletePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsInstanceAmazonS3ConfigurationUpdate(
            GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInput input,
            Function<GitLabAuditEventsInstanceAmazonS3ConfigurationUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R auditEventsInstanceDestinationDenylistEventsAdd(
            GitLabAuditEventsInstanceDestinationDenylistEventsAddInput input,
            Function<GitLabAuditEventsInstanceDestinationDenylistEventsAddPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R auditEventsInstanceDestinationDenylistEventsDelete(
            GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInput input,
            Function<GitLabAuditEventsInstanceDestinationDenylistEventsDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R auditEventsInstanceDestinationEventsAdd(
            GitLabAuditEventsInstanceDestinationEventsAddInput input,
            Function<GitLabAuditEventsInstanceDestinationEventsAddPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R auditEventsInstanceDestinationEventsDelete(
            GitLabAuditEventsInstanceDestinationEventsDeleteInput input,
            Function<GitLabAuditEventsInstanceDestinationEventsDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R auditEventsInstanceDestinationNamespaceFilterCreate(
            GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInput input,
            Function<GitLabAuditEventsInstanceDestinationNamespaceFilterCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R auditEventsInstanceDestinationNamespaceFilterDelete(
            GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInput input,
            Function<GitLabAuditEventsInstanceDestinationNamespaceFilterDeletePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsStreamingDestinationEventsAdd(
            GitLabAuditEventsStreamingDestinationEventsAddInput input,
            Function<GitLabAuditEventsStreamingDestinationEventsAddPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsStreamingDestinationEventsRemove(
            GitLabAuditEventsStreamingDestinationEventsRemoveInput input,
            Function<GitLabAuditEventsStreamingDestinationEventsRemovePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsStreamingDestinationInstanceEventsAdd(
            GitLabAuditEventsStreamingDestinationInstanceEventsAddInput input,
            Function<GitLabAuditEventsStreamingDestinationInstanceEventsAddPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsStreamingDestinationInstanceEventsRemove(
            GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInput input,
            Function<GitLabAuditEventsStreamingDestinationInstanceEventsRemovePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsStreamingHeadersCreate(
            GitLabAuditEventsStreamingHeadersCreateInput input,
            Function<GitLabAuditEventsStreamingHeadersCreatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsStreamingHeadersDestroy(
            GitLabAuditEventsStreamingHeadersDestroyInput input,
            Function<GitLabAuditEventsStreamingHeadersDestroyPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsStreamingHeadersUpdate(
            GitLabAuditEventsStreamingHeadersUpdateInput input,
            Function<GitLabAuditEventsStreamingHeadersUpdatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsStreamingHttpNamespaceFiltersAdd(
            GitLabAuditEventsStreamingHttpNamespaceFiltersAddInput input,
            Function<GitLabAuditEventsStreamingHttpNamespaceFiltersAddPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsStreamingHttpNamespaceFiltersDelete(
            GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInput input,
            Function<GitLabAuditEventsStreamingHttpNamespaceFiltersDeletePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsStreamingInstanceHeadersCreate(
            GitLabAuditEventsStreamingInstanceHeadersCreateInput input,
            Function<GitLabAuditEventsStreamingInstanceHeadersCreatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsStreamingInstanceHeadersDestroy(
            GitLabAuditEventsStreamingInstanceHeadersDestroyInput input,
            Function<GitLabAuditEventsStreamingInstanceHeadersDestroyPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R auditEventsStreamingInstanceHeadersUpdate(
            GitLabAuditEventsStreamingInstanceHeadersUpdateInput input,
            Function<GitLabAuditEventsStreamingInstanceHeadersUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R awardEmojiAdd(
            GitLabAwardEmojiAddInput input, Function<GitLabAwardEmojiAddPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R awardEmojiRemove(
            GitLabAwardEmojiRemoveInput input, Function<GitLabAwardEmojiRemovePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R awardEmojiToggle(
            GitLabAwardEmojiToggleInput input, Function<GitLabAwardEmojiTogglePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R boardEpicCreate(
            GitLabBoardEpicCreateInput input, Function<GitLabBoardEpicCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R boardListCreate(
            GitLabBoardListCreateInput input, Function<GitLabBoardListCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R boardListUpdateLimitMetrics(
            GitLabBoardListUpdateLimitMetricsInput input,
            Function<GitLabBoardListUpdateLimitMetricsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R branchDelete(
            GitLabBranchDeleteInput input, Function<GitLabBranchDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R branchRuleApprovalProjectRuleCreate(
            GitLabBranchRuleApprovalProjectRuleCreateInput input,
            Function<GitLabBranchRuleApprovalProjectRuleCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R branchRuleCreate(
            GitLabBranchRuleCreateInput input, Function<GitLabBranchRuleCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R branchRuleDelete(
            GitLabBranchRuleDeleteInput input, Function<GitLabBranchRuleDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R branchRuleExternalStatusCheckCreate(
            GitLabBranchRuleExternalStatusCheckCreateInput input,
            Function<GitLabBranchRuleExternalStatusCheckCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R branchRuleExternalStatusCheckDestroy(
            GitLabBranchRuleExternalStatusCheckDestroyInput input,
            Function<GitLabBranchRuleExternalStatusCheckDestroyPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R branchRuleExternalStatusCheckUpdate(
            GitLabBranchRuleExternalStatusCheckUpdateInput input,
            Function<GitLabBranchRuleExternalStatusCheckUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R branchRuleSquashOptionCreate(
            GitLabBranchRuleSquashOptionCreateInput input,
            Function<GitLabBranchRuleSquashOptionCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R branchRuleSquashOptionDelete(
            GitLabBranchRuleSquashOptionDeleteInput input,
            Function<GitLabBranchRuleSquashOptionDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R branchRuleSquashOptionUpdate(
            GitLabBranchRuleSquashOptionUpdateInput input,
            Function<GitLabBranchRuleSquashOptionUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R branchRuleUpdate(
            GitLabBranchRuleUpdateInput input, Function<GitLabBranchRuleUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R bulkDestroyJobArtifacts(
            GitLabBulkDestroyJobArtifactsInput input,
            Function<GitLabBulkDestroyJobArtifactsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R bulkEnableDevopsAdoptionNamespaces(
            GitLabBulkEnableDevopsAdoptionNamespacesInput input,
            Function<GitLabBulkEnableDevopsAdoptionNamespacesPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R bulkRunnerDelete(
            GitLabBulkRunnerDeleteInput input, Function<GitLabBulkRunnerDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R bulkSetVulnerabilityFindingsCustomRiskScores(
            GitLabBulkSetVulnerabilityFindingsCustomRiskScoresInput input,
            Function<GitLabFindingCustomRiskScoresSetPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R bulkSetVulnerabilityFindingsDueDates(
            GitLabBulkSetVulnerabilityFindingsDueDatesInput input,
            Function<GitLabFindingDueDatesSetPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R bulkUpdateAiToolRules(
            GitLabBulkUpdateAiToolRulesInput input, Function<GitLabBulkUpdateAiToolRulesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R bulkUpdateSecurityAttributes(
            GitLabBulkUpdateSecurityAttributesInput input,
            Function<GitLabBulkUpdateSecurityAttributesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R cancelVulnerabilityWorkflow(
            GitLabCancelVulnerabilityWorkflowInput input,
            Function<GitLabCancelVulnerabilityWorkflowPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R catalogResourcesCreate(
            GitLabCatalogResourcesCreateInput input,
            Function<GitLabCatalogResourcesCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R catalogResourcesDestroy(
            GitLabCatalogResourcesDestroyInput input,
            Function<GitLabCatalogResourcesDestroyPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdApplicationCreate(
            GitLabCdApplicationCreateInput input, Function<GitLabCdApplicationCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdApplicationFlowDefinitionCreate(
            GitLabCdApplicationFlowDefinitionCreateInput input,
            Function<GitLabCdApplicationFlowDefinitionCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdApplicationLinkCreate(
            GitLabCdApplicationLinkCreateInput input,
            Function<GitLabCdApplicationLinkCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdApplicationLinkDelete(
            GitLabCdApplicationLinkDeleteInput input,
            Function<GitLabCdApplicationLinkDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdApplicationLinkUpdate(
            GitLabCdApplicationLinkUpdateInput input,
            Function<GitLabCdApplicationLinkUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdApplicationUpdate(
            GitLabCdApplicationUpdateInput input, Function<GitLabCdApplicationUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdArtifactSourceCreate(
            GitLabCdArtifactSourceCreateInput input,
            Function<GitLabCdArtifactSourceCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdEnvironmentCreate(
            GitLabCdEnvironmentCreateInput input, Function<GitLabCdEnvironmentCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdEnvironmentDriverBindingCreate(
            GitLabCdEnvironmentDriverBindingCreateInput input,
            Function<GitLabCdEnvironmentDriverBindingCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdEnvironmentUpdate(
            GitLabCdEnvironmentUpdateInput input, Function<GitLabCdEnvironmentUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdRolloutCreate(
            GitLabCdRolloutCreateInput input, Function<GitLabCdRolloutCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdRolloutGateResolve(
            GitLabCdRolloutGateResolveInput input, Function<GitLabCdRolloutGateResolvePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdServiceCreate(
            GitLabCdServiceCreateInput input, Function<GitLabCdServiceCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdServiceUpdate(
            GitLabCdServiceUpdateInput input, Function<GitLabCdServiceUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdVersionCreate(
            GitLabCdVersionCreateInput input, Function<GitLabCdVersionCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdVersionSetCreate(
            GitLabCdVersionSetCreateInput input, Function<GitLabCdVersionSetCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ciJobTokenScopeAddGroupOrProject(
            GitLabCiJobTokenScopeAddGroupOrProjectInput input,
            Function<GitLabCiJobTokenScopeAddGroupOrProjectPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ciJobTokenScopeAddProject(
            GitLabCiJobTokenScopeAddProjectInput input,
            Function<GitLabCiJobTokenScopeAddProjectPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ciJobTokenScopeRemoveGroup(
            GitLabCiJobTokenScopeRemoveGroupInput input,
            Function<GitLabCiJobTokenScopeRemoveGroupPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ciJobTokenScopeRemoveProject(
            GitLabCiJobTokenScopeRemoveProjectInput input,
            Function<GitLabCiJobTokenScopeRemoveProjectPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ciJobTokenScopeUpdatePolicies(
            GitLabCiJobTokenScopeUpdatePoliciesInput input,
            Function<GitLabCiJobTokenScopeUpdatePoliciesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ciLint(
            GitLabCiLintInput input, Function<GitLabCiLintPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ciVariablesSecretsMigrationRetryDuoSession(
            GitLabCiVariablesSecretsMigrationRetryDuoSessionInput input,
            Function<GitLabCiVariablesSecretsMigrationRetryDuoSessionPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ciVariablesSecretsMigrationStart(
            GitLabCiVariablesSecretsMigrationStartInput input,
            Function<GitLabCiVariablesSecretsMigrationStartPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ciVariablesSecretsMigrationStartWithDuo(
            GitLabCiVariablesSecretsMigrationStartWithDuoInput input,
            Function<GitLabCiVariablesSecretsMigrationStartWithDuoPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R clusterAgentDelete(
            GitLabClusterAgentDeleteInput input, Function<GitLabClusterAgentDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R clusterAgentTokenCreate(
            GitLabClusterAgentTokenCreateInput input,
            Function<GitLabClusterAgentTokenCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R clusterAgentTokenRevoke(
            GitLabClusterAgentTokenRevokeInput input,
            Function<GitLabClusterAgentTokenRevokePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R clusterAgentUrlConfigurationCreate(
            GitLabClusterAgentUrlConfigurationCreateInput input,
            Function<GitLabClusterAgentUrlConfigurationCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R clusterAgentUrlConfigurationDelete(
            GitLabClusterAgentUrlConfigurationDeleteInput input,
            Function<GitLabClusterAgentUrlConfigurationDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R commitCreate(
            GitLabCommitCreateInput input, Function<GitLabCommitCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R configureContainerScanning(
            GitLabConfigureContainerScanningInput input,
            Function<GitLabConfigureContainerScanningPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R configureDependencyScanning(
            GitLabConfigureDependencyScanningInput input,
            Function<GitLabConfigureDependencyScanningPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R configureSast(
            GitLabConfigureSastInput input, Function<GitLabConfigureSastPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R configureSastIac(
            GitLabConfigureSastIacInput input, Function<GitLabConfigureSastIacPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R configureSecretDetection(
            GitLabConfigureSecretDetectionInput input,
            Function<GitLabConfigureSecretDetectionPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R containerCacheEntryDelete(
            GitLabContainerCacheEntryDeleteInput input,
            Function<GitLabContainerCacheEntryDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R containerUpstreamCacheDelete(
            GitLabContainerUpstreamCacheDeleteInput input,
            Function<GitLabContainerUpstreamCacheDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R containerUpstreamCreate(
            GitLabContainerUpstreamCreateInput input,
            Function<GitLabContainerUpstreamCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R containerUpstreamDelete(
            GitLabContainerUpstreamDeleteInput input,
            Function<GitLabContainerUpstreamDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R containerUpstreamTest(
            GitLabContainerUpstreamTestInput input, Function<GitLabContainerUpstreamTestPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R containerUpstreamUpdate(
            GitLabContainerUpstreamUpdateInput input,
            Function<GitLabContainerUpstreamUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R containerVirtualRegistryCacheDelete(
            GitLabContainerVirtualRegistryCacheDeleteInput input,
            Function<GitLabContainerVirtualRegistryCacheDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R containerVirtualRegistryCreate(
            GitLabContainerVirtualRegistryCreateInput input,
            Function<GitLabContainerVirtualRegistryCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R containerVirtualRegistryDelete(
            GitLabContainerVirtualRegistryDeleteInput input,
            Function<GitLabContainerVirtualRegistryDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R containerVirtualRegistryUpdate(
            GitLabContainerVirtualRegistryUpdateInput input,
            Function<GitLabContainerVirtualRegistryUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R containerVirtualRegistryUpstreamCreate(
            GitLabContainerVirtualRegistryUpstreamCreateInput input,
            Function<GitLabContainerVirtualRegistryUpstreamCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R containerVirtualRegistryUpstreamDelete(
            GitLabContainerVirtualRegistryUpstreamDeleteInput input,
            Function<GitLabContainerVirtualRegistryUpstreamDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R containerVirtualRegistryUpstreamUpdate(
            GitLabContainerVirtualRegistryUpstreamUpdateInput input,
            Function<GitLabContainerVirtualRegistryUpstreamUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R corpusCreate(
            GitLabCorpusCreateInput input, Function<GitLabCorpusCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createAlertIssue(
            GitLabCreateAlertIssueInput input, Function<GitLabCreateAlertIssuePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.0")
    <R extends @Nullable Object> @Nullable R createAnnotation(
            GitLabCreateAnnotationInput input, Function<GitLabCreateAnnotationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createBoard(
            GitLabCreateBoardInput input, Function<GitLabCreateBoardPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createBranch(
            GitLabCreateBranchInput input, Function<GitLabCreateBranchPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createClusterAgent(
            GitLabCreateClusterAgentInput input, Function<GitLabCreateClusterAgentPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createComplianceFramework(
            GitLabCreateComplianceFrameworkInput input,
            Function<GitLabCreateComplianceFrameworkPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R createComplianceFrameworkFromTemplate(
            GitLabCreateComplianceFrameworkFromTemplateInput input,
            Function<GitLabCreateComplianceFrameworkFromTemplatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R createComplianceRequirement(
            GitLabCreateComplianceRequirementInput input,
            Function<GitLabCreateComplianceRequirementPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R createComplianceRequirementsControl(
            GitLabCreateComplianceRequirementsControlInput input,
            Function<GitLabCreateComplianceRequirementsControlPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createContainerProtectionRepositoryRule(
            GitLabCreateContainerProtectionRepositoryRuleInput input,
            Function<GitLabCreateContainerProtectionRepositoryRulePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R createContainerProtectionTagRule(
            GitLabCreateContainerProtectionTagRuleInput input,
            Function<GitLabCreateContainerProtectionTagRulePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R createCustomDashboard(
            GitLabCreateCustomDashboardInput input, Function<GitLabCreateCustomDashboardPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createCustomEmoji(
            GitLabCreateCustomEmojiInput input, Function<GitLabCreateCustomEmojiPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createDiffNote(
            GitLabCreateDiffNoteInput input, Function<GitLabCreateDiffNotePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createDiscussion(
            GitLabCreateDiscussionInput input, Function<GitLabCreateDiscussionPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R createEpic(
            GitLabCreateEpicInput input, Function<GitLabCreateEpicPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R createFunctionalVerificationWorkflow(
            GitLabCreateFunctionalVerificationWorkflowInput input,
            Function<GitLabCreateFunctionalVerificationWorkflowPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createImageDiffNote(
            GitLabCreateImageDiffNoteInput input, Function<GitLabCreateImageDiffNotePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createIssue(
            GitLabCreateIssueInput input, Function<GitLabCreateIssuePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "14.0")
    <R extends @Nullable Object> @Nullable R createIteration(
            GitLabCreateIterationInput input, Function<GitLabCreateIterationPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R createLatestDiffNote(
            GitLabCreateLatestDiffNoteInput input, Function<GitLabCreateLatestDiffNotePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createNote(
            GitLabCreateNoteInput input, Function<GitLabCreateNotePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createPackagesProtectionRule(
            GitLabCreatePackagesProtectionRuleInput input,
            Function<GitLabCreatePackagesProtectionRulePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createRequirement(
            GitLabCreateRequirementInput input, Function<GitLabCreateRequirementPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createSnippet(
            GitLabCreateSnippetInput input, Function<GitLabCreateSnippetPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R createTerraformStateProtectionRule(
            GitLabCreateTerraformStateProtectionRuleInput input,
            Function<GitLabCreateTerraformStateProtectionRulePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createTestCase(
            GitLabCreateTestCaseInput input, Function<GitLabCreateTestCasePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R customFieldArchive(
            GitLabCustomFieldArchiveInput input, Function<GitLabCustomFieldArchivePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R customFieldCreate(
            GitLabCustomFieldCreateInput input, Function<GitLabCustomFieldCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R customFieldUnarchive(
            GitLabCustomFieldUnarchiveInput input, Function<GitLabCustomFieldUnarchivePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R customFieldUpdate(
            GitLabCustomFieldUpdateInput input, Function<GitLabCustomFieldUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R customerRelationsContactCreate(
            GitLabCustomerRelationsContactCreateInput input,
            Function<GitLabCustomerRelationsContactCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R customerRelationsContactUpdate(
            GitLabCustomerRelationsContactUpdateInput input,
            Function<GitLabCustomerRelationsContactUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R customerRelationsOrganizationCreate(
            GitLabCustomerRelationsOrganizationCreateInput input,
            Function<GitLabCustomerRelationsOrganizationCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R customerRelationsOrganizationUpdate(
            GitLabCustomerRelationsOrganizationUpdateInput input,
            Function<GitLabCustomerRelationsOrganizationUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastOnDemandScanCreate(
            GitLabDastOnDemandScanCreateInput input,
            Function<GitLabDastOnDemandScanCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastProfileCreate(
            GitLabDastProfileCreateInput input, Function<GitLabDastProfileCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastProfileDelete(
            GitLabDastProfileDeleteInput input, Function<GitLabDastProfileDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastProfileRun(
            GitLabDastProfileRunInput input, Function<GitLabDastProfileRunPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastProfileUpdate(
            GitLabDastProfileUpdateInput input, Function<GitLabDastProfileUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastScannerProfileCreate(
            GitLabDastScannerProfileCreateInput input,
            Function<GitLabDastScannerProfileCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastScannerProfileDelete(
            GitLabDastScannerProfileDeleteInput input,
            Function<GitLabDastScannerProfileDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastScannerProfileUpdate(
            GitLabDastScannerProfileUpdateInput input,
            Function<GitLabDastScannerProfileUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastSiteProfileCreate(
            GitLabDastSiteProfileCreateInput input, Function<GitLabDastSiteProfileCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastSiteProfileDelete(
            GitLabDastSiteProfileDeleteInput input, Function<GitLabDastSiteProfileDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastSiteProfileUpdate(
            GitLabDastSiteProfileUpdateInput input, Function<GitLabDastSiteProfileUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastSiteTokenCreate(
            GitLabDastSiteTokenCreateInput input, Function<GitLabDastSiteTokenCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastSiteValidationCreate(
            GitLabDastSiteValidationCreateInput input,
            Function<GitLabDastSiteValidationCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastSiteValidationRevoke(
            GitLabDastSiteValidationRevokeInput input,
            Function<GitLabDastSiteValidationRevokePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.0")
    <R extends @Nullable Object> @Nullable R deleteAnnotation(
            GitLabDeleteAnnotationInput input, Function<GitLabDeleteAnnotationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deleteContainerProtectionRepositoryRule(
            GitLabDeleteContainerProtectionRepositoryRuleInput input,
            Function<GitLabDeleteContainerProtectionRepositoryRulePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R deleteContainerProtectionTagRule(
            GitLabDeleteContainerProtectionTagRuleInput input,
            Function<GitLabDeleteContainerProtectionTagRulePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R deleteConversationThread(
            GitLabDeleteConversationThreadInput input,
            Function<GitLabDeleteConversationThreadPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R deleteCustomDashboard(
            GitLabDeleteCustomDashboardInput input, Function<GitLabDeleteCustomDashboardPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R deleteDuoWorkflowsWorkflow(
            GitLabDeleteDuoWorkflowsWorkflowInput input,
            Function<GitLabDeleteDuoWorkflowsWorkflowPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R deleteGroupCustomAttribute(
            GitLabDeleteGroupCustomAttributeInput input,
            Function<GitLabDeleteGroupCustomAttributePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deletePackagesProtectionRule(
            GitLabDeletePackagesProtectionRuleInput input,
            Function<GitLabDeletePackagesProtectionRulePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R deletePagesDeployment(
            GitLabDeletePagesDeploymentInput input, Function<GitLabDeletePagesDeploymentPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R deleteProjectCustomAttribute(
            GitLabDeleteProjectCustomAttributeInput input,
            Function<GitLabDeleteProjectCustomAttributePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R deleteTerraformStateProtectionRule(
            GitLabDeleteTerraformStateProtectionRuleInput input,
            Function<GitLabDeleteTerraformStateProtectionRulePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R deleteUserCustomAttribute(
            GitLabDeleteUserCustomAttributeInput input,
            Function<GitLabDeleteUserCustomAttributePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R dependencyFirewallEnable(
            GitLabDependencyFirewallEnableInput input,
            Function<GitLabDependencyFirewallEnablePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R designManagementDelete(
            GitLabDesignManagementDeleteInput input,
            Function<GitLabDesignManagementDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R designManagementMove(
            GitLabDesignManagementMoveInput input, Function<GitLabDesignManagementMovePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R designManagementUpdate(
            GitLabDesignManagementUpdateInput input,
            Function<GitLabDesignManagementUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R designManagementUpload(
            GitLabDesignManagementUploadInput input,
            Function<GitLabDesignManagementUploadPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R destroyBoard(
            GitLabDestroyBoardInput input, Function<GitLabDestroyBoardPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R destroyBoardList(
            GitLabDestroyBoardListInput input, Function<GitLabDestroyBoardListPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R destroyComplianceFramework(
            GitLabDestroyComplianceFrameworkInput input,
            Function<GitLabDestroyComplianceFrameworkPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R destroyComplianceRequirement(
            GitLabDestroyComplianceRequirementInput input,
            Function<GitLabDestroyComplianceRequirementPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R destroyComplianceRequirementsControl(
            GitLabDestroyComplianceRequirementsControlInput input,
            Function<GitLabDestroyComplianceRequirementsControlPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R destroyContainerRepository(
            GitLabDestroyContainerRepositoryInput input,
            Function<GitLabDestroyContainerRepositoryPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R destroyContainerRepositoryTags(
            GitLabDestroyContainerRepositoryTagsInput input,
            Function<GitLabDestroyContainerRepositoryTagsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R destroyCustomEmoji(
            GitLabDestroyCustomEmojiInput input, Function<GitLabDestroyCustomEmojiPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R destroyEpicBoard(
            GitLabDestroyEpicBoardInput input, Function<GitLabDestroyEpicBoardPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R destroyNote(
            GitLabDestroyNoteInput input, Function<GitLabDestroyNotePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R destroyPackage(
            GitLabDestroyPackageInput input, Function<GitLabDestroyPackagePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R destroyPackageFile(
            GitLabDestroyPackageFileInput input, Function<GitLabDestroyPackageFilePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R destroyPackageFiles(
            GitLabDestroyPackageFilesInput input, Function<GitLabDestroyPackageFilesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R destroyPackages(
            GitLabDestroyPackagesInput input, Function<GitLabDestroyPackagesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R destroySnippet(
            GitLabDestroySnippetInput input, Function<GitLabDestroySnippetPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R devfileValidate(
            GitLabDevfileValidateInput input, Function<GitLabDevfileValidatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R disableDevopsAdoptionNamespace(
            GitLabDisableDevopsAdoptionNamespaceInput input,
            Function<GitLabDisableDevopsAdoptionNamespacePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R discussionToggleResolve(
            GitLabDiscussionToggleResolveInput input,
            Function<GitLabDiscussionToggleResolvePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R dismissPolicyViolations(
            GitLabDismissPolicyViolationsInput input,
            Function<GitLabDismissPolicyViolationsPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R duoSettingsUpdate(
            GitLabDuoSettingsUpdateInput input, Function<GitLabDuoSettingsUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R duoUserFeedback(
            GitLabDuoUserFeedbackInput input, Function<GitLabDuoUserFeedbackPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R echoCreate(
            GitLabEchoCreateInput input, Function<GitLabEchoCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R enableDevopsAdoptionNamespace(
            GitLabEnableDevopsAdoptionNamespaceInput input,
            Function<GitLabEnableDevopsAdoptionNamespacePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R environmentCreate(
            GitLabEnvironmentCreateInput input, Function<GitLabEnvironmentCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R environmentDelete(
            GitLabEnvironmentDeleteInput input, Function<GitLabEnvironmentDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R environmentStop(
            GitLabEnvironmentStopInput input, Function<GitLabEnvironmentStopPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R environmentUpdate(
            GitLabEnvironmentUpdateInput input, Function<GitLabEnvironmentUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R environmentsCanaryIngressUpdate(
            GitLabEnvironmentsCanaryIngressUpdateInput input,
            Function<GitLabEnvironmentsCanaryIngressUpdatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R epicAddIssue(
            GitLabEpicAddIssueInput input, Function<GitLabEpicAddIssuePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R epicBoardCreate(
            GitLabEpicBoardCreateInput input, Function<GitLabEpicBoardCreatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R epicBoardListCreate(
            GitLabEpicBoardListCreateInput input, Function<GitLabEpicBoardListCreatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R epicBoardListDestroy(
            GitLabEpicBoardListDestroyInput input, Function<GitLabEpicBoardListDestroyPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R epicBoardUpdate(
            GitLabEpicBoardUpdateInput input, Function<GitLabEpicBoardUpdatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R epicMoveList(
            GitLabEpicMoveListInput input, Function<GitLabEpicMoveListPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R epicSetSubscription(
            GitLabEpicSetSubscriptionInput input, Function<GitLabEpicSetSubscriptionPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R epicTreeReorder(
            GitLabEpicTreeReorderInput input, Function<GitLabEpicTreeReorderPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R escalationPolicyCreate(
            GitLabEscalationPolicyCreateInput input,
            Function<GitLabEscalationPolicyCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R escalationPolicyDestroy(
            GitLabEscalationPolicyDestroyInput input,
            Function<GitLabEscalationPolicyDestroyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R escalationPolicyUpdate(
            GitLabEscalationPolicyUpdateInput input,
            Function<GitLabEscalationPolicyUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R exportRequirements(
            GitLabExportRequirementsInput input, Function<GitLabExportRequirementsPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R externalAuditEventDestinationCreate(
            GitLabExternalAuditEventDestinationCreateInput input,
            Function<GitLabExternalAuditEventDestinationCreatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R externalAuditEventDestinationDestroy(
            GitLabExternalAuditEventDestinationDestroyInput input,
            Function<GitLabExternalAuditEventDestinationDestroyPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R externalAuditEventDestinationUpdate(
            GitLabExternalAuditEventDestinationUpdateInput input,
            Function<GitLabExternalAuditEventDestinationUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R geoRegistriesBulkUpdate(
            GitLabGeoRegistriesBulkUpdateInput input,
            Function<GitLabGeoRegistriesBulkUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R geoRegistriesUpdate(
            GitLabGeoRegistriesUpdateInput input, Function<GitLabGeoRegistriesUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R gitlabSubscriptionActivate(
            GitLabSubscriptionActivateInput input, Function<GitLabSubscriptionActivatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R googleCloudLoggingConfigurationCreate(
            GitLabGoogleCloudLoggingConfigurationCreateInput input,
            Function<GitLabGoogleCloudLoggingConfigurationCreatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R googleCloudLoggingConfigurationDestroy(
            GitLabGoogleCloudLoggingConfigurationDestroyInput input,
            Function<GitLabGoogleCloudLoggingConfigurationDestroyPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R googleCloudLoggingConfigurationUpdate(
            GitLabGoogleCloudLoggingConfigurationUpdateInput input,
            Function<GitLabGoogleCloudLoggingConfigurationUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R governPolicyCreate(
            GitLabGovernPolicyCreateInput input, Function<GitLabGovernPolicyCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R governPolicyDelete(
            GitLabGovernPolicyDeleteInput input, Function<GitLabGovernPolicyDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R governPolicyUpdate(
            GitLabGovernPolicyUpdateInput input, Function<GitLabGovernPolicyUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R groupAuditEventStreamingDestinationsCreate(
            GitLabGroupAuditEventStreamingDestinationsCreateInput input,
            Function<GitLabGroupAuditEventStreamingDestinationsCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R groupAuditEventStreamingDestinationsDelete(
            GitLabGroupAuditEventStreamingDestinationsDeleteInput input,
            Function<GitLabGroupAuditEventStreamingDestinationsDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R groupAuditEventStreamingDestinationsUpdate(
            GitLabGroupAuditEventStreamingDestinationsUpdateInput input,
            Function<GitLabGroupAuditEventStreamingDestinationsUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R groupMemberBulkUpdate(
            GitLabGroupMemberBulkUpdateInput input, Function<GitLabGroupMemberBulkUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R groupMembersExport(
            GitLabGroupMembersExportInput input, Function<GitLabGroupMembersExportPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R groupSavedReplyCreate(
            GitLabGroupSavedReplyCreateInput input, Function<GitLabGroupSavedReplyCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R groupSavedReplyDestroy(
            GitLabGroupSavedReplyDestroyInput input,
            Function<GitLabGroupSavedReplyDestroyPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R groupSavedReplyUpdate(
            GitLabGroupSavedReplyUpdateInput input, Function<GitLabGroupSavedReplyUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R groupSecretCreate(
            GitLabGroupSecretCreateInput input, Function<GitLabGroupSecretCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R groupSecretDelete(
            GitLabGroupSecretDeleteInput input, Function<GitLabGroupSecretDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R groupSecretUpdate(
            GitLabGroupSecretUpdateInput input, Function<GitLabGroupSecretUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R groupSecretsManagerDeprovision(
            GitLabGroupSecretsManagerDeprovisionInput input,
            Function<GitLabGroupSecretsManagerDeprovisionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R groupSecretsManagerInitialize(
            GitLabGroupSecretsManagerInitializeInput input,
            Function<GitLabGroupSecretsManagerInitializePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R groupSecretsPermissionDelete(
            GitLabGroupSecretsPermissionDeleteInput input,
            Function<GitLabGroupSecretsPermissionDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R groupSecretsPermissionUpdate(
            GitLabGroupSecretsPermissionUpdateInput input,
            Function<GitLabGroupSecretsPermissionUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R groupTransfer(
            GitLabGroupTransferInput input, Function<GitLabGroupTransferPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R groupUpdate(
            GitLabGroupUpdateInput input, Function<GitLabGroupUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R httpIntegrationCreate(
            GitLabHttpIntegrationCreateInput input, Function<GitLabHttpIntegrationCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R httpIntegrationDestroy(
            GitLabHttpIntegrationDestroyInput input,
            Function<GitLabHttpIntegrationDestroyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R httpIntegrationResetToken(
            GitLabHttpIntegrationResetTokenInput input,
            Function<GitLabHttpIntegrationResetTokenPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R httpIntegrationUpdate(
            GitLabHttpIntegrationUpdateInput input, Function<GitLabHttpIntegrationUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R importSourceUserCancelReassignment(
            GitLabImportSourceUserCancelReassignmentInput input,
            Function<GitLabImportSourceUserCancelReassignmentPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R importSourceUserKeepAllAsPlaceholder(
            GitLabImportSourceUserKeepAllAsPlaceholderInput input,
            Function<GitLabImportSourceUserKeepAllAsPlaceholderPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R importSourceUserKeepAsPlaceholder(
            GitLabImportSourceUserKeepAsPlaceholderInput input,
            Function<GitLabImportSourceUserKeepAsPlaceholderPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R importSourceUserReassign(
            GitLabImportSourceUserReassignInput input,
            Function<GitLabImportSourceUserReassignPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R importSourceUserResendNotification(
            GitLabImportSourceUserResendNotificationInput input,
            Function<GitLabImportSourceUserResendNotificationPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R importSourceUserRetryFailedReassignment(
            GitLabImportSourceUserRetryFailedReassignmentInput input,
            Function<GitLabImportSourceUserRetryFailedReassignmentPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R importSourceUserRevoke(
            GitLabImportSourceUserRevokeInput input,
            Function<GitLabImportSourceUserRevokePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R importSourceUserUndoKeepAsPlaceholder(
            GitLabImportSourceUserUndoKeepAsPlaceholderInput input,
            Function<GitLabImportSourceUserUndoKeepAsPlaceholderPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R instanceAuditEventStreamingDestinationsCreate(
            GitLabInstanceAuditEventStreamingDestinationsCreateInput input,
            Function<GitLabInstanceAuditEventStreamingDestinationsCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R instanceAuditEventStreamingDestinationsDelete(
            GitLabInstanceAuditEventStreamingDestinationsDeleteInput input,
            Function<GitLabInstanceAuditEventStreamingDestinationsDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R instanceAuditEventStreamingDestinationsUpdate(
            GitLabInstanceAuditEventStreamingDestinationsUpdateInput input,
            Function<GitLabInstanceAuditEventStreamingDestinationsUpdatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R instanceExternalAuditEventDestinationCreate(
            GitLabInstanceExternalAuditEventDestinationCreateInput input,
            Function<GitLabInstanceExternalAuditEventDestinationCreatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R instanceExternalAuditEventDestinationDestroy(
            GitLabInstanceExternalAuditEventDestinationDestroyInput input,
            Function<GitLabInstanceExternalAuditEventDestinationDestroyPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R instanceExternalAuditEventDestinationUpdate(
            GitLabInstanceExternalAuditEventDestinationUpdateInput input,
            Function<GitLabInstanceExternalAuditEventDestinationUpdatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R instanceGoogleCloudLoggingConfigurationCreate(
            GitLabInstanceGoogleCloudLoggingConfigurationCreateInput input,
            Function<GitLabInstanceGoogleCloudLoggingConfigurationCreatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R instanceGoogleCloudLoggingConfigurationDestroy(
            GitLabInstanceGoogleCloudLoggingConfigurationDestroyInput input,
            Function<GitLabInstanceGoogleCloudLoggingConfigurationDestroyPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    <R extends @Nullable Object> @Nullable R instanceGoogleCloudLoggingConfigurationUpdate(
            GitLabInstanceGoogleCloudLoggingConfigurationUpdateInput input,
            Function<GitLabInstanceGoogleCloudLoggingConfigurationUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R instanceSecretsManagerEnroll(
            GitLabInstanceSecretsManagerEnrollInput input,
            Function<GitLabInstanceSecretsManagerEnrollPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R instanceSecretsManagerUnenroll(
            GitLabInstanceSecretsManagerUnenrollInput input,
            Function<GitLabInstanceSecretsManagerUnenrollPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R integrationExclusionCreate(
            GitLabIntegrationExclusionCreateInput input,
            Function<GitLabIntegrationExclusionCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R integrationExclusionDelete(
            GitLabIntegrationExclusionDeleteInput input,
            Function<GitLabIntegrationExclusionDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issuableResourceLinkCreate(
            GitLabIssuableResourceLinkCreateInput input,
            Function<GitLabIssuableResourceLinkCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issuableResourceLinkDestroy(
            GitLabIssuableResourceLinkDestroyInput input,
            Function<GitLabIssuableResourceLinkDestroyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueLinkAlerts(
            GitLabIssueLinkAlertsInput input, Function<GitLabIssueLinkAlertsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueMove(
            GitLabIssueMoveInput input, Function<GitLabIssueMovePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueMoveList(
            GitLabIssueMoveListInput input, Function<GitLabIssueMoveListPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueSetAssignees(
            GitLabIssueSetAssigneesInput input, Function<GitLabIssueSetAssigneesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueSetConfidential(
            GitLabIssueSetConfidentialInput input, Function<GitLabIssueSetConfidentialPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueSetCrmContacts(
            GitLabIssueSetCrmContactsInput input, Function<GitLabIssueSetCrmContactsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueSetDueDate(
            GitLabIssueSetDueDateInput input, Function<GitLabIssueSetDueDatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R issueSetEpic(
            GitLabIssueSetEpicInput input, Function<GitLabIssueSetEpicPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueSetEscalationPolicy(
            GitLabIssueSetEscalationPolicyInput input,
            Function<GitLabIssueSetEscalationPolicyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueSetEscalationStatus(
            GitLabIssueSetEscalationStatusInput input,
            Function<GitLabIssueSetEscalationStatusPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueSetIteration(
            GitLabIssueSetIterationInput input, Function<GitLabIssueSetIterationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueSetLocked(
            GitLabIssueSetLockedInput input, Function<GitLabIssueSetLockedPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueSetSeverity(
            GitLabIssueSetSeverityInput input, Function<GitLabIssueSetSeverityPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueSetSubscription(
            GitLabIssueSetSubscriptionInput input, Function<GitLabIssueSetSubscriptionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueSetWeight(
            GitLabIssueSetWeightInput input, Function<GitLabIssueSetWeightPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueUnlinkAlert(
            GitLabIssueUnlinkAlertInput input, Function<GitLabIssueUnlinkAlertPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R iterationCadenceCreate(
            GitLabIterationCadenceCreateInput input,
            Function<GitLabIterationCadenceCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R iterationCadenceDestroy(
            GitLabIterationCadenceDestroyInput input,
            Function<GitLabIterationCadenceDestroyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R iterationCadenceUpdate(
            GitLabIterationCadenceUpdateInput input,
            Function<GitLabIterationCadenceUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R iterationCreate(
            GitLabIterationCreateInput input, Function<GitLabIterationCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R iterationDelete(
            GitLabIterationDeleteInput input, Function<GitLabIterationDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R jiraImportStart(
            GitLabJiraImportStartInput input, Function<GitLabJiraImportStartPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R jiraImportUsers(
            GitLabJiraImportUsersInput input, Function<GitLabJiraImportUsersPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R jobArtifactsDestroy(
            GitLabJobArtifactsDestroyInput input, Function<GitLabJobArtifactsDestroyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R jobCancel(
            GitLabJobCancelInput input, Function<GitLabJobCancelPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R jobPlay(
            GitLabJobPlayInput input, Function<GitLabJobPlayPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R jobRetry(
            GitLabJobRetryInput input, Function<GitLabJobRetryPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R jobUnschedule(
            GitLabJobUnscheduleInput input, Function<GitLabJobUnschedulePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R labelCreate(
            GitLabLabelCreateInput input, Function<GitLabLabelCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R labelUpdate(
            GitLabLabelUpdateInput input, Function<GitLabLabelUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ldapAdminRoleLinkCreate(
            GitLabLdapAdminRoleLinkCreateInput input,
            Function<GitLabLdapAdminRoleLinkCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ldapAdminRoleLinkDestroy(
            GitLabLdapAdminRoleLinkDestroyInput input,
            Function<GitLabLdapAdminRoleLinkDestroyPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R lifecycleAttachWorkItemType(
            GitLabLifecycleAttachWorkItemTypeInput input,
            Function<GitLabLifecycleAttachWorkItemTypePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R lifecycleCreate(
            GitLabLifecycleCreateInput input, Function<GitLabLifecycleCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R lifecycleDelete(
            GitLabLifecycleDeleteInput input, Function<GitLabLifecycleDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R lifecycleUpdate(
            GitLabLifecycleUpdateInput input, Function<GitLabLifecycleUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R linkProjectComplianceViolationIssue(
            GitLabLinkProjectComplianceViolationIssueInput input,
            Function<GitLabLinkProjectComplianceViolationIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R markAsSpamSnippet(
            GitLabMarkAsSpamSnippetInput input, Function<GitLabMarkAsSpamSnippetPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mavenCacheEntryDelete(
            GitLabMavenCacheEntryDeleteInput input, Function<GitLabMavenCacheEntryDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mavenUpstreamCacheDelete(
            GitLabMavenUpstreamCacheDeleteInput input,
            Function<GitLabMavenUpstreamCacheDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mavenUpstreamCreate(
            GitLabMavenUpstreamCreateInput input, Function<GitLabMavenUpstreamCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mavenUpstreamDelete(
            GitLabMavenUpstreamDeleteInput input, Function<GitLabMavenUpstreamDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mavenUpstreamUpdate(
            GitLabMavenUpstreamUpdateInput input, Function<GitLabMavenUpstreamUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mavenVirtualRegistryCacheDelete(
            GitLabMavenVirtualRegistryCacheDeleteInput input,
            Function<GitLabMavenVirtualRegistryCacheDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mavenVirtualRegistryCreate(
            GitLabMavenVirtualRegistryCreateInput input,
            Function<GitLabMavenVirtualRegistryCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mavenVirtualRegistryDelete(
            GitLabMavenVirtualRegistryDeleteInput input,
            Function<GitLabMavenVirtualRegistryDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mavenVirtualRegistryUpdate(
            GitLabMavenVirtualRegistryUpdateInput input,
            Function<GitLabMavenVirtualRegistryUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mavenVirtualRegistryUpstreamDelete(
            GitLabMavenVirtualRegistryUpstreamDeleteInput input,
            Function<GitLabMavenVirtualRegistryUpstreamDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mavenVirtualRegistryUpstreamUpdate(
            GitLabMavenVirtualRegistryUpstreamUpdateInput input,
            Function<GitLabMavenVirtualRegistryUpstreamUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R memberRoleAdminCreate(
            GitLabMemberRoleAdminCreateInput input, Function<GitLabMemberRoleAdminCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R memberRoleAdminDelete(
            GitLabMemberRoleAdminDeleteInput input, Function<GitLabMemberRoleAdminDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R memberRoleAdminUpdate(
            GitLabMemberRoleAdminUpdateInput input, Function<GitLabMemberRoleAdminUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R memberRoleCreate(
            GitLabMemberRoleCreateInput input, Function<GitLabMemberRoleCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R memberRoleDelete(
            GitLabMemberRoleDeleteInput input, Function<GitLabMemberRoleDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R memberRoleToUserAssign(
            GitLabMemberRoleToUserAssignInput input,
            Function<GitLabMemberRoleToUserAssignPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R memberRoleUpdate(
            GitLabMemberRoleUpdateInput input, Function<GitLabMemberRoleUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestAccept(
            GitLabMergeRequestAcceptInput input, Function<GitLabMergeRequestAcceptPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mergeRequestBypassSecurityPolicy(
            GitLabMergeRequestBypassSecurityPolicyInput input,
            Function<GitLabMergeRequestBypassSecurityPolicyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestCreate(
            GitLabMergeRequestCreateInput input, Function<GitLabMergeRequestCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestCreateWorkItemRelations(
            GitLabMergeRequestCreateWorkItemRelationsInput input,
            Function<GitLabMergeRequestCreateWorkItemRelationsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestDestroyRequestedChanges(
            GitLabMergeRequestDestroyRequestedChangesInput input,
            Function<GitLabMergeRequestDestroyRequestedChangesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestDestroyWorkItemRelations(
            GitLabMergeRequestDestroyWorkItemRelationsInput input,
            Function<GitLabMergeRequestDestroyWorkItemRelationsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestPipelineCreate(
            GitLabMergeRequestPipelineCreateInput input,
            Function<GitLabMergeRequestPipelineCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestRequestChanges(
            GitLabMergeRequestRequestChangesInput input,
            Function<GitLabMergeRequestRequestChangesPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mergeRequestResolveConflicts(
            GitLabMergeRequestResolveConflictsInput input,
            Function<GitLabMergeRequestResolveConflictsPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mergeRequestResyncSecurityPolicies(
            GitLabMergeRequestResyncSecurityPoliciesInput input,
            Function<GitLabMergeRequestResyncSecurityPoliciesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestReviewerRereview(
            GitLabMergeRequestReviewerRereviewInput input,
            Function<GitLabMergeRequestReviewerRereviewPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mergeRequestSavedViewCreate(
            GitLabMergeRequestSavedViewCreateInput input,
            Function<GitLabMergeRequestSavedViewCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mergeRequestSavedViewDelete(
            GitLabMergeRequestSavedViewDeleteInput input,
            Function<GitLabMergeRequestSavedViewDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mergeRequestSavedViewUpdate(
            GitLabMergeRequestSavedViewUpdateInput input,
            Function<GitLabMergeRequestSavedViewUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestSetAssignees(
            GitLabMergeRequestSetAssigneesInput input,
            Function<GitLabMergeRequestSetAssigneesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestSetBlockingMergeRequests(
            GitLabMergeRequestSetBlockingMergeRequestsInput input,
            Function<GitLabMergeRequestSetBlockingMergeRequestsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestSetDraft(
            GitLabMergeRequestSetDraftInput input, Function<GitLabMergeRequestSetDraftPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestSetLabels(
            GitLabMergeRequestSetLabelsInput input, Function<GitLabMergeRequestSetLabelsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestSetLocked(
            GitLabMergeRequestSetLockedInput input, Function<GitLabMergeRequestSetLockedPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestSetMilestone(
            GitLabMergeRequestSetMilestoneInput input,
            Function<GitLabMergeRequestSetMilestonePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestSetReviewers(
            GitLabMergeRequestSetReviewersInput input,
            Function<GitLabMergeRequestSetReviewersPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestSetSubscription(
            GitLabMergeRequestSetSubscriptionInput input,
            Function<GitLabMergeRequestSetSubscriptionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestUpdate(
            GitLabMergeRequestUpdateInput input, Function<GitLabMergeRequestUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequestUpdateApprovalRule(
            GitLabMergeRequestUpdateApprovalRuleInput input,
            Function<GitLabMergeRequestUpdateApprovalRulePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mergeRequestsCsvExport(
            GitLabMergeRequestsCsvExportInput input,
            Function<GitLabMergeRequestsCsvExportPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mergeTrainsDeleteCar(
            GitLabMergeTrainsDeleteCarInput input, Function<GitLabMergeTrainsDeleteCarPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mlModelCreate(
            GitLabMlModelCreateInput input, Function<GitLabMlModelCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mlModelDelete(
            GitLabMlModelDeleteInput input, Function<GitLabMlModelDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mlModelDestroy(
            GitLabMlModelDestroyInput input, Function<GitLabMlModelDestroyPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mlModelEdit(
            GitLabMlModelEditInput input, Function<GitLabMlModelEditPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mlModelVersionCreate(
            GitLabMlModelVersionCreateInput input, Function<GitLabMlModelVersionCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mlModelVersionDelete(
            GitLabMlModelVersionDeleteInput input, Function<GitLabMlModelVersionDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mlModelVersionEdit(
            GitLabMlModelVersionEditInput input, Function<GitLabMlModelVersionEditPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R namespaceBanDestroy(
            GitLabNamespaceBanDestroyInput input, Function<GitLabNamespaceBanDestroyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R namespaceCiCdSettingsUpdate(
            GitLabNamespaceCiCdSettingsUpdateInput input,
            Function<GitLabNamespaceCiCdSettingsUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R namespaceCreateRemoteDevelopmentClusterAgentMapping(
            GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInput input,
            Function<GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R namespaceDeleteRemoteDevelopmentClusterAgentMapping(
            GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInput input,
            Function<GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R namespaceSecretsManagerEnroll(
            GitLabNamespaceSecretsManagerEnrollInput input,
            Function<GitLabNamespaceSecretsManagerEnrollPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R namespaceSecretsManagerUnenroll(
            GitLabNamespaceSecretsManagerUnenrollInput input,
            Function<GitLabNamespaceSecretsManagerUnenrollPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R namespaceSettingsUpdate(
            GitLabNamespaceSettingsUpdateInput input,
            Function<GitLabNamespaceSettingsUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R namespacesRegenerateNewWorkItemEmailAddress(
            GitLabNamespacesRegenerateNewWorkItemEmailAddressInput input,
            Function<GitLabNamespacesRegenerateNewWorkItemEmailAddressPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R noteConvertToThread(
            GitLabNoteConvertToThreadInput input, Function<GitLabNoteConvertToThreadPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R oncallRotationCreate(
            GitLabOncallRotationCreateInput input, Function<GitLabOncallRotationCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R oncallRotationDestroy(
            GitLabOncallRotationDestroyInput input, Function<GitLabOncallRotationDestroyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R oncallRotationUpdate(
            GitLabOncallRotationUpdateInput input, Function<GitLabOncallRotationUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R oncallScheduleCreate(
            GitLabOncallScheduleCreateInput input, Function<GitLabOncallScheduleCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R oncallScheduleDestroy(
            GitLabOncallScheduleDestroyInput input, Function<GitLabOncallScheduleDestroyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R oncallScheduleUpdate(
            GitLabOncallScheduleUpdateInput input, Function<GitLabOncallScheduleUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R orbitExcludedGroupCreate(
            GitLabOrbitExcludedGroupCreateInput input,
            Function<GitLabOrbitExcludedGroupCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R orbitExcludedGroupDestroy(
            GitLabOrbitExcludedGroupDestroyInput input,
            Function<GitLabOrbitExcludedGroupDestroyPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R orbitInstanceStartTrial(
            GitLabOrbitInstanceStartTrialInput input,
            Function<GitLabOrbitInstanceStartTrialPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R orbitStartTrial(
            GitLabOrbitStartTrialInput input, Function<GitLabOrbitStartTrialPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R orbitUpdate(
            GitLabOrbitUpdateInput input, Function<GitLabOrbitUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R organizationConfirm(
            GitLabOrganizationConfirmInput input, Function<GitLabOrganizationConfirmPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R organizationCreate(
            GitLabOrganizationCreateInput input, Function<GitLabOrganizationCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R organizationCreateClusterAgentMapping(
            GitLabOrganizationCreateClusterAgentMappingInput input,
            Function<GitLabOrganizationCreateClusterAgentMappingPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R organizationDelete(
            GitLabOrganizationDeleteInput input, Function<GitLabOrganizationDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R organizationDeleteClusterAgentMapping(
            GitLabOrganizationDeleteClusterAgentMappingInput input,
            Function<GitLabOrganizationDeleteClusterAgentMappingPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R organizationRestore(
            GitLabOrganizationRestoreInput input, Function<GitLabOrganizationRestorePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R organizationUpdate(
            GitLabOrganizationUpdateInput input, Function<GitLabOrganizationUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R organizationUserCreate(
            GitLabOrganizationUserCreateInput input,
            Function<GitLabOrganizationUserCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R organizationUserDelete(
            GitLabOrganizationUserDeleteInput input,
            Function<GitLabOrganizationUserDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R organizationUserUpdate(
            GitLabOrganizationUserUpdateInput input,
            Function<GitLabOrganizationUserUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pagesMarkOnboardingComplete(
            GitLabPagesMarkOnboardingCompleteInput input,
            Function<GitLabPagesMarkOnboardingCompletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R personalAccessTokenCreate(
            GitLabPersonalAccessTokenCreateInput input,
            Function<GitLabPersonalAccessTokenCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R personalAccessTokenRevoke(
            GitLabPersonalAccessTokenRevokeInput input,
            Function<GitLabPersonalAccessTokenRevokePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R personalAccessTokenRotate(
            GitLabPersonalAccessTokenRotateInput input,
            Function<GitLabPersonalAccessTokenRotatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pipelineCancel(
            GitLabPipelineCancelInput input, Function<GitLabPipelineCancelPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pipelineCreate(
            GitLabPipelineCreateInput input, Function<GitLabPipelineCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pipelineDestroy(
            GitLabPipelineDestroyInput input, Function<GitLabPipelineDestroyPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R pipelineExecutionSchedulePolicyTestRun(
            GitLabPipelineExecutionSchedulePolicyTestRunInput input,
            Function<GitLabPipelineExecutionSchedulePolicyTestRunPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pipelineRetry(
            GitLabPipelineRetryInput input, Function<GitLabPipelineRetryPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pipelineScheduleCreate(
            GitLabPipelineScheduleCreateInput input,
            Function<GitLabPipelineScheduleCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pipelineScheduleDelete(
            GitLabPipelineScheduleDeleteInput input,
            Function<GitLabPipelineScheduleDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pipelineSchedulePlay(
            GitLabPipelineSchedulePlayInput input, Function<GitLabPipelineSchedulePlayPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pipelineScheduleTakeOwnership(
            GitLabPipelineScheduleTakeOwnershipInput input,
            Function<GitLabPipelineScheduleTakeOwnershipPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pipelineScheduleUpdate(
            GitLabPipelineScheduleUpdateInput input,
            Function<GitLabPipelineScheduleUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R pipelineTriggerCreate(
            GitLabPipelineTriggerCreateInput input, Function<GitLabPipelineTriggerCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R pipelineTriggerDelete(
            GitLabPipelineTriggerDeleteInput input, Function<GitLabPipelineTriggerDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R pipelineTriggerUpdate(
            GitLabPipelineTriggerUpdateInput input, Function<GitLabPipelineTriggerUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R processUserBillablePromotionRequest(
            GitLabProcessUserBillablePromotionRequestInput input,
            Function<GitLabProcessUserBillablePromotionRequestPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R projectBlobsRemove(
            GitLabProjectBlobsRemoveInput input, Function<GitLabProjectBlobsRemovePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectCiCdSettingsUpdate(
            GitLabProjectCiCdSettingsUpdateInput input,
            Function<GitLabProjectCiCdSettingsUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R projectCustomAttributeSet(
            GitLabProjectCustomAttributeSetInput input,
            Function<GitLabProjectCustomAttributeSetPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectMemberBulkUpdate(
            GitLabProjectMemberBulkUpdateInput input,
            Function<GitLabProjectMemberBulkUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R projectSavedReplyCreate(
            GitLabProjectSavedReplyCreateInput input,
            Function<GitLabProjectSavedReplyCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R projectSavedReplyDestroy(
            GitLabProjectSavedReplyDestroyInput input,
            Function<GitLabProjectSavedReplyDestroyPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R projectSavedReplyUpdate(
            GitLabProjectSavedReplyUpdateInput input,
            Function<GitLabProjectSavedReplyUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectSecretCreate(
            GitLabProjectSecretCreateInput input, Function<GitLabProjectSecretCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectSecretCreateFromLeakedToken(
            GitLabProjectSecretCreateFromLeakedTokenInput input,
            Function<GitLabProjectSecretCreateFromLeakedTokenPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectSecretDelete(
            GitLabProjectSecretDeleteInput input, Function<GitLabProjectSecretDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectSecretUpdate(
            GitLabProjectSecretUpdateInput input, Function<GitLabProjectSecretUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectSecretsManagerDeprovision(
            GitLabProjectSecretsManagerDeprovisionInput input,
            Function<GitLabProjectSecretsManagerDeprovisionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectSecretsManagerInitialize(
            GitLabProjectSecretsManagerInitializeInput input,
            Function<GitLabProjectSecretsManagerInitializePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectSecretsPermissionDelete(
            GitLabProjectSecretsPermissionDeleteInput input,
            Function<GitLabProjectSecretsPermissionDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectSecretsPermissionUpdate(
            GitLabProjectSecretsPermissionUpdateInput input,
            Function<GitLabProjectSecretsPermissionUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectSecurityExclusionCreate(
            GitLabProjectSecurityExclusionCreateInput input,
            Function<GitLabProjectSecurityExclusionCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectSecurityExclusionDelete(
            GitLabProjectSecurityExclusionDeleteInput input,
            Function<GitLabProjectSecurityExclusionDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectSecurityExclusionUpdate(
            GitLabProjectSecurityExclusionUpdateInput input,
            Function<GitLabProjectSecurityExclusionUpdatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.11")
    <R extends @Nullable Object> @Nullable R projectSetComplianceFramework(
            GitLabProjectSetComplianceFrameworkInput input,
            Function<GitLabProjectSetComplianceFrameworkPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.3")
    <R extends @Nullable Object> @Nullable R projectSetContinuousVulnerabilityScanning(
            GitLabProjectSetContinuousVulnerabilityScanningInput input,
            Function<GitLabProjectSetContinuousVulnerabilityScanningPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectSetLocked(
            GitLabProjectSetLockedInput input, Function<GitLabProjectSetLockedPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R projectSettingsUpdate(
            GitLabProjectSettingsUpdateInput input, Function<GitLabProjectSettingsUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectSubscriptionCreate(
            GitLabProjectSubscriptionCreateInput input,
            Function<GitLabProjectSubscriptionCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectSubscriptionDelete(
            GitLabProjectSubscriptionDeleteInput input,
            Function<GitLabProjectSubscriptionDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R projectSyncFork(
            GitLabProjectSyncForkInput input, Function<GitLabProjectSyncForkPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectTargetBranchRuleCreate(
            GitLabProjectTargetBranchRuleCreateInput input,
            Function<GitLabProjectTargetBranchRuleCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectTargetBranchRuleDestroy(
            GitLabProjectTargetBranchRuleDestroyInput input,
            Function<GitLabProjectTargetBranchRuleDestroyPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R projectTextReplace(
            GitLabProjectTextReplaceInput input, Function<GitLabProjectTextReplacePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R projectTransfer(
            GitLabProjectTransferInput input, Function<GitLabProjectTransferPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectUpdateComplianceFrameworks(
            GitLabProjectUpdateComplianceFrameworksInput input,
            Function<GitLabProjectUpdateComplianceFrameworksPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.2")
    <R extends @Nullable Object> @Nullable R prometheusIntegrationCreate(
            GitLabPrometheusIntegrationCreateInput input,
            Function<GitLabPrometheusIntegrationCreatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.2")
    <R extends @Nullable Object> @Nullable R prometheusIntegrationResetToken(
            GitLabPrometheusIntegrationResetTokenInput input,
            Function<GitLabPrometheusIntegrationResetTokenPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.2")
    <R extends @Nullable Object> @Nullable R prometheusIntegrationUpdate(
            GitLabPrometheusIntegrationUpdateInput input,
            Function<GitLabPrometheusIntegrationUpdatePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R promoteToEpic(
            GitLabPromoteToEpicInput input, Function<GitLabPromoteToEpicPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R refreshFindingTokenStatus(
            GitLabRefreshFindingTokenStatusInput input,
            Function<GitLabRefreshFindingTokenStatusPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R refreshSecurityFindingTokenStatus(
            GitLabRefreshSecurityFindingTokenStatusInput input,
            Function<GitLabRefreshSecurityFindingTokenStatusPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R refreshStandardsAdherenceChecks(
            GitLabRefreshStandardsAdherenceChecksInput input,
            Function<GitLabRefreshStandardsAdherenceChecksPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R refreshVulnerabilityFindingTokenStatus(
            GitLabRefreshVulnerabilityFindingTokenStatusInput input,
            Function<GitLabRefreshVulnerabilityFindingTokenStatusPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R releaseAssetLinkCreate(
            GitLabReleaseAssetLinkCreateInput input,
            Function<GitLabReleaseAssetLinkCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R releaseAssetLinkDelete(
            GitLabReleaseAssetLinkDeleteInput input,
            Function<GitLabReleaseAssetLinkDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R releaseAssetLinkUpdate(
            GitLabReleaseAssetLinkUpdateInput input,
            Function<GitLabReleaseAssetLinkUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R releaseCreate(
            GitLabReleaseCreateInput input, Function<GitLabReleaseCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R releaseDelete(
            GitLabReleaseDeleteInput input, Function<GitLabReleaseDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R releaseUpdate(
            GitLabReleaseUpdateInput input, Function<GitLabReleaseUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R removeProjectFromSecurityDashboard(
            GitLabRemoveProjectFromSecurityDashboardInput input,
            Function<GitLabRemoveProjectFromSecurityDashboardPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R repositionImageDiffNote(
            GitLabRepositionImageDiffNoteInput input,
            Function<GitLabRepositionImageDiffNotePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R restorePagesDeployment(
            GitLabRestorePagesDeploymentInput input,
            Function<GitLabRestorePagesDeploymentPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R resyncSecurityPolicies(
            GitLabResyncSecurityPoliciesInput input,
            Function<GitLabResyncSecurityPoliciesPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R runnerAssignToProject(
            GitLabRunnerAssignToProjectInput input, Function<GitLabRunnerAssignToProjectPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R runnerBulkPause(
            GitLabRunnerBulkPauseInput input, Function<GitLabRunnerBulkPausePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R runnerCacheClear(
            GitLabRunnerCacheClearInput input, Function<GitLabRunnerCacheClearPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R runnerCreate(
            GitLabRunnerCreateInput input, Function<GitLabRunnerCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R runnerDelete(
            GitLabRunnerDeleteInput input, Function<GitLabRunnerDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R runnerUnassignFromProject(
            GitLabRunnerUnassignFromProjectInput input,
            Function<GitLabRunnerUnassignFromProjectPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R runnerUpdate(
            GitLabRunnerUpdateInput input, Function<GitLabRunnerUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R runnersExportUsage(
            GitLabRunnersExportUsageInput input, Function<GitLabRunnersExportUsagePayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.7")
    <R extends @Nullable Object> @Nullable R runnersRegistrationTokenReset(
            GitLabRunnersRegistrationTokenResetInput input,
            Function<GitLabRunnersRegistrationTokenResetPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R safeDisablePipelineVariables(
            GitLabSafeDisablePipelineVariablesInput input,
            Function<GitLabSafeDisablePipelineVariablesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R savedReplyCreate(
            GitLabSavedReplyCreateInput input, Function<GitLabSavedReplyCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R savedReplyDestroy(
            GitLabSavedReplyDestroyInput input, Function<GitLabSavedReplyDestroyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R savedReplyUpdate(
            GitLabSavedReplyUpdateInput input, Function<GitLabSavedReplyUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R scanExecutionPolicyCommit(
            GitLabScanExecutionPolicyCommitInput input,
            Function<GitLabScanExecutionPolicyCommitPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R secretsManagerEnableAddOn(
            GitLabSecretsManagerEnableAddOnInput input,
            Function<GitLabSecretsManagerEnableAddOnPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R secretsManagerInstanceEnableAddOn(
            GitLabSecretsManagerInstanceEnableAddOnInput input,
            Function<GitLabSecretsManagerInstanceEnableAddOnPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R secretsManagerInstanceRefreshEntitlement(
            GitLabSecretsManagerInstanceRefreshEntitlementInput input,
            Function<GitLabSecretsManagerInstanceRefreshEntitlementPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R secretsManagerInstanceStartTrial(
            GitLabSecretsManagerInstanceStartTrialInput input,
            Function<GitLabSecretsManagerInstanceStartTrialPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R secretsManagerRefreshEntitlement(
            GitLabSecretsManagerRefreshEntitlementInput input,
            Function<GitLabSecretsManagerRefreshEntitlementPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R secretsManagerStartTrial(
            GitLabSecretsManagerStartTrialInput input,
            Function<GitLabSecretsManagerStartTrialPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityAiFlowFeedbackCreate(
            GitLabSecurityAiFlowFeedbackCreateInput input,
            Function<GitLabSecurityAiFlowFeedbackCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityAttributeCreate(
            GitLabSecurityAttributeCreateInput input,
            Function<GitLabSecurityAttributeCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityAttributeDestroy(
            GitLabSecurityAttributeDestroyInput input,
            Function<GitLabSecurityAttributeDestroyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityAttributeProjectUpdate(
            GitLabSecurityAttributeProjectUpdateInput input,
            Function<GitLabSecurityAttributeProjectUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityAttributeUpdate(
            GitLabSecurityAttributeUpdateInput input,
            Function<GitLabSecurityAttributeUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityCategoryCreate(
            GitLabSecurityCategoryCreateInput input,
            Function<GitLabSecurityCategoryCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityCategoryDestroy(
            GitLabSecurityCategoryDestroyInput input,
            Function<GitLabSecurityCategoryDestroyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityCategoryUpdate(
            GitLabSecurityCategoryUpdateInput input,
            Function<GitLabSecurityCategoryUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityFindingConfirm(
            GitLabSecurityFindingConfirmInput input,
            Function<GitLabSecurityFindingConfirmPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityFindingCreateIssue(
            GitLabSecurityFindingCreateIssueInput input,
            Function<GitLabSecurityFindingCreateIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityFindingCreateMergeRequest(
            GitLabSecurityFindingCreateMergeRequestInput input,
            Function<GitLabSecurityFindingCreateMergeRequestPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityFindingCreateVulnerability(
            GitLabSecurityFindingCreateVulnerabilityInput input,
            Function<GitLabSecurityFindingCreateVulnerabilityPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityFindingDismiss(
            GitLabSecurityFindingDismissInput input,
            Function<GitLabSecurityFindingDismissPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityFindingExternalIssueLinkCreate(
            GitLabSecurityFindingExternalIssueLinkCreateInput input,
            Function<GitLabSecurityFindingExternalIssueLinkCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityFindingJiraIssueFormUrlCreate(
            GitLabSecurityFindingJiraIssueFormUrlCreateInput input,
            Function<GitLabSecurityFindingJiraIssueFormUrlCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityFindingResolve(
            GitLabSecurityFindingResolveInput input,
            Function<GitLabSecurityFindingResolvePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityFindingRevertToDetected(
            GitLabSecurityFindingRevertToDetectedInput input,
            Function<GitLabSecurityFindingRevertToDetectedPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityFindingSeverityOverride(
            GitLabSecurityFindingSeverityOverrideInput input,
            Function<GitLabSecurityFindingSeverityOverridePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityPolicyProjectAssign(
            GitLabSecurityPolicyProjectAssignInput input,
            Function<GitLabSecurityPolicyProjectAssignPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityPolicyProjectCreate(
            GitLabSecurityPolicyProjectCreateInput input,
            Function<GitLabSecurityPolicyProjectCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityPolicyProjectCreateAsync(
            GitLabSecurityPolicyProjectCreateAsyncInput input,
            Function<GitLabSecurityPolicyProjectCreateAsyncPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityPolicyProjectUnassign(
            GitLabSecurityPolicyProjectUnassignInput input,
            Function<GitLabSecurityPolicyProjectUnassignPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityRefsTrack(
            GitLabSecurityRefsTrackInput input, Function<GitLabSecurityRefsTrackPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityRefsUntrack(
            GitLabSecurityRefsUntrackInput input, Function<GitLabSecurityRefsUntrackPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityScanProfileAttach(
            GitLabSecurityScanProfileAttachInput input,
            Function<GitLabSecurityScanProfileAttachPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityScanProfileCreate(
            GitLabSecurityScanProfileCreateInput input,
            Function<GitLabSecurityScanProfileCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityScanProfileDelete(
            GitLabSecurityScanProfileDeleteInput input,
            Function<GitLabSecurityScanProfileDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityScanProfileDetach(
            GitLabSecurityScanProfileDetachInput input,
            Function<GitLabSecurityScanProfileDetachPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityScanProfileRun(
            GitLabSecurityScanProfileRunInput input,
            Function<GitLabSecurityScanProfileRunPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityScanProfileUpdate(
            GitLabSecurityScanProfileUpdateInput input,
            Function<GitLabSecurityScanProfileUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityTrainingUpdate(
            GitLabSecurityTrainingUpdateInput input,
            Function<GitLabSecurityTrainingUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityUpdateTrackedContextQuota(
            GitLabSecurityUpdateTrackedContextQuotaInput input,
            Function<GitLabSecurityUpdateTrackedContextQuotaPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R setContainerScanningForRegistry(
            GitLabSetContainerScanningForRegistryInput input,
            Function<GitLabSetContainerScanningForRegistryPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R setCvsForContainerScanning(
            GitLabSetCvsForContainerScanningInput input,
            Function<GitLabSetCvsForContainerScanningPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R setCvsForDependencyScanning(
            GitLabSetCvsForDependencyScanningInput input,
            Function<GitLabSetCvsForDependencyScanningPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R setGroupCustomAttribute(
            GitLabSetGroupCustomAttributeInput input,
            Function<GitLabSetGroupCustomAttributePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R setGroupSecretPushProtection(
            GitLabSetGroupSecretPushProtectionInput input,
            Function<GitLabSetGroupSecretPushProtectionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R setGroupValidityChecks(
            GitLabSetGroupValidityChecksInput input,
            Function<GitLabSetGroupValidityChecksPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R setLicenseConfigurationSource(
            GitLabSetLicenseConfigurationSourceInput input,
            Function<GitLabSetLicenseConfigurationSourcePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R setLicenseScanningForCyclonedx(
            GitLabSetLicenseScanningForCyclonedxInput input,
            Function<GitLabSetLicenseScanningForCyclonedxPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R setPagesForceHttps(
            GitLabSetPagesForceHttpsInput input, Function<GitLabSetPagesForceHttpsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R setPagesUseUniqueDomain(
            GitLabSetPagesUseUniqueDomainInput input,
            Function<GitLabSetPagesUseUniqueDomainPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R setPreReceiveSecretDetection(
            GitLabSetPreReceiveSecretDetectionInput input,
            Function<GitLabSetPreReceiveSecretDetectionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R setSecretPushProtection(
            GitLabSetSecretPushProtectionInput input,
            Function<GitLabSetSecretPushProtectionPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R setValidityChecks(
            GitLabSetValidityChecksInput input, Function<GitLabSetValidityChecksPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R spendProfileCreate(
            GitLabSpendProfileCreateInput input, Function<GitLabSpendProfileCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R spendProfileDelete(
            GitLabSpendProfileDeleteInput input, Function<GitLabSpendProfileDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R spendProfileMembersAdd(
            GitLabSpendProfileMembersAddInput input,
            Function<GitLabSpendProfileMembersAddPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R spendProfileMembersRemove(
            GitLabSpendProfileMembersRemoveInput input,
            Function<GitLabSpendProfileMembersRemovePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R spendProfileUpdate(
            GitLabSpendProfileUpdateInput input, Function<GitLabSpendProfileUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R starProject(
            GitLabStarProjectInput input, Function<GitLabStarProjectPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R startVulnerabilityWorkflow(
            GitLabStartVulnerabilityWorkflowInput input,
            Function<GitLabStartVulnerabilityWorkflowPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R tagCreate(
            GitLabTagCreateInput input, Function<GitLabTagCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R tagDelete(
            GitLabTagDeleteInput input, Function<GitLabTagDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R terraformStateDelete(
            GitLabTerraformStateDeleteInput input, Function<GitLabTerraformStateDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R terraformStateDeletePermanently(
            GitLabTerraformStateDeletePermanentlyInput input,
            Function<GitLabTerraformStateDeletePermanentlyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R terraformStateLock(
            GitLabTerraformStateLockInput input, Function<GitLabTerraformStateLockPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R terraformStateRestore(
            GitLabTerraformStateRestoreInput input, Function<GitLabTerraformStateRestorePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R terraformStateUnlock(
            GitLabTerraformStateUnlockInput input, Function<GitLabTerraformStateUnlockPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R timelineEventCreate(
            GitLabTimelineEventCreateInput input, Function<GitLabTimelineEventCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R timelineEventDestroy(
            GitLabTimelineEventDestroyInput input, Function<GitLabTimelineEventDestroyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R timelineEventPromoteFromNote(
            GitLabTimelineEventPromoteFromNoteInput input,
            Function<GitLabTimelineEventPromoteFromNotePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R timelineEventTagCreate(
            GitLabTimelineEventTagCreateInput input,
            Function<GitLabTimelineEventTagCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R timelineEventUpdate(
            GitLabTimelineEventUpdateInput input, Function<GitLabTimelineEventUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R timelogCategoryCreate(
            GitLabTimelogCategoryCreateInput input, Function<GitLabTimelogCategoryCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R timelogCreate(
            GitLabTimelogCreateInput input, Function<GitLabTimelogCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R timelogDelete(
            GitLabTimelogDeleteInput input, Function<GitLabTimelogDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R todoCreate(
            GitLabTodoCreateInput input, Function<GitLabTodoCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R todoDeleteAllDone(
            GitLabTodoDeleteAllDoneInput input, Function<GitLabTodoDeleteAllDonePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R todoDeleteMany(
            GitLabTodoDeleteManyInput input, Function<GitLabTodoDeleteManyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R todoMarkDone(
            GitLabTodoMarkDoneInput input, Function<GitLabTodoMarkDonePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R todoResolveMany(
            GitLabTodoResolveManyInput input, Function<GitLabTodoResolveManyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R todoRestore(
            GitLabTodoRestoreInput input, Function<GitLabTodoRestorePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R todoRestoreMany(
            GitLabTodoRestoreManyInput input, Function<GitLabTodoRestoreManyPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R todoSnooze(
            GitLabTodoSnoozeInput input, Function<GitLabTodoSnoozePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R todoSnoozeMany(
            GitLabTodoSnoozeManyInput input, Function<GitLabTodoSnoozeManyPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R todoUnSnooze(
            GitLabTodoUnSnoozeInput input, Function<GitLabTodoUnSnoozePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R todoUnsnoozeMany(
            GitLabTodoUnsnoozeManyInput input, Function<GitLabTodoUnsnoozeManyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R todosMarkAllDone(
            GitLabTodosMarkAllDoneInput input, Function<GitLabTodosMarkAllDonePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unlinkProjectComplianceViolationIssue(
            GitLabUnlinkProjectComplianceViolationIssueInput input,
            Function<GitLabUnlinkProjectComplianceViolationIssuePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R updateAiToolRule(
            GitLabUpdateAiToolRuleInput input, Function<GitLabUpdateAiToolRulePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateAlertStatus(
            GitLabUpdateAlertStatusInput input, Function<GitLabUpdateAlertStatusPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateBoard(
            GitLabUpdateBoardInput input, Function<GitLabUpdateBoardPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R updateBoardEpicUserPreferences(
            GitLabUpdateBoardEpicUserPreferencesInput input,
            Function<GitLabUpdateBoardEpicUserPreferencesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateBoardList(
            GitLabUpdateBoardListInput input, Function<GitLabUpdateBoardListPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateComplianceFramework(
            GitLabUpdateComplianceFrameworkInput input,
            Function<GitLabUpdateComplianceFrameworkPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R updateComplianceRequirement(
            GitLabUpdateComplianceRequirementInput input,
            Function<GitLabUpdateComplianceRequirementPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R updateComplianceRequirementsControl(
            GitLabUpdateComplianceRequirementsControlInput input,
            Function<GitLabUpdateComplianceRequirementsControlPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateContainerExpirationPolicy(
            GitLabUpdateContainerExpirationPolicyInput input,
            Function<GitLabUpdateContainerExpirationPolicyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateContainerProtectionRepositoryRule(
            GitLabUpdateContainerProtectionRepositoryRuleInput input,
            Function<GitLabUpdateContainerProtectionRepositoryRulePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R updateContainerProtectionTagRule(
            GitLabUpdateContainerProtectionTagRuleInput input,
            Function<GitLabUpdateContainerProtectionTagRulePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R updateCustomDashboard(
            GitLabUpdateCustomDashboardInput input, Function<GitLabUpdateCustomDashboardPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateDependencyProxyImageTtlGroupPolicy(
            GitLabUpdateDependencyProxyImageTtlGroupPolicyInput input,
            Function<GitLabUpdateDependencyProxyImageTtlGroupPolicyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateDependencyProxyPackagesSettings(
            GitLabUpdateDependencyProxyPackagesSettingsInput input,
            Function<GitLabUpdateDependencyProxyPackagesSettingsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateDependencyProxySettings(
            GitLabUpdateDependencyProxySettingsInput input,
            Function<GitLabUpdateDependencyProxySettingsPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R updateDuoWorkflowAgentPrivileges(
            GitLabUpdateDuoWorkflowAgentPrivilegesInput input,
            Function<GitLabUpdateDuoWorkflowAgentPrivilegesPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R updateDuoWorkflowToolCallApprovals(
            GitLabUpdateDuoWorkflowToolCallApprovalsInput input,
            Function<GitLabUpdateDuoWorkflowToolCallApprovalsPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R updateDuoWorkflowWebSearch(
            GitLabUpdateDuoWorkflowWebSearchInput input,
            Function<GitLabUpdateDuoWorkflowWebSearchPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R updateEpic(
            GitLabUpdateEpicInput input, Function<GitLabUpdateEpicPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    <R extends @Nullable Object> @Nullable R updateEpicBoardList(
            GitLabUpdateEpicBoardListInput input, Function<GitLabUpdateEpicBoardListPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateImageDiffNote(
            GitLabUpdateImageDiffNoteInput input, Function<GitLabUpdateImageDiffNotePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateIssue(
            GitLabUpdateIssueInput input, Function<GitLabUpdateIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateIteration(
            GitLabUpdateIterationInput input, Function<GitLabUpdateIterationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateNamespacePackageSettings(
            GitLabUpdateNamespacePackageSettingsInput input,
            Function<GitLabUpdateNamespacePackageSettingsPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateNote(
            GitLabUpdateNoteInput input, Function<GitLabUpdateNotePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updatePackagesCleanupPolicy(
            GitLabUpdatePackagesCleanupPolicyInput input,
            Function<GitLabUpdatePackagesCleanupPolicyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updatePackagesProtectionRule(
            GitLabUpdatePackagesProtectionRuleInput input,
            Function<GitLabUpdatePackagesProtectionRulePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateProjectComplianceViolation(
            GitLabUpdateProjectComplianceViolationInput input,
            Function<GitLabUpdateProjectComplianceViolationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateRequirement(
            GitLabUpdateRequirementInput input, Function<GitLabUpdateRequirementPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R updateSnippet(
            GitLabUpdateSnippetInput input, Function<GitLabUpdateSnippetPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R updateTerraformStateProtectionRule(
            GitLabUpdateTerraformStateProtectionRuleInput input,
            Function<GitLabUpdateTerraformStateProtectionRulePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R updateVirtualRegistriesSetting(
            GitLabUpdateVirtualRegistriesSettingInput input,
            Function<GitLabUpdateVirtualRegistriesSettingPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R uploadCreate(
            GitLabUploadCreateInput input, Function<GitLabUploadCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R uploadDelete(
            GitLabUploadDeleteInput input, Function<GitLabUploadDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R upsertFlatUserCap(
            GitLabUpsertFlatUserCapInput input, Function<GitLabUpsertFlatUserCapPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R upsertUserBudgetCapOverrides(
            GitLabUpsertUserBudgetCapOverridesInput input,
            Function<GitLabUpsertUserBudgetCapOverridesPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R userAchievementPrioritiesUpdate(
            GitLabUserAchievementPrioritiesUpdateInput input,
            Function<GitLabUserAchievementPrioritiesUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R userAchievementsDelete(
            GitLabUserAchievementsDeleteInput input,
            Function<GitLabUserAchievementsDeletePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R userAchievementsUpdate(
            GitLabUserAchievementsUpdateInput input,
            Function<GitLabUserAchievementsUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R userAddOnAssignmentBulkCreate(
            GitLabUserAddOnAssignmentBulkCreateInput input,
            Function<GitLabUserAddOnAssignmentBulkCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R userAddOnAssignmentBulkRemove(
            GitLabUserAddOnAssignmentBulkRemoveInput input,
            Function<GitLabUserAddOnAssignmentBulkRemovePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R userAddOnAssignmentCreate(
            GitLabUserAddOnAssignmentCreateInput input,
            Function<GitLabUserAddOnAssignmentCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R userAddOnAssignmentRemove(
            GitLabUserAddOnAssignmentRemoveInput input,
            Function<GitLabUserAddOnAssignmentRemovePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R userCalloutCreate(
            GitLabUserCalloutCreateInput input, Function<GitLabUserCalloutCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R userCalloutDelete(
            GitLabUserCalloutDeleteInput input, Function<GitLabUserCalloutDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R userCustomAttributeSet(
            GitLabUserCustomAttributeSetInput input,
            Function<GitLabUserCustomAttributeSetPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R userGroupCalloutCreate(
            GitLabUserGroupCalloutCreateInput input,
            Function<GitLabUserGroupCalloutCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R userPreferencesUpdate(
            GitLabUserPreferencesUpdateInput input, Function<GitLabUserPreferencesUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R userSetNamespaceCommitEmail(
            GitLabUserSetNamespaceCommitEmailInput input,
            Function<GitLabUserSetNamespaceCommitEmailPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R valueStreamCreate(
            GitLabValueStreamCreateInput input, Function<GitLabValueStreamCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R valueStreamDestroy(
            GitLabValueStreamDestroyInput input, Function<GitLabValueStreamDestroyPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R valueStreamUpdate(
            GitLabValueStreamUpdateInput input, Function<GitLabValueStreamUpdatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R verifiedNamespaceCreate(
            GitLabVerifiedNamespaceCreateInput input,
            Function<GitLabVerifiedNamespaceCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R virtualRegistriesCleanupPolicyUpsert(
            GitLabVirtualRegistriesCleanupPolicyUpsertInput input,
            Function<GitLabVirtualRegistriesCleanupPolicyUpsertPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R vulnerabilitiesArchive(
            GitLabVulnerabilitiesArchiveInput input,
            Function<GitLabVulnerabilitiesArchivePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R vulnerabilitiesCreateIssue(
            GitLabVulnerabilitiesCreateIssueInput input,
            Function<GitLabVulnerabilitiesCreateIssuePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilitiesDismiss(
            GitLabVulnerabilitiesDismissInput input,
            Function<GitLabVulnerabilitiesDismissPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilitiesRemoveAllFromProject(
            GitLabVulnerabilitiesRemoveAllFromProjectInput input,
            Function<GitLabVulnerabilitiesRemoveAllFromProjectPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilitiesSeverityOverride(
            GitLabVulnerabilitiesSeverityOverrideInput input,
            Function<GitLabVulnerabilitiesSeverityOverridePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R vulnerabilityAutoRemediation(
            GitLabVulnerabilityAutoRemediationInput input,
            Function<GitLabVulnerabilityAutoRemediationPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilityConfirm(
            GitLabVulnerabilityConfirmInput input, Function<GitLabVulnerabilityConfirmPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilityCreate(
            GitLabVulnerabilityCreateInput input, Function<GitLabVulnerabilityCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilityDismiss(
            GitLabVulnerabilityDismissInput input, Function<GitLabVulnerabilityDismissPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R vulnerabilityDismissFalsePositiveFlag(
            GitLabVulnerabilityDismissFalsePositiveFlagInput input,
            Function<GitLabVulnerabilityDismissFalsePositiveFlagPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilityExternalIssueLinkCreate(
            GitLabVulnerabilityExternalIssueLinkCreateInput input,
            Function<GitLabVulnerabilityExternalIssueLinkCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilityExternalIssueLinkDestroy(
            GitLabVulnerabilityExternalIssueLinkDestroyInput input,
            Function<GitLabVulnerabilityExternalIssueLinkDestroyPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilityIssueLinkCreate(
            GitLabVulnerabilityIssueLinkCreateInput input,
            Function<GitLabVulnerabilityIssueLinkCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R vulnerabilityLinkMergeRequest(
            GitLabVulnerabilityLinkMergeRequestInput input,
            Function<GitLabVulnerabilityLinkMergeRequestPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R vulnerabilityManagementBundleStartTrial(
            GitLabVulnerabilityManagementBundleStartTrialInput input,
            Function<GitLabVulnerabilityManagementBundleStartTrialPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilityResolve(
            GitLabVulnerabilityResolveInput input, Function<GitLabVulnerabilityResolvePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilityRevertToDetected(
            GitLabVulnerabilityRevertToDetectedInput input,
            Function<GitLabVulnerabilityRevertToDetectedPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R vulnerabilityUnlinkMergeRequest(
            GitLabVulnerabilityUnlinkMergeRequestInput input,
            Function<GitLabVulnerabilityUnlinkMergeRequestPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R wikiPageCreate(
            GitLabWikiPageCreateInput input, Function<GitLabWikiPageCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R wikiPageDestroy(
            GitLabWikiPageDestroyInput input, Function<GitLabWikiPageDestroyPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R wikiPageSubscribe(
            GitLabWikiPageSubscribeInput input, Function<GitLabWikiPageSubscribePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R wikiPageUpdate(
            GitLabWikiPageUpdateInput input, Function<GitLabWikiPageUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemAddClosingMergeRequest(
            GitLabWorkItemAddClosingMergeRequestInput input,
            Function<GitLabWorkItemAddClosingMergeRequestPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemAddLinkedItems(
            GitLabWorkItemAddLinkedItemsInput input,
            Function<GitLabWorkItemAddLinkedItemsPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemAvailabilityToggle(
            GitLabWorkItemAvailabilityToggleInput input,
            Function<GitLabWorkItemAvailabilityTogglePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemBulkMove(
            GitLabWorkItemBulkMoveInput input, Function<GitLabWorkItemBulkMovePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemBulkUpdate(
            GitLabWorkItemBulkUpdateInput input, Function<GitLabWorkItemBulkUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemConvert(
            GitLabWorkItemConvertInput input, Function<GitLabWorkItemConvertPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemCreate(
            GitLabWorkItemCreateInput input, Function<GitLabWorkItemCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemCreateFromTask(
            GitLabWorkItemCreateFromTaskInput input,
            Function<GitLabWorkItemCreateFromTaskPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemDecisionArchive(
            GitLabWorkItemDecisionArchiveInput input,
            Function<GitLabWorkItemDecisionArchivePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemDecisionCreate(
            GitLabWorkItemDecisionCreateInput input,
            Function<GitLabWorkItemDecisionCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemDecisionDelete(
            GitLabWorkItemDecisionDeleteInput input,
            Function<GitLabWorkItemDecisionDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemDecisionResolve(
            GitLabWorkItemDecisionResolveInput input,
            Function<GitLabWorkItemDecisionResolvePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemDecisionUpdate(
            GitLabWorkItemDecisionUpdateInput input,
            Function<GitLabWorkItemDecisionUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemDelete(
            GitLabWorkItemDeleteInput input, Function<GitLabWorkItemDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemEnableAiPlanning(
            GitLabWorkItemEnableAiPlanningInput input,
            Function<GitLabWorkItemEnableAiPlanningPayloadSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.0")
    <R extends @Nullable Object> @Nullable R workItemExport(
            GitLabWorkItemExportInput input, Function<GitLabWorkItemExportPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemGenerateWorkplan(
            GitLabWorkItemGenerateWorkplanInput input,
            Function<GitLabWorkItemGenerateWorkplanPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemHierarchyAddChildrenItems(
            GitLabWorkItemHierarchyAddChildrenItemsInput input,
            Function<GitLabWorkItemHierarchyAddChildrenItemsPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemRemoveLinkedItems(
            GitLabWorkItemRemoveLinkedItemsInput input,
            Function<GitLabWorkItemRemoveLinkedItemsPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemResolveWorkplanQuestions(
            GitLabWorkItemResolveWorkplanQuestionsInput input,
            Function<GitLabWorkItemResolveWorkplanQuestionsPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemResumeWorkplan(
            GitLabWorkItemResumeWorkplanInput input,
            Function<GitLabWorkItemResumeWorkplanPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemSavedViewCreate(
            GitLabWorkItemSavedViewCreateInput input,
            Function<GitLabWorkItemSavedViewCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemSavedViewDelete(
            GitLabWorkItemSavedViewDeleteInput input,
            Function<GitLabWorkItemSavedViewDeletePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemSavedViewReorder(
            GitLabWorkItemSavedViewReorderInput input,
            Function<GitLabWorkItemSavedViewReorderPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemSavedViewSubscribe(
            GitLabWorkItemSavedViewSubscribeInput input,
            Function<GitLabWorkItemSavedViewSubscribePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemSavedViewUnsubscribe(
            GitLabWorkItemSavedViewUnsubscribeInput input,
            Function<GitLabWorkItemSavedViewUnsubscribePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemSavedViewUpdate(
            GitLabWorkItemSavedViewUpdateInput input,
            Function<GitLabWorkItemSavedViewUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemSendToSoftwareFactory(
            GitLabWorkItemSendToSoftwareFactoryInput input,
            Function<GitLabWorkItemSendToSoftwareFactoryPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemSettingsUpdate(
            GitLabWorkItemSettingsUpdateInput input,
            Function<GitLabWorkItemSettingsUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemSubscribe(
            GitLabWorkItemSubscribeInput input, Function<GitLabWorkItemSubscribePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemTypeCreate(
            GitLabWorkItemTypeCreateInput input, Function<GitLabWorkItemTypeCreatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemTypeUpdate(
            GitLabWorkItemTypeUpdateInput input, Function<GitLabWorkItemTypeUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemUpdate(
            GitLabWorkItemUpdateInput input, Function<GitLabWorkItemUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemUserPreferenceUpdate(
            GitLabWorkItemUserPreferenceUpdateInput input,
            Function<GitLabWorkItemUserPreferenceUpdatePayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemsCsvExport(
            GitLabWorkItemsCsvExportInput input, Function<GitLabWorkItemsCsvExportPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemsCsvImport(
            GitLabWorkItemsCsvImportInput input, Function<GitLabWorkItemsCsvImportPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemsHierarchyReorder(
            GitLabWorkItemsHierarchyReorderInput input,
            Function<GitLabWorkItemsHierarchyReorderPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemsReorder(
            GitLabWorkItemsReorderInput input, Function<GitLabWorkItemsReorderPayloadSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workforceSyncCreate(
            GitLabWorkforceSyncCreateInput input, Function<GitLabWorkforceSyncCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R workspaceCreate(
            GitLabWorkspaceCreateInput input, Function<GitLabWorkspaceCreatePayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R workspaceUpdate(
            GitLabWorkspaceUpdateInput input, Function<GitLabWorkspaceUpdatePayloadSelector, R> selection);
}
