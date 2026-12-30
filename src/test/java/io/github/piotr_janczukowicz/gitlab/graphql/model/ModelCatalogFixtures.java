package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Upload;
import java.math.BigInteger;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@SuppressWarnings("PMD.NcssCount")
final class ModelCatalogFixtures {

    private ModelCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabAchievementsAwardInput achievementsAwardInput() {
        return GitLabAchievementsAwardInputBuilder.builder()
                .achievementId("x")
                .userId("x")
                .build();
    }

    static GitLabAchievementsCreateInput achievementsCreateInput() {
        return GitLabAchievementsCreateInputBuilder.builder()
                .namespaceId("x")
                .name("x")
                .build();
    }

    static GitLabAchievementsDeleteInput achievementsDeleteInput() {
        return GitLabAchievementsDeleteInputBuilder.builder().achievementId("x").build();
    }

    static GitLabAchievementsRevokeInput achievementsRevokeInput() {
        return GitLabAchievementsRevokeInputBuilder.builder()
                .userAchievementId("x")
                .build();
    }

    static GitLabAchievementsUpdateInput achievementsUpdateInput() {
        return GitLabAchievementsUpdateInputBuilder.builder().achievementId("x").build();
    }

    static GitLabAddOnUserAssignedMergeRequestsFilter addOnUserAssignedMergeRequestsFilter() {
        return GitLabAddOnUserAssignedMergeRequestsFilterBuilder.builder().build();
    }

    static GitLabAddOnUserAuthoredMergeRequestsFilter addOnUserAuthoredMergeRequestsFilter() {
        return GitLabAddOnUserAuthoredMergeRequestsFilterBuilder.builder().build();
    }

    static GitLabAddOnUserContributedProjectsFilter addOnUserContributedProjectsFilter() {
        return GitLabAddOnUserContributedProjectsFilterBuilder.builder().build();
    }

    static GitLabAddOnUserEventsFilter addOnUserEventsFilter() {
        return GitLabAddOnUserEventsFilterBuilder.builder().build();
    }

    static GitLabAddOnUserGroupCountFilter addOnUserGroupCountFilter() {
        return GitLabAddOnUserGroupCountFilterBuilder.builder().build();
    }

    static GitLabAddOnUserGroupsFilter addOnUserGroupsFilter() {
        return GitLabAddOnUserGroupsFilterBuilder.builder().build();
    }

    static GitLabAddOnUserOrganizationsFilter addOnUserOrganizationsFilter() {
        return GitLabAddOnUserOrganizationsFilterBuilder.builder().build();
    }

    static GitLabAddOnUserPersonalAccessTokensFilter addOnUserPersonalAccessTokensFilter() {
        return GitLabAddOnUserPersonalAccessTokensFilterBuilder.builder().build();
    }

    static GitLabAddOnUserProjectCountFilter addOnUserProjectCountFilter() {
        return GitLabAddOnUserProjectCountFilterBuilder.builder().build();
    }

    static GitLabAddOnUserReviewRequestedMergeRequestsFilter addOnUserReviewRequestedMergeRequestsFilter() {
        return GitLabAddOnUserReviewRequestedMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabAddOnUserSnippetsFilter addOnUserSnippetsFilter() {
        return GitLabAddOnUserSnippetsFilterBuilder.builder().build();
    }

    static GitLabAddOnUserStarredProjectsFilter addOnUserStarredProjectsFilter() {
        return GitLabAddOnUserStarredProjectsFilterBuilder.builder().build();
    }

    static GitLabAddOnUserTimelogsFilter addOnUserTimelogsFilter() {
        return GitLabAddOnUserTimelogsFilterBuilder.builder().build();
    }

    static GitLabAddOnUserTodosFilter addOnUserTodosFilter() {
        return GitLabAddOnUserTodosFilterBuilder.builder().build();
    }

    static GitLabAddOnUserUserAchievementsFilter addOnUserUserAchievementsFilter() {
        return GitLabAddOnUserUserAchievementsFilterBuilder.builder().build();
    }

    static GitLabAddOnUserWorkspacesFilter addOnUserWorkspacesFilter() {
        return GitLabAddOnUserWorkspacesFilterBuilder.builder().build();
    }

    static GitLabAddProjectToSecurityDashboardInput addProjectToSecurityDashboardInput() {
        return GitLabAddProjectToSecurityDashboardInputBuilder.builder().id("x").build();
    }

    static GitLabAdminClearDuoAvailabilityInput adminClearDuoAvailabilityInput() {
        return GitLabAdminClearDuoAvailabilityInputBuilder.builder()
                .groupId("x")
                .build();
    }

    static GitLabAdminRolesLdapSyncInput adminRolesLdapSyncInput() {
        return GitLabAdminRolesLdapSyncInputBuilder.builder().build();
    }

    static GitLabAdminSetDuoAvailabilityInput adminSetDuoAvailabilityInput() {
        return GitLabAdminSetDuoAvailabilityInputBuilder.builder()
                .groupId("x")
                .availability(GitLabDuoAvailability.ALWAYS_ON)
                .build();
    }

    static GitLabAdminSidekiqQueuesDeleteJobsInput adminSidekiqQueuesDeleteJobsInput() {
        return GitLabAdminSidekiqQueuesDeleteJobsInputBuilder.builder()
                .queueName("x")
                .build();
    }

    static GitLabAgentPlatformMetricsFlowMetricsFilter agentPlatformMetricsFlowMetricsFilter() {
        return GitLabAgentPlatformMetricsFlowMetricsFilterBuilder.builder().build();
    }

    static GitLabAgentPlatformMetricsNotInput agentPlatformMetricsNotInput() {
        return GitLabAgentPlatformMetricsNotInputBuilder.builder().build();
    }

    static GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilter
            agentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilter() {
        return GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilterBuilder.builder()
                .build();
    }

    static GitLabAgentPlatformSessionsAggregationResponseDurationMetricsQuantileFilter
            agentPlatformSessionsAggregationResponseDurationMetricsQuantileFilter() {
        return GitLabAgentPlatformSessionsAggregationResponseDurationMetricsQuantileFilterBuilder.builder()
                .build();
    }

    static GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilter
            agentPlatformSessionsAggregationResponseDurationQuantileFilter() {
        return GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilterBuilder.builder()
                .build();
    }

    static GitLabAgentPlatformSessionsAggregationScopeAggregatedFilter
            agentPlatformSessionsAggregationScopeAggregatedFilter() {
        return GitLabAgentPlatformSessionsAggregationScopeAggregatedFilterBuilder.builder()
                .build();
    }

    static GitLabAggregationOrder aggregationOrder() {
        return GitLabAggregationOrderBuilder.builder()
                .direction(GitLabSortDirectionEnum.ASC)
                .identifier("x")
                .build();
    }

    static GitLabAggregationScopeInput aggregationScopeInput() {
        return GitLabAggregationScopeInputBuilder.builder().build();
    }

    static GitLabAiActionInput aiActionInput() {
        return GitLabAiActionInputBuilder.builder().build();
    }

    static GitLabAiAdditionalContextInput aiAdditionalContextInput() {
        return GitLabAiAdditionalContextInputBuilder.builder()
                .id("x")
                .category(GitLabAiAdditionalContextCategory.FILE)
                .content("x")
                .build();
    }

    static GitLabAiAgenticChatInput aiAgenticChatInput() {
        return GitLabAiAgenticChatInputBuilder.builder()
                .resourceId("x")
                .content("x")
                .build();
    }

    static GitLabAiCatalogAgentCreateInput aiCatalogAgentCreateInput() {
        return GitLabAiCatalogAgentCreateInputBuilder.builder()
                .description("x")
                .name("x")
                .projectId("x")
                .systemPrompt("x")
                .build();
    }

    static GitLabAiCatalogAgentDeleteInput aiCatalogAgentDeleteInput() {
        return GitLabAiCatalogAgentDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabAiCatalogAgentEffectiveVersionFilter aiCatalogAgentEffectiveVersionFilter() {
        return GitLabAiCatalogAgentEffectiveVersionFilterBuilder.builder().build();
    }

    static GitLabAiCatalogAgentLatestVersionFilter aiCatalogAgentLatestVersionFilter() {
        return GitLabAiCatalogAgentLatestVersionFilterBuilder.builder().build();
    }

    static GitLabAiCatalogAgentUpdateInput aiCatalogAgentUpdateInput() {
        return GitLabAiCatalogAgentUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabAiCatalogFlowCreateInput aiCatalogFlowCreateInput() {
        return GitLabAiCatalogFlowCreateInputBuilder.builder()
                .description("x")
                .name("x")
                .projectId("x")
                .build();
    }

    static GitLabAiCatalogFlowDeleteInput aiCatalogFlowDeleteInput() {
        return GitLabAiCatalogFlowDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabAiCatalogFlowEffectiveVersionFilter aiCatalogFlowEffectiveVersionFilter() {
        return GitLabAiCatalogFlowEffectiveVersionFilterBuilder.builder().build();
    }

    static GitLabAiCatalogFlowLatestVersionFilter aiCatalogFlowLatestVersionFilter() {
        return GitLabAiCatalogFlowLatestVersionFilterBuilder.builder().build();
    }

    static GitLabAiCatalogFlowUpdateInput aiCatalogFlowUpdateInput() {
        return GitLabAiCatalogFlowUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabAiCatalogItemConsumerBulkCreateInput aiCatalogItemConsumerBulkCreateInput() {
        return GitLabAiCatalogItemConsumerBulkCreateInputBuilder.builder()
                .itemId("x")
                .projectIds(List.of("x"))
                .build();
    }

    static GitLabAiCatalogItemConsumerCreateInput aiCatalogItemConsumerCreateInput() {
        return GitLabAiCatalogItemConsumerCreateInputBuilder.builder()
                .itemId("x")
                .target(GitLabItemConsumerTargetInputBuilder.builder().build())
                .build();
    }

    static GitLabAiCatalogItemConsumerDeleteInput aiCatalogItemConsumerDeleteInput() {
        return GitLabAiCatalogItemConsumerDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabAiCatalogItemConsumerUpdateInput aiCatalogItemConsumerUpdateInput() {
        return GitLabAiCatalogItemConsumerUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabAiCatalogItemConsumerVariableInput aiCatalogItemConsumerVariableInput() {
        return GitLabAiCatalogItemConsumerVariableInputBuilder.builder().build();
    }

    static GitLabAiCatalogItemEffectiveVersionFilter aiCatalogItemEffectiveVersionFilter() {
        return GitLabAiCatalogItemEffectiveVersionFilterBuilder.builder().build();
    }

    static GitLabAiCatalogItemLatestVersionFilter aiCatalogItemLatestVersionFilter() {
        return GitLabAiCatalogItemLatestVersionFilterBuilder.builder().build();
    }

    static GitLabAiCatalogItemReportInput aiCatalogItemReportInput() {
        return GitLabAiCatalogItemReportInputBuilder.builder()
                .id("x")
                .reason(GitLabAiCatalogItemReportReason.IMMEDIATE_SECURITY_THREAT)
                .build();
    }

    static GitLabAiCatalogItemStarInput aiCatalogItemStarInput() {
        return GitLabAiCatalogItemStarInputBuilder.builder()
                .id("x")
                .starred(true)
                .build();
    }

    static GitLabAiCatalogItemVersionRestoreInput aiCatalogItemVersionRestoreInput() {
        return GitLabAiCatalogItemVersionRestoreInputBuilder.builder().id("x").build();
    }

    static GitLabAiCatalogMcpServerBlockStatusFilter aiCatalogMcpServerBlockStatusFilter() {
        return GitLabAiCatalogMcpServerBlockStatusFilterBuilder.builder().build();
    }

    static GitLabAiCatalogMcpServerCreateInput aiCatalogMcpServerCreateInput() {
        return GitLabAiCatalogMcpServerCreateInputBuilder.builder()
                .name("x")
                .url("x")
                .transport(GitLabAiCatalogMcpServerTransport.HTTP)
                .authType(GitLabAiCatalogMcpServerAuthType.OAUTH)
                .build();
    }

    static GitLabAiCatalogMcpServerSetBlockInput aiCatalogMcpServerSetBlockInput() {
        return GitLabAiCatalogMcpServerSetBlockInputBuilder.builder()
                .id("x")
                .blocked(true)
                .build();
    }

    static GitLabAiCatalogMcpServerUpdateInput aiCatalogMcpServerUpdateInput() {
        return GitLabAiCatalogMcpServerUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabAiCatalogSkillEffectiveVersionFilter aiCatalogSkillEffectiveVersionFilter() {
        return GitLabAiCatalogSkillEffectiveVersionFilterBuilder.builder().build();
    }

    static GitLabAiCatalogSkillLatestVersionFilter aiCatalogSkillLatestVersionFilter() {
        return GitLabAiCatalogSkillLatestVersionFilterBuilder.builder().build();
    }

    static GitLabAiCatalogSoftwareFactoryEffectiveVersionFilter aiCatalogSoftwareFactoryEffectiveVersionFilter() {
        return GitLabAiCatalogSoftwareFactoryEffectiveVersionFilterBuilder.builder()
                .build();
    }

    static GitLabAiCatalogSoftwareFactoryLatestVersionFilter aiCatalogSoftwareFactoryLatestVersionFilter() {
        return GitLabAiCatalogSoftwareFactoryLatestVersionFilterBuilder.builder()
                .build();
    }

    static GitLabAiCatalogThirdPartyFlowCreateInput aiCatalogThirdPartyFlowCreateInput() {
        return GitLabAiCatalogThirdPartyFlowCreateInputBuilder.builder()
                .description("x")
                .name("x")
                .projectId("x")
                .definition("x")
                .build();
    }

    static GitLabAiCatalogThirdPartyFlowDeleteInput aiCatalogThirdPartyFlowDeleteInput() {
        return GitLabAiCatalogThirdPartyFlowDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabAiCatalogThirdPartyFlowEffectiveVersionFilter aiCatalogThirdPartyFlowEffectiveVersionFilter() {
        return GitLabAiCatalogThirdPartyFlowEffectiveVersionFilterBuilder.builder()
                .build();
    }

    static GitLabAiCatalogThirdPartyFlowLatestVersionFilter aiCatalogThirdPartyFlowLatestVersionFilter() {
        return GitLabAiCatalogThirdPartyFlowLatestVersionFilterBuilder.builder().build();
    }

    static GitLabAiCatalogThirdPartyFlowUpdateInput aiCatalogThirdPartyFlowUpdateInput() {
        return GitLabAiCatalogThirdPartyFlowUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabAiCatalogTriggerConditionsGroupInput aiCatalogTriggerConditionsGroupInput() {
        return GitLabAiCatalogTriggerConditionsGroupInputBuilder.builder()
                .rules(List.of(GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder()
                        .build()))
                .build();
    }

    static GitLabAiCatalogTriggerConditionsInput aiCatalogTriggerConditionsInput() {
        return GitLabAiCatalogTriggerConditionsInputBuilder.builder().build();
    }

    static GitLabAiCatalogTriggerConditionsRuleItemInput aiCatalogTriggerConditionsRuleItemInput() {
        return GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder().build();
    }

    static GitLabAiChatInput aiChatInput() {
        return GitLabAiChatInputBuilder.builder().content("x").build();
    }

    static GitLabAiCurrentFileInput aiCurrentFileInput() {
        return GitLabAiCurrentFileInputBuilder.builder()
                .fileName("x")
                .selectedText("x")
                .build();
    }

    static GitLabAiDomainSettingsInstanceUpdateInput aiDomainSettingsInstanceUpdateInput() {
        return GitLabAiDomainSettingsInstanceUpdateInputBuilder.builder()
                .action(GitLabAiDomainSettingAction.ADD)
                .domainSettingType(GitLabAiDomainSettingType.ALLOWED)
                .domains(List.of("x"))
                .build();
    }

    static GitLabAiDomainSettingsNamespaceUpdateInput aiDomainSettingsNamespaceUpdateInput() {
        return GitLabAiDomainSettingsNamespaceUpdateInputBuilder.builder()
                .action(GitLabAiDomainSettingAction.ADD)
                .domainSettingType(GitLabAiDomainSettingType.ALLOWED)
                .domains(List.of("x"))
                .namespaceId("x")
                .build();
    }

    static GitLabAiDuoWorkflowCreateInput aiDuoWorkflowCreateInput() {
        return GitLabAiDuoWorkflowCreateInputBuilder.builder().build();
    }

    static GitLabAiExplainVulnerabilityInput aiExplainVulnerabilityInput() {
        return GitLabAiExplainVulnerabilityInputBuilder.builder()
                .resourceId("x")
                .build();
    }

    static GitLabAiFeatureSettingModelAllowlistUpdateInput aiFeatureSettingModelAllowlistUpdateInput() {
        return GitLabAiFeatureSettingModelAllowlistUpdateInputBuilder.builder()
                .feature(GitLabAiFeatures.CODE_GENERATIONS)
                .allowlistEnabled(true)
                .allowlistModelRefs(List.of("x"))
                .build();
    }

    static GitLabAiFeatureSettingUpdateInput aiFeatureSettingUpdateInput() {
        return GitLabAiFeatureSettingUpdateInputBuilder.builder()
                .features(List.of(GitLabAiFeatures.CODE_GENERATIONS))
                .provider(GitLabAiFeatureProviders.DISABLED)
                .build();
    }

    static GitLabAiFlowScheduleCreateInput aiFlowScheduleCreateInput() {
        return GitLabAiFlowScheduleCreateInputBuilder.builder()
                .flowTriggerId("x")
                .description("x")
                .cron("x")
                .cronTimezone("x")
                .build();
    }

    static GitLabAiFlowScheduleDeleteInput aiFlowScheduleDeleteInput() {
        return GitLabAiFlowScheduleDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabAiFlowScheduleUpdateInput aiFlowScheduleUpdateInput() {
        return GitLabAiFlowScheduleUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabAiFlowTriggerCreateInput aiFlowTriggerCreateInput() {
        return GitLabAiFlowTriggerCreateInputBuilder.builder().description("x").build();
    }

    static GitLabAiFlowTriggerDeleteInput aiFlowTriggerDeleteInput() {
        return GitLabAiFlowTriggerDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabAiFlowTriggerTypeSessionsFilter aiFlowTriggerTypeSessionsFilter() {
        return GitLabAiFlowTriggerTypeSessionsFilterBuilder.builder().build();
    }

    static GitLabAiFlowTriggerUpdateInput aiFlowTriggerUpdateInput() {
        return GitLabAiFlowTriggerUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabAiGenerateCommitMessageInput aiGenerateCommitMessageInput() {
        return GitLabAiGenerateCommitMessageInputBuilder.builder()
                .resourceId("x")
                .build();
    }

    static GitLabAiGenerateDescriptionInput aiGenerateDescriptionInput() {
        return GitLabAiGenerateDescriptionInputBuilder.builder()
                .resourceId("x")
                .content("x")
                .build();
    }

    static GitLabAiGovernanceMetricsConnectedAgentsFilter aiGovernanceMetricsConnectedAgentsFilter() {
        return GitLabAiGovernanceMetricsConnectedAgentsFilterBuilder.builder().build();
    }

    static GitLabAiGovernanceMetricsTopProjectsFilter aiGovernanceMetricsTopProjectsFilter() {
        return GitLabAiGovernanceMetricsTopProjectsFilterBuilder.builder().build();
    }

    static GitLabAiGovernanceMetricsTopUsersFilter aiGovernanceMetricsTopUsersFilter() {
        return GitLabAiGovernanceMetricsTopUsersFilterBuilder.builder().build();
    }

    static GitLabAiGovernanceSessionNegatedFilterInput aiGovernanceSessionNegatedFilterInput() {
        return GitLabAiGovernanceSessionNegatedFilterInputBuilder.builder().build();
    }

    static GitLabAiGovernanceSessionNoteLinksFilter aiGovernanceSessionNoteLinksFilter() {
        return GitLabAiGovernanceSessionNoteLinksFilterBuilder.builder().build();
    }

    static GitLabAiInstanceUsageDataAllFilter aiInstanceUsageDataAllFilter() {
        return GitLabAiInstanceUsageDataAllFilterBuilder.builder().build();
    }

    static GitLabAiMetricsAgentPlatformFilter aiMetricsAgentPlatformFilter() {
        return GitLabAiMetricsAgentPlatformFilterBuilder.builder().build();
    }

    static GitLabAiMetricsCodeSuggestionsFilter aiMetricsCodeSuggestionsFilter() {
        return GitLabAiMetricsCodeSuggestionsFilterBuilder.builder().build();
    }

    static GitLabAiModelBoundaryBlockedModelInput aiModelBoundaryBlockedModelInput() {
        return GitLabAiModelBoundaryBlockedModelInputBuilder.builder()
                .baseModel("x")
                .reason(GitLabAiModelBoundaryBlockReason.COST)
                .build();
    }

    static GitLabAiModelBoundaryUpdateInput aiModelBoundaryUpdateInput() {
        return GitLabAiModelBoundaryUpdateInputBuilder.builder().build();
    }

    static GitLabAiModelSelectionNamespaceModelAllowlistUpdateInput
            aiModelSelectionNamespaceModelAllowlistUpdateInput() {
        return GitLabAiModelSelectionNamespaceModelAllowlistUpdateInputBuilder.builder()
                .groupId("x")
                .feature(GitLabAiFeatures.CODE_GENERATIONS)
                .allowlistEnabled(true)
                .allowlistModelRefs(List.of("x"))
                .build();
    }

    static GitLabAiModelSelectionNamespaceUpdateInput aiModelSelectionNamespaceUpdateInput() {
        return GitLabAiModelSelectionNamespaceUpdateInputBuilder.builder()
                .groupId("x")
                .features(List.of(GitLabAiModelSelectionFeatures.CODE_GENERATIONS))
                .offeredModelRef("x")
                .build();
    }

    static GitLabAiProjectMemoryDeleteInput aiProjectMemoryDeleteInput() {
        return GitLabAiProjectMemoryDeleteInputBuilder.builder()
                .projectPath("x")
                .id("x")
                .build();
    }

    static GitLabAiProjectMemorySaveInput aiProjectMemorySaveInput() {
        return GitLabAiProjectMemorySaveInputBuilder.builder()
                .projectPath("x")
                .summary("x")
                .content("x")
                .build();
    }

    static GitLabAiResolveVulnerabilityInput aiResolveVulnerabilityInput() {
        return GitLabAiResolveVulnerabilityInputBuilder.builder()
                .resourceId("x")
                .build();
    }

    static GitLabAiSelfHostedModelConnectionCheckInput aiSelfHostedModelConnectionCheckInput() {
        return GitLabAiSelfHostedModelConnectionCheckInputBuilder.builder()
                .name("x")
                .model(GitLabAiAcceptedSelfHostedModels.CODEGEMMA)
                .provider(GitLabAiSelfHostedModelProvider.API)
                .build();
    }

    static GitLabAiSelfHostedModelCreateInput aiSelfHostedModelCreateInput() {
        return GitLabAiSelfHostedModelCreateInputBuilder.builder()
                .name("x")
                .model(GitLabAiAcceptedSelfHostedModels.CODEGEMMA)
                .provider(GitLabAiSelfHostedModelProvider.API)
                .build();
    }

    static GitLabAiSelfHostedModelDeleteInput aiSelfHostedModelDeleteInput() {
        return GitLabAiSelfHostedModelDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabAiSelfHostedModelUpdateInput aiSelfHostedModelUpdateInput() {
        return GitLabAiSelfHostedModelUpdateInputBuilder.builder()
                .id("x")
                .name("x")
                .model(GitLabAiAcceptedSelfHostedModels.CODEGEMMA)
                .provider(GitLabAiSelfHostedModelProvider.API)
                .build();
    }

    static GitLabAiSummarizeNewMergeRequestInput aiSummarizeNewMergeRequestInput() {
        return GitLabAiSummarizeNewMergeRequestInputBuilder.builder()
                .resourceId("x")
                .sourceBranch("x")
                .targetBranch("x")
                .build();
    }

    static GitLabAiSummarizeReviewInput aiSummarizeReviewInput() {
        return GitLabAiSummarizeReviewInputBuilder.builder().resourceId("x").build();
    }

    static GitLabAiUsageDataAllFilter aiUsageDataAllFilter() {
        return GitLabAiUsageDataAllFilterBuilder.builder().build();
    }

    static GitLabAiUsageDataCodeSuggestionEventsFilter aiUsageDataCodeSuggestionEventsFilter() {
        return GitLabAiUsageDataCodeSuggestionEventsFilterBuilder.builder().build();
    }

    static GitLabAiUserMemoryUpdateInput aiUserMemoryUpdateInput() {
        return GitLabAiUserMemoryUpdateInputBuilder.builder().build();
    }

    static GitLabAlertManagementAlertNotesFilter alertManagementAlertNotesFilter() {
        return GitLabAlertManagementAlertNotesFilterBuilder.builder().build();
    }

    static GitLabAlertManagementAlertTodosFilter alertManagementAlertTodosFilter() {
        return GitLabAlertManagementAlertTodosFilterBuilder.builder().build();
    }

    static GitLabAlertManagementPayloadAlertFieldInput alertManagementPayloadAlertFieldInput() {
        return GitLabAlertManagementPayloadAlertFieldInputBuilder.builder()
                .fieldName(GitLabAlertManagementPayloadAlertFieldName.TITLE)
                .path(List.of(GitLabPayloadAlertFieldPathSegment.of("text")))
                .type(GitLabAlertManagementPayloadAlertFieldType.ARRAY)
                .build();
    }

    static GitLabAlertSetAssigneesInput alertSetAssigneesInput() {
        return GitLabAlertSetAssigneesInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .assigneeUsernames(List.of("x"))
                .build();
    }

    static GitLabAlertTodoCreateInput alertTodoCreateInput() {
        return GitLabAlertTodoCreateInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabAnalyticsAgentPlatformCreditsSyncedAtFilter analyticsAgentPlatformCreditsSyncedAtFilter() {
        return GitLabAnalyticsAgentPlatformCreditsSyncedAtFilterBuilder.builder()
                .build();
    }

    static GitLabAnalyticsAgentPlatformSessionsFilter analyticsAgentPlatformSessionsFilter() {
        return GitLabAnalyticsAgentPlatformSessionsFilterBuilder.builder().build();
    }

    static GitLabAnalyticsContributionsFilter analyticsContributionsFilter() {
        return GitLabAnalyticsContributionsFilterBuilder.builder().build();
    }

    static GitLabAnalyticsDeploymentsFilter analyticsDeploymentsFilter() {
        return GitLabAnalyticsDeploymentsFilterBuilder.builder().build();
    }

    static GitLabAnalyticsDoraMetricsFilter analyticsDoraMetricsFilter() {
        return GitLabAnalyticsDoraMetricsFilterBuilder.builder().build();
    }

    static GitLabAnalyticsDuoCodeSuggestionsFilter analyticsDuoCodeSuggestionsFilter() {
        return GitLabAnalyticsDuoCodeSuggestionsFilterBuilder.builder().build();
    }

    static GitLabAnalyticsDuoToolCallsFilter analyticsDuoToolCallsFilter() {
        return GitLabAnalyticsDuoToolCallsFilterBuilder.builder().build();
    }

    static GitLabAnalyticsDuoUsageEventsFilter analyticsDuoUsageEventsFilter() {
        return GitLabAnalyticsDuoUsageEventsFilterBuilder.builder().build();
    }

    static GitLabAnalyticsDuoWorkflowsFilter analyticsDuoWorkflowsFilter() {
        return GitLabAnalyticsDuoWorkflowsFilterBuilder.builder().build();
    }

    static GitLabAnalyticsMergeRequestsFilter analyticsMergeRequestsFilter() {
        return GitLabAnalyticsMergeRequestsFilterBuilder.builder().build();
    }

    static GitLabAnalyticsPipelinesFilter analyticsPipelinesFilter() {
        return GitLabAnalyticsPipelinesFilterBuilder.builder().build();
    }

    static GitLabAnalyzerFilterInput analyzerFilterInput() {
        return GitLabAnalyzerFilterInputBuilder.builder()
                .analyzerType(GitLabAnalyzerTypeEnum.SAST)
                .status(GitLabAnalyzerStatusEnum.SUCCESS)
                .build();
    }

    static GitLabAnthropicComplianceIntegrationCreateInput anthropicComplianceIntegrationCreateInput() {
        return GitLabAnthropicComplianceIntegrationCreateInputBuilder.builder()
                .groupPath("x")
                .apiKey("x")
                .build();
    }

    static GitLabAnthropicComplianceIntegrationDeleteInput anthropicComplianceIntegrationDeleteInput() {
        return GitLabAnthropicComplianceIntegrationDeleteInputBuilder.builder()
                .groupPath("x")
                .build();
    }

    static GitLabAnthropicComplianceIntegrationUpdateInput anthropicComplianceIntegrationUpdateInput() {
        return GitLabAnthropicComplianceIntegrationUpdateInputBuilder.builder()
                .groupPath("x")
                .build();
    }

    static GitLabApprovalProjectRuleDeleteInput approvalProjectRuleDeleteInput() {
        return GitLabApprovalProjectRuleDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabApprovalProjectRuleUpdateInput approvalProjectRuleUpdateInput() {
        return GitLabApprovalProjectRuleUpdateInputBuilder.builder()
                .id("x")
                .name("x")
                .approvalsRequired(1)
                .build();
    }

    static GitLabApproveDeploymentInput approveDeploymentInput() {
        return GitLabApproveDeploymentInputBuilder.builder()
                .id("x")
                .status(GitLabDeploymentsApprovalStatus.APPROVED)
                .build();
    }

    static GitLabArtifactCentralActivateInput artifactCentralActivateInput() {
        return GitLabArtifactCentralActivateInputBuilder.builder().slug("x").build();
    }

    static GitLabArtifactCentralArtifactDeleteInput artifactCentralArtifactDeleteInput() {
        return GitLabArtifactCentralArtifactDeleteInputBuilder.builder()
                .name("x")
                .id("x")
                .build();
    }

    static GitLabArtifactCentralContainerTagDeleteInput artifactCentralContainerTagDeleteInput() {
        return GitLabArtifactCentralContainerTagDeleteInputBuilder.builder()
                .name("x")
                .imageId("x")
                .tagName("x")
                .build();
    }

    static GitLabArtifactCentralDebianPackageDetailsVersionsFilter artifactCentralDebianPackageDetailsVersionsFilter() {
        return GitLabArtifactCentralDebianPackageDetailsVersionsFilterBuilder.builder()
                .build();
    }

    static GitLabArtifactCentralDebianPackageVersionsFilter artifactCentralDebianPackageVersionsFilter() {
        return GitLabArtifactCentralDebianPackageVersionsFilterBuilder.builder().build();
    }

    static GitLabArtifactCentralDebianSettingsInput artifactCentralDebianSettingsInput() {
        return GitLabArtifactCentralDebianSettingsInputBuilder.builder().build();
    }

    static GitLabArtifactCentralDebianSigningKeyCreateInput artifactCentralDebianSigningKeyCreateInput() {
        return GitLabArtifactCentralDebianSigningKeyCreateInputBuilder.builder()
                .name("x")
                .build();
    }

    static GitLabArtifactCentralDebianSigningKeyDeleteInput artifactCentralDebianSigningKeyDeleteInput() {
        return GitLabArtifactCentralDebianSigningKeyDeleteInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabArtifactCentralDebianSigningKeySetDefaultInput artifactCentralDebianSigningKeySetDefaultInput() {
        return GitLabArtifactCentralDebianSigningKeySetDefaultInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabArtifactCentralDisableInput artifactCentralDisableInput() {
        return GitLabArtifactCentralDisableInputBuilder.builder().build();
    }

    static GitLabArtifactCentralEnableInput artifactCentralEnableInput() {
        return GitLabArtifactCentralEnableInputBuilder.builder().build();
    }

    static GitLabArtifactCentralGoPackageDetailsVersionsFilter artifactCentralGoPackageDetailsVersionsFilter() {
        return GitLabArtifactCentralGoPackageDetailsVersionsFilterBuilder.builder()
                .build();
    }

    static GitLabArtifactCentralGoPackageVersionsFilter artifactCentralGoPackageVersionsFilter() {
        return GitLabArtifactCentralGoPackageVersionsFilterBuilder.builder().build();
    }

    static GitLabArtifactCentralImageManifestSelectionFilter artifactCentralImageManifestSelectionFilter() {
        return GitLabArtifactCentralImageManifestSelectionFilterBuilder.builder()
                .build();
    }

    static GitLabArtifactCentralImageManifestsFilter artifactCentralImageManifestsFilter() {
        return GitLabArtifactCentralImageManifestsFilterBuilder.builder().build();
    }

    static GitLabArtifactCentralImageMatchingManifestsCountFilter artifactCentralImageMatchingManifestsCountFilter() {
        return GitLabArtifactCentralImageMatchingManifestsCountFilterBuilder.builder()
                .build();
    }

    static GitLabArtifactCentralManifestDeleteInput artifactCentralManifestDeleteInput() {
        return GitLabArtifactCentralManifestDeleteInputBuilder.builder()
                .name("x")
                .imageId("x")
                .digest("x")
                .build();
    }

    static GitLabArtifactCentralManifestsBulkDeleteInput artifactCentralManifestsBulkDeleteInput() {
        return GitLabArtifactCentralManifestsBulkDeleteInputBuilder.builder()
                .name("x")
                .imageId("x")
                .ids(List.of("x"))
                .build();
    }

    static GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilter
            artifactCentralMavenPackageDetailsMatchingVersionsCountFilter() {
        return GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilterBuilder.builder()
                .build();
    }

    static GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilter
            artifactCentralMavenPackageDetailsVersionSelectionFilter() {
        return GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilterBuilder.builder()
                .build();
    }

    static GitLabArtifactCentralMavenPackageDetailsVersionsFilter artifactCentralMavenPackageDetailsVersionsFilter() {
        return GitLabArtifactCentralMavenPackageDetailsVersionsFilterBuilder.builder()
                .build();
    }

    static GitLabArtifactCentralMavenPackageVersionsFilter artifactCentralMavenPackageVersionsFilter() {
        return GitLabArtifactCentralMavenPackageVersionsFilterBuilder.builder().build();
    }

    static GitLabArtifactCentralNpmDistTagDeleteInput artifactCentralNpmDistTagDeleteInput() {
        return GitLabArtifactCentralNpmDistTagDeleteInputBuilder.builder()
                .name("x")
                .id("x")
                .build();
    }

    static GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilter
            artifactCentralNpmPackageDetailsMatchingVersionsCountFilter() {
        return GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilterBuilder.builder()
                .build();
    }

    static GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilter
            artifactCentralNpmPackageDetailsVersionSelectionFilter() {
        return GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilterBuilder.builder()
                .build();
    }

    static GitLabArtifactCentralNpmPackageDetailsVersionsFilter artifactCentralNpmPackageDetailsVersionsFilter() {
        return GitLabArtifactCentralNpmPackageDetailsVersionsFilterBuilder.builder()
                .build();
    }

    static GitLabArtifactCentralNpmPackageVersionsFilter artifactCentralNpmPackageVersionsFilter() {
        return GitLabArtifactCentralNpmPackageVersionsFilterBuilder.builder().build();
    }

    static GitLabArtifactCentralRemoteCredentialsInput artifactCentralRemoteCredentialsInput() {
        return GitLabArtifactCentralRemoteCredentialsInputBuilder.builder().build();
    }

    static GitLabArtifactCentralRemoteSettingsInput artifactCentralRemoteSettingsInput() {
        return GitLabArtifactCentralRemoteSettingsInputBuilder.builder().build();
    }

    static GitLabArtifactCentralRepositoryArtifactsDeleteInput artifactCentralRepositoryArtifactsDeleteInput() {
        return GitLabArtifactCentralRepositoryArtifactsDeleteInputBuilder.builder()
                .name("x")
                .build();
    }

    static GitLabArtifactCentralRepositoryCreateInput artifactCentralRepositoryCreateInput() {
        return GitLabArtifactCentralRepositoryCreateInputBuilder.builder()
                .name("x")
                .format(GitLabArtifactCentralRepositoryFormat.DOCKER)
                .build();
    }

    static GitLabArtifactCentralRepositoryDeleteInput artifactCentralRepositoryDeleteInput() {
        return GitLabArtifactCentralRepositoryDeleteInputBuilder.builder()
                .name("x")
                .build();
    }

    static GitLabArtifactCentralRepositoryDetailsImagesFilter artifactCentralRepositoryDetailsImagesFilter() {
        return GitLabArtifactCentralRepositoryDetailsImagesFilterBuilder.builder()
                .build();
    }

    static GitLabArtifactCentralRepositoryDetailsPackagesFilter artifactCentralRepositoryDetailsPackagesFilter() {
        return GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder.builder()
                .build();
    }

    static GitLabArtifactCentralRepositoryTestConnectionInput artifactCentralRepositoryTestConnectionInput() {
        return GitLabArtifactCentralRepositoryTestConnectionInputBuilder.builder()
                .name("x")
                .build();
    }

    static GitLabArtifactCentralRepositoryUpdateInput artifactCentralRepositoryUpdateInput() {
        return GitLabArtifactCentralRepositoryUpdateInputBuilder.builder()
                .name("x")
                .build();
    }

    static GitLabArtifactCentralRoleAssignmentInput artifactCentralRoleAssignmentInput() {
        return GitLabArtifactCentralRoleAssignmentInputBuilder.builder()
                .assigneeId("x")
                .resourceId("x")
                .role(GitLabArtifactCentralRole.ARTIFACT_VIEWER)
                .build();
    }

    static GitLabArtifactCentralRoleBulkGrantInput artifactCentralRoleBulkGrantInput() {
        return GitLabArtifactCentralRoleBulkGrantInputBuilder.builder()
                .assignments(List.of(GitLabArtifactCentralRoleAssignmentInputBuilder.builder()
                        .assigneeId("x")
                        .resourceId("x")
                        .role(GitLabArtifactCentralRole.ARTIFACT_VIEWER)
                        .build()))
                .build();
    }

    static GitLabArtifactCentralRoleBulkRevokeInput artifactCentralRoleBulkRevokeInput() {
        return GitLabArtifactCentralRoleBulkRevokeInputBuilder.builder()
                .revocations(List.of(GitLabArtifactCentralRoleRevocationInputBuilder.builder()
                        .assigneeId("x")
                        .resourceId("x")
                        .build()))
                .build();
    }

    static GitLabArtifactCentralRoleGrantInput artifactCentralRoleGrantInput() {
        return GitLabArtifactCentralRoleGrantInputBuilder.builder()
                .assigneeId("x")
                .resourceId("x")
                .role(GitLabArtifactCentralRole.ARTIFACT_VIEWER)
                .build();
    }

    static GitLabArtifactCentralRoleRevocationInput artifactCentralRoleRevocationInput() {
        return GitLabArtifactCentralRoleRevocationInputBuilder.builder()
                .assigneeId("x")
                .resourceId("x")
                .build();
    }

    static GitLabArtifactCentralRoleRevokeInput artifactCentralRoleRevokeInput() {
        return GitLabArtifactCentralRoleRevokeInputBuilder.builder()
                .assigneeId("x")
                .resourceId("x")
                .build();
    }

    static GitLabArtifactCentralRpmPackageDetailsVersionsFilter artifactCentralRpmPackageDetailsVersionsFilter() {
        return GitLabArtifactCentralRpmPackageDetailsVersionsFilterBuilder.builder()
                .build();
    }

    static GitLabArtifactCentralRpmPackageVersionsFilter artifactCentralRpmPackageVersionsFilter() {
        return GitLabArtifactCentralRpmPackageVersionsFilterBuilder.builder().build();
    }

    static GitLabArtifactCentralRpmSettingsInput artifactCentralRpmSettingsInput() {
        return GitLabArtifactCentralRpmSettingsInputBuilder.builder().build();
    }

    static GitLabArtifactCentralRpmSigningKeyCreateInput artifactCentralRpmSigningKeyCreateInput() {
        return GitLabArtifactCentralRpmSigningKeyCreateInputBuilder.builder()
                .name("x")
                .build();
    }

    static GitLabArtifactCentralRpmSigningKeyDeleteInput artifactCentralRpmSigningKeyDeleteInput() {
        return GitLabArtifactCentralRpmSigningKeyDeleteInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabArtifactCentralRpmSigningKeySetDefaultInput artifactCentralRpmSigningKeySetDefaultInput() {
        return GitLabArtifactCentralRpmSigningKeySetDefaultInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabArtifactCentralStartTrialInput artifactCentralStartTrialInput() {
        return GitLabArtifactCentralStartTrialInputBuilder.builder().build();
    }

    static GitLabArtifactCentralUpstreamRepositoryDissociateInput artifactCentralUpstreamRepositoryDissociateInput() {
        return GitLabArtifactCentralUpstreamRepositoryDissociateInputBuilder.builder()
                .name("x")
                .format(GitLabArtifactCentralRepositoryFormat.DOCKER)
                .associationId("x")
                .build();
    }

    static GitLabArtifactCentralUpstreamTestConnectionInput artifactCentralUpstreamTestConnectionInput() {
        return GitLabArtifactCentralUpstreamTestConnectionInputBuilder.builder()
                .format(GitLabArtifactCentralRepositoryFormat.DOCKER)
                .url("x")
                .build();
    }

    static GitLabArtifactCentralVersionDeleteInput artifactCentralVersionDeleteInput() {
        return GitLabArtifactCentralVersionDeleteInputBuilder.builder()
                .name("x")
                .id("x")
                .build();
    }

    static GitLabArtifactCentralVersionsBulkDeleteInput artifactCentralVersionsBulkDeleteInput() {
        return GitLabArtifactCentralVersionsBulkDeleteInputBuilder.builder()
                .name("x")
                .packageId("x")
                .ids(List.of("x"))
                .build();
    }

    static GitLabArtifactDestroyInput artifactDestroyInput() {
        return GitLabArtifactDestroyInputBuilder.builder().id("x").build();
    }

    static GitLabArtifactRegistryActivateInput artifactRegistryActivateInput() {
        return GitLabArtifactRegistryActivateInputBuilder.builder().slug("x").build();
    }

    static GitLabArtifactRegistryArtifactDeleteInput artifactRegistryArtifactDeleteInput() {
        return GitLabArtifactRegistryArtifactDeleteInputBuilder.builder()
                .name("x")
                .id("x")
                .build();
    }

    static GitLabArtifactRegistryContainerTagDeleteInput artifactRegistryContainerTagDeleteInput() {
        return GitLabArtifactRegistryContainerTagDeleteInputBuilder.builder()
                .name("x")
                .imageId("x")
                .tagName("x")
                .build();
    }

    static GitLabArtifactRegistryDebianSigningKeyCreateInput artifactRegistryDebianSigningKeyCreateInput() {
        return GitLabArtifactRegistryDebianSigningKeyCreateInputBuilder.builder()
                .name("x")
                .build();
    }

    static GitLabArtifactRegistryDisableInput artifactRegistryDisableInput() {
        return GitLabArtifactRegistryDisableInputBuilder.builder().build();
    }

    static GitLabArtifactRegistryEnableInput artifactRegistryEnableInput() {
        return GitLabArtifactRegistryEnableInputBuilder.builder().build();
    }

    static GitLabArtifactRegistryManifestDeleteInput artifactRegistryManifestDeleteInput() {
        return GitLabArtifactRegistryManifestDeleteInputBuilder.builder()
                .name("x")
                .imageId("x")
                .digest("x")
                .build();
    }

    static GitLabArtifactRegistryManifestsBulkDeleteInput artifactRegistryManifestsBulkDeleteInput() {
        return GitLabArtifactRegistryManifestsBulkDeleteInputBuilder.builder()
                .name("x")
                .imageId("x")
                .ids(List.of("x"))
                .build();
    }

    static GitLabArtifactRegistryNpmDistTagDeleteInput artifactRegistryNpmDistTagDeleteInput() {
        return GitLabArtifactRegistryNpmDistTagDeleteInputBuilder.builder()
                .name("x")
                .id("x")
                .build();
    }

    static GitLabArtifactRegistryRepositoryArtifactsDeleteInput artifactRegistryRepositoryArtifactsDeleteInput() {
        return GitLabArtifactRegistryRepositoryArtifactsDeleteInputBuilder.builder()
                .name("x")
                .build();
    }

    static GitLabArtifactRegistryRepositoryCreateInput artifactRegistryRepositoryCreateInput() {
        return GitLabArtifactRegistryRepositoryCreateInputBuilder.builder()
                .name("x")
                .format(GitLabArtifactCentralRepositoryFormat.DOCKER)
                .build();
    }

    static GitLabArtifactRegistryRepositoryDeleteInput artifactRegistryRepositoryDeleteInput() {
        return GitLabArtifactRegistryRepositoryDeleteInputBuilder.builder()
                .name("x")
                .build();
    }

    static GitLabArtifactRegistryRepositoryTestConnectionInput artifactRegistryRepositoryTestConnectionInput() {
        return GitLabArtifactRegistryRepositoryTestConnectionInputBuilder.builder()
                .name("x")
                .build();
    }

    static GitLabArtifactRegistryRepositoryUpdateInput artifactRegistryRepositoryUpdateInput() {
        return GitLabArtifactRegistryRepositoryUpdateInputBuilder.builder()
                .name("x")
                .build();
    }

    static GitLabArtifactRegistryRoleBulkGrantInput artifactRegistryRoleBulkGrantInput() {
        return GitLabArtifactRegistryRoleBulkGrantInputBuilder.builder()
                .assignments(List.of(GitLabArtifactCentralRoleAssignmentInputBuilder.builder()
                        .assigneeId("x")
                        .resourceId("x")
                        .role(GitLabArtifactCentralRole.ARTIFACT_VIEWER)
                        .build()))
                .build();
    }

    static GitLabArtifactRegistryRoleBulkRevokeInput artifactRegistryRoleBulkRevokeInput() {
        return GitLabArtifactRegistryRoleBulkRevokeInputBuilder.builder()
                .revocations(List.of(GitLabArtifactCentralRoleRevocationInputBuilder.builder()
                        .assigneeId("x")
                        .resourceId("x")
                        .build()))
                .build();
    }

    static GitLabArtifactRegistryRoleGrantInput artifactRegistryRoleGrantInput() {
        return GitLabArtifactRegistryRoleGrantInputBuilder.builder()
                .assigneeId("x")
                .resourceId("x")
                .role(GitLabArtifactCentralRole.ARTIFACT_VIEWER)
                .build();
    }

    static GitLabArtifactRegistryRoleRevokeInput artifactRegistryRoleRevokeInput() {
        return GitLabArtifactRegistryRoleRevokeInputBuilder.builder()
                .assigneeId("x")
                .resourceId("x")
                .build();
    }

    static GitLabArtifactRegistryRpmSigningKeyCreateInput artifactRegistryRpmSigningKeyCreateInput() {
        return GitLabArtifactRegistryRpmSigningKeyCreateInputBuilder.builder()
                .name("x")
                .build();
    }

    static GitLabArtifactRegistryRpmSigningKeyDeleteInput artifactRegistryRpmSigningKeyDeleteInput() {
        return GitLabArtifactRegistryRpmSigningKeyDeleteInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabArtifactRegistryRpmSigningKeySetDefaultInput artifactRegistryRpmSigningKeySetDefaultInput() {
        return GitLabArtifactRegistryRpmSigningKeySetDefaultInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabArtifactRegistryStartTrialInput artifactRegistryStartTrialInput() {
        return GitLabArtifactRegistryStartTrialInputBuilder.builder().build();
    }

    static GitLabArtifactRegistryUpstreamRepositoryDissociateInput artifactRegistryUpstreamRepositoryDissociateInput() {
        return GitLabArtifactRegistryUpstreamRepositoryDissociateInputBuilder.builder()
                .name("x")
                .format(GitLabArtifactCentralRepositoryFormat.DOCKER)
                .associationId("x")
                .build();
    }

    static GitLabArtifactRegistryUpstreamTestConnectionInput artifactRegistryUpstreamTestConnectionInput() {
        return GitLabArtifactRegistryUpstreamTestConnectionInputBuilder.builder()
                .format(GitLabArtifactCentralRepositoryFormat.DOCKER)
                .url("x")
                .build();
    }

    static GitLabArtifactRegistryVersionDeleteInput artifactRegistryVersionDeleteInput() {
        return GitLabArtifactRegistryVersionDeleteInputBuilder.builder()
                .name("x")
                .id("x")
                .build();
    }

    static GitLabArtifactRegistryVersionsBulkDeleteInput artifactRegistryVersionsBulkDeleteInput() {
        return GitLabArtifactRegistryVersionsBulkDeleteInputBuilder.builder()
                .name("x")
                .packageId("x")
                .ids(List.of("x"))
                .build();
    }

    static GitLabAscpComponentCreateInput ascpComponentCreateInput() {
        return GitLabAscpComponentCreateInputBuilder.builder()
                .projectPath("x")
                .title("x")
                .subDirectory("x")
                .scanId("x")
                .build();
    }

    static GitLabAscpScanCreateInput ascpScanCreateInput() {
        return GitLabAscpScanCreateInputBuilder.builder()
                .projectPath("x")
                .commitSha("x")
                .build();
    }

    static GitLabAscpSecurityContextCreateInput ascpSecurityContextCreateInput() {
        return GitLabAscpSecurityContextCreateInputBuilder.builder()
                .projectPath("x")
                .componentId("x")
                .scanId("x")
                .guidelines(List.of(GitLabAscpSecurityGuidelineInputBuilder.builder()
                        .name("x")
                        .operation("x")
                        .build()))
                .build();
    }

    static GitLabAscpSecurityGuidelineInput ascpSecurityGuidelineInput() {
        return GitLabAscpSecurityGuidelineInputBuilder.builder()
                .name("x")
                .operation("x")
                .build();
    }

    static GitLabAttributeFilterInput attributeFilterInput() {
        return GitLabAttributeFilterInputBuilder.builder()
                .operator(GitLabAttributeFilterOperator.IS_ONE_OF)
                .attributes(List.of("x"))
                .build();
    }

    static GitLabAuditEventsAmazonS3ConfigurationCreateInput auditEventsAmazonS3ConfigurationCreateInput() {
        return GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder.builder()
                .groupPath("x")
                .accessKeyXid("x")
                .secretAccessKey("x")
                .bucketName("x")
                .awsRegion("x")
                .build();
    }

    static GitLabAuditEventsAmazonS3ConfigurationDeleteInput auditEventsAmazonS3ConfigurationDeleteInput() {
        return GitLabAuditEventsAmazonS3ConfigurationDeleteInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabAuditEventsAmazonS3ConfigurationUpdateInput auditEventsAmazonS3ConfigurationUpdateInput() {
        return GitLabAuditEventsAmazonS3ConfigurationUpdateInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabAuditEventsGroupDestinationDenylistEventsAddInput auditEventsGroupDestinationDenylistEventsAddInput() {
        return GitLabAuditEventsGroupDestinationDenylistEventsAddInputBuilder.builder()
                .destinationId("x")
                .eventTypeFilters(List.of("x"))
                .build();
    }

    static GitLabAuditEventsGroupDestinationDenylistEventsDeleteInput
            auditEventsGroupDestinationDenylistEventsDeleteInput() {
        return GitLabAuditEventsGroupDestinationDenylistEventsDeleteInputBuilder.builder()
                .destinationId("x")
                .eventTypeFilters(List.of("x"))
                .build();
    }

    static GitLabAuditEventsGroupDestinationEventsAddInput auditEventsGroupDestinationEventsAddInput() {
        return GitLabAuditEventsGroupDestinationEventsAddInputBuilder.builder()
                .eventTypeFilters(List.of("x"))
                .destinationId("x")
                .build();
    }

    static GitLabAuditEventsGroupDestinationEventsDeleteInput auditEventsGroupDestinationEventsDeleteInput() {
        return GitLabAuditEventsGroupDestinationEventsDeleteInputBuilder.builder()
                .eventTypeFilters(List.of("x"))
                .destinationId("x")
                .build();
    }

    static GitLabAuditEventsGroupDestinationNamespaceFilterCreateInput
            auditEventsGroupDestinationNamespaceFilterCreateInput() {
        return GitLabAuditEventsGroupDestinationNamespaceFilterCreateInputBuilder.builder()
                .destinationId("x")
                .build();
    }

    static GitLabAuditEventsGroupDestinationNamespaceFilterDeleteInput
            auditEventsGroupDestinationNamespaceFilterDeleteInput() {
        return GitLabAuditEventsGroupDestinationNamespaceFilterDeleteInputBuilder.builder()
                .namespaceFilterId("x")
                .build();
    }

    static GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInput
            auditEventsInstanceAmazonS3ConfigurationCreateInput() {
        return GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInputBuilder.builder()
                .accessKeyXid("x")
                .secretAccessKey("x")
                .bucketName("x")
                .awsRegion("x")
                .build();
    }

    static GitLabAuditEventsInstanceAmazonS3ConfigurationDeleteInput
            auditEventsInstanceAmazonS3ConfigurationDeleteInput() {
        return GitLabAuditEventsInstanceAmazonS3ConfigurationDeleteInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInput
            auditEventsInstanceAmazonS3ConfigurationUpdateInput() {
        return GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabAuditEventsInstanceDestinationDenylistEventsAddInput
            auditEventsInstanceDestinationDenylistEventsAddInput() {
        return GitLabAuditEventsInstanceDestinationDenylistEventsAddInputBuilder.builder()
                .destinationId("x")
                .eventTypeFilters(List.of("x"))
                .build();
    }

    static GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInput
            auditEventsInstanceDestinationDenylistEventsDeleteInput() {
        return GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInputBuilder.builder()
                .destinationId("x")
                .eventTypeFilters(List.of("x"))
                .build();
    }

    static GitLabAuditEventsInstanceDestinationEventsAddInput auditEventsInstanceDestinationEventsAddInput() {
        return GitLabAuditEventsInstanceDestinationEventsAddInputBuilder.builder()
                .eventTypeFilters(List.of("x"))
                .destinationId("x")
                .build();
    }

    static GitLabAuditEventsInstanceDestinationEventsDeleteInput auditEventsInstanceDestinationEventsDeleteInput() {
        return GitLabAuditEventsInstanceDestinationEventsDeleteInputBuilder.builder()
                .eventTypeFilters(List.of("x"))
                .destinationId("x")
                .build();
    }

    static GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInput
            auditEventsInstanceDestinationNamespaceFilterCreateInput() {
        return GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInputBuilder.builder()
                .destinationId("x")
                .build();
    }

    static GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInput
            auditEventsInstanceDestinationNamespaceFilterDeleteInput() {
        return GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInputBuilder.builder()
                .namespaceFilterId("x")
                .build();
    }

    static GitLabAuditEventsStreamingDestinationEventsAddInput auditEventsStreamingDestinationEventsAddInput() {
        return GitLabAuditEventsStreamingDestinationEventsAddInputBuilder.builder()
                .eventTypeFilters(List.of("x"))
                .destinationId("x")
                .build();
    }

    static GitLabAuditEventsStreamingDestinationEventsRemoveInput auditEventsStreamingDestinationEventsRemoveInput() {
        return GitLabAuditEventsStreamingDestinationEventsRemoveInputBuilder.builder()
                .eventTypeFilters(List.of("x"))
                .destinationId("x")
                .build();
    }

    static GitLabAuditEventsStreamingDestinationInstanceEventsAddInput
            auditEventsStreamingDestinationInstanceEventsAddInput() {
        return GitLabAuditEventsStreamingDestinationInstanceEventsAddInputBuilder.builder()
                .eventTypeFilters(List.of("x"))
                .destinationId("x")
                .build();
    }

    static GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInput
            auditEventsStreamingDestinationInstanceEventsRemoveInput() {
        return GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputBuilder.builder()
                .eventTypeFilters(List.of("x"))
                .destinationId("x")
                .build();
    }

    static GitLabAuditEventsStreamingHeadersCreateInput auditEventsStreamingHeadersCreateInput() {
        return GitLabAuditEventsStreamingHeadersCreateInputBuilder.builder()
                .key("x")
                .value("x")
                .destinationId("x")
                .build();
    }

    static GitLabAuditEventsStreamingHeadersDestroyInput auditEventsStreamingHeadersDestroyInput() {
        return GitLabAuditEventsStreamingHeadersDestroyInputBuilder.builder()
                .headerId("x")
                .build();
    }

    static GitLabAuditEventsStreamingHeadersUpdateInput auditEventsStreamingHeadersUpdateInput() {
        return GitLabAuditEventsStreamingHeadersUpdateInputBuilder.builder()
                .headerId("x")
                .build();
    }

    static GitLabAuditEventsStreamingHttpNamespaceFiltersAddInput auditEventsStreamingHttpNamespaceFiltersAddInput() {
        return GitLabAuditEventsStreamingHttpNamespaceFiltersAddInputBuilder.builder()
                .destinationId("x")
                .build();
    }

    static GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInput
            auditEventsStreamingHttpNamespaceFiltersDeleteInput() {
        return GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInputBuilder.builder()
                .namespaceFilterId("x")
                .build();
    }

    static GitLabAuditEventsStreamingInstanceHeadersCreateInput auditEventsStreamingInstanceHeadersCreateInput() {
        return GitLabAuditEventsStreamingInstanceHeadersCreateInputBuilder.builder()
                .key("x")
                .value("x")
                .destinationId("x")
                .build();
    }

    static GitLabAuditEventsStreamingInstanceHeadersDestroyInput auditEventsStreamingInstanceHeadersDestroyInput() {
        return GitLabAuditEventsStreamingInstanceHeadersDestroyInputBuilder.builder()
                .headerId("x")
                .build();
    }

    static GitLabAuditEventsStreamingInstanceHeadersUpdateInput auditEventsStreamingInstanceHeadersUpdateInput() {
        return GitLabAuditEventsStreamingInstanceHeadersUpdateInputBuilder.builder()
                .headerId("x")
                .build();
    }

    static GitLabAutocompletedUserAssignedMergeRequestsFilter autocompletedUserAssignedMergeRequestsFilter() {
        return GitLabAutocompletedUserAssignedMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabAutocompletedUserAuthoredMergeRequestsFilter autocompletedUserAuthoredMergeRequestsFilter() {
        return GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabAutocompletedUserContributedProjectsFilter autocompletedUserContributedProjectsFilter() {
        return GitLabAutocompletedUserContributedProjectsFilterBuilder.builder().build();
    }

    static GitLabAutocompletedUserEventsFilter autocompletedUserEventsFilter() {
        return GitLabAutocompletedUserEventsFilterBuilder.builder().build();
    }

    static GitLabAutocompletedUserGroupCountFilter autocompletedUserGroupCountFilter() {
        return GitLabAutocompletedUserGroupCountFilterBuilder.builder().build();
    }

    static GitLabAutocompletedUserGroupsFilter autocompletedUserGroupsFilter() {
        return GitLabAutocompletedUserGroupsFilterBuilder.builder().build();
    }

    static GitLabAutocompletedUserOrganizationsFilter autocompletedUserOrganizationsFilter() {
        return GitLabAutocompletedUserOrganizationsFilterBuilder.builder().build();
    }

    static GitLabAutocompletedUserPersonalAccessTokensFilter autocompletedUserPersonalAccessTokensFilter() {
        return GitLabAutocompletedUserPersonalAccessTokensFilterBuilder.builder()
                .build();
    }

    static GitLabAutocompletedUserProjectCountFilter autocompletedUserProjectCountFilter() {
        return GitLabAutocompletedUserProjectCountFilterBuilder.builder().build();
    }

    static GitLabAutocompletedUserReviewRequestedMergeRequestsFilter
            autocompletedUserReviewRequestedMergeRequestsFilter() {
        return GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabAutocompletedUserSnippetsFilter autocompletedUserSnippetsFilter() {
        return GitLabAutocompletedUserSnippetsFilterBuilder.builder().build();
    }

    static GitLabAutocompletedUserStarredProjectsFilter autocompletedUserStarredProjectsFilter() {
        return GitLabAutocompletedUserStarredProjectsFilterBuilder.builder().build();
    }

    static GitLabAutocompletedUserTimelogsFilter autocompletedUserTimelogsFilter() {
        return GitLabAutocompletedUserTimelogsFilterBuilder.builder().build();
    }

    static GitLabAutocompletedUserTodosFilter autocompletedUserTodosFilter() {
        return GitLabAutocompletedUserTodosFilterBuilder.builder().build();
    }

    static GitLabAutocompletedUserUserAchievementsFilter autocompletedUserUserAchievementsFilter() {
        return GitLabAutocompletedUserUserAchievementsFilterBuilder.builder().build();
    }

    static GitLabAutocompletedUserWorkspacesFilter autocompletedUserWorkspacesFilter() {
        return GitLabAutocompletedUserWorkspacesFilterBuilder.builder().build();
    }

    static GitLabAwardEmojiAddInput awardEmojiAddInput() {
        return GitLabAwardEmojiAddInputBuilder.builder()
                .awardableId("x")
                .name("x")
                .build();
    }

    static GitLabAwardEmojiRemoveInput awardEmojiRemoveInput() {
        return GitLabAwardEmojiRemoveInputBuilder.builder()
                .awardableId("x")
                .name("x")
                .build();
    }

    static GitLabAwardEmojiToggleInput awardEmojiToggleInput() {
        return GitLabAwardEmojiToggleInputBuilder.builder()
                .awardableId("x")
                .name("x")
                .build();
    }

    static GitLabBaseGroupsResolverNegatedParams baseGroupsResolverNegatedParams() {
        return GitLabBaseGroupsResolverNegatedParamsBuilder.builder().build();
    }

    static GitLabBoardEpicAncestorsFilter boardEpicAncestorsFilter() {
        return GitLabBoardEpicAncestorsFilterBuilder.builder().build();
    }

    static GitLabBoardEpicChildrenFilter boardEpicChildrenFilter() {
        return GitLabBoardEpicChildrenFilterBuilder.builder().build();
    }

    static GitLabBoardEpicCreateInput boardEpicCreateInput() {
        return GitLabBoardEpicCreateInputBuilder.builder()
                .groupPath("x")
                .boardId("x")
                .listId("x")
                .title("x")
                .build();
    }

    static GitLabBoardEpicCurrentUserTodosFilter boardEpicCurrentUserTodosFilter() {
        return GitLabBoardEpicCurrentUserTodosFilterBuilder.builder().build();
    }

    static GitLabBoardEpicLinkedWorkItemsFilter boardEpicLinkedWorkItemsFilter() {
        return GitLabBoardEpicLinkedWorkItemsFilterBuilder.builder().build();
    }

    static GitLabBoardEpicNotesFilter boardEpicNotesFilter() {
        return GitLabBoardEpicNotesFilterBuilder.builder().build();
    }

    static GitLabBoardEpicReferenceFilter boardEpicReferenceFilter() {
        return GitLabBoardEpicReferenceFilterBuilder.builder().build();
    }

    static GitLabBoardEpicsFilter boardEpicsFilter() {
        return GitLabBoardEpicsFilterBuilder.builder().build();
    }

    static GitLabBoardIssueInput boardIssueInput() {
        return GitLabBoardIssueInputBuilder.builder().build();
    }

    static GitLabBoardListCreateInput boardListCreateInput() {
        return GitLabBoardListCreateInputBuilder.builder().boardId("x").build();
    }

    static GitLabBoardListIssuesFilter boardListIssuesFilter() {
        return GitLabBoardListIssuesFilterBuilder.builder().build();
    }

    static GitLabBoardListUpdateLimitMetricsInput boardListUpdateLimitMetricsInput() {
        return GitLabBoardListUpdateLimitMetricsInputBuilder.builder()
                .listId("x")
                .build();
    }

    static GitLabBoardListsFilter boardListsFilter() {
        return GitLabBoardListsFilterBuilder.builder().build();
    }

    static GitLabBranchDeleteInput branchDeleteInput() {
        return GitLabBranchDeleteInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .build();
    }

    static GitLabBranchProtectionInput branchProtectionInput() {
        return GitLabBranchProtectionInputBuilder.builder().build();
    }

    static GitLabBranchRuleApprovalProjectRuleCreateInput branchRuleApprovalProjectRuleCreateInput() {
        return GitLabBranchRuleApprovalProjectRuleCreateInputBuilder.builder()
                .branchRuleId("x")
                .name("x")
                .approvalsRequired(1)
                .build();
    }

    static GitLabBranchRuleCreateInput branchRuleCreateInput() {
        return GitLabBranchRuleCreateInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .build();
    }

    static GitLabBranchRuleDeleteInput branchRuleDeleteInput() {
        return GitLabBranchRuleDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabBranchRuleExternalStatusCheckCreateInput branchRuleExternalStatusCheckCreateInput() {
        return GitLabBranchRuleExternalStatusCheckCreateInputBuilder.builder()
                .branchRuleId("x")
                .name("x")
                .externalUrl("x")
                .build();
    }

    static GitLabBranchRuleExternalStatusCheckDestroyInput branchRuleExternalStatusCheckDestroyInput() {
        return GitLabBranchRuleExternalStatusCheckDestroyInputBuilder.builder()
                .id("x")
                .branchRuleId("x")
                .build();
    }

    static GitLabBranchRuleExternalStatusCheckUpdateInput branchRuleExternalStatusCheckUpdateInput() {
        return GitLabBranchRuleExternalStatusCheckUpdateInputBuilder.builder()
                .id("x")
                .branchRuleId("x")
                .name("x")
                .externalUrl("x")
                .build();
    }

    static GitLabBranchRuleSquashOptionCreateInput branchRuleSquashOptionCreateInput() {
        return GitLabBranchRuleSquashOptionCreateInputBuilder.builder()
                .branchRuleId("x")
                .squashOption(GitLabSquashOptionSetting.NEVER)
                .build();
    }

    static GitLabBranchRuleSquashOptionDeleteInput branchRuleSquashOptionDeleteInput() {
        return GitLabBranchRuleSquashOptionDeleteInputBuilder.builder()
                .branchRuleId("x")
                .build();
    }

    static GitLabBranchRuleSquashOptionUpdateInput branchRuleSquashOptionUpdateInput() {
        return GitLabBranchRuleSquashOptionUpdateInputBuilder.builder()
                .branchRuleId("x")
                .squashOption(GitLabSquashOptionSetting.NEVER)
                .build();
    }

    static GitLabBranchRuleUpdateInput branchRuleUpdateInput() {
        return GitLabBranchRuleUpdateInputBuilder.builder().id("x").name("x").build();
    }

    static GitLabBudgetCapUserOverrideInput budgetCapUserOverrideInput() {
        return GitLabBudgetCapUserOverrideInputBuilder.builder().build();
    }

    static GitLabBulkDestroyJobArtifactsInput bulkDestroyJobArtifactsInput() {
        return GitLabBulkDestroyJobArtifactsInputBuilder.builder()
                .ids(List.of("x"))
                .projectId("x")
                .build();
    }

    static GitLabBulkEnableDevopsAdoptionNamespacesInput bulkEnableDevopsAdoptionNamespacesInput() {
        return GitLabBulkEnableDevopsAdoptionNamespacesInputBuilder.builder()
                .namespaceIds(List.of("x"))
                .build();
    }

    static GitLabBulkRunnerDeleteInput bulkRunnerDeleteInput() {
        return GitLabBulkRunnerDeleteInputBuilder.builder().build();
    }

    static GitLabBulkSetVulnerabilityFindingsCustomRiskScoresInput bulkSetVulnerabilityFindingsCustomRiskScoresInput() {
        return GitLabBulkSetVulnerabilityFindingsCustomRiskScoresInputBuilder.builder()
                .updates(List.of(GitLabFindingCustomRiskScoresSetInputBuilder.builder()
                        .findingUuid("x")
                        .build()))
                .projectPath("x")
                .build();
    }

    static GitLabBulkSetVulnerabilityFindingsDueDatesInput bulkSetVulnerabilityFindingsDueDatesInput() {
        return GitLabBulkSetVulnerabilityFindingsDueDatesInputBuilder.builder()
                .updates(List.of(GitLabFindingDueDatesSetInputBuilder.builder()
                        .findingUuid("x")
                        .build()))
                .projectFullPath("x")
                .build();
    }

    static GitLabBulkToolRuleInput bulkToolRuleInput() {
        return GitLabBulkToolRuleInputBuilder.builder().toolId("x").build();
    }

    static GitLabBulkUpdateAiToolRulesInput bulkUpdateAiToolRulesInput() {
        return GitLabBulkUpdateAiToolRulesInputBuilder.builder()
                .fullPath("x")
                .toolRules(List.of(
                        GitLabBulkToolRuleInputBuilder.builder().toolId("x").build()))
                .build();
    }

    static GitLabBulkUpdateSecurityAttributesInput bulkUpdateSecurityAttributesInput() {
        return GitLabBulkUpdateSecurityAttributesInputBuilder.builder()
                .items(List.of("x"))
                .attributes(List.of("x"))
                .mode(GitLabSecurityAttributeBulkUpdateMode.ADD)
                .build();
    }

    static GitLabCancelVulnerabilityWorkflowInput cancelVulnerabilityWorkflowInput() {
        return GitLabCancelVulnerabilityWorkflowInputBuilder.builder()
                .projectId("x")
                .workflow(GitLabVulnerabilityDuoWorkflow.SAST_FP_DETECTION_V1)
                .build();
    }

    static GitLabCatalogResourcesCreateInput catalogResourcesCreateInput() {
        return GitLabCatalogResourcesCreateInputBuilder.builder()
                .projectPath("x")
                .build();
    }

    static GitLabCatalogResourcesDestroyInput catalogResourcesDestroyInput() {
        return GitLabCatalogResourcesDestroyInputBuilder.builder()
                .projectPath("x")
                .build();
    }

    static GitLabCdApplicationCreateInput cdApplicationCreateInput() {
        return GitLabCdApplicationCreateInputBuilder.builder()
                .organizationId("x")
                .name("x")
                .build();
    }

    static GitLabCdApplicationFlowDefinitionCreateInput cdApplicationFlowDefinitionCreateInput() {
        return GitLabCdApplicationFlowDefinitionCreateInputBuilder.builder()
                .applicationId("x")
                .definition("x")
                .build();
    }

    static GitLabCdApplicationLinkCreateInput cdApplicationLinkCreateInput() {
        return GitLabCdApplicationLinkCreateInputBuilder.builder()
                .applicationId("x")
                .name("x")
                .url("x")
                .linkType(GitLabCdApplicationLinkType.RUNBOOK)
                .build();
    }

    static GitLabCdApplicationLinkDeleteInput cdApplicationLinkDeleteInput() {
        return GitLabCdApplicationLinkDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabCdApplicationLinkUpdateInput cdApplicationLinkUpdateInput() {
        return GitLabCdApplicationLinkUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabCdApplicationRolloutsFilter cdApplicationRolloutsFilter() {
        return GitLabCdApplicationRolloutsFilterBuilder.builder().build();
    }

    static GitLabCdApplicationServicesFilter cdApplicationServicesFilter() {
        return GitLabCdApplicationServicesFilterBuilder.builder().build();
    }

    static GitLabCdApplicationUpdateInput cdApplicationUpdateInput() {
        return GitLabCdApplicationUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabCdApplicationVersionSetsFilter cdApplicationVersionSetsFilter() {
        return GitLabCdApplicationVersionSetsFilterBuilder.builder().build();
    }

    static GitLabCdArtifactSourceCreateInput cdArtifactSourceCreateInput() {
        return GitLabCdArtifactSourceCreateInputBuilder.builder()
                .serviceId("x")
                .name("x")
                .sourceRef("x")
                .build();
    }

    static GitLabCdArtifactSourceInput cdArtifactSourceInput() {
        return GitLabCdArtifactSourceInputBuilder.builder()
                .name("x")
                .sourceRef("x")
                .build();
    }

    static GitLabCdEnvironmentCreateInput cdEnvironmentCreateInput() {
        return GitLabCdEnvironmentCreateInputBuilder.builder()
                .organizationId("x")
                .name("x")
                .tier(GitLabCdEnvironmentTier.DEVELOPMENT)
                .environmentDriverBinding(GitLabCdEnvironmentDriverBindingInputBuilder.builder()
                        .driverRef("x")
                        .driverConfig(GitLabJson.of("text"))
                        .build())
                .build();
    }

    static GitLabCdEnvironmentDriverBindingCreateInput cdEnvironmentDriverBindingCreateInput() {
        return GitLabCdEnvironmentDriverBindingCreateInputBuilder.builder()
                .environmentId("x")
                .environmentDriverBinding(GitLabCdEnvironmentDriverBindingInputBuilder.builder()
                        .driverRef("x")
                        .driverConfig(GitLabJson.of("text"))
                        .build())
                .build();
    }

    static GitLabCdEnvironmentDriverBindingInput cdEnvironmentDriverBindingInput() {
        return GitLabCdEnvironmentDriverBindingInputBuilder.builder()
                .driverRef("x")
                .driverConfig(GitLabJson.of("text"))
                .build();
    }

    static GitLabCdEnvironmentUpdateInput cdEnvironmentUpdateInput() {
        return GitLabCdEnvironmentUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabCdRolloutCreateInput cdRolloutCreateInput() {
        return GitLabCdRolloutCreateInputBuilder.builder()
                .organizationId("x")
                .versionSetId("x")
                .build();
    }

    static GitLabCdRolloutGateResolveInput cdRolloutGateResolveInput() {
        return GitLabCdRolloutGateResolveInputBuilder.builder()
                .id("x")
                .status(GitLabCdRolloutGateStatus.APPROVED)
                .build();
    }

    static GitLabCdServiceCreateInput cdServiceCreateInput() {
        return GitLabCdServiceCreateInputBuilder.builder()
                .applicationId("x")
                .name("x")
                .build();
    }

    static GitLabCdServiceInput cdServiceInput() {
        return GitLabCdServiceInputBuilder.builder().name("x").build();
    }

    static GitLabCdServiceUpdateInput cdServiceUpdateInput() {
        return GitLabCdServiceUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabCdVersionCreateInput cdVersionCreateInput() {
        return GitLabCdVersionCreateInputBuilder.builder()
                .artifactSourceId("x")
                .name("x")
                .build();
    }

    static GitLabCdVersionSetCreateInput cdVersionSetCreateInput() {
        return GitLabCdVersionSetCreateInputBuilder.builder()
                .applicationId("x")
                .name("x")
                .versionIds(List.of("x"))
                .build();
    }

    static GitLabCdVersionSetRolloutsFilter cdVersionSetRolloutsFilter() {
        return GitLabCdVersionSetRolloutsFilterBuilder.builder().build();
    }

    static GitLabCiCatalogBundledResourceVersionsFilter ciCatalogBundledResourceVersionsFilter() {
        return GitLabCiCatalogBundledResourceVersionsFilterBuilder.builder().build();
    }

    static GitLabCiCatalogResourceProjectComponentUsagesFilter ciCatalogResourceProjectComponentUsagesFilter() {
        return GitLabCiCatalogResourceProjectComponentUsagesFilterBuilder.builder()
                .build();
    }

    static GitLabCiCatalogResourceVersionsFilter ciCatalogResourceVersionsFilter() {
        return GitLabCiCatalogResourceVersionsFilterBuilder.builder().build();
    }

    static GitLabCiInputsInput ciInputsInput() {
        return GitLabCiInputsInputBuilder.builder()
                .name("x")
                .value(GitLabCiInputsValue.of("text"))
                .build();
    }

    static GitLabCiJobAnalyticsStatisticsCountFilter ciJobAnalyticsStatisticsCountFilter() {
        return GitLabCiJobAnalyticsStatisticsCountFilterBuilder.builder().build();
    }

    static GitLabCiJobAnalyticsStatisticsRateFilter ciJobAnalyticsStatisticsRateFilter() {
        return GitLabCiJobAnalyticsStatisticsRateFilterBuilder.builder().build();
    }

    static GitLabCiJobTokenScopeAddGroupOrProjectInput ciJobTokenScopeAddGroupOrProjectInput() {
        return GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder.builder()
                .projectPath("x")
                .targetPath("x")
                .build();
    }

    static GitLabCiJobTokenScopeAddProjectInput ciJobTokenScopeAddProjectInput() {
        return GitLabCiJobTokenScopeAddProjectInputBuilder.builder()
                .projectPath("x")
                .targetProjectPath("x")
                .build();
    }

    static GitLabCiJobTokenScopeRemoveGroupInput ciJobTokenScopeRemoveGroupInput() {
        return GitLabCiJobTokenScopeRemoveGroupInputBuilder.builder()
                .projectPath("x")
                .targetGroupPath("x")
                .build();
    }

    static GitLabCiJobTokenScopeRemoveProjectInput ciJobTokenScopeRemoveProjectInput() {
        return GitLabCiJobTokenScopeRemoveProjectInputBuilder.builder()
                .projectPath("x")
                .targetProjectPath("x")
                .build();
    }

    static GitLabCiJobTokenScopeUpdatePoliciesInput ciJobTokenScopeUpdatePoliciesInput() {
        return GitLabCiJobTokenScopeUpdatePoliciesInputBuilder.builder()
                .projectPath("x")
                .targetPath("x")
                .defaultPermissions(true)
                .jobTokenPolicies(List.of(GitLabCiJobTokenScopePolicies.READ_BADGES))
                .build();
    }

    static GitLabCiJobTraceHtmlSummaryFilter ciJobTraceHtmlSummaryFilter() {
        return GitLabCiJobTraceHtmlSummaryFilterBuilder.builder().build();
    }

    static GitLabCiLintInput ciLintInput() {
        return GitLabCiLintInputBuilder.builder().projectPath("x").content("x").build();
    }

    static GitLabCiRunnerGkeProvisioningProvisioningStepsFilter ciRunnerGkeProvisioningProvisioningStepsFilter() {
        return GitLabCiRunnerGkeProvisioningProvisioningStepsFilterBuilder.builder()
                .build();
    }

    static GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilter
            ciRunnerGoogleCloudProvisioningProvisioningStepsFilter() {
        return GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilterBuilder.builder()
                .build();
    }

    static GitLabCiRunnerJobCountFilter ciRunnerJobCountFilter() {
        return GitLabCiRunnerJobCountFilterBuilder.builder().build();
    }

    static GitLabCiRunnerJobsFilter ciRunnerJobsFilter() {
        return GitLabCiRunnerJobsFilterBuilder.builder().build();
    }

    static GitLabCiRunnerManagersFilter ciRunnerManagersFilter() {
        return GitLabCiRunnerManagersFilterBuilder.builder().build();
    }

    static GitLabCiRunnerProjectsFilter ciRunnerProjectsFilter() {
        return GitLabCiRunnerProjectsFilterBuilder.builder().build();
    }

    static GitLabCiVariableInput ciVariableInput() {
        return GitLabCiVariableInputBuilder.builder().key("x").value("x").build();
    }

    static GitLabCiVariablesSecretsMigrationRetryDuoSessionInput ciVariablesSecretsMigrationRetryDuoSessionInput() {
        return GitLabCiVariablesSecretsMigrationRetryDuoSessionInputBuilder.builder()
                .projectPath("x")
                .sessionId("x")
                .build();
    }

    static GitLabCiVariablesSecretsMigrationStartInput ciVariablesSecretsMigrationStartInput() {
        return GitLabCiVariablesSecretsMigrationStartInputBuilder.builder()
                .projectPath("x")
                .variables(List.of(GitLabCiVariablesSecretsMigrationVariableInputBuilder.builder()
                        .variableId("x")
                        .secretName("x")
                        .build()))
                .build();
    }

    static GitLabCiVariablesSecretsMigrationStartWithDuoInput ciVariablesSecretsMigrationStartWithDuoInput() {
        return GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder.builder()
                .projectPath("x")
                .variables(List.of(GitLabCiVariablesSecretsMigrationVariableInputBuilder.builder()
                        .variableId("x")
                        .secretName("x")
                        .build()))
                .build();
    }

    static GitLabCiVariablesSecretsMigrationVariableInput ciVariablesSecretsMigrationVariableInput() {
        return GitLabCiVariablesSecretsMigrationVariableInputBuilder.builder()
                .variableId("x")
                .secretName("x")
                .build();
    }

    static GitLabClusterAgentDeleteInput clusterAgentDeleteInput() {
        return GitLabClusterAgentDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabClusterAgentTokenCreateInput clusterAgentTokenCreateInput() {
        return GitLabClusterAgentTokenCreateInputBuilder.builder()
                .clusterAgentId("x")
                .name("x")
                .build();
    }

    static GitLabClusterAgentTokenRevokeInput clusterAgentTokenRevokeInput() {
        return GitLabClusterAgentTokenRevokeInputBuilder.builder().id("x").build();
    }

    static GitLabClusterAgentUrlConfigurationCreateInput clusterAgentUrlConfigurationCreateInput() {
        return GitLabClusterAgentUrlConfigurationCreateInputBuilder.builder()
                .clusterAgentId("x")
                .url("x")
                .build();
    }

    static GitLabClusterAgentUrlConfigurationDeleteInput clusterAgentUrlConfigurationDeleteInput() {
        return GitLabClusterAgentUrlConfigurationDeleteInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabClusterAgentWorkspacesFilter clusterAgentWorkspacesFilter() {
        return GitLabClusterAgentWorkspacesFilterBuilder.builder().build();
    }

    static GitLabCommitAction commitAction() {
        return GitLabCommitActionBuilder.builder()
                .action(GitLabCommitActionMode.CREATE)
                .filePath("x")
                .build();
    }

    static GitLabCommitCreateInput commitCreateInput() {
        return GitLabCommitCreateInputBuilder.builder()
                .projectPath("x")
                .branch("x")
                .message("x")
                .build();
    }

    static GitLabCommitLatestPipelineFilter commitLatestPipelineFilter() {
        return GitLabCommitLatestPipelineFilterBuilder.builder().build();
    }

    static GitLabCommitNotesFilter commitNotesFilter() {
        return GitLabCommitNotesFilterBuilder.builder().build();
    }

    static GitLabCommitPipelinesFilter commitPipelinesFilter() {
        return GitLabCommitPipelinesFilterBuilder.builder().build();
    }

    static GitLabCommitReferencesContainingBranchesFilter commitReferencesContainingBranchesFilter() {
        return GitLabCommitReferencesContainingBranchesFilterBuilder.builder().build();
    }

    static GitLabCommitReferencesContainingTagsFilter commitReferencesContainingTagsFilter() {
        return GitLabCommitReferencesContainingTagsFilterBuilder.builder().build();
    }

    static GitLabCommitReferencesTippingBranchesFilter commitReferencesTippingBranchesFilter() {
        return GitLabCommitReferencesTippingBranchesFilterBuilder.builder().build();
    }

    static GitLabCommitReferencesTippingTagsFilter commitReferencesTippingTagsFilter() {
        return GitLabCommitReferencesTippingTagsFilterBuilder.builder().build();
    }

    static GitLabComplianceFrameworkFilters complianceFrameworkFilters() {
        return GitLabComplianceFrameworkFiltersBuilder.builder().build();
    }

    static GitLabComplianceFrameworkInput complianceFrameworkInput() {
        return GitLabComplianceFrameworkInputBuilder.builder().build();
    }

    static GitLabComplianceFrameworkProjectInput complianceFrameworkProjectInput() {
        return GitLabComplianceFrameworkProjectInputBuilder.builder()
                .addProjects(List.of(1))
                .removeProjects(List.of(1))
                .build();
    }

    static GitLabComplianceRequirementInput complianceRequirementInput() {
        return GitLabComplianceRequirementInputBuilder.builder().build();
    }

    static GitLabComplianceRequirementsControlInput complianceRequirementsControlInput() {
        return GitLabComplianceRequirementsControlInputBuilder.builder()
                .name("x")
                .build();
    }

    static GitLabComplianceStandardsAdherenceInput complianceStandardsAdherenceInput() {
        return GitLabComplianceStandardsAdherenceInputBuilder.builder().build();
    }

    static GitLabComplianceStandardsProjectAdherenceInput complianceStandardsProjectAdherenceInput() {
        return GitLabComplianceStandardsProjectAdherenceInputBuilder.builder().build();
    }

    static GitLabConfigureContainerScanningInput configureContainerScanningInput() {
        return GitLabConfigureContainerScanningInputBuilder.builder()
                .projectPath("x")
                .build();
    }

    static GitLabConfigureDependencyScanningInput configureDependencyScanningInput() {
        return GitLabConfigureDependencyScanningInputBuilder.builder()
                .projectPath("x")
                .build();
    }

    static GitLabConfigureSastIacInput configureSastIacInput() {
        return GitLabConfigureSastIacInputBuilder.builder().projectPath("x").build();
    }

    static GitLabConfigureSastInput configureSastInput() {
        return GitLabConfigureSastInputBuilder.builder()
                .projectPath("x")
                .configuration(GitLabSastCiConfigurationInputBuilder.builder().build())
                .build();
    }

    static GitLabConfigureSecretDetectionInput configureSecretDetectionInput() {
        return GitLabConfigureSecretDetectionInputBuilder.builder()
                .projectPath("x")
                .build();
    }

    static GitLabContainerCacheEntryDeleteInput containerCacheEntryDeleteInput() {
        return GitLabContainerCacheEntryDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabContainerRepositoryDetailsTagsFilter containerRepositoryDetailsTagsFilter() {
        return GitLabContainerRepositoryDetailsTagsFilterBuilder.builder().build();
    }

    static GitLabContainerUpstreamCacheDeleteInput containerUpstreamCacheDeleteInput() {
        return GitLabContainerUpstreamCacheDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabContainerUpstreamCreateInput containerUpstreamCreateInput() {
        return GitLabContainerUpstreamCreateInputBuilder.builder()
                .id("x")
                .name("x")
                .url("x")
                .build();
    }

    static GitLabContainerUpstreamDeleteInput containerUpstreamDeleteInput() {
        return GitLabContainerUpstreamDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabContainerUpstreamDetailsCacheEntriesFilter containerUpstreamDetailsCacheEntriesFilter() {
        return GitLabContainerUpstreamDetailsCacheEntriesFilterBuilder.builder().build();
    }

    static GitLabContainerUpstreamTestInput containerUpstreamTestInput() {
        return GitLabContainerUpstreamTestInputBuilder.builder().build();
    }

    static GitLabContainerUpstreamUpdateInput containerUpstreamUpdateInput() {
        return GitLabContainerUpstreamUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabContainerVirtualRegistryCacheDeleteInput containerVirtualRegistryCacheDeleteInput() {
        return GitLabContainerVirtualRegistryCacheDeleteInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabContainerVirtualRegistryCreateInput containerVirtualRegistryCreateInput() {
        return GitLabContainerVirtualRegistryCreateInputBuilder.builder()
                .groupPath("x")
                .name("x")
                .build();
    }

    static GitLabContainerVirtualRegistryDeleteInput containerVirtualRegistryDeleteInput() {
        return GitLabContainerVirtualRegistryDeleteInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabContainerVirtualRegistryUpdateInput containerVirtualRegistryUpdateInput() {
        return GitLabContainerVirtualRegistryUpdateInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabContainerVirtualRegistryUpstreamCreateInput containerVirtualRegistryUpstreamCreateInput() {
        return GitLabContainerVirtualRegistryUpstreamCreateInputBuilder.builder()
                .registryId("x")
                .upstreamId("x")
                .build();
    }

    static GitLabContainerVirtualRegistryUpstreamDeleteInput containerVirtualRegistryUpstreamDeleteInput() {
        return GitLabContainerVirtualRegistryUpstreamDeleteInputBuilder.builder()
                .upstreamId("x")
                .build();
    }

    static GitLabContainerVirtualRegistryUpstreamUpdateInput containerVirtualRegistryUpstreamUpdateInput() {
        return GitLabContainerVirtualRegistryUpstreamUpdateInputBuilder.builder()
                .position(1)
                .id("x")
                .build();
    }

    static GitLabContributionsAggregationResponseDimensionsCreatedAtFilter
            contributionsAggregationResponseDimensionsCreatedAtFilter() {
        return GitLabContributionsAggregationResponseDimensionsCreatedAtFilterBuilder.builder()
                .build();
    }

    static GitLabContributionsAggregationScopeAggregatedFilter contributionsAggregationScopeAggregatedFilter() {
        return GitLabContributionsAggregationScopeAggregatedFilterBuilder.builder()
                .build();
    }

    static GitLabCorpusCreateInput corpusCreateInput() {
        return GitLabCorpusCreateInputBuilder.builder()
                .packageId("x")
                .fullPath("x")
                .build();
    }

    static GitLabCountableVulnerabilityDependenciesFilter countableVulnerabilityDependenciesFilter() {
        return GitLabCountableVulnerabilityDependenciesFilterBuilder.builder().build();
    }

    static GitLabCountableVulnerabilityIssueLinksFilter countableVulnerabilityIssueLinksFilter() {
        return GitLabCountableVulnerabilityIssueLinksFilterBuilder.builder().build();
    }

    static GitLabCountableVulnerabilityNotesFilter countableVulnerabilityNotesFilter() {
        return GitLabCountableVulnerabilityNotesFilterBuilder.builder().build();
    }

    static GitLabCreateAlertIssueInput createAlertIssueInput() {
        return GitLabCreateAlertIssueInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabCreateAnnotationInput createAnnotationInput() {
        return GitLabCreateAnnotationInputBuilder.builder()
                .startingAt(Instant.parse("2024-05-01T10:15:30Z"))
                .dashboardPath("x")
                .description("x")
                .build();
    }

    static GitLabCreateBoardInput createBoardInput() {
        return GitLabCreateBoardInputBuilder.builder().build();
    }

    static GitLabCreateBranchInput createBranchInput() {
        return GitLabCreateBranchInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .ref("x")
                .build();
    }

    static GitLabCreateClusterAgentInput createClusterAgentInput() {
        return GitLabCreateClusterAgentInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .build();
    }

    static GitLabCreateComplianceFrameworkFromTemplateInput createComplianceFrameworkFromTemplateInput() {
        return GitLabCreateComplianceFrameworkFromTemplateInputBuilder.builder()
                .namespacePath("x")
                .templateId("x")
                .build();
    }

    static GitLabCreateComplianceFrameworkInput createComplianceFrameworkInput() {
        return GitLabCreateComplianceFrameworkInputBuilder.builder()
                .namespacePath("x")
                .params(GitLabComplianceFrameworkInputBuilder.builder().build())
                .build();
    }

    static GitLabCreateComplianceRequirementInput createComplianceRequirementInput() {
        return GitLabCreateComplianceRequirementInputBuilder.builder()
                .complianceFrameworkId("x")
                .params(GitLabComplianceRequirementInputBuilder.builder().build())
                .build();
    }

    static GitLabCreateComplianceRequirementsControlInput createComplianceRequirementsControlInput() {
        return GitLabCreateComplianceRequirementsControlInputBuilder.builder()
                .complianceRequirementId("x")
                .params(GitLabComplianceRequirementsControlInputBuilder.builder()
                        .name("x")
                        .build())
                .build();
    }

    static GitLabCreateContainerProtectionRepositoryRuleInput createContainerProtectionRepositoryRuleInput() {
        return GitLabCreateContainerProtectionRepositoryRuleInputBuilder.builder()
                .projectPath("x")
                .repositoryPathPattern("x")
                .build();
    }

    static GitLabCreateContainerProtectionTagRuleInput createContainerProtectionTagRuleInput() {
        return GitLabCreateContainerProtectionTagRuleInputBuilder.builder()
                .projectPath("x")
                .tagNamePattern("x")
                .build();
    }

    static GitLabCreateCustomDashboardInput createCustomDashboardInput() {
        return GitLabCreateCustomDashboardInputBuilder.builder()
                .config(GitLabJson.of("text"))
                .build();
    }

    static GitLabCreateCustomEmojiInput createCustomEmojiInput() {
        return GitLabCreateCustomEmojiInputBuilder.builder()
                .groupPath("x")
                .name("x")
                .url("x")
                .build();
    }

    static GitLabCreateDiffNoteInput createDiffNoteInput() {
        return GitLabCreateDiffNoteInputBuilder.builder()
                .noteableId("x")
                .body("x")
                .position(GitLabDiffPositionInputBuilder.builder()
                        .headSha("x")
                        .startSha("x")
                        .paths(GitLabDiffPathsInputBuilder.builder().build())
                        .build())
                .build();
    }

    static GitLabCreateDiscussionInput createDiscussionInput() {
        return GitLabCreateDiscussionInputBuilder.builder()
                .noteableId("x")
                .body("x")
                .build();
    }

    static GitLabCreateEpicInput createEpicInput() {
        return GitLabCreateEpicInputBuilder.builder().groupPath("x").build();
    }

    static GitLabCreateFunctionalVerificationWorkflowInput createFunctionalVerificationWorkflowInput() {
        return GitLabCreateFunctionalVerificationWorkflowInputBuilder.builder()
                .checkType(GitLabFunctionalVerificationCheckType.AGENTIC_CHAT)
                .fullPath("x")
                .build();
    }

    static GitLabCreateImageDiffNoteInput createImageDiffNoteInput() {
        return GitLabCreateImageDiffNoteInputBuilder.builder()
                .noteableId("x")
                .body("x")
                .position(GitLabDiffImagePositionInputBuilder.builder()
                        .headSha("x")
                        .startSha("x")
                        .paths(GitLabDiffPathsInputBuilder.builder().build())
                        .height(1)
                        .width(1)
                        .x(1)
                        .y(1)
                        .build())
                .build();
    }

    static GitLabCreateIssueInput createIssueInput() {
        return GitLabCreateIssueInputBuilder.builder()
                .projectPath("x")
                .title("x")
                .build();
    }

    static GitLabCreateIterationInput createIterationInput() {
        return GitLabCreateIterationInputBuilder.builder().build();
    }

    static GitLabCreateLatestDiffNoteInput createLatestDiffNoteInput() {
        return GitLabCreateLatestDiffNoteInputBuilder.builder()
                .body("x")
                .filePath("x")
                .noteableId("x")
                .headSha("x")
                .build();
    }

    static GitLabCreateNoteInput createNoteInput() {
        return GitLabCreateNoteInputBuilder.builder().noteableId("x").body("x").build();
    }

    static GitLabCreatePackagesProtectionRuleInput createPackagesProtectionRuleInput() {
        return GitLabCreatePackagesProtectionRuleInputBuilder.builder()
                .projectPath("x")
                .packageNamePattern("x")
                .packageType(GitLabPackagesProtectionRulePackageType.CONAN)
                .build();
    }

    static GitLabCreateRequirementInput createRequirementInput() {
        return GitLabCreateRequirementInputBuilder.builder().projectPath("x").build();
    }

    static GitLabCreateSnippetInput createSnippetInput() {
        return GitLabCreateSnippetInputBuilder.builder()
                .title("x")
                .visibilityLevel(GitLabVisibilityLevelsEnum.PRIVATE)
                .build();
    }

    static GitLabCreateTerraformStateProtectionRuleInput createTerraformStateProtectionRuleInput() {
        return GitLabCreateTerraformStateProtectionRuleInputBuilder.builder()
                .projectPath("x")
                .stateName("x")
                .minimumAccessLevelForWrite(GitLabTerraformStateProtectionRuleAccessLevel.DEVELOPER)
                .build();
    }

    static GitLabCreateTestCaseInput createTestCaseInput() {
        return GitLabCreateTestCaseInputBuilder.builder()
                .title("x")
                .projectPath("x")
                .build();
    }

    static GitLabCreateValueStreamStageInput createValueStreamStageInput() {
        return GitLabCreateValueStreamStageInputBuilder.builder().name("x").build();
    }

    static GitLabCurrentUserAiUserMemoryFilter currentUserAiUserMemoryFilter() {
        return GitLabCurrentUserAiUserMemoryFilterBuilder.builder().build();
    }

    static GitLabCurrentUserAssignedMergeRequestsFilter currentUserAssignedMergeRequestsFilter() {
        return GitLabCurrentUserAssignedMergeRequestsFilterBuilder.builder().build();
    }

    static GitLabCurrentUserAssigneeOrReviewerMergeRequestsFilter currentUserAssigneeOrReviewerMergeRequestsFilter() {
        return GitLabCurrentUserAssigneeOrReviewerMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabCurrentUserAuthoredMergeRequestsFilter currentUserAuthoredMergeRequestsFilter() {
        return GitLabCurrentUserAuthoredMergeRequestsFilterBuilder.builder().build();
    }

    static GitLabCurrentUserContributedProjectsFilter currentUserContributedProjectsFilter() {
        return GitLabCurrentUserContributedProjectsFilterBuilder.builder().build();
    }

    static GitLabCurrentUserCreditsUsageFilter currentUserCreditsUsageFilter() {
        return GitLabCurrentUserCreditsUsageFilterBuilder.builder().build();
    }

    static GitLabCurrentUserEventsFilter currentUserEventsFilter() {
        return GitLabCurrentUserEventsFilterBuilder.builder().build();
    }

    static GitLabCurrentUserGroupCountFilter currentUserGroupCountFilter() {
        return GitLabCurrentUserGroupCountFilterBuilder.builder().build();
    }

    static GitLabCurrentUserGroupsFilter currentUserGroupsFilter() {
        return GitLabCurrentUserGroupsFilterBuilder.builder().build();
    }

    static GitLabCurrentUserOrganizationsFilter currentUserOrganizationsFilter() {
        return GitLabCurrentUserOrganizationsFilterBuilder.builder().build();
    }

    static GitLabCurrentUserPersonalAccessTokensFilter currentUserPersonalAccessTokensFilter() {
        return GitLabCurrentUserPersonalAccessTokensFilterBuilder.builder().build();
    }

    static GitLabCurrentUserProjectCountFilter currentUserProjectCountFilter() {
        return GitLabCurrentUserProjectCountFilterBuilder.builder().build();
    }

    static GitLabCurrentUserReviewRequestedMergeRequestsFilter currentUserReviewRequestedMergeRequestsFilter() {
        return GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabCurrentUserRunnersFilter currentUserRunnersFilter() {
        return GitLabCurrentUserRunnersFilterBuilder.builder().build();
    }

    static GitLabCurrentUserSnippetsFilter currentUserSnippetsFilter() {
        return GitLabCurrentUserSnippetsFilterBuilder.builder().build();
    }

    static GitLabCurrentUserStarredProjectsFilter currentUserStarredProjectsFilter() {
        return GitLabCurrentUserStarredProjectsFilterBuilder.builder().build();
    }

    static GitLabCurrentUserTimelogsFilter currentUserTimelogsFilter() {
        return GitLabCurrentUserTimelogsFilterBuilder.builder().build();
    }

    static GitLabCurrentUserTodosFilter currentUserTodosFilter() {
        return GitLabCurrentUserTodosFilterBuilder.builder().build();
    }

    static GitLabCurrentUserUserAchievementsFilter currentUserUserAchievementsFilter() {
        return GitLabCurrentUserUserAchievementsFilterBuilder.builder().build();
    }

    static GitLabCurrentUserWorkItemPreferencesFilter currentUserWorkItemPreferencesFilter() {
        return GitLabCurrentUserWorkItemPreferencesFilterBuilder.builder().build();
    }

    static GitLabCurrentUserWorkItemsFilter currentUserWorkItemsFilter() {
        return GitLabCurrentUserWorkItemsFilterBuilder.builder().build();
    }

    static GitLabCurrentUserWorkspacesFilter currentUserWorkspacesFilter() {
        return GitLabCurrentUserWorkspacesFilterBuilder.builder().build();
    }

    static GitLabCustomFieldArchiveInput customFieldArchiveInput() {
        return GitLabCustomFieldArchiveInputBuilder.builder().id("x").build();
    }

    static GitLabCustomFieldCreateInput customFieldCreateInput() {
        return GitLabCustomFieldCreateInputBuilder.builder()
                .groupPath("x")
                .fieldType(GitLabCustomFieldType.SINGLE_SELECT)
                .name("x")
                .build();
    }

    static GitLabCustomFieldSelectOptionInput customFieldSelectOptionInput() {
        return GitLabCustomFieldSelectOptionInputBuilder.builder().value("x").build();
    }

    static GitLabCustomFieldUnarchiveInput customFieldUnarchiveInput() {
        return GitLabCustomFieldUnarchiveInputBuilder.builder().id("x").build();
    }

    static GitLabCustomFieldUpdateInput customFieldUpdateInput() {
        return GitLabCustomFieldUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabCustomerRelationsContactCreateInput customerRelationsContactCreateInput() {
        return GitLabCustomerRelationsContactCreateInputBuilder.builder()
                .groupId("x")
                .firstName("x")
                .lastName("x")
                .build();
    }

    static GitLabCustomerRelationsContactUpdateInput customerRelationsContactUpdateInput() {
        return GitLabCustomerRelationsContactUpdateInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabCustomerRelationsOrganizationCreateInput customerRelationsOrganizationCreateInput() {
        return GitLabCustomerRelationsOrganizationCreateInputBuilder.builder()
                .groupId("x")
                .name("x")
                .build();
    }

    static GitLabCustomerRelationsOrganizationUpdateInput customerRelationsOrganizationUpdateInput() {
        return GitLabCustomerRelationsOrganizationUpdateInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabDastOnDemandScanCreateInput dastOnDemandScanCreateInput() {
        return GitLabDastOnDemandScanCreateInputBuilder.builder()
                .fullPath("x")
                .dastSiteProfileId("x")
                .build();
    }

    static GitLabDastProfileCadenceInput dastProfileCadenceInput() {
        return GitLabDastProfileCadenceInputBuilder.builder().build();
    }

    static GitLabDastProfileCreateInput dastProfileCreateInput() {
        return GitLabDastProfileCreateInputBuilder.builder()
                .fullPath("x")
                .name("x")
                .dastSiteProfileId("x")
                .dastScannerProfileId("x")
                .build();
    }

    static GitLabDastProfileDeleteInput dastProfileDeleteInput() {
        return GitLabDastProfileDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabDastProfileRunInput dastProfileRunInput() {
        return GitLabDastProfileRunInputBuilder.builder().id("x").build();
    }

    static GitLabDastProfileScheduleInput dastProfileScheduleInput() {
        return GitLabDastProfileScheduleInputBuilder.builder().build();
    }

    static GitLabDastProfileUpdateInput dastProfileUpdateInput() {
        return GitLabDastProfileUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabDastScannerProfileCreateInput dastScannerProfileCreateInput() {
        return GitLabDastScannerProfileCreateInputBuilder.builder()
                .fullPath("x")
                .profileName("x")
                .build();
    }

    static GitLabDastScannerProfileDeleteInput dastScannerProfileDeleteInput() {
        return GitLabDastScannerProfileDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabDastScannerProfileUpdateInput dastScannerProfileUpdateInput() {
        return GitLabDastScannerProfileUpdateInputBuilder.builder()
                .id("x")
                .profileName("x")
                .spiderTimeout(1)
                .targetTimeout(1)
                .build();
    }

    static GitLabDastSiteProfileAuthInput dastSiteProfileAuthInput() {
        return GitLabDastSiteProfileAuthInputBuilder.builder().build();
    }

    static GitLabDastSiteProfileCreateInput dastSiteProfileCreateInput() {
        return GitLabDastSiteProfileCreateInputBuilder.builder()
                .profileName("x")
                .fullPath("x")
                .build();
    }

    static GitLabDastSiteProfileDeleteInput dastSiteProfileDeleteInput() {
        return GitLabDastSiteProfileDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabDastSiteProfileUpdateInput dastSiteProfileUpdateInput() {
        return GitLabDastSiteProfileUpdateInputBuilder.builder()
                .profileName("x")
                .id("x")
                .build();
    }

    static GitLabDastSiteTokenCreateInput dastSiteTokenCreateInput() {
        return GitLabDastSiteTokenCreateInputBuilder.builder().fullPath("x").build();
    }

    static GitLabDastSiteValidationCreateInput dastSiteValidationCreateInput() {
        return GitLabDastSiteValidationCreateInputBuilder.builder()
                .fullPath("x")
                .dastSiteTokenId("x")
                .validationPath("x")
                .build();
    }

    static GitLabDastSiteValidationRevokeInput dastSiteValidationRevokeInput() {
        return GitLabDastSiteValidationRevokeInputBuilder.builder()
                .fullPath("x")
                .normalizedTargetUrl("x")
                .build();
    }

    static GitLabDeleteAnnotationInput deleteAnnotationInput() {
        return GitLabDeleteAnnotationInputBuilder.builder().id("x").build();
    }

    static GitLabDeleteContainerProtectionRepositoryRuleInput deleteContainerProtectionRepositoryRuleInput() {
        return GitLabDeleteContainerProtectionRepositoryRuleInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabDeleteContainerProtectionTagRuleInput deleteContainerProtectionTagRuleInput() {
        return GitLabDeleteContainerProtectionTagRuleInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabDeleteConversationThreadInput deleteConversationThreadInput() {
        return GitLabDeleteConversationThreadInputBuilder.builder()
                .threadId("x")
                .build();
    }

    static GitLabDeleteCustomDashboardInput deleteCustomDashboardInput() {
        return GitLabDeleteCustomDashboardInputBuilder.builder().id("x").build();
    }

    static GitLabDeleteDuoWorkflowsWorkflowInput deleteDuoWorkflowsWorkflowInput() {
        return GitLabDeleteDuoWorkflowsWorkflowInputBuilder.builder()
                .workflowId("x")
                .build();
    }

    static GitLabDeleteGroupCustomAttributeInput deleteGroupCustomAttributeInput() {
        return GitLabDeleteGroupCustomAttributeInputBuilder.builder()
                .groupPath("x")
                .key("x")
                .build();
    }

    static GitLabDeletePackagesProtectionRuleInput deletePackagesProtectionRuleInput() {
        return GitLabDeletePackagesProtectionRuleInputBuilder.builder().id("x").build();
    }

    static GitLabDeletePagesDeploymentInput deletePagesDeploymentInput() {
        return GitLabDeletePagesDeploymentInputBuilder.builder().id("x").build();
    }

    static GitLabDeleteProjectCustomAttributeInput deleteProjectCustomAttributeInput() {
        return GitLabDeleteProjectCustomAttributeInputBuilder.builder()
                .projectPath("x")
                .key("x")
                .build();
    }

    static GitLabDeleteTerraformStateProtectionRuleInput deleteTerraformStateProtectionRuleInput() {
        return GitLabDeleteTerraformStateProtectionRuleInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabDeleteUserCustomAttributeInput deleteUserCustomAttributeInput() {
        return GitLabDeleteUserCustomAttributeInputBuilder.builder()
                .userId("x")
                .key("x")
                .build();
    }

    static GitLabDependencyAggregationDependencyPathsFilter dependencyAggregationDependencyPathsFilter() {
        return GitLabDependencyAggregationDependencyPathsFilterBuilder.builder().build();
    }

    static GitLabDependencyDependencyPathsFilter dependencyDependencyPathsFilter() {
        return GitLabDependencyDependencyPathsFilterBuilder.builder().build();
    }

    static GitLabDependencyFirewallEnableInput dependencyFirewallEnableInput() {
        return GitLabDependencyFirewallEnableInputBuilder.builder()
                .groupPath("x")
                .build();
    }

    static GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilter
            deploymentsAggregationResponseDeploymentDurationQuantileFilter() {
        return GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilterBuilder.builder()
                .build();
    }

    static GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilter
            deploymentsAggregationResponseDimensionsCreatedAtFilter() {
        return GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilterBuilder.builder()
                .build();
    }

    static GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilter
            deploymentsAggregationResponseDimensionsFinishedAtFilter() {
        return GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilterBuilder.builder()
                .build();
    }

    static GitLabDeploymentsAggregationResponseDurationMetricsQuantileFilter
            deploymentsAggregationResponseDurationMetricsQuantileFilter() {
        return GitLabDeploymentsAggregationResponseDurationMetricsQuantileFilterBuilder.builder()
                .build();
    }

    static GitLabDeploymentsAggregationScopeAggregatedFilter deploymentsAggregationScopeAggregatedFilter() {
        return GitLabDeploymentsAggregationScopeAggregatedFilterBuilder.builder()
                .build();
    }

    static GitLabDeploymentsOrderByInput deploymentsOrderByInput() {
        return GitLabDeploymentsOrderByInputBuilder.builder().build();
    }

    static GitLabDescriptionVersionDiffFilter descriptionVersionDiffFilter() {
        return GitLabDescriptionVersionDiffFilterBuilder.builder().build();
    }

    static GitLabDesignCollectionDesignFilter designCollectionDesignFilter() {
        return GitLabDesignCollectionDesignFilterBuilder.builder().build();
    }

    static GitLabDesignCollectionDesignsFilter designCollectionDesignsFilter() {
        return GitLabDesignCollectionDesignsFilterBuilder.builder().build();
    }

    static GitLabDesignCollectionVersionFilter designCollectionVersionFilter() {
        return GitLabDesignCollectionVersionFilterBuilder.builder().build();
    }

    static GitLabDesignCollectionVersionsFilter designCollectionVersionsFilter() {
        return GitLabDesignCollectionVersionsFilterBuilder.builder().build();
    }

    static GitLabDesignCurrentUserTodosFilter designCurrentUserTodosFilter() {
        return GitLabDesignCurrentUserTodosFilterBuilder.builder().build();
    }

    static GitLabDesignManagementDeleteInput designManagementDeleteInput() {
        return GitLabDesignManagementDeleteInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .filenames(List.of("x"))
                .build();
    }

    static GitLabDesignManagementMoveInput designManagementMoveInput() {
        return GitLabDesignManagementMoveInputBuilder.builder().id("x").build();
    }

    static GitLabDesignManagementUpdateInput designManagementUpdateInput() {
        return GitLabDesignManagementUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabDesignManagementUploadInput designManagementUploadInput() {
        return GitLabDesignManagementUploadInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .files(List.of(Upload.of("a.txt", "text/plain", new byte[] {1})))
                .build();
    }

    static GitLabDesignNotesFilter designNotesFilter() {
        return GitLabDesignNotesFilterBuilder.builder().build();
    }

    static GitLabDesignVersionDesignAtVersionFilter designVersionDesignAtVersionFilter() {
        return GitLabDesignVersionDesignAtVersionFilterBuilder.builder().build();
    }

    static GitLabDesignVersionDesignsAtVersionFilter designVersionDesignsAtVersionFilter() {
        return GitLabDesignVersionDesignsAtVersionFilterBuilder.builder().build();
    }

    static GitLabDesignVersionsFilter designVersionsFilter() {
        return GitLabDesignVersionsFilterBuilder.builder().build();
    }

    static GitLabDestroyBoardInput destroyBoardInput() {
        return GitLabDestroyBoardInputBuilder.builder().id("x").build();
    }

    static GitLabDestroyBoardListInput destroyBoardListInput() {
        return GitLabDestroyBoardListInputBuilder.builder().listId("x").build();
    }

    static GitLabDestroyComplianceFrameworkInput destroyComplianceFrameworkInput() {
        return GitLabDestroyComplianceFrameworkInputBuilder.builder().id("x").build();
    }

    static GitLabDestroyComplianceRequirementInput destroyComplianceRequirementInput() {
        return GitLabDestroyComplianceRequirementInputBuilder.builder().id("x").build();
    }

    static GitLabDestroyComplianceRequirementsControlInput destroyComplianceRequirementsControlInput() {
        return GitLabDestroyComplianceRequirementsControlInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabDestroyContainerRepositoryInput destroyContainerRepositoryInput() {
        return GitLabDestroyContainerRepositoryInputBuilder.builder().id("x").build();
    }

    static GitLabDestroyContainerRepositoryTagsInput destroyContainerRepositoryTagsInput() {
        return GitLabDestroyContainerRepositoryTagsInputBuilder.builder()
                .id("x")
                .tagNames(List.of("x"))
                .build();
    }

    static GitLabDestroyCustomEmojiInput destroyCustomEmojiInput() {
        return GitLabDestroyCustomEmojiInputBuilder.builder().id("x").build();
    }

    static GitLabDestroyEpicBoardInput destroyEpicBoardInput() {
        return GitLabDestroyEpicBoardInputBuilder.builder().id("x").build();
    }

    static GitLabDestroyNoteInput destroyNoteInput() {
        return GitLabDestroyNoteInputBuilder.builder().id("x").build();
    }

    static GitLabDestroyPackageFileInput destroyPackageFileInput() {
        return GitLabDestroyPackageFileInputBuilder.builder().id("x").build();
    }

    static GitLabDestroyPackageFilesInput destroyPackageFilesInput() {
        return GitLabDestroyPackageFilesInputBuilder.builder()
                .projectPath("x")
                .ids(List.of("x"))
                .build();
    }

    static GitLabDestroyPackageInput destroyPackageInput() {
        return GitLabDestroyPackageInputBuilder.builder().id("x").build();
    }

    static GitLabDestroyPackagesInput destroyPackagesInput() {
        return GitLabDestroyPackagesInputBuilder.builder().ids(List.of("x")).build();
    }

    static GitLabDestroySnippetInput destroySnippetInput() {
        return GitLabDestroySnippetInputBuilder.builder().id("x").build();
    }

    static GitLabDevfileValidateInput devfileValidateInput() {
        return GitLabDevfileValidateInputBuilder.builder().devfileYaml("x").build();
    }

    static GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilter devopsAdoptionEnabledNamespaceSnapshotsFilter() {
        return GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilterBuilder.builder()
                .build();
    }

    static GitLabDiffImagePositionInput diffImagePositionInput() {
        return GitLabDiffImagePositionInputBuilder.builder()
                .headSha("x")
                .startSha("x")
                .paths(GitLabDiffPathsInputBuilder.builder().build())
                .height(1)
                .width(1)
                .x(1)
                .y(1)
                .build();
    }

    static GitLabDiffPathsInput diffPathsInput() {
        return GitLabDiffPathsInputBuilder.builder().build();
    }

    static GitLabDiffPositionInput diffPositionInput() {
        return GitLabDiffPositionInputBuilder.builder()
                .headSha("x")
                .startSha("x")
                .paths(GitLabDiffPathsInputBuilder.builder().build())
                .build();
    }

    static GitLabDisableDevopsAdoptionNamespaceInput disableDevopsAdoptionNamespaceInput() {
        return GitLabDisableDevopsAdoptionNamespaceInputBuilder.builder()
                .id(List.of("x"))
                .build();
    }

    static GitLabDiscussionToggleResolveInput discussionToggleResolveInput() {
        return GitLabDiscussionToggleResolveInputBuilder.builder()
                .id("x")
                .resolve(true)
                .build();
    }

    static GitLabDismissPolicyViolationsInput dismissPolicyViolationsInput() {
        return GitLabDismissPolicyViolationsInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .securityPolicyIds(List.of("x"))
                .dismissalTypes(List.of(GitLabDismissalType.POLICY_FALSE_POSITIVE))
                .comment("x")
                .build();
    }

    static GitLabDoraMetricsAggregationResponseDimensionsDateFilter
            doraMetricsAggregationResponseDimensionsDateFilter() {
        return GitLabDoraMetricsAggregationResponseDimensionsDateFilterBuilder.builder()
                .build();
    }

    static GitLabDoraMetricsAggregationResponseDimensionsGroupFilter
            doraMetricsAggregationResponseDimensionsGroupFilter() {
        return GitLabDoraMetricsAggregationResponseDimensionsGroupFilterBuilder.builder()
                .build();
    }

    static GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilter
            doraMetricsAggregationResponseLeadTimeForChangesQuantileFilter() {
        return GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilterBuilder.builder()
                .build();
    }

    static GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilter
            doraMetricsAggregationResponseTimeToRestoreServiceQuantileFilter() {
        return GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilterBuilder.builder()
                .build();
    }

    static GitLabDoraMetricsAggregationScopeAggregatedFilter doraMetricsAggregationScopeAggregatedFilter() {
        return GitLabDoraMetricsAggregationScopeAggregatedFilterBuilder.builder()
                .build();
    }

    static GitLabDoraMetricsFilter doraMetricsFilter() {
        return GitLabDoraMetricsFilterBuilder.builder().build();
    }

    static GitLabDoraProjectFilterInput doraProjectFilterInput() {
        return GitLabDoraProjectFilterInputBuilder.builder().build();
    }

    static GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilter
            duoCodeSuggestionsAggregationResponseDimensionsTimestampFilter() {
        return GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilterBuilder.builder()
                .build();
    }

    static GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilter
            duoCodeSuggestionsAggregationResponseSuggestionSizeSumFilter() {
        return GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilterBuilder.builder()
                .build();
    }

    static GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilter
            duoCodeSuggestionsAggregationScopeAggregatedFilter() {
        return GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilterBuilder.builder()
                .build();
    }

    static GitLabDuoContextExclusionSettingsInput duoContextExclusionSettingsInput() {
        return GitLabDuoContextExclusionSettingsInputBuilder.builder()
                .exclusionRules(List.of("x"))
                .build();
    }

    static GitLabDuoSettingsUpdateInput duoSettingsUpdateInput() {
        return GitLabDuoSettingsUpdateInputBuilder.builder().build();
    }

    static GitLabDuoToolCallsAggregationResponseDimensionsGroupFilter
            duoToolCallsAggregationResponseDimensionsGroupFilter() {
        return GitLabDuoToolCallsAggregationResponseDimensionsGroupFilterBuilder.builder()
                .build();
    }

    static GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilter
            duoToolCallsAggregationResponseDimensionsTimestampFilter() {
        return GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilterBuilder.builder()
                .build();
    }

    static GitLabDuoToolCallsAggregationScopeAggregatedFilter duoToolCallsAggregationScopeAggregatedFilter() {
        return GitLabDuoToolCallsAggregationScopeAggregatedFilterBuilder.builder()
                .build();
    }

    static GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilter
            duoUsageEventsAggregationResponseDimensionsGroupFilter() {
        return GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilterBuilder.builder()
                .build();
    }

    static GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilter
            duoUsageEventsAggregationResponseDimensionsTimestampFilter() {
        return GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilterBuilder.builder()
                .build();
    }

    static GitLabDuoUsageEventsAggregationResponseTotalCountFilter duoUsageEventsAggregationResponseTotalCountFilter() {
        return GitLabDuoUsageEventsAggregationResponseTotalCountFilterBuilder.builder()
                .build();
    }

    static GitLabDuoUsageEventsAggregationScopeAggregatedFilter duoUsageEventsAggregationScopeAggregatedFilter() {
        return GitLabDuoUsageEventsAggregationScopeAggregatedFilterBuilder.builder()
                .build();
    }

    static GitLabDuoUserFeedbackInput duoUserFeedbackInput() {
        return GitLabDuoUserFeedbackInputBuilder.builder().aiMessageId("x").build();
    }

    static GitLabDuoWorkflowEventMessagesFilter duoWorkflowEventMessagesFilter() {
        return GitLabDuoWorkflowEventMessagesFilterBuilder.builder().build();
    }

    static GitLabDuoWorkflowFirstCheckpointFilter duoWorkflowFirstCheckpointFilter() {
        return GitLabDuoWorkflowFirstCheckpointFilterBuilder.builder().build();
    }

    static GitLabDuoWorkflowInverseWorkflowLinksFilter duoWorkflowInverseWorkflowLinksFilter() {
        return GitLabDuoWorkflowInverseWorkflowLinksFilterBuilder.builder().build();
    }

    static GitLabDuoWorkflowLatestCheckpointFilter duoWorkflowLatestCheckpointFilter() {
        return GitLabDuoWorkflowLatestCheckpointFilterBuilder.builder().build();
    }

    static GitLabDuoWorkflowMergeRequestLinksFilter duoWorkflowMergeRequestLinksFilter() {
        return GitLabDuoWorkflowMergeRequestLinksFilterBuilder.builder().build();
    }

    static GitLabDuoWorkflowNoteLinksFilter duoWorkflowNoteLinksFilter() {
        return GitLabDuoWorkflowNoteLinksFilterBuilder.builder().build();
    }

    static GitLabDuoWorkflowPipelineLinksFilter duoWorkflowPipelineLinksFilter() {
        return GitLabDuoWorkflowPipelineLinksFilterBuilder.builder().build();
    }

    static GitLabDuoWorkflowSessionArtifactNegatedFilterInput duoWorkflowSessionArtifactNegatedFilterInput() {
        return GitLabDuoWorkflowSessionArtifactNegatedFilterInputBuilder.builder()
                .build();
    }

    static GitLabDuoWorkflowToolAccessPolicyFilter duoWorkflowToolAccessPolicyFilter() {
        return GitLabDuoWorkflowToolAccessPolicyFilterBuilder.builder().build();
    }

    static GitLabDuoWorkflowWorkItemLinksFilter duoWorkflowWorkItemLinksFilter() {
        return GitLabDuoWorkflowWorkItemLinksFilterBuilder.builder().build();
    }

    static GitLabDuoWorkflowWorkflowLinksFilter duoWorkflowWorkflowLinksFilter() {
        return GitLabDuoWorkflowWorkflowLinksFilterBuilder.builder().build();
    }

    static GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsQuantileFilter
            duoWorkflowsAggregationResponseClosedMrCountMetricsQuantileFilter() {
        return GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsQuantileFilterBuilder.builder()
                .build();
    }

    static GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilter
            duoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilter() {
        return GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilterBuilder.builder()
                .build();
    }

    static GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilter
            duoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilter() {
        return GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilterBuilder.builder()
                .build();
    }

    static GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilter
            duoWorkflowsAggregationResponseDimensionsCreatedAtFilter() {
        return GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilterBuilder.builder()
                .build();
    }

    static GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilter
            duoWorkflowsAggregationResponseDimensionsGroupFilter() {
        return GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilterBuilder.builder()
                .build();
    }

    static GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilter
            duoWorkflowsAggregationResponseDimensionsUserTierFilter() {
        return GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilterBuilder.builder()
                .build();
    }

    static GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilter
            duoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilter() {
        return GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilterBuilder.builder()
                .build();
    }

    static GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsQuantileFilter
            duoWorkflowsAggregationResponseOpenMrCountMetricsQuantileFilter() {
        return GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsQuantileFilterBuilder.builder()
                .build();
    }

    static GitLabDuoWorkflowsAggregationResponseTotalCountFilter duoWorkflowsAggregationResponseTotalCountFilter() {
        return GitLabDuoWorkflowsAggregationResponseTotalCountFilterBuilder.builder()
                .build();
    }

    static GitLabDuoWorkflowsAggregationScopeAggregatedFilter duoWorkflowsAggregationScopeAggregatedFilter() {
        return GitLabDuoWorkflowsAggregationScopeAggregatedFilterBuilder.builder()
                .build();
    }

    static GitLabEchoCreateInput echoCreateInput() {
        return GitLabEchoCreateInputBuilder.builder().build();
    }

    static GitLabEnableDevopsAdoptionNamespaceInput enableDevopsAdoptionNamespaceInput() {
        return GitLabEnableDevopsAdoptionNamespaceInputBuilder.builder()
                .namespaceId("x")
                .build();
    }

    static GitLabEnvironmentCreateInput environmentCreateInput() {
        return GitLabEnvironmentCreateInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .build();
    }

    static GitLabEnvironmentDeleteInput environmentDeleteInput() {
        return GitLabEnvironmentDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabEnvironmentDeploymentsFilter environmentDeploymentsFilter() {
        return GitLabEnvironmentDeploymentsFilterBuilder.builder().build();
    }

    static GitLabEnvironmentStopInput environmentStopInput() {
        return GitLabEnvironmentStopInputBuilder.builder().id("x").build();
    }

    static GitLabEnvironmentUpdateInput environmentUpdateInput() {
        return GitLabEnvironmentUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabEnvironmentsCanaryIngressUpdateInput environmentsCanaryIngressUpdateInput() {
        return GitLabEnvironmentsCanaryIngressUpdateInputBuilder.builder()
                .id("x")
                .weight(1)
                .build();
    }

    static GitLabEpicAddIssueInput epicAddIssueInput() {
        return GitLabEpicAddIssueInputBuilder.builder()
                .iid("x")
                .groupPath("x")
                .projectPath("x")
                .issueIid("x")
                .build();
    }

    static GitLabEpicAncestorsFilter epicAncestorsFilter() {
        return GitLabEpicAncestorsFilterBuilder.builder().build();
    }

    static GitLabEpicBoardCreateInput epicBoardCreateInput() {
        return GitLabEpicBoardCreateInputBuilder.builder().build();
    }

    static GitLabEpicBoardListCreateInput epicBoardListCreateInput() {
        return GitLabEpicBoardListCreateInputBuilder.builder().boardId("x").build();
    }

    static GitLabEpicBoardListDestroyInput epicBoardListDestroyInput() {
        return GitLabEpicBoardListDestroyInputBuilder.builder().listId("x").build();
    }

    static GitLabEpicBoardListsFilter epicBoardListsFilter() {
        return GitLabEpicBoardListsFilterBuilder.builder().build();
    }

    static GitLabEpicBoardUpdateInput epicBoardUpdateInput() {
        return GitLabEpicBoardUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabEpicChildrenFilter epicChildrenFilter() {
        return GitLabEpicChildrenFilterBuilder.builder().build();
    }

    static GitLabEpicCurrentUserTodosFilter epicCurrentUserTodosFilter() {
        return GitLabEpicCurrentUserTodosFilterBuilder.builder().build();
    }

    static GitLabEpicFilters epicFilters() {
        return GitLabEpicFiltersBuilder.builder().build();
    }

    static GitLabEpicIssueAlertManagementAlertsFilter epicIssueAlertManagementAlertsFilter() {
        return GitLabEpicIssueAlertManagementAlertsFilterBuilder.builder().build();
    }

    static GitLabEpicIssueCurrentUserTodosFilter epicIssueCurrentUserTodosFilter() {
        return GitLabEpicIssueCurrentUserTodosFilterBuilder.builder().build();
    }

    static GitLabEpicIssueLinkedWorkItemsFilter epicIssueLinkedWorkItemsFilter() {
        return GitLabEpicIssueLinkedWorkItemsFilterBuilder.builder().build();
    }

    static GitLabEpicIssueNotesFilter epicIssueNotesFilter() {
        return GitLabEpicIssueNotesFilterBuilder.builder().build();
    }

    static GitLabEpicIssueReferenceFilter epicIssueReferenceFilter() {
        return GitLabEpicIssueReferenceFilterBuilder.builder().build();
    }

    static GitLabEpicLinkedWorkItemsFilter epicLinkedWorkItemsFilter() {
        return GitLabEpicLinkedWorkItemsFilterBuilder.builder().build();
    }

    static GitLabEpicListEpicsFilter epicListEpicsFilter() {
        return GitLabEpicListEpicsFilterBuilder.builder().build();
    }

    static GitLabEpicMoveListInput epicMoveListInput() {
        return GitLabEpicMoveListInputBuilder.builder()
                .boardId("x")
                .epicId("x")
                .toListId("x")
                .build();
    }

    static GitLabEpicNotesFilter epicNotesFilter() {
        return GitLabEpicNotesFilterBuilder.builder().build();
    }

    static GitLabEpicReferenceFilter epicReferenceFilter() {
        return GitLabEpicReferenceFilterBuilder.builder().build();
    }

    static GitLabEpicSetSubscriptionInput epicSetSubscriptionInput() {
        return GitLabEpicSetSubscriptionInputBuilder.builder()
                .iid("x")
                .groupPath("x")
                .subscribedState(true)
                .build();
    }

    static GitLabEpicTreeNodeFieldsInputType epicTreeNodeFieldsInputType() {
        return GitLabEpicTreeNodeFieldsInputTypeBuilder.builder().id("x").build();
    }

    static GitLabEpicTreeReorderInput epicTreeReorderInput() {
        return GitLabEpicTreeReorderInputBuilder.builder()
                .baseEpicId("x")
                .moved(GitLabEpicTreeNodeFieldsInputTypeBuilder.builder()
                        .id("x")
                        .build())
                .build();
    }

    static GitLabEscalationPolicyCreateInput escalationPolicyCreateInput() {
        return GitLabEscalationPolicyCreateInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .rules(List.of(GitLabEscalationRuleInputBuilder.builder()
                        .elapsedTimeSeconds(1)
                        .status(GitLabEscalationRuleStatus.ACKNOWLEDGED)
                        .build()))
                .build();
    }

    static GitLabEscalationPolicyDestroyInput escalationPolicyDestroyInput() {
        return GitLabEscalationPolicyDestroyInputBuilder.builder().id("x").build();
    }

    static GitLabEscalationPolicyUpdateInput escalationPolicyUpdateInput() {
        return GitLabEscalationPolicyUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabEscalationRuleInput escalationRuleInput() {
        return GitLabEscalationRuleInputBuilder.builder()
                .elapsedTimeSeconds(1)
                .status(GitLabEscalationRuleStatus.ACKNOWLEDGED)
                .build();
    }

    static GitLabExportRequirementsInput exportRequirementsInput() {
        return GitLabExportRequirementsInputBuilder.builder().projectPath("x").build();
    }

    static GitLabExternalAuditEventDestinationCreateInput externalAuditEventDestinationCreateInput() {
        return GitLabExternalAuditEventDestinationCreateInputBuilder.builder()
                .destinationUrl("x")
                .groupPath("x")
                .build();
    }

    static GitLabExternalAuditEventDestinationDestroyInput externalAuditEventDestinationDestroyInput() {
        return GitLabExternalAuditEventDestinationDestroyInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabExternalAuditEventDestinationUpdateInput externalAuditEventDestinationUpdateInput() {
        return GitLabExternalAuditEventDestinationUpdateInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabFindingCustomRiskScoresSetInput findingCustomRiskScoresSetInput() {
        return GitLabFindingCustomRiskScoresSetInputBuilder.builder()
                .findingUuid("x")
                .build();
    }

    static GitLabFindingDueDatesSetInput findingDueDatesSetInput() {
        return GitLabFindingDueDatesSetInputBuilder.builder().findingUuid("x").build();
    }

    static GitLabGeoNodeAbuseReportUploadRegistriesFilter geoNodeAbuseReportUploadRegistriesFilter() {
        return GitLabGeoNodeAbuseReportUploadRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeAchievementUploadRegistriesFilter geoNodeAchievementUploadRegistriesFilter() {
        return GitLabGeoNodeAchievementUploadRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilter
            geoNodeAlertManagementMetricImageUploadRegistriesFilter() {
        return GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodeAppearanceUploadRegistriesFilter geoNodeAppearanceUploadRegistriesFilter() {
        return GitLabGeoNodeAppearanceUploadRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilter
            geoNodeBulkImportExportUploadUploadRegistriesFilter() {
        return GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodeCiSecureFileRegistriesFilter geoNodeCiSecureFileRegistriesFilter() {
        return GitLabGeoNodeCiSecureFileRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeContainerRepositoryRegistriesFilter geoNodeContainerRepositoryRegistriesFilter() {
        return GitLabGeoNodeContainerRepositoryRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeDependencyListExportPartUploadRegistriesFilter
            geoNodeDependencyListExportPartUploadRegistriesFilter() {
        return GitLabGeoNodeDependencyListExportPartUploadRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodeDependencyListExportUploadRegistriesFilter geoNodeDependencyListExportUploadRegistriesFilter() {
        return GitLabGeoNodeDependencyListExportUploadRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodeDependencyProxyBlobRegistriesFilter geoNodeDependencyProxyBlobRegistriesFilter() {
        return GitLabGeoNodeDependencyProxyBlobRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeDependencyProxyManifestRegistriesFilter geoNodeDependencyProxyManifestRegistriesFilter() {
        return GitLabGeoNodeDependencyProxyManifestRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodeDesignManagementActionUploadRegistriesFilter
            geoNodeDesignManagementActionUploadRegistriesFilter() {
        return GitLabGeoNodeDesignManagementActionUploadRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodeDesignManagementRepositoryRegistriesFilter geoNodeDesignManagementRepositoryRegistriesFilter() {
        return GitLabGeoNodeDesignManagementRepositoryRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilter geoNodeDuoWorkflowsSessionFileRegistriesFilter() {
        return GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodeGroupUploadRegistriesFilter geoNodeGroupUploadRegistriesFilter() {
        return GitLabGeoNodeGroupUploadRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeGroupWikiRepositoryRegistriesFilter geoNodeGroupWikiRepositoryRegistriesFilter() {
        return GitLabGeoNodeGroupWikiRepositoryRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeImportExportUploadUploadRegistriesFilter geoNodeImportExportUploadUploadRegistriesFilter() {
        return GitLabGeoNodeImportExportUploadUploadRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodeIssuableMetricImageUploadRegistriesFilter geoNodeIssuableMetricImageUploadRegistriesFilter() {
        return GitLabGeoNodeIssuableMetricImageUploadRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodeJobArtifactRegistriesFilter geoNodeJobArtifactRegistriesFilter() {
        return GitLabGeoNodeJobArtifactRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeLfsObjectRegistriesFilter geoNodeLfsObjectRegistriesFilter() {
        return GitLabGeoNodeLfsObjectRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeMergeRequestDiffRegistriesFilter geoNodeMergeRequestDiffRegistriesFilter() {
        return GitLabGeoNodeMergeRequestDiffRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeOrganizationDetailUploadRegistriesFilter geoNodeOrganizationDetailUploadRegistriesFilter() {
        return GitLabGeoNodeOrganizationDetailUploadRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodePackageFileRegistriesFilter geoNodePackageFileRegistriesFilter() {
        return GitLabGeoNodePackageFileRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilter
            geoNodePackagesDebianProjectComponentFileRegistriesFilter() {
        return GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilter geoNodePackagesHelmMetadataCacheRegistriesFilter() {
        return GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodePackagesNugetSymbolRegistriesFilter geoNodePackagesNugetSymbolRegistriesFilter() {
        return GitLabGeoNodePackagesNugetSymbolRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodePagesDeploymentRegistriesFilter geoNodePagesDeploymentRegistriesFilter() {
        return GitLabGeoNodePagesDeploymentRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodePersonalSnippetUploadRegistriesFilter geoNodePersonalSnippetUploadRegistriesFilter() {
        return GitLabGeoNodePersonalSnippetUploadRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodePipelineArtifactRegistriesFilter geoNodePipelineArtifactRegistriesFilter() {
        return GitLabGeoNodePipelineArtifactRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilter
            geoNodeProjectImportExportRelationExportUploadUploadRegistriesFilter() {
        return GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodeProjectRepositoryRegistriesFilter geoNodeProjectRepositoryRegistriesFilter() {
        return GitLabGeoNodeProjectRepositoryRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeProjectTopicUploadRegistriesFilter geoNodeProjectTopicUploadRegistriesFilter() {
        return GitLabGeoNodeProjectTopicUploadRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeProjectUploadRegistriesFilter geoNodeProjectUploadRegistriesFilter() {
        return GitLabGeoNodeProjectUploadRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeProjectWikiRepositoryRegistriesFilter geoNodeProjectWikiRepositoryRegistriesFilter() {
        return GitLabGeoNodeProjectWikiRepositoryRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodeSnippetRepositoryRegistriesFilter geoNodeSnippetRepositoryRegistriesFilter() {
        return GitLabGeoNodeSnippetRepositoryRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeTerraformStateVersionRegistriesFilter geoNodeTerraformStateVersionRegistriesFilter() {
        return GitLabGeoNodeTerraformStateVersionRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodeUploadRegistriesFilter geoNodeUploadRegistriesFilter() {
        return GitLabGeoNodeUploadRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilter
            geoNodeUserPermissionExportUploadUploadRegistriesFilter() {
        return GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodeUserUploadRegistriesFilter geoNodeUserUploadRegistriesFilter() {
        return GitLabGeoNodeUserUploadRegistriesFilterBuilder.builder().build();
    }

    static GitLabGeoNodeVulnerabilityArchiveExportUploadRegistriesFilter
            geoNodeVulnerabilityArchiveExportUploadRegistriesFilter() {
        return GitLabGeoNodeVulnerabilityArchiveExportUploadRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodeVulnerabilityExportPartUploadRegistriesFilter
            geoNodeVulnerabilityExportPartUploadRegistriesFilter() {
        return GitLabGeoNodeVulnerabilityExportPartUploadRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodeVulnerabilityExportUploadRegistriesFilter geoNodeVulnerabilityExportUploadRegistriesFilter() {
        return GitLabGeoNodeVulnerabilityExportUploadRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoNodeVulnerabilityRemediationUploadRegistriesFilter
            geoNodeVulnerabilityRemediationUploadRegistriesFilter() {
        return GitLabGeoNodeVulnerabilityRemediationUploadRegistriesFilterBuilder.builder()
                .build();
    }

    static GitLabGeoRegistriesBulkUpdateInput geoRegistriesBulkUpdateInput() {
        return GitLabGeoRegistriesBulkUpdateInputBuilder.builder()
                .registryClass(GitLabGeoRegistryClass.ABUSE_REPORT_UPLOAD_REGISTRY)
                .action(GitLabGeoRegistriesBulkAction.REVERIFY_ALL)
                .build();
    }

    static GitLabGeoRegistriesUpdateInput geoRegistriesUpdateInput() {
        return GitLabGeoRegistriesUpdateInputBuilder.builder()
                .registryId("x")
                .action(GitLabGeoRegistryAction.REVERIFY)
                .build();
    }

    static GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilter
            googleCloudArtifactRegistryRepositoryArtifactsFilter() {
        return GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilterBuilder.builder()
                .build();
    }

    static GitLabGoogleCloudLoggingConfigurationCreateInput googleCloudLoggingConfigurationCreateInput() {
        return GitLabGoogleCloudLoggingConfigurationCreateInputBuilder.builder()
                .groupPath("x")
                .googleProjectIdName("x")
                .clientEmail("x")
                .privateKey("x")
                .build();
    }

    static GitLabGoogleCloudLoggingConfigurationDestroyInput googleCloudLoggingConfigurationDestroyInput() {
        return GitLabGoogleCloudLoggingConfigurationDestroyInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabGoogleCloudLoggingConfigurationUpdateInput googleCloudLoggingConfigurationUpdateInput() {
        return GitLabGoogleCloudLoggingConfigurationUpdateInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabGoogleCloudNodePool googleCloudNodePool() {
        return GitLabGoogleCloudNodePoolBuilder.builder()
                .imageType("x")
                .machineType("x")
                .name("x")
                .nodeCount(1)
                .build();
    }

    static GitLabGoogleCloudNodePoolLabel googleCloudNodePoolLabel() {
        return GitLabGoogleCloudNodePoolLabelBuilder.builder()
                .key("x")
                .value("x")
                .build();
    }

    static GitLabGovernPolicyCreateInput governPolicyCreateInput() {
        return GitLabGovernPolicyCreateInputBuilder.builder()
                .name("x")
                .triggerType("x")
                .rules(List.of(GitLabJson.of("text")))
                .build();
    }

    static GitLabGovernPolicyDeleteInput governPolicyDeleteInput() {
        return GitLabGovernPolicyDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabGovernPolicyUpdateInput governPolicyUpdateInput() {
        return GitLabGovernPolicyUpdateInputBuilder.builder().policyId("x").build();
    }

    static GitLabGranularScopeInput granularScopeInput() {
        return GitLabGranularScopeInputBuilder.builder()
                .permissions(List.of("x"))
                .access(GitLabAccessTokenGranularScopeAccess.PERSONAL_PROJECTS)
                .build();
    }

    static GitLabGroupAchievementsFilter groupAchievementsFilter() {
        return GitLabGroupAchievementsFilterBuilder.builder().build();
    }

    static GitLabGroupAddOnEligibleUsersFilter groupAddOnEligibleUsersFilter() {
        return GitLabGroupAddOnEligibleUsersFilterBuilder.builder().build();
    }

    static GitLabGroupAiAgentIdentitiesFilter groupAiAgentIdentitiesFilter() {
        return GitLabGroupAiAgentIdentitiesFilterBuilder.builder().build();
    }

    static GitLabGroupAiCatalogItemsFilter groupAiCatalogItemsFilter() {
        return GitLabGroupAiCatalogItemsFilterBuilder.builder().build();
    }

    static GitLabGroupAiDomainSettingsFilter groupAiDomainSettingsFilter() {
        return GitLabGroupAiDomainSettingsFilterBuilder.builder().build();
    }

    static GitLabGroupAiGovernanceMetricsFilter groupAiGovernanceMetricsFilter() {
        return GitLabGroupAiGovernanceMetricsFilterBuilder.builder().build();
    }

    static GitLabGroupAiGovernanceSessionsFilter groupAiGovernanceSessionsFilter() {
        return GitLabGroupAiGovernanceSessionsFilterBuilder.builder().build();
    }

    static GitLabGroupAiGovernanceToolCallsFilter groupAiGovernanceToolCallsFilter() {
        return GitLabGroupAiGovernanceToolCallsFilterBuilder.builder().build();
    }

    static GitLabGroupAiMetricsFilter groupAiMetricsFilter() {
        return GitLabGroupAiMetricsFilterBuilder.builder().build();
    }

    static GitLabGroupAiUserMetricsFilter groupAiUserMetricsFilter() {
        return GitLabGroupAiUserMetricsFilterBuilder.builder().build();
    }

    static GitLabGroupApprovalPoliciesFilter groupApprovalPoliciesFilter() {
        return GitLabGroupApprovalPoliciesFilterBuilder.builder().build();
    }

    static GitLabGroupAuditEventStreamingDestinationsCreateInput groupAuditEventStreamingDestinationsCreateInput() {
        return GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder.builder()
                .config(GitLabJson.of("text"))
                .category("x")
                .groupPath("x")
                .build();
    }

    static GitLabGroupAuditEventStreamingDestinationsDeleteInput groupAuditEventStreamingDestinationsDeleteInput() {
        return GitLabGroupAuditEventStreamingDestinationsDeleteInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabGroupAuditEventStreamingDestinationsUpdateInput groupAuditEventStreamingDestinationsUpdateInput() {
        return GitLabGroupAuditEventStreamingDestinationsUpdateInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabGroupAutocompleteUsersFilter groupAutocompleteUsersFilter() {
        return GitLabGroupAutocompleteUsersFilterBuilder.builder().build();
    }

    static GitLabGroupAvailableSecurityScanProfilesFilter groupAvailableSecurityScanProfilesFilter() {
        return GitLabGroupAvailableSecurityScanProfilesFilterBuilder.builder().build();
    }

    static GitLabGroupBillableMembersCountFilter groupBillableMembersCountFilter() {
        return GitLabGroupBillableMembersCountFilterBuilder.builder().build();
    }

    static GitLabGroupBoardsFilter groupBoardsFilter() {
        return GitLabGroupBoardsFilterBuilder.builder().build();
    }

    static GitLabGroupCiQueueingHistoryFilter groupCiQueueingHistoryFilter() {
        return GitLabGroupCiQueueingHistoryFilterBuilder.builder().build();
    }

    static GitLabGroupCiVariablesFilter groupCiVariablesFilter() {
        return GitLabGroupCiVariablesFilterBuilder.builder().build();
    }

    static GitLabGroupClusterAgentsFilter groupClusterAgentsFilter() {
        return GitLabGroupClusterAgentsFilterBuilder.builder().build();
    }

    static GitLabGroupComplianceFrameworksFilter groupComplianceFrameworksFilter() {
        return GitLabGroupComplianceFrameworksFilterBuilder.builder().build();
    }

    static GitLabGroupComponentsFilter groupComponentsFilter() {
        return GitLabGroupComponentsFilterBuilder.builder().build();
    }

    static GitLabGroupContactStateCountsFilter groupContactStateCountsFilter() {
        return GitLabGroupContactStateCountsFilterBuilder.builder().build();
    }

    static GitLabGroupContactsFilter groupContactsFilter() {
        return GitLabGroupContactsFilterBuilder.builder().build();
    }

    static GitLabGroupContainerRepositoriesFilter groupContainerRepositoriesFilter() {
        return GitLabGroupContainerRepositoriesFilterBuilder.builder().build();
    }

    static GitLabGroupCustomEmojiFilter groupCustomEmojiFilter() {
        return GitLabGroupCustomEmojiFilterBuilder.builder().build();
    }

    static GitLabGroupCustomFieldsFilter groupCustomFieldsFilter() {
        return GitLabGroupCustomFieldsFilterBuilder.builder().build();
    }

    static GitLabGroupCustomizableDashboardVisualizationsFilter groupCustomizableDashboardVisualizationsFilter() {
        return GitLabGroupCustomizableDashboardVisualizationsFilterBuilder.builder()
                .build();
    }

    static GitLabGroupCustomizableDashboardsFilter groupCustomizableDashboardsFilter() {
        return GitLabGroupCustomizableDashboardsFilterBuilder.builder().build();
    }

    static GitLabGroupDataTransferFilter groupDataTransferFilter() {
        return GitLabGroupDataTransferFilterBuilder.builder().build();
    }

    static GitLabGroupDependenciesFilter groupDependenciesFilter() {
        return GitLabGroupDependenciesFilterBuilder.builder().build();
    }

    static GitLabGroupDependencyAggregationsFilter groupDependencyAggregationsFilter() {
        return GitLabGroupDependencyAggregationsFilterBuilder.builder().build();
    }

    static GitLabGroupDependencyFirewallActivitySummaryFilter groupDependencyFirewallActivitySummaryFilter() {
        return GitLabGroupDependencyFirewallActivitySummaryFilterBuilder.builder()
                .build();
    }

    static GitLabGroupDependencyFirewallRuleActivityFilter groupDependencyFirewallRuleActivityFilter() {
        return GitLabGroupDependencyFirewallRuleActivityFilterBuilder.builder().build();
    }

    static GitLabGroupDependencyLocationsFilter groupDependencyLocationsFilter() {
        return GitLabGroupDependencyLocationsFilterBuilder.builder().build();
    }

    static GitLabGroupDescendantGroupsFilter groupDescendantGroupsFilter() {
        return GitLabGroupDescendantGroupsFilterBuilder.builder().build();
    }

    static GitLabGroupDoraMetricsFilter groupDoraMetricsFilter() {
        return GitLabGroupDoraMetricsFilterBuilder.builder().build();
    }

    static GitLabGroupDoraPerformanceScoreCountsFilter groupDoraPerformanceScoreCountsFilter() {
        return GitLabGroupDoraPerformanceScoreCountsFilterBuilder.builder().build();
    }

    static GitLabGroupDoraProjectsFilter groupDoraProjectsFilter() {
        return GitLabGroupDoraProjectsFilterBuilder.builder().build();
    }

    static GitLabGroupDuoWorkflowSessionArtifactsFilter groupDuoWorkflowSessionArtifactsFilter() {
        return GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder.builder().build();
    }

    static GitLabGroupDuoWorkflowWorkflowsFilter groupDuoWorkflowWorkflowsFilter() {
        return GitLabGroupDuoWorkflowWorkflowsFilterBuilder.builder().build();
    }

    static GitLabGroupEnvironmentScopesFilter groupEnvironmentScopesFilter() {
        return GitLabGroupEnvironmentScopesFilterBuilder.builder().build();
    }

    static GitLabGroupEpicFilter groupEpicFilter() {
        return GitLabGroupEpicFilterBuilder.builder().build();
    }

    static GitLabGroupEpicsFilter groupEpicsFilter() {
        return GitLabGroupEpicsFilterBuilder.builder().build();
    }

    static GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilter
            groupGitlabSubscriptionsPreviewBillableUserChangeFilter() {
        return GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder.builder()
                .build();
    }

    static GitLabGroupGroupMembersCountFilter groupGroupMembersCountFilter() {
        return GitLabGroupGroupMembersCountFilterBuilder.builder().build();
    }

    static GitLabGroupGroupMembersFilter groupGroupMembersFilter() {
        return GitLabGroupGroupMembersFilterBuilder.builder().build();
    }

    static GitLabGroupHookWebhookEventFilter groupHookWebhookEventFilter() {
        return GitLabGroupHookWebhookEventFilterBuilder.builder().build();
    }

    static GitLabGroupHookWebhookEventsFilter groupHookWebhookEventsFilter() {
        return GitLabGroupHookWebhookEventsFilterBuilder.builder().build();
    }

    static GitLabGroupImportSourceUsersFilter groupImportSourceUsersFilter() {
        return GitLabGroupImportSourceUsersFilterBuilder.builder().build();
    }

    static GitLabGroupIssuesFilter groupIssuesFilter() {
        return GitLabGroupIssuesFilterBuilder.builder().build();
    }

    static GitLabGroupIterationCadencesFilter groupIterationCadencesFilter() {
        return GitLabGroupIterationCadencesFilterBuilder.builder().build();
    }

    static GitLabGroupIterationsFilter groupIterationsFilter() {
        return GitLabGroupIterationsFilterBuilder.builder().build();
    }

    static GitLabGroupLabelsFilter groupLabelsFilter() {
        return GitLabGroupLabelsFilterBuilder.builder().build();
    }

    static GitLabGroupMemberBulkUpdateInput groupMemberBulkUpdateInput() {
        return GitLabGroupMemberBulkUpdateInputBuilder.builder()
                .userIds(List.of("x"))
                .accessLevel(GitLabMemberAccessLevel.GUEST)
                .groupId("x")
                .build();
    }

    static GitLabGroupMemberRolesFilter groupMemberRolesFilter() {
        return GitLabGroupMemberRolesFilterBuilder.builder().build();
    }

    static GitLabGroupMembersExportInput groupMembersExportInput() {
        return GitLabGroupMembersExportInputBuilder.builder().groupId("x").build();
    }

    static GitLabGroupMergeRequestsFilter groupMergeRequestsFilter() {
        return GitLabGroupMergeRequestsFilterBuilder.builder().build();
    }

    static GitLabGroupMilestonesFilter groupMilestonesFilter() {
        return GitLabGroupMilestonesFilterBuilder.builder().build();
    }

    static GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilter
            groupNamespaceMarkdownPathsAutocompleteSourcesPathFilter() {
        return GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder.builder()
                .build();
    }

    static GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilter
            groupNamespaceMarkdownPathsMarkdownPreviewPathFilter() {
        return GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder.builder()
                .build();
    }

    static GitLabGroupOrganizationStateCountsFilter groupOrganizationStateCountsFilter() {
        return GitLabGroupOrganizationStateCountsFilterBuilder.builder().build();
    }

    static GitLabGroupOrganizationsFilter groupOrganizationsFilter() {
        return GitLabGroupOrganizationsFilterBuilder.builder().build();
    }

    static GitLabGroupPackagesFilter groupPackagesFilter() {
        return GitLabGroupPackagesFilterBuilder.builder().build();
    }

    static GitLabGroupPagesDeploymentsFilter groupPagesDeploymentsFilter() {
        return GitLabGroupPagesDeploymentsFilterBuilder.builder().build();
    }

    static GitLabGroupPipelineAnalyticsFilter groupPipelineAnalyticsFilter() {
        return GitLabGroupPipelineAnalyticsFilterBuilder.builder().build();
    }

    static GitLabGroupPipelineExecutionPoliciesFilter groupPipelineExecutionPoliciesFilter() {
        return GitLabGroupPipelineExecutionPoliciesFilterBuilder.builder().build();
    }

    static GitLabGroupPipelineExecutionSchedulePoliciesFilter groupPipelineExecutionSchedulePoliciesFilter() {
        return GitLabGroupPipelineExecutionSchedulePoliciesFilterBuilder.builder()
                .build();
    }

    static GitLabGroupProjectComplianceRequirementsStatusFilter groupProjectComplianceRequirementsStatusFilter() {
        return GitLabGroupProjectComplianceRequirementsStatusFilterBuilder.builder()
                .build();
    }

    static GitLabGroupProjectComplianceStandardsAdherenceFilter groupProjectComplianceStandardsAdherenceFilter() {
        return GitLabGroupProjectComplianceStandardsAdherenceFilterBuilder.builder()
                .build();
    }

    static GitLabGroupProjectComplianceViolationsFilter groupProjectComplianceViolationsFilter() {
        return GitLabGroupProjectComplianceViolationsFilterBuilder.builder().build();
    }

    static GitLabGroupProjectRequirementComplianceStatusInput groupProjectRequirementComplianceStatusInput() {
        return GitLabGroupProjectRequirementComplianceStatusInputBuilder.builder()
                .build();
    }

    static GitLabGroupProjectsFilter groupProjectsFilter() {
        return GitLabGroupProjectsFilterBuilder.builder().build();
    }

    static GitLabGroupReleasesFilter groupReleasesFilter() {
        return GitLabGroupReleasesFilterBuilder.builder().build();
    }

    static GitLabGroupRunnersFilter groupRunnersFilter() {
        return GitLabGroupRunnersFilterBuilder.builder().build();
    }

    static GitLabGroupSavedRepliesFilter groupSavedRepliesFilter() {
        return GitLabGroupSavedRepliesFilterBuilder.builder().build();
    }

    static GitLabGroupSavedReplyCreateInput groupSavedReplyCreateInput() {
        return GitLabGroupSavedReplyCreateInputBuilder.builder()
                .name("x")
                .content("x")
                .groupId("x")
                .build();
    }

    static GitLabGroupSavedReplyDestroyInput groupSavedReplyDestroyInput() {
        return GitLabGroupSavedReplyDestroyInputBuilder.builder().id("x").build();
    }

    static GitLabGroupSavedReplyUpdateInput groupSavedReplyUpdateInput() {
        return GitLabGroupSavedReplyUpdateInputBuilder.builder()
                .name("x")
                .content("x")
                .id("x")
                .build();
    }

    static GitLabGroupSavedViewsFilter groupSavedViewsFilter() {
        return GitLabGroupSavedViewsFilterBuilder.builder().build();
    }

    static GitLabGroupScanExecutionPoliciesFilter groupScanExecutionPoliciesFilter() {
        return GitLabGroupScanExecutionPoliciesFilterBuilder.builder().build();
    }

    static GitLabGroupScanResultPoliciesFilter groupScanResultPoliciesFilter() {
        return GitLabGroupScanResultPoliciesFilterBuilder.builder().build();
    }

    static GitLabGroupSecretCreateInput groupSecretCreateInput() {
        return GitLabGroupSecretCreateInputBuilder.builder()
                .groupPath("x")
                .name("x")
                .secret("x")
                .environment("x")
                .isProtected(true)
                .build();
    }

    static GitLabGroupSecretDeleteInput groupSecretDeleteInput() {
        return GitLabGroupSecretDeleteInputBuilder.builder()
                .groupPath("x")
                .name("x")
                .build();
    }

    static GitLabGroupSecretUpdateInput groupSecretUpdateInput() {
        return GitLabGroupSecretUpdateInputBuilder.builder()
                .groupPath("x")
                .name("x")
                .metadataCas(1)
                .build();
    }

    static GitLabGroupSecretsManagerDeprovisionInput groupSecretsManagerDeprovisionInput() {
        return GitLabGroupSecretsManagerDeprovisionInputBuilder.builder()
                .groupPath("x")
                .build();
    }

    static GitLabGroupSecretsManagerInitializeInput groupSecretsManagerInitializeInput() {
        return GitLabGroupSecretsManagerInitializeInputBuilder.builder()
                .groupPath("x")
                .build();
    }

    static GitLabGroupSecretsPermissionDeleteInput groupSecretsPermissionDeleteInput() {
        return GitLabGroupSecretsPermissionDeleteInputBuilder.builder()
                .groupPath("x")
                .principal(GitLabPrincipalInputBuilder.builder()
                        .id(1)
                        .type(GitLabPrincipalType.USER)
                        .build())
                .build();
    }

    static GitLabGroupSecretsPermissionUpdateInput groupSecretsPermissionUpdateInput() {
        return GitLabGroupSecretsPermissionUpdateInputBuilder.builder()
                .groupPath("x")
                .principal(GitLabPrincipalInputBuilder.builder()
                        .id(1)
                        .type(GitLabPrincipalType.USER)
                        .build())
                .actions(List.of(GitLabSecretsManagementAction.READ))
                .build();
    }

    static GitLabGroupSecurityMetricsFilter groupSecurityMetricsFilter() {
        return GitLabGroupSecurityMetricsFilterBuilder.builder().build();
    }

    static GitLabGroupSecurityPoliciesFilter groupSecurityPoliciesFilter() {
        return GitLabGroupSecurityPoliciesFilterBuilder.builder().build();
    }

    static GitLabGroupSecurityPolicyProjectSuggestionsFilter groupSecurityPolicyProjectSuggestionsFilter() {
        return GitLabGroupSecurityPolicyProjectSuggestionsFilterBuilder.builder()
                .build();
    }

    static GitLabGroupSharedGroupsFilter groupSharedGroupsFilter() {
        return GitLabGroupSharedGroupsFilterBuilder.builder().build();
    }

    static GitLabGroupSharedProjectsFilter groupSharedProjectsFilter() {
        return GitLabGroupSharedProjectsFilterBuilder.builder().build();
    }

    static GitLabGroupStandardRoleFilter groupStandardRoleFilter() {
        return GitLabGroupStandardRoleFilterBuilder.builder().build();
    }

    static GitLabGroupStandardRolesFilter groupStandardRolesFilter() {
        return GitLabGroupStandardRolesFilterBuilder.builder().build();
    }

    static GitLabGroupStatusesFilter groupStatusesFilter() {
        return GitLabGroupStatusesFilterBuilder.builder().build();
    }

    static GitLabGroupTimelogsFilter groupTimelogsFilter() {
        return GitLabGroupTimelogsFilterBuilder.builder().build();
    }

    static GitLabGroupTransferInput groupTransferInput() {
        return GitLabGroupTransferInputBuilder.builder().id("x").build();
    }

    static GitLabGroupTriageAndRemediationCoverageCountersFilter groupTriageAndRemediationCoverageCountersFilter() {
        return GitLabGroupTriageAndRemediationCoverageCountersFilterBuilder.builder()
                .build();
    }

    static GitLabGroupTriageAndRemediationCreditEstimateFilter groupTriageAndRemediationCreditEstimateFilter() {
        return GitLabGroupTriageAndRemediationCreditEstimateFilterBuilder.builder()
                .build();
    }

    static GitLabGroupUpdateInput groupUpdateInput() {
        return GitLabGroupUpdateInputBuilder.builder().fullPath("x").build();
    }

    static GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilter
            groupValueStreamAnalyticsFlowMetricsCycleTimeFilter() {
        return GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder.builder()
                .build();
    }

    static GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilter
            groupValueStreamAnalyticsFlowMetricsDeploymentCountFilter() {
        return GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilterBuilder.builder()
                .build();
    }

    static GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilter
            groupValueStreamAnalyticsFlowMetricsIssueCountFilter() {
        return GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder.builder()
                .build();
    }

    static GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter
            groupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter() {
        return GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder.builder()
                .build();
    }

    static GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilter
            groupValueStreamAnalyticsFlowMetricsLeadTimeFilter() {
        return GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder.builder()
                .build();
    }

    static GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilter
            groupValueStreamAnalyticsFlowMetricsTimeToMergeFilter() {
        return GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder.builder()
                .build();
    }

    static GitLabGroupValueStreamsFilter groupValueStreamsFilter() {
        return GitLabGroupValueStreamsFilterBuilder.builder().build();
    }

    static GitLabGroupVirtualRegistriesContainerUpstreamsFilter groupVirtualRegistriesContainerUpstreamsFilter() {
        return GitLabGroupVirtualRegistriesContainerUpstreamsFilterBuilder.builder()
                .build();
    }

    static GitLabGroupVirtualRegistriesPackagesMavenUpstreamsFilter
            groupVirtualRegistriesPackagesMavenUpstreamsFilter() {
        return GitLabGroupVirtualRegistriesPackagesMavenUpstreamsFilterBuilder.builder()
                .build();
    }

    static GitLabGroupVulnerabilitiesFilter groupVulnerabilitiesFilter() {
        return GitLabGroupVulnerabilitiesFilterBuilder.builder().build();
    }

    static GitLabGroupVulnerabilityGradesFilter groupVulnerabilityGradesFilter() {
        return GitLabGroupVulnerabilityGradesFilterBuilder.builder().build();
    }

    static GitLabGroupVulnerabilityManagementPoliciesFilter groupVulnerabilityManagementPoliciesFilter() {
        return GitLabGroupVulnerabilityManagementPoliciesFilterBuilder.builder().build();
    }

    static GitLabGroupVulnerabilitySeveritiesCountFilter groupVulnerabilitySeveritiesCountFilter() {
        return GitLabGroupVulnerabilitySeveritiesCountFilterBuilder.builder().build();
    }

    static GitLabGroupWikiPagesFilter groupWikiPagesFilter() {
        return GitLabGroupWikiPagesFilterBuilder.builder().build();
    }

    static GitLabGroupWorkItemDescriptionTemplatesFilter groupWorkItemDescriptionTemplatesFilter() {
        return GitLabGroupWorkItemDescriptionTemplatesFilterBuilder.builder().build();
    }

    static GitLabGroupWorkItemStateCountsFilter groupWorkItemStateCountsFilter() {
        return GitLabGroupWorkItemStateCountsFilterBuilder.builder().build();
    }

    static GitLabGroupWorkItemTypesFilter groupWorkItemTypesFilter() {
        return GitLabGroupWorkItemTypesFilterBuilder.builder().build();
    }

    static GitLabGroupWorkItemsFilter groupWorkItemsFilter() {
        return GitLabGroupWorkItemsFilterBuilder.builder().build();
    }

    static GitLabGroupWorkItemsWidgetsFilter groupWorkItemsWidgetsFilter() {
        return GitLabGroupWorkItemsWidgetsFilterBuilder.builder().build();
    }

    static GitLabGroupWorkforceSyncDefectsFilter groupWorkforceSyncDefectsFilter() {
        return GitLabGroupWorkforceSyncDefectsFilterBuilder.builder().build();
    }

    static GitLabHierarchyFilterInput hierarchyFilterInput() {
        return GitLabHierarchyFilterInputBuilder.builder().build();
    }

    static GitLabHttpIntegrationCreateInput httpIntegrationCreateInput() {
        return GitLabHttpIntegrationCreateInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .active(true)
                .build();
    }

    static GitLabHttpIntegrationDestroyInput httpIntegrationDestroyInput() {
        return GitLabHttpIntegrationDestroyInputBuilder.builder().id("x").build();
    }

    static GitLabHttpIntegrationResetTokenInput httpIntegrationResetTokenInput() {
        return GitLabHttpIntegrationResetTokenInputBuilder.builder().id("x").build();
    }

    static GitLabHttpIntegrationUpdateInput httpIntegrationUpdateInput() {
        return GitLabHttpIntegrationUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabImportSourceUserCancelReassignmentInput importSourceUserCancelReassignmentInput() {
        return GitLabImportSourceUserCancelReassignmentInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabImportSourceUserKeepAllAsPlaceholderInput importSourceUserKeepAllAsPlaceholderInput() {
        return GitLabImportSourceUserKeepAllAsPlaceholderInputBuilder.builder()
                .namespaceId("x")
                .build();
    }

    static GitLabImportSourceUserKeepAsPlaceholderInput importSourceUserKeepAsPlaceholderInput() {
        return GitLabImportSourceUserKeepAsPlaceholderInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabImportSourceUserReassignInput importSourceUserReassignInput() {
        return GitLabImportSourceUserReassignInputBuilder.builder()
                .id("x")
                .assigneeUserId("x")
                .build();
    }

    static GitLabImportSourceUserResendNotificationInput importSourceUserResendNotificationInput() {
        return GitLabImportSourceUserResendNotificationInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabImportSourceUserRetryFailedReassignmentInput importSourceUserRetryFailedReassignmentInput() {
        return GitLabImportSourceUserRetryFailedReassignmentInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabImportSourceUserRevokeInput importSourceUserRevokeInput() {
        return GitLabImportSourceUserRevokeInputBuilder.builder().id("x").build();
    }

    static GitLabImportSourceUserUndoKeepAsPlaceholderInput importSourceUserUndoKeepAsPlaceholderInput() {
        return GitLabImportSourceUserUndoKeepAsPlaceholderInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabInstanceAuditEventStreamingDestinationsCreateInput
            instanceAuditEventStreamingDestinationsCreateInput() {
        return GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder.builder()
                .config(GitLabJson.of("text"))
                .category("x")
                .build();
    }

    static GitLabInstanceAuditEventStreamingDestinationsDeleteInput
            instanceAuditEventStreamingDestinationsDeleteInput() {
        return GitLabInstanceAuditEventStreamingDestinationsDeleteInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabInstanceAuditEventStreamingDestinationsUpdateInput
            instanceAuditEventStreamingDestinationsUpdateInput() {
        return GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabInstanceExternalAuditEventDestinationCreateInput instanceExternalAuditEventDestinationCreateInput() {
        return GitLabInstanceExternalAuditEventDestinationCreateInputBuilder.builder()
                .destinationUrl("x")
                .build();
    }

    static GitLabInstanceExternalAuditEventDestinationDestroyInput instanceExternalAuditEventDestinationDestroyInput() {
        return GitLabInstanceExternalAuditEventDestinationDestroyInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabInstanceExternalAuditEventDestinationUpdateInput instanceExternalAuditEventDestinationUpdateInput() {
        return GitLabInstanceExternalAuditEventDestinationUpdateInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabInstanceGoogleCloudLoggingConfigurationCreateInput
            instanceGoogleCloudLoggingConfigurationCreateInput() {
        return GitLabInstanceGoogleCloudLoggingConfigurationCreateInputBuilder.builder()
                .googleProjectIdName("x")
                .clientEmail("x")
                .privateKey("x")
                .build();
    }

    static GitLabInstanceGoogleCloudLoggingConfigurationDestroyInput
            instanceGoogleCloudLoggingConfigurationDestroyInput() {
        return GitLabInstanceGoogleCloudLoggingConfigurationDestroyInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabInstanceGoogleCloudLoggingConfigurationUpdateInput
            instanceGoogleCloudLoggingConfigurationUpdateInput() {
        return GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabInstanceSecretsManagerEnrollInput instanceSecretsManagerEnrollInput() {
        return GitLabInstanceSecretsManagerEnrollInputBuilder.builder().build();
    }

    static GitLabInstanceSecretsManagerUnenrollInput instanceSecretsManagerUnenrollInput() {
        return GitLabInstanceSecretsManagerUnenrollInputBuilder.builder().build();
    }

    static GitLabInstanceSecurityDashboardClusterAgentsFilter instanceSecurityDashboardClusterAgentsFilter() {
        return GitLabInstanceSecurityDashboardClusterAgentsFilterBuilder.builder()
                .build();
    }

    static GitLabInstanceSecurityDashboardProjectsFilter instanceSecurityDashboardProjectsFilter() {
        return GitLabInstanceSecurityDashboardProjectsFilterBuilder.builder().build();
    }

    static GitLabInstanceSecurityDashboardVulnerabilityGradesFilter
            instanceSecurityDashboardVulnerabilityGradesFilter() {
        return GitLabInstanceSecurityDashboardVulnerabilityGradesFilterBuilder.builder()
                .build();
    }

    static GitLabInstanceSecurityDashboardVulnerabilitySeveritiesCountFilter
            instanceSecurityDashboardVulnerabilitySeveritiesCountFilter() {
        return GitLabInstanceSecurityDashboardVulnerabilitySeveritiesCountFilterBuilder.builder()
                .build();
    }

    static GitLabIntegrationExclusionCreateInput integrationExclusionCreateInput() {
        return GitLabIntegrationExclusionCreateInputBuilder.builder()
                .integrationName(GitLabIntegrationType.BEYOND_IDENTITY)
                .build();
    }

    static GitLabIntegrationExclusionDeleteInput integrationExclusionDeleteInput() {
        return GitLabIntegrationExclusionDeleteInputBuilder.builder()
                .integrationName(GitLabIntegrationType.BEYOND_IDENTITY)
                .build();
    }

    static GitLabIssuableResourceLinkCreateInput issuableResourceLinkCreateInput() {
        return GitLabIssuableResourceLinkCreateInputBuilder.builder()
                .id("x")
                .link("x")
                .build();
    }

    static GitLabIssuableResourceLinkDestroyInput issuableResourceLinkDestroyInput() {
        return GitLabIssuableResourceLinkDestroyInputBuilder.builder().id("x").build();
    }

    static GitLabIssueAlertManagementAlertsFilter issueAlertManagementAlertsFilter() {
        return GitLabIssueAlertManagementAlertsFilterBuilder.builder().build();
    }

    static GitLabIssueCurrentUserTodosFilter issueCurrentUserTodosFilter() {
        return GitLabIssueCurrentUserTodosFilterBuilder.builder().build();
    }

    static GitLabIssueLinkAlertsInput issueLinkAlertsInput() {
        return GitLabIssueLinkAlertsInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .alertReferences(List.of("x"))
                .build();
    }

    static GitLabIssueLinkedWorkItemsFilter issueLinkedWorkItemsFilter() {
        return GitLabIssueLinkedWorkItemsFilterBuilder.builder().build();
    }

    static GitLabIssueMoveInput issueMoveInput() {
        return GitLabIssueMoveInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .targetProjectPath("x")
                .build();
    }

    static GitLabIssueMoveListInput issueMoveListInput() {
        return GitLabIssueMoveListInputBuilder.builder()
                .boardId("x")
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabIssueNotesFilter issueNotesFilter() {
        return GitLabIssueNotesFilterBuilder.builder().build();
    }

    static GitLabIssueReferenceFilter issueReferenceFilter() {
        return GitLabIssueReferenceFilterBuilder.builder().build();
    }

    static GitLabIssueSetAssigneesInput issueSetAssigneesInput() {
        return GitLabIssueSetAssigneesInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .assigneeUsernames(List.of("x"))
                .build();
    }

    static GitLabIssueSetConfidentialInput issueSetConfidentialInput() {
        return GitLabIssueSetConfidentialInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .confidential(true)
                .build();
    }

    static GitLabIssueSetCrmContactsInput issueSetCrmContactsInput() {
        return GitLabIssueSetCrmContactsInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .contactIds(List.of("x"))
                .build();
    }

    static GitLabIssueSetDueDateInput issueSetDueDateInput() {
        return GitLabIssueSetDueDateInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabIssueSetEpicInput issueSetEpicInput() {
        return GitLabIssueSetEpicInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabIssueSetEscalationPolicyInput issueSetEscalationPolicyInput() {
        return GitLabIssueSetEscalationPolicyInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabIssueSetEscalationStatusInput issueSetEscalationStatusInput() {
        return GitLabIssueSetEscalationStatusInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .status(GitLabIssueEscalationStatus.TRIGGERED)
                .build();
    }

    static GitLabIssueSetIterationInput issueSetIterationInput() {
        return GitLabIssueSetIterationInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabIssueSetLockedInput issueSetLockedInput() {
        return GitLabIssueSetLockedInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .locked(true)
                .build();
    }

    static GitLabIssueSetSeverityInput issueSetSeverityInput() {
        return GitLabIssueSetSeverityInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .severity(GitLabIssuableSeverity.UNKNOWN)
                .build();
    }

    static GitLabIssueSetSubscriptionInput issueSetSubscriptionInput() {
        return GitLabIssueSetSubscriptionInputBuilder.builder()
                .subscribedState(true)
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabIssueSetWeightInput issueSetWeightInput() {
        return GitLabIssueSetWeightInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabIssueUnlinkAlertInput issueUnlinkAlertInput() {
        return GitLabIssueUnlinkAlertInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .alertId("x")
                .build();
    }

    static GitLabItemConsumerTargetInput itemConsumerTargetInput() {
        return GitLabItemConsumerTargetInputBuilder.builder().build();
    }

    static GitLabIterationCadenceCreateInput iterationCadenceCreateInput() {
        return GitLabIterationCadenceCreateInputBuilder.builder()
                .groupPath("x")
                .automatic(true)
                .active(true)
                .build();
    }

    static GitLabIterationCadenceDestroyInput iterationCadenceDestroyInput() {
        return GitLabIterationCadenceDestroyInputBuilder.builder().id("x").build();
    }

    static GitLabIterationCadenceUpdateInput iterationCadenceUpdateInput() {
        return GitLabIterationCadenceUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabIterationCreateInput iterationCreateInput() {
        return GitLabIterationCreateInputBuilder.builder().build();
    }

    static GitLabIterationDeleteInput iterationDeleteInput() {
        return GitLabIterationDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabIterationReportFilter iterationReportFilter() {
        return GitLabIterationReportFilterBuilder.builder().build();
    }

    static GitLabJiraImportStartInput jiraImportStartInput() {
        return GitLabJiraImportStartInputBuilder.builder()
                .jiraProjectKey("x")
                .projectPath("x")
                .build();
    }

    static GitLabJiraImportUsersInput jiraImportUsersInput() {
        return GitLabJiraImportUsersInputBuilder.builder().projectPath("x").build();
    }

    static GitLabJiraServiceProjectsFilter jiraServiceProjectsFilter() {
        return GitLabJiraServiceProjectsFilterBuilder.builder().build();
    }

    static GitLabJiraUsersMappingInputType jiraUsersMappingInputType() {
        return GitLabJiraUsersMappingInputTypeBuilder.builder()
                .jiraAccountId("x")
                .build();
    }

    static GitLabJobArtifactsDestroyInput jobArtifactsDestroyInput() {
        return GitLabJobArtifactsDestroyInputBuilder.builder().id("x").build();
    }

    static GitLabJobCancelInput jobCancelInput() {
        return GitLabJobCancelInputBuilder.builder().id("x").build();
    }

    static GitLabJobPlayInput jobPlayInput() {
        return GitLabJobPlayInputBuilder.builder().id("x").build();
    }

    static GitLabJobRetryInput jobRetryInput() {
        return GitLabJobRetryInputBuilder.builder().id("x").build();
    }

    static GitLabJobUnscheduleInput jobUnscheduleInput() {
        return GitLabJobUnscheduleInputBuilder.builder().id("x").build();
    }

    static GitLabLabelCreateInput labelCreateInput() {
        return GitLabLabelCreateInputBuilder.builder().title("x").build();
    }

    static GitLabLabelUpdateInput labelUpdateInput() {
        return GitLabLabelUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabLdapAdminRoleLinkCreateInput ldapAdminRoleLinkCreateInput() {
        return GitLabLdapAdminRoleLinkCreateInputBuilder.builder()
                .adminMemberRoleId("x")
                .provider("x")
                .build();
    }

    static GitLabLdapAdminRoleLinkDestroyInput ldapAdminRoleLinkDestroyInput() {
        return GitLabLdapAdminRoleLinkDestroyInputBuilder.builder().id("x").build();
    }

    static GitLabLifecycleAttachWorkItemTypeInput lifecycleAttachWorkItemTypeInput() {
        return GitLabLifecycleAttachWorkItemTypeInputBuilder.builder()
                .namespacePath("x")
                .workItemTypeId("x")
                .lifecycleId("x")
                .build();
    }

    static GitLabLifecycleCreateInput lifecycleCreateInput() {
        return GitLabLifecycleCreateInputBuilder.builder()
                .namespacePath("x")
                .name("x")
                .statuses(List.of(GitLabWorkItemStatusInputBuilder.builder().build()))
                .defaultOpenStatusIndex(1)
                .defaultClosedStatusIndex(1)
                .defaultDuplicateStatusIndex(1)
                .build();
    }

    static GitLabLifecycleDeleteInput lifecycleDeleteInput() {
        return GitLabLifecycleDeleteInputBuilder.builder()
                .namespacePath("x")
                .id("x")
                .build();
    }

    static GitLabLifecycleUpdateInput lifecycleUpdateInput() {
        return GitLabLifecycleUpdateInputBuilder.builder()
                .namespacePath("x")
                .id("x")
                .build();
    }

    static GitLabLinkProjectComplianceViolationIssueInput linkProjectComplianceViolationIssueInput() {
        return GitLabLinkProjectComplianceViolationIssueInputBuilder.builder()
                .violationId("x")
                .projectPath("x")
                .issueIid("x")
                .build();
    }

    static GitLabMarkAsSpamSnippetInput markAsSpamSnippetInput() {
        return GitLabMarkAsSpamSnippetInputBuilder.builder().id("x").build();
    }

    static GitLabMarkdownPathsAutocompleteSourcesPathFilter markdownPathsAutocompleteSourcesPathFilter() {
        return GitLabMarkdownPathsAutocompleteSourcesPathFilterBuilder.builder().build();
    }

    static GitLabMarkdownPathsMarkdownPreviewPathFilter markdownPathsMarkdownPreviewPathFilter() {
        return GitLabMarkdownPathsMarkdownPreviewPathFilterBuilder.builder().build();
    }

    static GitLabMavenCacheEntryDeleteInput mavenCacheEntryDeleteInput() {
        return GitLabMavenCacheEntryDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabMavenUpstreamCacheDeleteInput mavenUpstreamCacheDeleteInput() {
        return GitLabMavenUpstreamCacheDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabMavenUpstreamCreateInput mavenUpstreamCreateInput() {
        return GitLabMavenUpstreamCreateInputBuilder.builder()
                .id("x")
                .name("x")
                .url("x")
                .build();
    }

    static GitLabMavenUpstreamDeleteInput mavenUpstreamDeleteInput() {
        return GitLabMavenUpstreamDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabMavenUpstreamDetailsCacheEntriesFilter mavenUpstreamDetailsCacheEntriesFilter() {
        return GitLabMavenUpstreamDetailsCacheEntriesFilterBuilder.builder().build();
    }

    static GitLabMavenUpstreamUpdateInput mavenUpstreamUpdateInput() {
        return GitLabMavenUpstreamUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabMavenVirtualRegistryCacheDeleteInput mavenVirtualRegistryCacheDeleteInput() {
        return GitLabMavenVirtualRegistryCacheDeleteInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabMavenVirtualRegistryCreateInput mavenVirtualRegistryCreateInput() {
        return GitLabMavenVirtualRegistryCreateInputBuilder.builder()
                .groupPath("x")
                .name("x")
                .build();
    }

    static GitLabMavenVirtualRegistryDeleteInput mavenVirtualRegistryDeleteInput() {
        return GitLabMavenVirtualRegistryDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabMavenVirtualRegistryUpdateInput mavenVirtualRegistryUpdateInput() {
        return GitLabMavenVirtualRegistryUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabMavenVirtualRegistryUpstreamDeleteInput mavenVirtualRegistryUpstreamDeleteInput() {
        return GitLabMavenVirtualRegistryUpstreamDeleteInputBuilder.builder()
                .upstreamId("x")
                .build();
    }

    static GitLabMavenVirtualRegistryUpstreamUpdateInput mavenVirtualRegistryUpstreamUpdateInput() {
        return GitLabMavenVirtualRegistryUpstreamUpdateInputBuilder.builder()
                .position(1)
                .id("x")
                .build();
    }

    static GitLabMemberRoleAdminCreateInput memberRoleAdminCreateInput() {
        return GitLabMemberRoleAdminCreateInputBuilder.builder().build();
    }

    static GitLabMemberRoleAdminDeleteInput memberRoleAdminDeleteInput() {
        return GitLabMemberRoleAdminDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabMemberRoleAdminUpdateInput memberRoleAdminUpdateInput() {
        return GitLabMemberRoleAdminUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabMemberRoleCreateInput memberRoleCreateInput() {
        return GitLabMemberRoleCreateInputBuilder.builder()
                .baseAccessLevel(GitLabMemberRolesAccessLevel.MINIMAL_ACCESS)
                .build();
    }

    static GitLabMemberRoleDeleteInput memberRoleDeleteInput() {
        return GitLabMemberRoleDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabMemberRoleToUserAssignInput memberRoleToUserAssignInput() {
        return GitLabMemberRoleToUserAssignInputBuilder.builder().userId("x").build();
    }

    static GitLabMemberRoleUpdateInput memberRoleUpdateInput() {
        return GitLabMemberRoleUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabMergeAccessLevelInput mergeAccessLevelInput() {
        return GitLabMergeAccessLevelInputBuilder.builder().build();
    }

    static GitLabMergeRequestAcceptInput mergeRequestAcceptInput() {
        return GitLabMergeRequestAcceptInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .sha("x")
                .build();
    }

    static GitLabMergeRequestAssigneeAssignedMergeRequestsFilter mergeRequestAssigneeAssignedMergeRequestsFilter() {
        return GitLabMergeRequestAssigneeAssignedMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestAssigneeAuthoredMergeRequestsFilter mergeRequestAssigneeAuthoredMergeRequestsFilter() {
        return GitLabMergeRequestAssigneeAuthoredMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestAssigneeContributedProjectsFilter mergeRequestAssigneeContributedProjectsFilter() {
        return GitLabMergeRequestAssigneeContributedProjectsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestAssigneeEventsFilter mergeRequestAssigneeEventsFilter() {
        return GitLabMergeRequestAssigneeEventsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAssigneeGroupCountFilter mergeRequestAssigneeGroupCountFilter() {
        return GitLabMergeRequestAssigneeGroupCountFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAssigneeGroupsFilter mergeRequestAssigneeGroupsFilter() {
        return GitLabMergeRequestAssigneeGroupsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAssigneeOrganizationsFilter mergeRequestAssigneeOrganizationsFilter() {
        return GitLabMergeRequestAssigneeOrganizationsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAssigneePersonalAccessTokensFilter mergeRequestAssigneePersonalAccessTokensFilter() {
        return GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestAssigneeProjectCountFilter mergeRequestAssigneeProjectCountFilter() {
        return GitLabMergeRequestAssigneeProjectCountFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAssigneeReviewRequestedMergeRequestsFilter
            mergeRequestAssigneeReviewRequestedMergeRequestsFilter() {
        return GitLabMergeRequestAssigneeReviewRequestedMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestAssigneeSnippetsFilter mergeRequestAssigneeSnippetsFilter() {
        return GitLabMergeRequestAssigneeSnippetsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAssigneeStarredProjectsFilter mergeRequestAssigneeStarredProjectsFilter() {
        return GitLabMergeRequestAssigneeStarredProjectsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAssigneeTimelogsFilter mergeRequestAssigneeTimelogsFilter() {
        return GitLabMergeRequestAssigneeTimelogsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAssigneeTodosFilter mergeRequestAssigneeTodosFilter() {
        return GitLabMergeRequestAssigneeTodosFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAssigneeUserAchievementsFilter mergeRequestAssigneeUserAchievementsFilter() {
        return GitLabMergeRequestAssigneeUserAchievementsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAssigneeWorkspacesFilter mergeRequestAssigneeWorkspacesFilter() {
        return GitLabMergeRequestAssigneeWorkspacesFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAuthorAssignedMergeRequestsFilter mergeRequestAuthorAssignedMergeRequestsFilter() {
        return GitLabMergeRequestAuthorAssignedMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestAuthorAuthoredMergeRequestsFilter mergeRequestAuthorAuthoredMergeRequestsFilter() {
        return GitLabMergeRequestAuthorAuthoredMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestAuthorContributedProjectsFilter mergeRequestAuthorContributedProjectsFilter() {
        return GitLabMergeRequestAuthorContributedProjectsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestAuthorEventsFilter mergeRequestAuthorEventsFilter() {
        return GitLabMergeRequestAuthorEventsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAuthorGroupCountFilter mergeRequestAuthorGroupCountFilter() {
        return GitLabMergeRequestAuthorGroupCountFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAuthorGroupsFilter mergeRequestAuthorGroupsFilter() {
        return GitLabMergeRequestAuthorGroupsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAuthorOrganizationsFilter mergeRequestAuthorOrganizationsFilter() {
        return GitLabMergeRequestAuthorOrganizationsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAuthorPersonalAccessTokensFilter mergeRequestAuthorPersonalAccessTokensFilter() {
        return GitLabMergeRequestAuthorPersonalAccessTokensFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestAuthorProjectCountFilter mergeRequestAuthorProjectCountFilter() {
        return GitLabMergeRequestAuthorProjectCountFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAuthorReviewRequestedMergeRequestsFilter
            mergeRequestAuthorReviewRequestedMergeRequestsFilter() {
        return GitLabMergeRequestAuthorReviewRequestedMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestAuthorSnippetsFilter mergeRequestAuthorSnippetsFilter() {
        return GitLabMergeRequestAuthorSnippetsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAuthorStarredProjectsFilter mergeRequestAuthorStarredProjectsFilter() {
        return GitLabMergeRequestAuthorStarredProjectsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAuthorTimelogsFilter mergeRequestAuthorTimelogsFilter() {
        return GitLabMergeRequestAuthorTimelogsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAuthorTodosFilter mergeRequestAuthorTodosFilter() {
        return GitLabMergeRequestAuthorTodosFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAuthorUserAchievementsFilter mergeRequestAuthorUserAchievementsFilter() {
        return GitLabMergeRequestAuthorUserAchievementsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestAuthorWorkspacesFilter mergeRequestAuthorWorkspacesFilter() {
        return GitLabMergeRequestAuthorWorkspacesFilterBuilder.builder().build();
    }

    static GitLabMergeRequestBypassSecurityPolicyInput mergeRequestBypassSecurityPolicyInput() {
        return GitLabMergeRequestBypassSecurityPolicyInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .securityPolicyIds(List.of("x"))
                .reason("x")
                .build();
    }

    static GitLabMergeRequestConflictFileResolutionInput mergeRequestConflictFileResolutionInput() {
        return GitLabMergeRequestConflictFileResolutionInputBuilder.builder()
                .ourPath("x")
                .theirPath("x")
                .build();
    }

    static GitLabMergeRequestConflictSectionResolutionInput mergeRequestConflictSectionResolutionInput() {
        return GitLabMergeRequestConflictSectionResolutionInputBuilder.builder()
                .sectionId("x")
                .resolution(GitLabMergeRequestConflictSide.OURS)
                .build();
    }

    static GitLabMergeRequestCreateInput mergeRequestCreateInput() {
        return GitLabMergeRequestCreateInputBuilder.builder()
                .projectPath("x")
                .title("x")
                .sourceBranch("x")
                .targetBranch("x")
                .build();
    }

    static GitLabMergeRequestCreateWorkItemRelationsInput mergeRequestCreateWorkItemRelationsInput() {
        return GitLabMergeRequestCreateWorkItemRelationsInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .workItemIds(List.of("x"))
                .build();
    }

    static GitLabMergeRequestCurrentUserTodosFilter mergeRequestCurrentUserTodosFilter() {
        return GitLabMergeRequestCurrentUserTodosFilterBuilder.builder().build();
    }

    static GitLabMergeRequestDestroyRequestedChangesInput mergeRequestDestroyRequestedChangesInput() {
        return GitLabMergeRequestDestroyRequestedChangesInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabMergeRequestDestroyWorkItemRelationsInput mergeRequestDestroyWorkItemRelationsInput() {
        return GitLabMergeRequestDestroyWorkItemRelationsInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .ids(List.of("x"))
                .build();
    }

    static GitLabMergeRequestDiffStatsFilter mergeRequestDiffStatsFilter() {
        return GitLabMergeRequestDiffStatsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestDiffsFilter mergeRequestDiffsFilter() {
        return GitLabMergeRequestDiffsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestDiscussionsWithActivityFilter mergeRequestDiscussionsWithActivityFilter() {
        return GitLabMergeRequestDiscussionsWithActivityFilterBuilder.builder().build();
    }

    static GitLabMergeRequestDuoWorkflowLinksFilter mergeRequestDuoWorkflowLinksFilter() {
        return GitLabMergeRequestDuoWorkflowLinksFilterBuilder.builder().build();
    }

    static GitLabMergeRequestFindingReportsComparerFilter mergeRequestFindingReportsComparerFilter() {
        return GitLabMergeRequestFindingReportsComparerFilterBuilder.builder().build();
    }

    static GitLabMergeRequestLinkedWorkItemsFilter mergeRequestLinkedWorkItemsFilter() {
        return GitLabMergeRequestLinkedWorkItemsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestNotesFilter mergeRequestNotesFilter() {
        return GitLabMergeRequestNotesFilterBuilder.builder().build();
    }

    static GitLabMergeRequestParticipantAssignedMergeRequestsFilter
            mergeRequestParticipantAssignedMergeRequestsFilter() {
        return GitLabMergeRequestParticipantAssignedMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestParticipantAuthoredMergeRequestsFilter
            mergeRequestParticipantAuthoredMergeRequestsFilter() {
        return GitLabMergeRequestParticipantAuthoredMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestParticipantContributedProjectsFilter mergeRequestParticipantContributedProjectsFilter() {
        return GitLabMergeRequestParticipantContributedProjectsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestParticipantEventsFilter mergeRequestParticipantEventsFilter() {
        return GitLabMergeRequestParticipantEventsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestParticipantGroupCountFilter mergeRequestParticipantGroupCountFilter() {
        return GitLabMergeRequestParticipantGroupCountFilterBuilder.builder().build();
    }

    static GitLabMergeRequestParticipantGroupsFilter mergeRequestParticipantGroupsFilter() {
        return GitLabMergeRequestParticipantGroupsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestParticipantOrganizationsFilter mergeRequestParticipantOrganizationsFilter() {
        return GitLabMergeRequestParticipantOrganizationsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestParticipantPersonalAccessTokensFilter mergeRequestParticipantPersonalAccessTokensFilter() {
        return GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestParticipantProjectCountFilter mergeRequestParticipantProjectCountFilter() {
        return GitLabMergeRequestParticipantProjectCountFilterBuilder.builder().build();
    }

    static GitLabMergeRequestParticipantReviewRequestedMergeRequestsFilter
            mergeRequestParticipantReviewRequestedMergeRequestsFilter() {
        return GitLabMergeRequestParticipantReviewRequestedMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestParticipantSnippetsFilter mergeRequestParticipantSnippetsFilter() {
        return GitLabMergeRequestParticipantSnippetsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestParticipantStarredProjectsFilter mergeRequestParticipantStarredProjectsFilter() {
        return GitLabMergeRequestParticipantStarredProjectsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestParticipantTimelogsFilter mergeRequestParticipantTimelogsFilter() {
        return GitLabMergeRequestParticipantTimelogsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestParticipantTodosFilter mergeRequestParticipantTodosFilter() {
        return GitLabMergeRequestParticipantTodosFilterBuilder.builder().build();
    }

    static GitLabMergeRequestParticipantUserAchievementsFilter mergeRequestParticipantUserAchievementsFilter() {
        return GitLabMergeRequestParticipantUserAchievementsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestParticipantWorkspacesFilter mergeRequestParticipantWorkspacesFilter() {
        return GitLabMergeRequestParticipantWorkspacesFilterBuilder.builder().build();
    }

    static GitLabMergeRequestPipelineCreateInput mergeRequestPipelineCreateInput() {
        return GitLabMergeRequestPipelineCreateInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabMergeRequestPipelinesFilter mergeRequestPipelinesFilter() {
        return GitLabMergeRequestPipelinesFilterBuilder.builder().build();
    }

    static GitLabMergeRequestReferenceFilter mergeRequestReferenceFilter() {
        return GitLabMergeRequestReferenceFilterBuilder.builder().build();
    }

    static GitLabMergeRequestRequestChangesInput mergeRequestRequestChangesInput() {
        return GitLabMergeRequestRequestChangesInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabMergeRequestResolveConflictsInput mergeRequestResolveConflictsInput() {
        return GitLabMergeRequestResolveConflictsInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .files(List.of(GitLabMergeRequestConflictFileResolutionInputBuilder.builder()
                        .ourPath("x")
                        .theirPath("x")
                        .build()))
                .build();
    }

    static GitLabMergeRequestResourceLabelEventsFilter mergeRequestResourceLabelEventsFilter() {
        return GitLabMergeRequestResourceLabelEventsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestResyncSecurityPoliciesInput mergeRequestResyncSecurityPoliciesInput() {
        return GitLabMergeRequestResyncSecurityPoliciesInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabMergeRequestReviewerAssignedMergeRequestsFilter mergeRequestReviewerAssignedMergeRequestsFilter() {
        return GitLabMergeRequestReviewerAssignedMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestReviewerAuthoredMergeRequestsFilter mergeRequestReviewerAuthoredMergeRequestsFilter() {
        return GitLabMergeRequestReviewerAuthoredMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestReviewerContributedProjectsFilter mergeRequestReviewerContributedProjectsFilter() {
        return GitLabMergeRequestReviewerContributedProjectsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestReviewerEventsFilter mergeRequestReviewerEventsFilter() {
        return GitLabMergeRequestReviewerEventsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestReviewerGroupCountFilter mergeRequestReviewerGroupCountFilter() {
        return GitLabMergeRequestReviewerGroupCountFilterBuilder.builder().build();
    }

    static GitLabMergeRequestReviewerGroupsFilter mergeRequestReviewerGroupsFilter() {
        return GitLabMergeRequestReviewerGroupsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestReviewerOrganizationsFilter mergeRequestReviewerOrganizationsFilter() {
        return GitLabMergeRequestReviewerOrganizationsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestReviewerPersonalAccessTokensFilter mergeRequestReviewerPersonalAccessTokensFilter() {
        return GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestReviewerProjectCountFilter mergeRequestReviewerProjectCountFilter() {
        return GitLabMergeRequestReviewerProjectCountFilterBuilder.builder().build();
    }

    static GitLabMergeRequestReviewerRereviewInput mergeRequestReviewerRereviewInput() {
        return GitLabMergeRequestReviewerRereviewInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .userId("x")
                .build();
    }

    static GitLabMergeRequestReviewerReviewRequestedMergeRequestsFilter
            mergeRequestReviewerReviewRequestedMergeRequestsFilter() {
        return GitLabMergeRequestReviewerReviewRequestedMergeRequestsFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestReviewerSnippetsFilter mergeRequestReviewerSnippetsFilter() {
        return GitLabMergeRequestReviewerSnippetsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestReviewerStarredProjectsFilter mergeRequestReviewerStarredProjectsFilter() {
        return GitLabMergeRequestReviewerStarredProjectsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestReviewerTimelogsFilter mergeRequestReviewerTimelogsFilter() {
        return GitLabMergeRequestReviewerTimelogsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestReviewerTodosFilter mergeRequestReviewerTodosFilter() {
        return GitLabMergeRequestReviewerTodosFilterBuilder.builder().build();
    }

    static GitLabMergeRequestReviewerUserAchievementsFilter mergeRequestReviewerUserAchievementsFilter() {
        return GitLabMergeRequestReviewerUserAchievementsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestReviewerWorkspacesFilter mergeRequestReviewerWorkspacesFilter() {
        return GitLabMergeRequestReviewerWorkspacesFilterBuilder.builder().build();
    }

    static GitLabMergeRequestSavedViewCreateInput mergeRequestSavedViewCreateInput() {
        return GitLabMergeRequestSavedViewCreateInputBuilder.builder().name("x").build();
    }

    static GitLabMergeRequestSavedViewDeleteInput mergeRequestSavedViewDeleteInput() {
        return GitLabMergeRequestSavedViewDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabMergeRequestSavedViewFilterInput mergeRequestSavedViewFilterInput() {
        return GitLabMergeRequestSavedViewFilterInputBuilder.builder().build();
    }

    static GitLabMergeRequestSavedViewNegatedFilterInput mergeRequestSavedViewNegatedFilterInput() {
        return GitLabMergeRequestSavedViewNegatedFilterInputBuilder.builder().build();
    }

    static GitLabMergeRequestSavedViewUpdateInput mergeRequestSavedViewUpdateInput() {
        return GitLabMergeRequestSavedViewUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabMergeRequestSetAssigneesInput mergeRequestSetAssigneesInput() {
        return GitLabMergeRequestSetAssigneesInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .assigneeUsernames(List.of("x"))
                .build();
    }

    static GitLabMergeRequestSetBlockingMergeRequestsInput mergeRequestSetBlockingMergeRequestsInput() {
        return GitLabMergeRequestSetBlockingMergeRequestsInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .blockingMergeRequestReferences(List.of("x"))
                .build();
    }

    static GitLabMergeRequestSetDraftInput mergeRequestSetDraftInput() {
        return GitLabMergeRequestSetDraftInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .draft(true)
                .build();
    }

    static GitLabMergeRequestSetLabelsInput mergeRequestSetLabelsInput() {
        return GitLabMergeRequestSetLabelsInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .labelIds(List.of("x"))
                .build();
    }

    static GitLabMergeRequestSetLockedInput mergeRequestSetLockedInput() {
        return GitLabMergeRequestSetLockedInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .locked(true)
                .build();
    }

    static GitLabMergeRequestSetMilestoneInput mergeRequestSetMilestoneInput() {
        return GitLabMergeRequestSetMilestoneInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabMergeRequestSetReviewersInput mergeRequestSetReviewersInput() {
        return GitLabMergeRequestSetReviewersInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .reviewerUsernames(List.of("x"))
                .build();
    }

    static GitLabMergeRequestSetSubscriptionInput mergeRequestSetSubscriptionInput() {
        return GitLabMergeRequestSetSubscriptionInputBuilder.builder()
                .subscribedState(true)
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabMergeRequestUpdateApprovalRuleInput mergeRequestUpdateApprovalRuleInput() {
        return GitLabMergeRequestUpdateApprovalRuleInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .approvalsRequired(1)
                .approvalRuleId(1)
                .name("x")
                .build();
    }

    static GitLabMergeRequestUpdateInput mergeRequestUpdateInput() {
        return GitLabMergeRequestUpdateInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabMergeRequestWorkItemRelationsFilter mergeRequestWorkItemRelationsFilter() {
        return GitLabMergeRequestWorkItemRelationsFilterBuilder.builder().build();
    }

    static GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsQuantileFilter
            mergeRequestsAggregationResponseCodeReviewTimeMetricsQuantileFilter() {
        return GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsQuantileFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilter
            mergeRequestsAggregationResponseDimensionsCreatedAtFilter() {
        return GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestsAggregationResponseDimensionsGroupFilter
            mergeRequestsAggregationResponseDimensionsGroupFilter() {
        return GitLabMergeRequestsAggregationResponseDimensionsGroupFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilter
            mergeRequestsAggregationResponseDimensionsMetricMergedAtFilter() {
        return GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilter
            mergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilter() {
        return GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilter
            mergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilter() {
        return GitLabMergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilter
            mergeRequestsAggregationResponseTimeToMergeQuantileFilter() {
        return GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestsAggregationScopeAggregatedFilter mergeRequestsAggregationScopeAggregatedFilter() {
        return GitLabMergeRequestsAggregationScopeAggregatedFilterBuilder.builder()
                .build();
    }

    static GitLabMergeRequestsCsvExportInput mergeRequestsCsvExportInput() {
        return GitLabMergeRequestsCsvExportInputBuilder.builder()
                .projectPath("x")
                .build();
    }

    static GitLabMergeRequestsResolverNegatedParams mergeRequestsResolverNegatedParams() {
        return GitLabMergeRequestsResolverNegatedParamsBuilder.builder().build();
    }

    static GitLabMergeTrainCarsFilter mergeTrainCarsFilter() {
        return GitLabMergeTrainCarsFilterBuilder.builder().build();
    }

    static GitLabMergeTrainsDeleteCarInput mergeTrainsDeleteCarInput() {
        return GitLabMergeTrainsDeleteCarInputBuilder.builder().carId("x").build();
    }

    static GitLabMilestoneReportFilter milestoneReportFilter() {
        return GitLabMilestoneReportFilterBuilder.builder().build();
    }

    static GitLabMlCandidateLatestMetricHistoryFilter mlCandidateLatestMetricHistoryFilter() {
        return GitLabMlCandidateLatestMetricHistoryFilterBuilder.builder().build();
    }

    static GitLabMlCandidateMetricsFilter mlCandidateMetricsFilter() {
        return GitLabMlCandidateMetricsFilterBuilder.builder().build();
    }

    static GitLabMlModelCreateInput mlModelCreateInput() {
        return GitLabMlModelCreateInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .build();
    }

    static GitLabMlModelDeleteInput mlModelDeleteInput() {
        return GitLabMlModelDeleteInputBuilder.builder()
                .projectPath("x")
                .id("x")
                .build();
    }

    static GitLabMlModelDestroyInput mlModelDestroyInput() {
        return GitLabMlModelDestroyInputBuilder.builder()
                .projectPath("x")
                .id("x")
                .build();
    }

    static GitLabMlModelEditInput mlModelEditInput() {
        return GitLabMlModelEditInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .build();
    }

    static GitLabMlModelVersionCreateInput mlModelVersionCreateInput() {
        return GitLabMlModelVersionCreateInputBuilder.builder()
                .projectPath("x")
                .modelId("x")
                .build();
    }

    static GitLabMlModelVersionDeleteInput mlModelVersionDeleteInput() {
        return GitLabMlModelVersionDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabMlModelVersionEditInput mlModelVersionEditInput() {
        return GitLabMlModelVersionEditInputBuilder.builder()
                .projectPath("x")
                .modelId("x")
                .version("x")
                .description("x")
                .build();
    }

    static GitLabMlModelVersionFilter mlModelVersionFilter() {
        return GitLabMlModelVersionFilterBuilder.builder().build();
    }

    static GitLabMlModelVersionsFilter mlModelVersionsFilter() {
        return GitLabMlModelVersionsFilterBuilder.builder().build();
    }

    static GitLabNamespaceAchievementsFilter namespaceAchievementsFilter() {
        return GitLabNamespaceAchievementsFilterBuilder.builder().build();
    }

    static GitLabNamespaceAddOnEligibleUsersFilter namespaceAddOnEligibleUsersFilter() {
        return GitLabNamespaceAddOnEligibleUsersFilterBuilder.builder().build();
    }

    static GitLabNamespaceAiDomainSettingsFilter namespaceAiDomainSettingsFilter() {
        return GitLabNamespaceAiDomainSettingsFilterBuilder.builder().build();
    }

    static GitLabNamespaceApprovalPoliciesFilter namespaceApprovalPoliciesFilter() {
        return GitLabNamespaceApprovalPoliciesFilterBuilder.builder().build();
    }

    static GitLabNamespaceBanDestroyInput namespaceBanDestroyInput() {
        return GitLabNamespaceBanDestroyInputBuilder.builder().id("x").build();
    }

    static GitLabNamespaceCiCdSettingsUpdateInput namespaceCiCdSettingsUpdateInput() {
        return GitLabNamespaceCiCdSettingsUpdateInputBuilder.builder()
                .fullPath("x")
                .build();
    }

    static GitLabNamespaceComplianceFrameworksFilter namespaceComplianceFrameworksFilter() {
        return GitLabNamespaceComplianceFrameworksFilterBuilder.builder().build();
    }

    static GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInput
            namespaceCreateRemoteDevelopmentClusterAgentMappingInput() {
        return GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInputBuilder.builder()
                .clusterAgentId("x")
                .namespaceId("x")
                .build();
    }

    static GitLabNamespaceCustomFieldsFilter namespaceCustomFieldsFilter() {
        return GitLabNamespaceCustomFieldsFilterBuilder.builder().build();
    }

    static GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInput
            namespaceDeleteRemoteDevelopmentClusterAgentMappingInput() {
        return GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputBuilder.builder()
                .clusterAgentId("x")
                .namespaceId("x")
                .build();
    }

    static GitLabNamespaceImportSourceUsersFilter namespaceImportSourceUsersFilter() {
        return GitLabNamespaceImportSourceUsersFilterBuilder.builder().build();
    }

    static GitLabNamespaceMilestonesFilter namespaceMilestonesFilter() {
        return GitLabNamespaceMilestonesFilterBuilder.builder().build();
    }

    static GitLabNamespacePagesDeploymentsFilter namespacePagesDeploymentsFilter() {
        return GitLabNamespacePagesDeploymentsFilterBuilder.builder().build();
    }

    static GitLabNamespacePipelineExecutionPoliciesFilter namespacePipelineExecutionPoliciesFilter() {
        return GitLabNamespacePipelineExecutionPoliciesFilterBuilder.builder().build();
    }

    static GitLabNamespacePipelineExecutionSchedulePoliciesFilter namespacePipelineExecutionSchedulePoliciesFilter() {
        return GitLabNamespacePipelineExecutionSchedulePoliciesFilterBuilder.builder()
                .build();
    }

    static GitLabNamespaceProjectsFilter namespaceProjectsFilter() {
        return GitLabNamespaceProjectsFilterBuilder.builder().build();
    }

    static GitLabNamespaceSavedViewsFilter namespaceSavedViewsFilter() {
        return GitLabNamespaceSavedViewsFilterBuilder.builder().build();
    }

    static GitLabNamespaceScanExecutionPoliciesFilter namespaceScanExecutionPoliciesFilter() {
        return GitLabNamespaceScanExecutionPoliciesFilterBuilder.builder().build();
    }

    static GitLabNamespaceScanResultPoliciesFilter namespaceScanResultPoliciesFilter() {
        return GitLabNamespaceScanResultPoliciesFilterBuilder.builder().build();
    }

    static GitLabNamespaceSecretsManagerEnrollInput namespaceSecretsManagerEnrollInput() {
        return GitLabNamespaceSecretsManagerEnrollInputBuilder.builder()
                .namespacePath("x")
                .build();
    }

    static GitLabNamespaceSecretsManagerUnenrollInput namespaceSecretsManagerUnenrollInput() {
        return GitLabNamespaceSecretsManagerUnenrollInputBuilder.builder()
                .namespacePath("x")
                .build();
    }

    static GitLabNamespaceSecurityPoliciesFilter namespaceSecurityPoliciesFilter() {
        return GitLabNamespaceSecurityPoliciesFilterBuilder.builder().build();
    }

    static GitLabNamespaceSettingsUpdateInput namespaceSettingsUpdateInput() {
        return GitLabNamespaceSettingsUpdateInputBuilder.builder().fullPath("x").build();
    }

    static GitLabNamespaceStatusesFilter namespaceStatusesFilter() {
        return GitLabNamespaceStatusesFilterBuilder.builder().build();
    }

    static GitLabNamespaceVulnerabilityManagementPoliciesFilter namespaceVulnerabilityManagementPoliciesFilter() {
        return GitLabNamespaceVulnerabilityManagementPoliciesFilterBuilder.builder()
                .build();
    }

    static GitLabNamespaceWorkItemDescriptionTemplatesFilter namespaceWorkItemDescriptionTemplatesFilter() {
        return GitLabNamespaceWorkItemDescriptionTemplatesFilterBuilder.builder()
                .build();
    }

    static GitLabNamespaceWorkItemStateCountsFilter namespaceWorkItemStateCountsFilter() {
        return GitLabNamespaceWorkItemStateCountsFilterBuilder.builder().build();
    }

    static GitLabNamespaceWorkItemTypesFilter namespaceWorkItemTypesFilter() {
        return GitLabNamespaceWorkItemTypesFilterBuilder.builder().build();
    }

    static GitLabNamespaceWorkItemsFilter namespaceWorkItemsFilter() {
        return GitLabNamespaceWorkItemsFilterBuilder.builder().build();
    }

    static GitLabNamespaceWorkItemsWidgetsFilter namespaceWorkItemsWidgetsFilter() {
        return GitLabNamespaceWorkItemsWidgetsFilterBuilder.builder().build();
    }

    static GitLabNamespacesRegenerateNewWorkItemEmailAddressInput namespacesRegenerateNewWorkItemEmailAddressInput() {
        return GitLabNamespacesRegenerateNewWorkItemEmailAddressInputBuilder.builder()
                .fullPath("x")
                .build();
    }

    static GitLabNegatedBoardIssueInput negatedBoardIssueInput() {
        return GitLabNegatedBoardIssueInputBuilder.builder().build();
    }

    static GitLabNegatedComplianceFrameworkFilters negatedComplianceFrameworkFilters() {
        return GitLabNegatedComplianceFrameworkFiltersBuilder.builder().build();
    }

    static GitLabNegatedEpicBoardIssueInput negatedEpicBoardIssueInput() {
        return GitLabNegatedEpicBoardIssueInputBuilder.builder().build();
    }

    static GitLabNegatedEpicFilterInput negatedEpicFilterInput() {
        return GitLabNegatedEpicFilterInputBuilder.builder().build();
    }

    static GitLabNegatedIssueFilterInput negatedIssueFilterInput() {
        return GitLabNegatedIssueFilterInputBuilder.builder().build();
    }

    static GitLabNegatedValueStreamAnalyticsIssuableFilterInput negatedValueStreamAnalyticsIssuableFilterInput() {
        return GitLabNegatedValueStreamAnalyticsIssuableFilterInputBuilder.builder()
                .build();
    }

    static GitLabNegatedWorkItemFilterInput negatedWorkItemFilterInput() {
        return GitLabNegatedWorkItemFilterInputBuilder.builder().build();
    }

    static GitLabNoteConvertToThreadInput noteConvertToThreadInput() {
        return GitLabNoteConvertToThreadInputBuilder.builder().id("x").build();
    }

    static GitLabNoteDuoWorkflowLinksFilter noteDuoWorkflowLinksFilter() {
        return GitLabNoteDuoWorkflowLinksFilterBuilder.builder().build();
    }

    static GitLabOncallRotationActivePeriodInputType oncallRotationActivePeriodInputType() {
        return GitLabOncallRotationActivePeriodInputTypeBuilder.builder()
                .startTime("x")
                .endTime("x")
                .build();
    }

    static GitLabOncallRotationCreateInput oncallRotationCreateInput() {
        return GitLabOncallRotationCreateInputBuilder.builder()
                .projectPath("x")
                .scheduleIid("x")
                .name("x")
                .startsAt(GitLabOncallRotationDateInputTypeBuilder.builder()
                        .date("x")
                        .time("x")
                        .build())
                .rotationLength(GitLabOncallRotationLengthInputTypeBuilder.builder()
                        .length(1)
                        .unit(GitLabOncallRotationUnitEnum.HOURS)
                        .build())
                .participants(List.of(
                        GitLabOncallUserInputTypeBuilder.builder().username("x").build()))
                .build();
    }

    static GitLabOncallRotationDateInputType oncallRotationDateInputType() {
        return GitLabOncallRotationDateInputTypeBuilder.builder()
                .date("x")
                .time("x")
                .build();
    }

    static GitLabOncallRotationDestroyInput oncallRotationDestroyInput() {
        return GitLabOncallRotationDestroyInputBuilder.builder()
                .projectPath("x")
                .scheduleIid("x")
                .id("x")
                .build();
    }

    static GitLabOncallRotationLengthInputType oncallRotationLengthInputType() {
        return GitLabOncallRotationLengthInputTypeBuilder.builder()
                .length(1)
                .unit(GitLabOncallRotationUnitEnum.HOURS)
                .build();
    }

    static GitLabOncallRotationUpdateInput oncallRotationUpdateInput() {
        return GitLabOncallRotationUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabOncallScheduleCreateInput oncallScheduleCreateInput() {
        return GitLabOncallScheduleCreateInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .timezone("x")
                .build();
    }

    static GitLabOncallScheduleDestroyInput oncallScheduleDestroyInput() {
        return GitLabOncallScheduleDestroyInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabOncallScheduleUpdateInput oncallScheduleUpdateInput() {
        return GitLabOncallScheduleUpdateInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabOncallUserInputType oncallUserInputType() {
        return GitLabOncallUserInputTypeBuilder.builder().username("x").build();
    }

    static GitLabOrbitExcludedGroupCreateInput orbitExcludedGroupCreateInput() {
        return GitLabOrbitExcludedGroupCreateInputBuilder.builder()
                .groupPath("x")
                .build();
    }

    static GitLabOrbitExcludedGroupDestroyInput orbitExcludedGroupDestroyInput() {
        return GitLabOrbitExcludedGroupDestroyInputBuilder.builder()
                .groupPath("x")
                .build();
    }

    static GitLabOrbitGroupsFilter orbitGroupsFilter() {
        return GitLabOrbitGroupsFilterBuilder.builder().build();
    }

    static GitLabOrbitInstanceStartTrialInput orbitInstanceStartTrialInput() {
        return GitLabOrbitInstanceStartTrialInputBuilder.builder().build();
    }

    static GitLabOrbitMemberGroupsFilter orbitMemberGroupsFilter() {
        return GitLabOrbitMemberGroupsFilterBuilder.builder().build();
    }

    static GitLabOrbitStartTrialInput orbitStartTrialInput() {
        return GitLabOrbitStartTrialInputBuilder.builder().groupPath("x").build();
    }

    static GitLabOrbitUpdateInput orbitUpdateInput() {
        return GitLabOrbitUpdateInputBuilder.builder()
                .groupPath("x")
                .enabled(true)
                .build();
    }

    static GitLabOrganizationArtifactCentralRepositoriesFilter organizationArtifactCentralRepositoriesFilter() {
        return GitLabOrganizationArtifactCentralRepositoriesFilterBuilder.builder()
                .build();
    }

    static GitLabOrganizationArtifactRegistryRepositoriesFilter organizationArtifactRegistryRepositoriesFilter() {
        return GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder.builder()
                .build();
    }

    static GitLabOrganizationCdApplicationsFilter organizationCdApplicationsFilter() {
        return GitLabOrganizationCdApplicationsFilterBuilder.builder().build();
    }

    static GitLabOrganizationCdEnvironmentsFilter organizationCdEnvironmentsFilter() {
        return GitLabOrganizationCdEnvironmentsFilterBuilder.builder().build();
    }

    static GitLabOrganizationConfirmInput organizationConfirmInput() {
        return GitLabOrganizationConfirmInputBuilder.builder().id("x").build();
    }

    static GitLabOrganizationCreateClusterAgentMappingInput organizationCreateClusterAgentMappingInput() {
        return GitLabOrganizationCreateClusterAgentMappingInputBuilder.builder()
                .clusterAgentId("x")
                .organizationId("x")
                .build();
    }

    static GitLabOrganizationCreateInput organizationCreateInput() {
        return GitLabOrganizationCreateInputBuilder.builder()
                .name("x")
                .path("x")
                .build();
    }

    static GitLabOrganizationDeleteClusterAgentMappingInput organizationDeleteClusterAgentMappingInput() {
        return GitLabOrganizationDeleteClusterAgentMappingInputBuilder.builder()
                .clusterAgentId("x")
                .organizationId("x")
                .build();
    }

    static GitLabOrganizationDeleteInput organizationDeleteInput() {
        return GitLabOrganizationDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabOrganizationGroupsFilter organizationGroupsFilter() {
        return GitLabOrganizationGroupsFilterBuilder.builder().build();
    }

    static GitLabOrganizationOrganizationUsersFilter organizationOrganizationUsersFilter() {
        return GitLabOrganizationOrganizationUsersFilterBuilder.builder().build();
    }

    static GitLabOrganizationProjectsFilter organizationProjectsFilter() {
        return GitLabOrganizationProjectsFilterBuilder.builder().build();
    }

    static GitLabOrganizationRestoreInput organizationRestoreInput() {
        return GitLabOrganizationRestoreInputBuilder.builder().id("x").build();
    }

    static GitLabOrganizationSecurityMetricsFilter organizationSecurityMetricsFilter() {
        return GitLabOrganizationSecurityMetricsFilterBuilder.builder().build();
    }

    static GitLabOrganizationUpdateInput organizationUpdateInput() {
        return GitLabOrganizationUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabOrganizationUserCreateInput organizationUserCreateInput() {
        return GitLabOrganizationUserCreateInputBuilder.builder()
                .organizationId("x")
                .username("x")
                .userType(GitLabOrganizationUserType.USER)
                .build();
    }

    static GitLabOrganizationUserDeleteInput organizationUserDeleteInput() {
        return GitLabOrganizationUserDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabOrganizationUserUpdateInput organizationUserUpdateInput() {
        return GitLabOrganizationUserUpdateInputBuilder.builder()
                .accessLevel(GitLabOrganizationUserAccessLevel.DEFAULT)
                .id("x")
                .build();
    }

    static GitLabOrganizationWorkItemTypesFilter organizationWorkItemTypesFilter() {
        return GitLabOrganizationWorkItemTypesFilterBuilder.builder().build();
    }

    static GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilter packageMetadataAdvisorySyncStatusPurlTypesFilter() {
        return GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilterBuilder.builder()
                .build();
    }

    static GitLabPagesMarkOnboardingCompleteInput pagesMarkOnboardingCompleteInput() {
        return GitLabPagesMarkOnboardingCompleteInputBuilder.builder()
                .projectPath("x")
                .build();
    }

    static GitLabPersonalAccessTokenCreateInput personalAccessTokenCreateInput() {
        return GitLabPersonalAccessTokenCreateInputBuilder.builder()
                .name("x")
                .granularScopes(List.of(GitLabGranularScopeInputBuilder.builder()
                        .permissions(List.of("x"))
                        .access(GitLabAccessTokenGranularScopeAccess.PERSONAL_PROJECTS)
                        .build()))
                .build();
    }

    static GitLabPersonalAccessTokenRevokeInput personalAccessTokenRevokeInput() {
        return GitLabPersonalAccessTokenRevokeInputBuilder.builder().id("x").build();
    }

    static GitLabPersonalAccessTokenRotateInput personalAccessTokenRotateInput() {
        return GitLabPersonalAccessTokenRotateInputBuilder.builder().id("x").build();
    }

    static GitLabPipelineAnalyticsPeriodCountFilter pipelineAnalyticsPeriodCountFilter() {
        return GitLabPipelineAnalyticsPeriodCountFilterBuilder.builder().build();
    }

    static GitLabPipelineCancelInput pipelineCancelInput() {
        return GitLabPipelineCancelInputBuilder.builder().id("x").build();
    }

    static GitLabPipelineCreateInput pipelineCreateInput() {
        return GitLabPipelineCreateInputBuilder.builder()
                .projectPath("x")
                .ref("x")
                .build();
    }

    static GitLabPipelineDestroyInput pipelineDestroyInput() {
        return GitLabPipelineDestroyInputBuilder.builder().id("x").build();
    }

    static GitLabPipelineDuoWorkflowLinksFilter pipelineDuoWorkflowLinksFilter() {
        return GitLabPipelineDuoWorkflowLinksFilterBuilder.builder().build();
    }

    static GitLabPipelineExecutionSchedulePolicyTestRunInput pipelineExecutionSchedulePolicyTestRunInput() {
        return GitLabPipelineExecutionSchedulePolicyTestRunInputBuilder.builder()
                .policyId("x")
                .projectPath("x")
                .build();
    }

    static GitLabPipelineJobFilter pipelineJobFilter() {
        return GitLabPipelineJobFilterBuilder.builder().build();
    }

    static GitLabPipelineJobsFilter pipelineJobsFilter() {
        return GitLabPipelineJobsFilterBuilder.builder().build();
    }

    static GitLabPipelineRetryInput pipelineRetryInput() {
        return GitLabPipelineRetryInputBuilder.builder().id("x").build();
    }

    static GitLabPipelineScheduleCreateInput pipelineScheduleCreateInput() {
        return GitLabPipelineScheduleCreateInputBuilder.builder()
                .projectPath("x")
                .description("x")
                .cron("x")
                .ref("x")
                .build();
    }

    static GitLabPipelineScheduleDeleteInput pipelineScheduleDeleteInput() {
        return GitLabPipelineScheduleDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabPipelineSchedulePlayInput pipelineSchedulePlayInput() {
        return GitLabPipelineSchedulePlayInputBuilder.builder().id("x").build();
    }

    static GitLabPipelineScheduleTakeOwnershipInput pipelineScheduleTakeOwnershipInput() {
        return GitLabPipelineScheduleTakeOwnershipInputBuilder.builder().id("x").build();
    }

    static GitLabPipelineScheduleUpdateInput pipelineScheduleUpdateInput() {
        return GitLabPipelineScheduleUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabPipelineScheduleVariableInput pipelineScheduleVariableInput() {
        return GitLabPipelineScheduleVariableInputBuilder.builder()
                .key("x")
                .value("x")
                .variableType(GitLabCiVariableType.ENV_VAR)
                .build();
    }

    static GitLabPipelineSecurityReportFindingsFilter pipelineSecurityReportFindingsFilter() {
        return GitLabPipelineSecurityReportFindingsFilterBuilder.builder().build();
    }

    static GitLabPipelineShaFilter pipelineShaFilter() {
        return GitLabPipelineShaFilterBuilder.builder().build();
    }

    static GitLabPipelineTriggerCreateInput pipelineTriggerCreateInput() {
        return GitLabPipelineTriggerCreateInputBuilder.builder()
                .projectPath("x")
                .description("x")
                .build();
    }

    static GitLabPipelineTriggerDeleteInput pipelineTriggerDeleteInput() {
        return GitLabPipelineTriggerDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabPipelineTriggerUpdateInput pipelineTriggerUpdateInput() {
        return GitLabPipelineTriggerUpdateInputBuilder.builder()
                .id("x")
                .description("x")
                .build();
    }

    static GitLabPipelinesAggregationResponseDimensionsFinishedAtFilter
            pipelinesAggregationResponseDimensionsFinishedAtFilter() {
        return GitLabPipelinesAggregationResponseDimensionsFinishedAtFilterBuilder.builder()
                .build();
    }

    static GitLabPipelinesAggregationResponseDimensionsStartedAtFilter
            pipelinesAggregationResponseDimensionsStartedAtFilter() {
        return GitLabPipelinesAggregationResponseDimensionsStartedAtFilterBuilder.builder()
                .build();
    }

    static GitLabPipelinesAggregationResponseDurationMetricsQuantileFilter
            pipelinesAggregationResponseDurationMetricsQuantileFilter() {
        return GitLabPipelinesAggregationResponseDurationMetricsQuantileFilterBuilder.builder()
                .build();
    }

    static GitLabPipelinesAggregationResponseDurationQuantileFilter
            pipelinesAggregationResponseDurationQuantileFilter() {
        return GitLabPipelinesAggregationResponseDurationQuantileFilterBuilder.builder()
                .build();
    }

    static GitLabPipelinesAggregationResponseOutcomeRateFilter pipelinesAggregationResponseOutcomeRateFilter() {
        return GitLabPipelinesAggregationResponseOutcomeRateFilterBuilder.builder()
                .build();
    }

    static GitLabPipelinesAggregationResponseSourceRateFilter pipelinesAggregationResponseSourceRateFilter() {
        return GitLabPipelinesAggregationResponseSourceRateFilterBuilder.builder()
                .build();
    }

    static GitLabPipelinesAggregationResponseTotalCountFilter pipelinesAggregationResponseTotalCountFilter() {
        return GitLabPipelinesAggregationResponseTotalCountFilterBuilder.builder()
                .build();
    }

    static GitLabPipelinesAggregationScopeAggregatedFilter pipelinesAggregationScopeAggregatedFilter() {
        return GitLabPipelinesAggregationScopeAggregatedFilterBuilder.builder().build();
    }

    static GitLabPolicyStoreImpactFilter policyStoreImpactFilter() {
        return GitLabPolicyStoreImpactFilterBuilder.builder().build();
    }

    static GitLabPolicyStorePoliciesFilter policyStorePoliciesFilter() {
        return GitLabPolicyStorePoliciesFilterBuilder.builder().build();
    }

    static GitLabPolicyStorePolicyEvaluationsFilter policyStorePolicyEvaluationsFilter() {
        return GitLabPolicyStorePolicyEvaluationsFilterBuilder.builder().build();
    }

    static GitLabPrincipalInput principalInput() {
        return GitLabPrincipalInputBuilder.builder()
                .id(1)
                .type(GitLabPrincipalType.USER)
                .build();
    }

    static GitLabProcessUserBillablePromotionRequestInput processUserBillablePromotionRequestInput() {
        return GitLabProcessUserBillablePromotionRequestInputBuilder.builder()
                .userId("x")
                .status(GitLabMemberApprovalStatusType.APPROVED)
                .build();
    }

    static GitLabProgressFilterInput progressFilterInput() {
        return GitLabProgressFilterInputBuilder.builder().build();
    }

    static GitLabProjectAiAgentIdentitiesFilter projectAiAgentIdentitiesFilter() {
        return GitLabProjectAiAgentIdentitiesFilterBuilder.builder().build();
    }

    static GitLabProjectAiCatalogItemConsumerForItemFilter projectAiCatalogItemConsumerForItemFilter() {
        return GitLabProjectAiCatalogItemConsumerForItemFilterBuilder.builder().build();
    }

    static GitLabProjectAiCatalogItemFilter projectAiCatalogItemFilter() {
        return GitLabProjectAiCatalogItemFilterBuilder.builder().build();
    }

    static GitLabProjectAiCatalogItemsFilter projectAiCatalogItemsFilter() {
        return GitLabProjectAiCatalogItemsFilterBuilder.builder().build();
    }

    static GitLabProjectAiFlowTriggersFilter projectAiFlowTriggersFilter() {
        return GitLabProjectAiFlowTriggersFilterBuilder.builder().build();
    }

    static GitLabProjectAiGovernanceMetricsFilter projectAiGovernanceMetricsFilter() {
        return GitLabProjectAiGovernanceMetricsFilterBuilder.builder().build();
    }

    static GitLabProjectAiGovernanceSessionsFilter projectAiGovernanceSessionsFilter() {
        return GitLabProjectAiGovernanceSessionsFilterBuilder.builder().build();
    }

    static GitLabProjectAiGovernanceToolCallsFilter projectAiGovernanceToolCallsFilter() {
        return GitLabProjectAiGovernanceToolCallsFilterBuilder.builder().build();
    }

    static GitLabProjectAiMemoriesFilter projectAiMemoriesFilter() {
        return GitLabProjectAiMemoriesFilterBuilder.builder().build();
    }

    static GitLabProjectAiMetricsFilter projectAiMetricsFilter() {
        return GitLabProjectAiMetricsFilterBuilder.builder().build();
    }

    static GitLabProjectAiUserMetricsFilter projectAiUserMetricsFilter() {
        return GitLabProjectAiUserMetricsFilterBuilder.builder().build();
    }

    static GitLabProjectAlertManagementAlertFilter projectAlertManagementAlertFilter() {
        return GitLabProjectAlertManagementAlertFilterBuilder.builder().build();
    }

    static GitLabProjectAlertManagementAlertStatusCountsFilter projectAlertManagementAlertStatusCountsFilter() {
        return GitLabProjectAlertManagementAlertStatusCountsFilterBuilder.builder()
                .build();
    }

    static GitLabProjectAlertManagementAlertsFilter projectAlertManagementAlertsFilter() {
        return GitLabProjectAlertManagementAlertsFilterBuilder.builder().build();
    }

    static GitLabProjectAlertManagementHttpIntegrationsFilter projectAlertManagementHttpIntegrationsFilter() {
        return GitLabProjectAlertManagementHttpIntegrationsFilterBuilder.builder()
                .build();
    }

    static GitLabProjectAlertManagementIntegrationsFilter projectAlertManagementIntegrationsFilter() {
        return GitLabProjectAlertManagementIntegrationsFilterBuilder.builder().build();
    }

    static GitLabProjectApprovalPoliciesFilter projectApprovalPoliciesFilter() {
        return GitLabProjectApprovalPoliciesFilterBuilder.builder().build();
    }

    static GitLabProjectAscpComponentsFilter projectAscpComponentsFilter() {
        return GitLabProjectAscpComponentsFilterBuilder.builder().build();
    }

    static GitLabProjectAscpScansFilter projectAscpScansFilter() {
        return GitLabProjectAscpScansFilterBuilder.builder().build();
    }

    static GitLabProjectAutocompleteUsersFilter projectAutocompleteUsersFilter() {
        return GitLabProjectAutocompleteUsersFilterBuilder.builder().build();
    }

    static GitLabProjectAvailableDeployKeysFilter projectAvailableDeployKeysFilter() {
        return GitLabProjectAvailableDeployKeysFilterBuilder.builder().build();
    }

    static GitLabProjectBlobsRemoveInput projectBlobsRemoveInput() {
        return GitLabProjectBlobsRemoveInputBuilder.builder()
                .projectPath("x")
                .blobOids(List.of("x"))
                .build();
    }

    static GitLabProjectBoardsFilter projectBoardsFilter() {
        return GitLabProjectBoardsFilterBuilder.builder().build();
    }

    static GitLabProjectBranchRulesFilter projectBranchRulesFilter() {
        return GitLabProjectBranchRulesFilterBuilder.builder().build();
    }

    static GitLabProjectCiCdSettingsUpdateInput projectCiCdSettingsUpdateInput() {
        return GitLabProjectCiCdSettingsUpdateInputBuilder.builder()
                .fullPath("x")
                .build();
    }

    static GitLabProjectCiConfigVariablesFilter projectCiConfigVariablesFilter() {
        return GitLabProjectCiConfigVariablesFilterBuilder.builder().build();
    }

    static GitLabProjectCiPipelineCreationInputsFilter projectCiPipelineCreationInputsFilter() {
        return GitLabProjectCiPipelineCreationInputsFilterBuilder.builder().build();
    }

    static GitLabProjectCiVariablesFilter projectCiVariablesFilter() {
        return GitLabProjectCiVariablesFilterBuilder.builder().build();
    }

    static GitLabProjectClusterAgentFilter projectClusterAgentFilter() {
        return GitLabProjectClusterAgentFilterBuilder.builder().build();
    }

    static GitLabProjectClusterAgentsFilter projectClusterAgentsFilter() {
        return GitLabProjectClusterAgentsFilterBuilder.builder().build();
    }

    static GitLabProjectComplianceControlStatusFilter projectComplianceControlStatusFilter() {
        return GitLabProjectComplianceControlStatusFilterBuilder.builder().build();
    }

    static GitLabProjectComplianceControlStatusInput projectComplianceControlStatusInput() {
        return GitLabProjectComplianceControlStatusInputBuilder.builder().build();
    }

    static GitLabProjectComplianceFrameworksFilter projectComplianceFrameworksFilter() {
        return GitLabProjectComplianceFrameworksFilterBuilder.builder().build();
    }

    static GitLabProjectComplianceRequirementStatusesFilter projectComplianceRequirementStatusesFilter() {
        return GitLabProjectComplianceRequirementStatusesFilterBuilder.builder().build();
    }

    static GitLabProjectComplianceStandardsAdherenceFilter projectComplianceStandardsAdherenceFilter() {
        return GitLabProjectComplianceStandardsAdherenceFilterBuilder.builder().build();
    }

    static GitLabProjectComplianceViolationFilterInput projectComplianceViolationFilterInput() {
        return GitLabProjectComplianceViolationFilterInputBuilder.builder().build();
    }

    static GitLabProjectComplianceViolationNotesFilter projectComplianceViolationNotesFilter() {
        return GitLabProjectComplianceViolationNotesFilterBuilder.builder().build();
    }

    static GitLabProjectComponentsFilter projectComponentsFilter() {
        return GitLabProjectComponentsFilterBuilder.builder().build();
    }

    static GitLabProjectContainerRepositoriesFilter projectContainerRepositoriesFilter() {
        return GitLabProjectContainerRepositoriesFilterBuilder.builder().build();
    }

    static GitLabProjectCustomAttributeSetInput projectCustomAttributeSetInput() {
        return GitLabProjectCustomAttributeSetInputBuilder.builder()
                .projectPath("x")
                .key("x")
                .value("x")
                .build();
    }

    static GitLabProjectCustomizableDashboardVisualizationsFilter projectCustomizableDashboardVisualizationsFilter() {
        return GitLabProjectCustomizableDashboardVisualizationsFilterBuilder.builder()
                .build();
    }

    static GitLabProjectCustomizableDashboardsFilter projectCustomizableDashboardsFilter() {
        return GitLabProjectCustomizableDashboardsFilterBuilder.builder().build();
    }

    static GitLabProjectDastProfileFilter projectDastProfileFilter() {
        return GitLabProjectDastProfileFilterBuilder.builder().build();
    }

    static GitLabProjectDastProfilesFilter projectDastProfilesFilter() {
        return GitLabProjectDastProfilesFilterBuilder.builder().build();
    }

    static GitLabProjectDastSiteValidationsFilter projectDastSiteValidationsFilter() {
        return GitLabProjectDastSiteValidationsFilterBuilder.builder().build();
    }

    static GitLabProjectDataTransferFilter projectDataTransferFilter() {
        return GitLabProjectDataTransferFilterBuilder.builder().build();
    }

    static GitLabProjectDependenciesFilter projectDependenciesFilter() {
        return GitLabProjectDependenciesFilterBuilder.builder().build();
    }

    static GitLabProjectDependencyFirewallActivitySummaryFilter projectDependencyFirewallActivitySummaryFilter() {
        return GitLabProjectDependencyFirewallActivitySummaryFilterBuilder.builder()
                .build();
    }

    static GitLabProjectDependencyFirewallRuleActivityFilter projectDependencyFirewallRuleActivityFilter() {
        return GitLabProjectDependencyFirewallRuleActivityFilterBuilder.builder()
                .build();
    }

    static GitLabProjectDependencyPathsFilter projectDependencyPathsFilter() {
        return GitLabProjectDependencyPathsFilterBuilder.builder().build();
    }

    static GitLabProjectDependencyTrackedRefsFilter projectDependencyTrackedRefsFilter() {
        return GitLabProjectDependencyTrackedRefsFilterBuilder.builder().build();
    }

    static GitLabProjectDuoWorkflowSessionArtifactsFilter projectDuoWorkflowSessionArtifactsFilter() {
        return GitLabProjectDuoWorkflowSessionArtifactsFilterBuilder.builder().build();
    }

    static GitLabProjectDuoWorkflowWorkflowsFilter projectDuoWorkflowWorkflowsFilter() {
        return GitLabProjectDuoWorkflowWorkflowsFilterBuilder.builder().build();
    }

    static GitLabProjectEnvironmentFilter projectEnvironmentFilter() {
        return GitLabProjectEnvironmentFilterBuilder.builder().build();
    }

    static GitLabProjectEnvironmentsFilter projectEnvironmentsFilter() {
        return GitLabProjectEnvironmentsFilterBuilder.builder().build();
    }

    static GitLabProjectForkDetailsFilter projectForkDetailsFilter() {
        return GitLabProjectForkDetailsFilterBuilder.builder().build();
    }

    static GitLabProjectForkTargetsFilter projectForkTargetsFilter() {
        return GitLabProjectForkTargetsFilterBuilder.builder().build();
    }

    static GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilter
            projectGitlabSubscriptionsPreviewBillableUserChangeFilter() {
        return GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder.builder()
                .build();
    }

    static GitLabProjectHookWebhookEventFilter projectHookWebhookEventFilter() {
        return GitLabProjectHookWebhookEventFilterBuilder.builder().build();
    }

    static GitLabProjectHookWebhookEventsFilter projectHookWebhookEventsFilter() {
        return GitLabProjectHookWebhookEventsFilterBuilder.builder().build();
    }

    static GitLabProjectIncidentManagementEscalationPoliciesFilter projectIncidentManagementEscalationPoliciesFilter() {
        return GitLabProjectIncidentManagementEscalationPoliciesFilterBuilder.builder()
                .build();
    }

    static GitLabProjectIncidentManagementEscalationPolicyFilter projectIncidentManagementEscalationPolicyFilter() {
        return GitLabProjectIncidentManagementEscalationPolicyFilterBuilder.builder()
                .build();
    }

    static GitLabProjectIncidentManagementOncallSchedulesFilter projectIncidentManagementOncallSchedulesFilter() {
        return GitLabProjectIncidentManagementOncallSchedulesFilterBuilder.builder()
                .build();
    }

    static GitLabProjectInheritedCiVariablesFilter projectInheritedCiVariablesFilter() {
        return GitLabProjectInheritedCiVariablesFilterBuilder.builder().build();
    }

    static GitLabProjectIssueFilter projectIssueFilter() {
        return GitLabProjectIssueFilterBuilder.builder().build();
    }

    static GitLabProjectIssueStatusCountsFilter projectIssueStatusCountsFilter() {
        return GitLabProjectIssueStatusCountsFilterBuilder.builder().build();
    }

    static GitLabProjectIssuesFilter projectIssuesFilter() {
        return GitLabProjectIssuesFilterBuilder.builder().build();
    }

    static GitLabProjectIterationCadencesFilter projectIterationCadencesFilter() {
        return GitLabProjectIterationCadencesFilterBuilder.builder().build();
    }

    static GitLabProjectIterationsFilter projectIterationsFilter() {
        return GitLabProjectIterationsFilterBuilder.builder().build();
    }

    static GitLabProjectJobAnalyticsFilter projectJobAnalyticsFilter() {
        return GitLabProjectJobAnalyticsFilterBuilder.builder().build();
    }

    static GitLabProjectJobsFilter projectJobsFilter() {
        return GitLabProjectJobsFilterBuilder.builder().build();
    }

    static GitLabProjectLabelsFilter projectLabelsFilter() {
        return GitLabProjectLabelsFilterBuilder.builder().build();
    }

    static GitLabProjectMemberBulkUpdateInput projectMemberBulkUpdateInput() {
        return GitLabProjectMemberBulkUpdateInputBuilder.builder()
                .userIds(List.of("x"))
                .accessLevel(GitLabMemberAccessLevel.GUEST)
                .projectId("x")
                .build();
    }

    static GitLabProjectMemberRolesFilter projectMemberRolesFilter() {
        return GitLabProjectMemberRolesFilterBuilder.builder().build();
    }

    static GitLabProjectMergeRequestsFilter projectMergeRequestsFilter() {
        return GitLabProjectMergeRequestsFilterBuilder.builder().build();
    }

    static GitLabProjectMergeTrainsFilter projectMergeTrainsFilter() {
        return GitLabProjectMergeTrainsFilterBuilder.builder().build();
    }

    static GitLabProjectMilestonesFilter projectMilestonesFilter() {
        return GitLabProjectMilestonesFilterBuilder.builder().build();
    }

    static GitLabProjectMlExperimentsFilter projectMlExperimentsFilter() {
        return GitLabProjectMlExperimentsFilterBuilder.builder().build();
    }

    static GitLabProjectMlModelsFilter projectMlModelsFilter() {
        return GitLabProjectMlModelsFilterBuilder.builder().build();
    }

    static GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilter
            projectNamespaceMarkdownPathsAutocompleteSourcesPathFilter() {
        return GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder.builder()
                .build();
    }

    static GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilter
            projectNamespaceMarkdownPathsMarkdownPreviewPathFilter() {
        return GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder.builder()
                .build();
    }

    static GitLabProjectNestedEnvironmentsFilter projectNestedEnvironmentsFilter() {
        return GitLabProjectNestedEnvironmentsFilterBuilder.builder().build();
    }

    static GitLabProjectNewMergeRequestPipelinesFilter projectNewMergeRequestPipelinesFilter() {
        return GitLabProjectNewMergeRequestPipelinesFilterBuilder.builder().build();
    }

    static GitLabProjectObservabilityLogsLinksFilter projectObservabilityLogsLinksFilter() {
        return GitLabProjectObservabilityLogsLinksFilterBuilder.builder().build();
    }

    static GitLabProjectObservabilityMetricsLinksFilter projectObservabilityMetricsLinksFilter() {
        return GitLabProjectObservabilityMetricsLinksFilterBuilder.builder().build();
    }

    static GitLabProjectObservabilityTracesLinksFilter projectObservabilityTracesLinksFilter() {
        return GitLabProjectObservabilityTracesLinksFilterBuilder.builder().build();
    }

    static GitLabProjectPackagesFilter projectPackagesFilter() {
        return GitLabProjectPackagesFilterBuilder.builder().build();
    }

    static GitLabProjectPagesDeploymentsFilter projectPagesDeploymentsFilter() {
        return GitLabProjectPagesDeploymentsFilterBuilder.builder().build();
    }

    static GitLabProjectPathLocksFilter projectPathLocksFilter() {
        return GitLabProjectPathLocksFilterBuilder.builder().build();
    }

    static GitLabProjectPipelineAnalyticsFilter projectPipelineAnalyticsFilter() {
        return GitLabProjectPipelineAnalyticsFilterBuilder.builder().build();
    }

    static GitLabProjectPipelineCountsFilter projectPipelineCountsFilter() {
        return GitLabProjectPipelineCountsFilterBuilder.builder().build();
    }

    static GitLabProjectPipelineExecutionPoliciesFilter projectPipelineExecutionPoliciesFilter() {
        return GitLabProjectPipelineExecutionPoliciesFilterBuilder.builder().build();
    }

    static GitLabProjectPipelineExecutionSchedulePoliciesFilter projectPipelineExecutionSchedulePoliciesFilter() {
        return GitLabProjectPipelineExecutionSchedulePoliciesFilterBuilder.builder()
                .build();
    }

    static GitLabProjectPipelineFilter projectPipelineFilter() {
        return GitLabProjectPipelineFilterBuilder.builder().build();
    }

    static GitLabProjectPipelineSchedulesFilter projectPipelineSchedulesFilter() {
        return GitLabProjectPipelineSchedulesFilterBuilder.builder().build();
    }

    static GitLabProjectPipelinesFilter projectPipelinesFilter() {
        return GitLabProjectPipelinesFilterBuilder.builder().build();
    }

    static GitLabProjectProjectMembersFilter projectProjectMembersFilter() {
        return GitLabProjectProjectMembersFilterBuilder.builder().build();
    }

    static GitLabProjectReleasesFilter projectReleasesFilter() {
        return GitLabProjectReleasesFilterBuilder.builder().build();
    }

    static GitLabProjectRequirementComplianceStatusInput projectRequirementComplianceStatusInput() {
        return GitLabProjectRequirementComplianceStatusInputBuilder.builder().build();
    }

    static GitLabProjectRequirementFilter projectRequirementFilter() {
        return GitLabProjectRequirementFilterBuilder.builder().build();
    }

    static GitLabProjectRequirementsFilter projectRequirementsFilter() {
        return GitLabProjectRequirementsFilterBuilder.builder().build();
    }

    static GitLabProjectRunnersFilter projectRunnersFilter() {
        return GitLabProjectRunnersFilterBuilder.builder().build();
    }

    static GitLabProjectSavedReplyCreateInput projectSavedReplyCreateInput() {
        return GitLabProjectSavedReplyCreateInputBuilder.builder()
                .name("x")
                .content("x")
                .projectId("x")
                .build();
    }

    static GitLabProjectSavedReplyDestroyInput projectSavedReplyDestroyInput() {
        return GitLabProjectSavedReplyDestroyInputBuilder.builder().id("x").build();
    }

    static GitLabProjectSavedReplyUpdateInput projectSavedReplyUpdateInput() {
        return GitLabProjectSavedReplyUpdateInputBuilder.builder()
                .name("x")
                .content("x")
                .id("x")
                .build();
    }

    static GitLabProjectScanExecutionPoliciesFilter projectScanExecutionPoliciesFilter() {
        return GitLabProjectScanExecutionPoliciesFilterBuilder.builder().build();
    }

    static GitLabProjectScanResultPoliciesFilter projectScanResultPoliciesFilter() {
        return GitLabProjectScanResultPoliciesFilterBuilder.builder().build();
    }

    static GitLabProjectSecretCreateFromLeakedTokenInput projectSecretCreateFromLeakedTokenInput() {
        return GitLabProjectSecretCreateFromLeakedTokenInputBuilder.builder()
                .vulnerabilityId("x")
                .name("x")
                .build();
    }

    static GitLabProjectSecretCreateInput projectSecretCreateInput() {
        return GitLabProjectSecretCreateInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .secret("x")
                .environment("x")
                .branch("x")
                .build();
    }

    static GitLabProjectSecretDeleteInput projectSecretDeleteInput() {
        return GitLabProjectSecretDeleteInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .build();
    }

    static GitLabProjectSecretUpdateInput projectSecretUpdateInput() {
        return GitLabProjectSecretUpdateInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .metadataCas(1)
                .build();
    }

    static GitLabProjectSecretsManagerDeprovisionInput projectSecretsManagerDeprovisionInput() {
        return GitLabProjectSecretsManagerDeprovisionInputBuilder.builder()
                .projectPath("x")
                .build();
    }

    static GitLabProjectSecretsManagerInitializeInput projectSecretsManagerInitializeInput() {
        return GitLabProjectSecretsManagerInitializeInputBuilder.builder()
                .projectPath("x")
                .build();
    }

    static GitLabProjectSecretsPermissionDeleteInput projectSecretsPermissionDeleteInput() {
        return GitLabProjectSecretsPermissionDeleteInputBuilder.builder()
                .projectPath("x")
                .principal(GitLabPrincipalInputBuilder.builder()
                        .id(1)
                        .type(GitLabPrincipalType.USER)
                        .build())
                .build();
    }

    static GitLabProjectSecretsPermissionUpdateInput projectSecretsPermissionUpdateInput() {
        return GitLabProjectSecretsPermissionUpdateInputBuilder.builder()
                .projectPath("x")
                .principal(GitLabPrincipalInputBuilder.builder()
                        .id(1)
                        .type(GitLabPrincipalType.USER)
                        .build())
                .actions(List.of(GitLabSecretsManagementAction.READ))
                .build();
    }

    static GitLabProjectSecurityExclusionCreateInput projectSecurityExclusionCreateInput() {
        return GitLabProjectSecurityExclusionCreateInputBuilder.builder()
                .projectPath("x")
                .type(GitLabExclusionTypeEnum.PATH)
                .scanner(GitLabExclusionScannerEnum.SECRET_PUSH_PROTECTION)
                .value("x")
                .active(true)
                .build();
    }

    static GitLabProjectSecurityExclusionDeleteInput projectSecurityExclusionDeleteInput() {
        return GitLabProjectSecurityExclusionDeleteInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabProjectSecurityExclusionFilter projectSecurityExclusionFilter() {
        return GitLabProjectSecurityExclusionFilterBuilder.builder().build();
    }

    static GitLabProjectSecurityExclusionUpdateInput projectSecurityExclusionUpdateInput() {
        return GitLabProjectSecurityExclusionUpdateInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabProjectSecurityExclusionsFilter projectSecurityExclusionsFilter() {
        return GitLabProjectSecurityExclusionsFilterBuilder.builder().build();
    }

    static GitLabProjectSecurityMetricsFilter projectSecurityMetricsFilter() {
        return GitLabProjectSecurityMetricsFilterBuilder.builder().build();
    }

    static GitLabProjectSecurityPoliciesFilter projectSecurityPoliciesFilter() {
        return GitLabProjectSecurityPoliciesFilterBuilder.builder().build();
    }

    static GitLabProjectSecurityPolicyEligibleProjectsFilter projectSecurityPolicyEligibleProjectsFilter() {
        return GitLabProjectSecurityPolicyEligibleProjectsFilterBuilder.builder()
                .build();
    }

    static GitLabProjectSecurityPolicyProjectLinkedGroupsFilter projectSecurityPolicyProjectLinkedGroupsFilter() {
        return GitLabProjectSecurityPolicyProjectLinkedGroupsFilterBuilder.builder()
                .build();
    }

    static GitLabProjectSecurityPolicyProjectSuggestionsFilter projectSecurityPolicyProjectSuggestionsFilter() {
        return GitLabProjectSecurityPolicyProjectSuggestionsFilterBuilder.builder()
                .build();
    }

    static GitLabProjectSecurityTrackedRefsFilter projectSecurityTrackedRefsFilter() {
        return GitLabProjectSecurityTrackedRefsFilterBuilder.builder().build();
    }

    static GitLabProjectSecurityTrainingProvidersFilter projectSecurityTrainingProvidersFilter() {
        return GitLabProjectSecurityTrainingProvidersFilterBuilder.builder().build();
    }

    static GitLabProjectSecurityTrainingUrlsFilter projectSecurityTrainingUrlsFilter() {
        return GitLabProjectSecurityTrainingUrlsFilterBuilder.builder().build();
    }

    static GitLabProjectServicesFilter projectServicesFilter() {
        return GitLabProjectServicesFilterBuilder.builder().build();
    }

    static GitLabProjectSetComplianceFrameworkInput projectSetComplianceFrameworkInput() {
        return GitLabProjectSetComplianceFrameworkInputBuilder.builder()
                .projectId("x")
                .build();
    }

    static GitLabProjectSetContinuousVulnerabilityScanningInput projectSetContinuousVulnerabilityScanningInput() {
        return GitLabProjectSetContinuousVulnerabilityScanningInputBuilder.builder()
                .projectPath("x")
                .enable(true)
                .build();
    }

    static GitLabProjectSetLockedInput projectSetLockedInput() {
        return GitLabProjectSetLockedInputBuilder.builder()
                .projectPath("x")
                .filePath("x")
                .lock(true)
                .build();
    }

    static GitLabProjectSettingsUpdateInput projectSettingsUpdateInput() {
        return GitLabProjectSettingsUpdateInputBuilder.builder().fullPath("x").build();
    }

    static GitLabProjectSnippetsFilter projectSnippetsFilter() {
        return GitLabProjectSnippetsFilterBuilder.builder().build();
    }

    static GitLabProjectSourcedMergeRequestsFilter projectSourcedMergeRequestsFilter() {
        return GitLabProjectSourcedMergeRequestsFilterBuilder.builder().build();
    }

    static GitLabProjectSubscriptionCreateInput projectSubscriptionCreateInput() {
        return GitLabProjectSubscriptionCreateInputBuilder.builder()
                .projectPath("x")
                .upstreamPath("x")
                .build();
    }

    static GitLabProjectSubscriptionDeleteInput projectSubscriptionDeleteInput() {
        return GitLabProjectSubscriptionDeleteInputBuilder.builder()
                .subscriptionId("x")
                .build();
    }

    static GitLabProjectSyncForkInput projectSyncForkInput() {
        return GitLabProjectSyncForkInputBuilder.builder()
                .projectPath("x")
                .targetBranch("x")
                .build();
    }

    static GitLabProjectTargetBranchRuleCreateInput projectTargetBranchRuleCreateInput() {
        return GitLabProjectTargetBranchRuleCreateInputBuilder.builder()
                .projectId("x")
                .name("x")
                .targetBranch("x")
                .build();
    }

    static GitLabProjectTargetBranchRuleDestroyInput projectTargetBranchRuleDestroyInput() {
        return GitLabProjectTargetBranchRuleDestroyInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabProjectTextReplaceInput projectTextReplaceInput() {
        return GitLabProjectTextReplaceInputBuilder.builder()
                .projectPath("x")
                .replacements(List.of("x"))
                .build();
    }

    static GitLabProjectTimelogsFilter projectTimelogsFilter() {
        return GitLabProjectTimelogsFilterBuilder.builder().build();
    }

    static GitLabProjectTrackedContextInput projectTrackedContextInput() {
        return GitLabProjectTrackedContextInputBuilder.builder()
                .name("x")
                .type(GitLabProjectTrackedContext.BRANCH)
                .build();
    }

    static GitLabProjectTransferInput projectTransferInput() {
        return GitLabProjectTransferInputBuilder.builder()
                .id("x")
                .namespaceId("x")
                .build();
    }

    static GitLabProjectUnprotectedBranchesFilter projectUnprotectedBranchesFilter() {
        return GitLabProjectUnprotectedBranchesFilterBuilder.builder().build();
    }

    static GitLabProjectUpdateComplianceFrameworksInput projectUpdateComplianceFrameworksInput() {
        return GitLabProjectUpdateComplianceFrameworksInputBuilder.builder()
                .projectId("x")
                .complianceFrameworkIds(List.of("x"))
                .build();
    }

    static GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilter
            projectValueStreamAnalyticsFlowMetricsCycleTimeFilter() {
        return GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder.builder()
                .build();
    }

    static GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilter
            projectValueStreamAnalyticsFlowMetricsIssueCountFilter() {
        return GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder.builder()
                .build();
    }

    static GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter
            projectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter() {
        return GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder.builder()
                .build();
    }

    static GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilter
            projectValueStreamAnalyticsFlowMetricsLeadTimeFilter() {
        return GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder.builder()
                .build();
    }

    static GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilter
            projectValueStreamAnalyticsFlowMetricsTimeToMergeFilter() {
        return GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder.builder()
                .build();
    }

    static GitLabProjectValueStreamsFilter projectValueStreamsFilter() {
        return GitLabProjectValueStreamsFilterBuilder.builder().build();
    }

    static GitLabProjectVisibleForksFilter projectVisibleForksFilter() {
        return GitLabProjectVisibleForksFilterBuilder.builder().build();
    }

    static GitLabProjectVulnerabilitiesFilter projectVulnerabilitiesFilter() {
        return GitLabProjectVulnerabilitiesFilterBuilder.builder().build();
    }

    static GitLabProjectVulnerabilityManagementPoliciesFilter projectVulnerabilityManagementPoliciesFilter() {
        return GitLabProjectVulnerabilityManagementPoliciesFilterBuilder.builder()
                .build();
    }

    static GitLabProjectVulnerabilitySeveritiesCountFilter projectVulnerabilitySeveritiesCountFilter() {
        return GitLabProjectVulnerabilitySeveritiesCountFilterBuilder.builder().build();
    }

    static GitLabProjectVulnerabilityWorkflowExecutionFilter projectVulnerabilityWorkflowExecutionFilter() {
        return GitLabProjectVulnerabilityWorkflowExecutionFilterBuilder.builder()
                .build();
    }

    static GitLabProjectWikiPagesFilter projectWikiPagesFilter() {
        return GitLabProjectWikiPagesFilterBuilder.builder().build();
    }

    static GitLabProjectWorkItemStateCountsFilter projectWorkItemStateCountsFilter() {
        return GitLabProjectWorkItemStateCountsFilterBuilder.builder().build();
    }

    static GitLabProjectWorkItemTypesFilter projectWorkItemTypesFilter() {
        return GitLabProjectWorkItemTypesFilterBuilder.builder().build();
    }

    static GitLabProjectWorkItemsFilter projectWorkItemsFilter() {
        return GitLabProjectWorkItemsFilterBuilder.builder().build();
    }

    static GitLabPrometheusIntegrationCreateInput prometheusIntegrationCreateInput() {
        return GitLabPrometheusIntegrationCreateInputBuilder.builder()
                .projectPath("x")
                .active(true)
                .build();
    }

    static GitLabPrometheusIntegrationResetTokenInput prometheusIntegrationResetTokenInput() {
        return GitLabPrometheusIntegrationResetTokenInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabPrometheusIntegrationUpdateInput prometheusIntegrationUpdateInput() {
        return GitLabPrometheusIntegrationUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabPromoteToEpicInput promoteToEpicInput() {
        return GitLabPromoteToEpicInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();
    }

    static GitLabPushAccessLevelInput pushAccessLevelInput() {
        return GitLabPushAccessLevelInputBuilder.builder().build();
    }

    static GitLabQueryAddOnPurchasesFilter queryAddOnPurchasesFilter() {
        return GitLabQueryAddOnPurchasesFilterBuilder.builder().build();
    }

    static GitLabQueryAdminDuoAvailabilityNamespacesFilter queryAdminDuoAvailabilityNamespacesFilter() {
        return GitLabQueryAdminDuoAvailabilityNamespacesFilterBuilder.builder().build();
    }

    static GitLabQueryAdminGroupsFilter queryAdminGroupsFilter() {
        return GitLabQueryAdminGroupsFilterBuilder.builder().build();
    }

    static GitLabQueryAdminMemberRoleFilter queryAdminMemberRoleFilter() {
        return GitLabQueryAdminMemberRoleFilterBuilder.builder().build();
    }

    static GitLabQueryAdminMemberRolesFilter queryAdminMemberRolesFilter() {
        return GitLabQueryAdminMemberRolesFilterBuilder.builder().build();
    }

    static GitLabQueryAdminProjectsFilter queryAdminProjectsFilter() {
        return GitLabQueryAdminProjectsFilterBuilder.builder().build();
    }

    static GitLabQueryAiCatalogConfiguredItemsFilter queryAiCatalogConfiguredItemsFilter() {
        return GitLabQueryAiCatalogConfiguredItemsFilterBuilder.builder().build();
    }

    static GitLabQueryAiCatalogCustomAndFoundationalItemsFilter queryAiCatalogCustomAndFoundationalItemsFilter() {
        return GitLabQueryAiCatalogCustomAndFoundationalItemsFilterBuilder.builder()
                .build();
    }

    static GitLabQueryAiCatalogItemFilter queryAiCatalogItemFilter() {
        return GitLabQueryAiCatalogItemFilterBuilder.builder().build();
    }

    static GitLabQueryAiCatalogItemVersionsFilter queryAiCatalogItemVersionsFilter() {
        return GitLabQueryAiCatalogItemVersionsFilterBuilder.builder().build();
    }

    static GitLabQueryAiCatalogItemsFilter queryAiCatalogItemsFilter() {
        return GitLabQueryAiCatalogItemsFilterBuilder.builder().build();
    }

    static GitLabQueryAiChatAvailableModelsFilter queryAiChatAvailableModelsFilter() {
        return GitLabQueryAiChatAvailableModelsFilterBuilder.builder().build();
    }

    static GitLabQueryAiChatContextPresetsFilter queryAiChatContextPresetsFilter() {
        return GitLabQueryAiChatContextPresetsFilterBuilder.builder().build();
    }

    static GitLabQueryAiChatIncludedProjectsFilter queryAiChatIncludedProjectsFilter() {
        return GitLabQueryAiChatIncludedProjectsFilterBuilder.builder().build();
    }

    static GitLabQueryAiConversationThreadsFilter queryAiConversationThreadsFilter() {
        return GitLabQueryAiConversationThreadsFilterBuilder.builder().build();
    }

    static GitLabQueryAiDomainSettingsFilter queryAiDomainSettingsFilter() {
        return GitLabQueryAiDomainSettingsFilterBuilder.builder().build();
    }

    static GitLabQueryAiFeatureSettingsFilter queryAiFeatureSettingsFilter() {
        return GitLabQueryAiFeatureSettingsFilterBuilder.builder().build();
    }

    static GitLabQueryAiFlowsMetadataFilter queryAiFlowsMetadataFilter() {
        return GitLabQueryAiFlowsMetadataFilterBuilder.builder().build();
    }

    static GitLabQueryAiFoundationalChatAgentsFilter queryAiFoundationalChatAgentsFilter() {
        return GitLabQueryAiFoundationalChatAgentsFilterBuilder.builder().build();
    }

    static GitLabQueryAiMessagesFilter queryAiMessagesFilter() {
        return GitLabQueryAiMessagesFilterBuilder.builder().build();
    }

    static GitLabQueryAiModelBoundaryFilter queryAiModelBoundaryFilter() {
        return GitLabQueryAiModelBoundaryFilterBuilder.builder().build();
    }

    static GitLabQueryAiSelfHostedModelsFilter queryAiSelfHostedModelsFilter() {
        return GitLabQueryAiSelfHostedModelsFilterBuilder.builder().build();
    }

    static GitLabQueryAiToolRulesFilter queryAiToolRulesFilter() {
        return GitLabQueryAiToolRulesFilterBuilder.builder().build();
    }

    static GitLabQueryArtifactCentralRoleAssignmentsFilter queryArtifactCentralRoleAssignmentsFilter() {
        return GitLabQueryArtifactCentralRoleAssignmentsFilterBuilder.builder().build();
    }

    static GitLabQueryArtifactCentralRoleGroupImportPreviewFilter queryArtifactCentralRoleGroupImportPreviewFilter() {
        return GitLabQueryArtifactCentralRoleGroupImportPreviewFilterBuilder.builder()
                .build();
    }

    static GitLabQueryArtifactRegistryRoleAssignmentsFilter queryArtifactRegistryRoleAssignmentsFilter() {
        return GitLabQueryArtifactRegistryRoleAssignmentsFilterBuilder.builder().build();
    }

    static GitLabQueryBlobSearchFilter queryBlobSearchFilter() {
        return GitLabQueryBlobSearchFilterBuilder.builder().build();
    }

    static GitLabQueryBoardListFilter queryBoardListFilter() {
        return GitLabQueryBoardListFilterBuilder.builder().build();
    }

    static GitLabQueryCiCatalogBundledResourcesFilter queryCiCatalogBundledResourcesFilter() {
        return GitLabQueryCiCatalogBundledResourcesFilterBuilder.builder().build();
    }

    static GitLabQueryCiCatalogResourceFilter queryCiCatalogResourceFilter() {
        return GitLabQueryCiCatalogResourceFilterBuilder.builder().build();
    }

    static GitLabQueryCiCatalogResourcesFilter queryCiCatalogResourcesFilter() {
        return GitLabQueryCiCatalogResourcesFilterBuilder.builder().build();
    }

    static GitLabQueryCiConfigFilter queryCiConfigFilter() {
        return GitLabQueryCiConfigFilterBuilder.builder().build();
    }

    static GitLabQueryCiDedicatedHostedRunnerUsageFilter queryCiDedicatedHostedRunnerUsageFilter() {
        return GitLabQueryCiDedicatedHostedRunnerUsageFilterBuilder.builder().build();
    }

    static GitLabQueryCiMinutesProjectMonthlyUsageFilter queryCiMinutesProjectMonthlyUsageFilter() {
        return GitLabQueryCiMinutesProjectMonthlyUsageFilterBuilder.builder().build();
    }

    static GitLabQueryCiMinutesUsageFilter queryCiMinutesUsageFilter() {
        return GitLabQueryCiMinutesUsageFilterBuilder.builder().build();
    }

    static GitLabQueryCiQueueingHistoryFilter queryCiQueueingHistoryFilter() {
        return GitLabQueryCiQueueingHistoryFilterBuilder.builder().build();
    }

    static GitLabQueryCiVariablesFilter queryCiVariablesFilter() {
        return GitLabQueryCiVariablesFilterBuilder.builder().build();
    }

    static GitLabQueryComplianceFrameworkTemplatesFilter queryComplianceFrameworkTemplatesFilter() {
        return GitLabQueryComplianceFrameworkTemplatesFilterBuilder.builder().build();
    }

    static GitLabQueryCustomDashboardsFilter queryCustomDashboardsFilter() {
        return GitLabQueryCustomDashboardsFilterBuilder.builder().build();
    }

    static GitLabQueryDevopsAdoptionEnabledNamespacesFilter queryDevopsAdoptionEnabledNamespacesFilter() {
        return GitLabQueryDevopsAdoptionEnabledNamespacesFilterBuilder.builder().build();
    }

    static GitLabQueryDuoChatUnavailableReasonFilter queryDuoChatUnavailableReasonFilter() {
        return GitLabQueryDuoChatUnavailableReasonFilterBuilder.builder().build();
    }

    static GitLabQueryDuoWorkflowWorkflowsFilter queryDuoWorkflowWorkflowsFilter() {
        return GitLabQueryDuoWorkflowWorkflowsFilterBuilder.builder().build();
    }

    static GitLabQueryEpicBoardListFilter queryEpicBoardListFilter() {
        return GitLabQueryEpicBoardListFilterBuilder.builder().build();
    }

    static GitLabQueryFrecentGroupsFilter queryFrecentGroupsFilter() {
        return GitLabQueryFrecentGroupsFilterBuilder.builder().build();
    }

    static GitLabQueryGeoNodeFilter queryGeoNodeFilter() {
        return GitLabQueryGeoNodeFilterBuilder.builder().build();
    }

    static GitLabQueryGitlabCreditsAvailableFilter queryGitlabCreditsAvailableFilter() {
        return GitLabQueryGitlabCreditsAvailableFilterBuilder.builder().build();
    }

    static GitLabQueryGitlabCreditsUnavailableReasonFilter queryGitlabCreditsUnavailableReasonFilter() {
        return GitLabQueryGitlabCreditsUnavailableReasonFilterBuilder.builder().build();
    }

    static GitLabQueryGroupsFilter queryGroupsFilter() {
        return GitLabQueryGroupsFilterBuilder.builder().build();
    }

    static GitLabQueryIssuesFilter queryIssuesFilter() {
        return GitLabQueryIssuesFilterBuilder.builder().build();
    }

    static GitLabQueryJobsFilter queryJobsFilter() {
        return GitLabQueryJobsFilterBuilder.builder().build();
    }

    static GitLabQueryMemberRoleFilter queryMemberRoleFilter() {
        return GitLabQueryMemberRoleFilterBuilder.builder().build();
    }

    static GitLabQueryMemberRolesFilter queryMemberRolesFilter() {
        return GitLabQueryMemberRolesFilterBuilder.builder().build();
    }

    static GitLabQueryMergeRequestsFilter queryMergeRequestsFilter() {
        return GitLabQueryMergeRequestsFilterBuilder.builder().build();
    }

    static GitLabQueryNamespaceSecurityProjectsFilter queryNamespaceSecurityProjectsFilter() {
        return GitLabQueryNamespaceSecurityProjectsFilterBuilder.builder().build();
    }

    static GitLabQueryOrganizationFilter queryOrganizationFilter() {
        return GitLabQueryOrganizationFilterBuilder.builder().build();
    }

    static GitLabQueryOrganizationsFilter queryOrganizationsFilter() {
        return GitLabQueryOrganizationsFilterBuilder.builder().build();
    }

    static GitLabQueryPackageMetadataAdvisoriesFilter queryPackageMetadataAdvisoriesFilter() {
        return GitLabQueryPackageMetadataAdvisoriesFilterBuilder.builder().build();
    }

    static GitLabQueryPackageMetadataAdvisoryFilter queryPackageMetadataAdvisoryFilter() {
        return GitLabQueryPackageMetadataAdvisoryFilterBuilder.builder().build();
    }

    static GitLabQueryProjectsFilter queryProjectsFilter() {
        return GitLabQueryProjectsFilterBuilder.builder().build();
    }

    static GitLabQueryRunnerSetupFilter queryRunnerSetupFilter() {
        return GitLabQueryRunnerSetupFilterBuilder.builder().build();
    }

    static GitLabQueryRunnerUsageByProjectFilter queryRunnerUsageByProjectFilter() {
        return GitLabQueryRunnerUsageByProjectFilterBuilder.builder().build();
    }

    static GitLabQueryRunnerUsageFilter queryRunnerUsageFilter() {
        return GitLabQueryRunnerUsageFilterBuilder.builder().build();
    }

    static GitLabQueryRunnersFilter queryRunnersFilter() {
        return GitLabQueryRunnersFilterBuilder.builder().build();
    }

    static GitLabQuerySelfManagedAddOnEligibleUsersFilter querySelfManagedAddOnEligibleUsersFilter() {
        return GitLabQuerySelfManagedAddOnEligibleUsersFilterBuilder.builder().build();
    }

    static GitLabQuerySnippetsFilter querySnippetsFilter() {
        return GitLabQuerySnippetsFilterBuilder.builder().build();
    }

    static GitLabQueryStandardRoleFilter queryStandardRoleFilter() {
        return GitLabQueryStandardRoleFilterBuilder.builder().build();
    }

    static GitLabQueryStandardRolesFilter queryStandardRolesFilter() {
        return GitLabQueryStandardRolesFilterBuilder.builder().build();
    }

    static GitLabQuerySubscriptionUsageFilter querySubscriptionUsageFilter() {
        return GitLabQuerySubscriptionUsageFilterBuilder.builder().build();
    }

    static GitLabQueryTimelogsFilter queryTimelogsFilter() {
        return GitLabQueryTimelogsFilterBuilder.builder().build();
    }

    static GitLabQueryTopicsFilter queryTopicsFilter() {
        return GitLabQueryTopicsFilterBuilder.builder().build();
    }

    static GitLabQueryTrialUsageFilter queryTrialUsageFilter() {
        return GitLabQueryTrialUsageFilterBuilder.builder().build();
    }

    static GitLabQueryUsageTrendsMeasurementsFilter queryUsageTrendsMeasurementsFilter() {
        return GitLabQueryUsageTrendsMeasurementsFilterBuilder.builder().build();
    }

    static GitLabQueryUserFilter queryUserFilter() {
        return GitLabQueryUserFilterBuilder.builder().build();
    }

    static GitLabQueryUsersFilter queryUsersFilter() {
        return GitLabQueryUsersFilterBuilder.builder().build();
    }

    static GitLabQueryVulnerabilitiesFilter queryVulnerabilitiesFilter() {
        return GitLabQueryVulnerabilitiesFilterBuilder.builder().build();
    }

    static GitLabQueryWikiPageFilter queryWikiPageFilter() {
        return GitLabQueryWikiPageFilterBuilder.builder().build();
    }

    static GitLabQueryWorkItemAllowedStatusesFilter queryWorkItemAllowedStatusesFilter() {
        return GitLabQueryWorkItemAllowedStatusesFilterBuilder.builder().build();
    }

    static GitLabQueryWorkItemsByReferenceFilter queryWorkItemsByReferenceFilter() {
        return GitLabQueryWorkItemsByReferenceFilterBuilder.builder().build();
    }

    static GitLabQueryWorkspacesFilter queryWorkspacesFilter() {
        return GitLabQueryWorkspacesFilterBuilder.builder().build();
    }

    static GitLabRefreshFindingTokenStatusInput refreshFindingTokenStatusInput() {
        return GitLabRefreshFindingTokenStatusInputBuilder.builder()
                .vulnerabilityId("x")
                .build();
    }

    static GitLabRefreshSecurityFindingTokenStatusInput refreshSecurityFindingTokenStatusInput() {
        return GitLabRefreshSecurityFindingTokenStatusInputBuilder.builder()
                .securityFindingUuid("x")
                .build();
    }

    static GitLabRefreshStandardsAdherenceChecksInput refreshStandardsAdherenceChecksInput() {
        return GitLabRefreshStandardsAdherenceChecksInputBuilder.builder()
                .groupPath("x")
                .build();
    }

    static GitLabRefreshVulnerabilityFindingTokenStatusInput refreshVulnerabilityFindingTokenStatusInput() {
        return GitLabRefreshVulnerabilityFindingTokenStatusInputBuilder.builder()
                .vulnerabilityId("x")
                .build();
    }

    static GitLabReleaseAssetLinkCreateInput releaseAssetLinkCreateInput() {
        return GitLabReleaseAssetLinkCreateInputBuilder.builder()
                .name("x")
                .url("x")
                .projectPath("x")
                .tagName("x")
                .build();
    }

    static GitLabReleaseAssetLinkDeleteInput releaseAssetLinkDeleteInput() {
        return GitLabReleaseAssetLinkDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabReleaseAssetLinkInput releaseAssetLinkInput() {
        return GitLabReleaseAssetLinkInputBuilder.builder().name("x").url("x").build();
    }

    static GitLabReleaseAssetLinkUpdateInput releaseAssetLinkUpdateInput() {
        return GitLabReleaseAssetLinkUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabReleaseAssetsInput releaseAssetsInput() {
        return GitLabReleaseAssetsInputBuilder.builder().build();
    }

    static GitLabReleaseCreateInput releaseCreateInput() {
        return GitLabReleaseCreateInputBuilder.builder()
                .projectPath("x")
                .tagName("x")
                .build();
    }

    static GitLabReleaseDeleteInput releaseDeleteInput() {
        return GitLabReleaseDeleteInputBuilder.builder()
                .projectPath("x")
                .tagName("x")
                .build();
    }

    static GitLabReleaseUpdateInput releaseUpdateInput() {
        return GitLabReleaseUpdateInputBuilder.builder()
                .projectPath("x")
                .tagName("x")
                .build();
    }

    static GitLabRemoveProjectFromSecurityDashboardInput removeProjectFromSecurityDashboardInput() {
        return GitLabRemoveProjectFromSecurityDashboardInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabRepositionImageDiffNoteInput repositionImageDiffNoteInput() {
        return GitLabRepositionImageDiffNoteInputBuilder.builder()
                .id("x")
                .position(GitLabUpdateDiffImagePositionInputBuilder.builder().build())
                .build();
    }

    static GitLabRepositoryBlobBlameFilter repositoryBlobBlameFilter() {
        return GitLabRepositoryBlobBlameFilterBuilder.builder().build();
    }

    static GitLabRepositoryBlobsFilter repositoryBlobsFilter() {
        return GitLabRepositoryBlobsFilterBuilder.builder().build();
    }

    static GitLabRepositoryCodeOwnersPathFilter repositoryCodeOwnersPathFilter() {
        return GitLabRepositoryCodeOwnersPathFilterBuilder.builder().build();
    }

    static GitLabRepositoryCommitsFilter repositoryCommitsFilter() {
        return GitLabRepositoryCommitsFilterBuilder.builder().build();
    }

    static GitLabRepositoryLastCommitFilter repositoryLastCommitFilter() {
        return GitLabRepositoryLastCommitFilterBuilder.builder().build();
    }

    static GitLabRepositoryPaginatedTreeFilter repositoryPaginatedTreeFilter() {
        return GitLabRepositoryPaginatedTreeFilterBuilder.builder().build();
    }

    static GitLabRepositoryTagsFilter repositoryTagsFilter() {
        return GitLabRepositoryTagsFilterBuilder.builder().build();
    }

    static GitLabRepositoryTreeFilter repositoryTreeFilter() {
        return GitLabRepositoryTreeFilterBuilder.builder().build();
    }

    static GitLabRepositoryValidateCodeownerFileFilter repositoryValidateCodeownerFileFilter() {
        return GitLabRepositoryValidateCodeownerFileFilterBuilder.builder().build();
    }

    static GitLabRequirementLegacyFilterInput requirementLegacyFilterInput() {
        return GitLabRequirementLegacyFilterInputBuilder.builder()
                .legacyIids(List.of("x"))
                .build();
    }

    static GitLabRequirementTestReportsFilter requirementTestReportsFilter() {
        return GitLabRequirementTestReportsFilterBuilder.builder().build();
    }

    static GitLabRestorePagesDeploymentInput restorePagesDeploymentInput() {
        return GitLabRestorePagesDeploymentInputBuilder.builder().id("x").build();
    }

    static GitLabResyncSecurityPoliciesInput resyncSecurityPoliciesInput() {
        return GitLabResyncSecurityPoliciesInputBuilder.builder().fullPath("x").build();
    }

    static GitLabRunnerAssignToProjectInput runnerAssignToProjectInput() {
        return GitLabRunnerAssignToProjectInputBuilder.builder()
                .runnerId("x")
                .projectPath("x")
                .build();
    }

    static GitLabRunnerBulkPauseInput runnerBulkPauseInput() {
        return GitLabRunnerBulkPauseInputBuilder.builder()
                .ids(List.of("x"))
                .paused(true)
                .build();
    }

    static GitLabRunnerCacheClearInput runnerCacheClearInput() {
        return GitLabRunnerCacheClearInputBuilder.builder().projectId("x").build();
    }

    static GitLabRunnerCreateInput runnerCreateInput() {
        return GitLabRunnerCreateInputBuilder.builder()
                .runnerType(GitLabCiRunnerType.INSTANCE_TYPE)
                .build();
    }

    static GitLabRunnerDeleteInput runnerDeleteInput() {
        return GitLabRunnerDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabRunnerUnassignFromProjectInput runnerUnassignFromProjectInput() {
        return GitLabRunnerUnassignFromProjectInputBuilder.builder()
                .runnerId("x")
                .projectPath("x")
                .build();
    }

    static GitLabRunnerUpdateInput runnerUpdateInput() {
        return GitLabRunnerUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabRunnersExportUsageInput runnersExportUsageInput() {
        return GitLabRunnersExportUsageInputBuilder.builder().build();
    }

    static GitLabRunnersRegistrationTokenResetInput runnersRegistrationTokenResetInput() {
        return GitLabRunnersRegistrationTokenResetInputBuilder.builder()
                .type(GitLabCiRunnerType.INSTANCE_TYPE)
                .build();
    }

    static GitLabSafeDisablePipelineVariablesInput safeDisablePipelineVariablesInput() {
        return GitLabSafeDisablePipelineVariablesInputBuilder.builder()
                .fullPath("x")
                .build();
    }

    static GitLabSastCiConfigurationAnalyzersEntityInput sastCiConfigurationAnalyzersEntityInput() {
        return GitLabSastCiConfigurationAnalyzersEntityInputBuilder.builder()
                .name("x")
                .enabled(true)
                .build();
    }

    static GitLabSastCiConfigurationEntityInput sastCiConfigurationEntityInput() {
        return GitLabSastCiConfigurationEntityInputBuilder.builder()
                .field("x")
                .defaultValue("x")
                .value("x")
                .build();
    }

    static GitLabSastCiConfigurationInput sastCiConfigurationInput() {
        return GitLabSastCiConfigurationInputBuilder.builder().build();
    }

    static GitLabSavedReplyCreateInput savedReplyCreateInput() {
        return GitLabSavedReplyCreateInputBuilder.builder()
                .name("x")
                .content("x")
                .build();
    }

    static GitLabSavedReplyDestroyInput savedReplyDestroyInput() {
        return GitLabSavedReplyDestroyInputBuilder.builder().id("x").build();
    }

    static GitLabSavedReplyUpdateInput savedReplyUpdateInput() {
        return GitLabSavedReplyUpdateInputBuilder.builder()
                .name("x")
                .content("x")
                .id("x")
                .build();
    }

    static GitLabScanExecutionPolicyCommitInput scanExecutionPolicyCommitInput() {
        return GitLabScanExecutionPolicyCommitInputBuilder.builder()
                .policyYaml("x")
                .operationMode(GitLabMutationOperationMode.REPLACE)
                .name("x")
                .build();
    }

    static GitLabSecretsManagerEnableAddOnInput secretsManagerEnableAddOnInput() {
        return GitLabSecretsManagerEnableAddOnInputBuilder.builder()
                .groupPath("x")
                .build();
    }

    static GitLabSecretsManagerInstanceEnableAddOnInput secretsManagerInstanceEnableAddOnInput() {
        return GitLabSecretsManagerInstanceEnableAddOnInputBuilder.builder().build();
    }

    static GitLabSecretsManagerInstanceRefreshEntitlementInput secretsManagerInstanceRefreshEntitlementInput() {
        return GitLabSecretsManagerInstanceRefreshEntitlementInputBuilder.builder()
                .build();
    }

    static GitLabSecretsManagerInstanceStartTrialInput secretsManagerInstanceStartTrialInput() {
        return GitLabSecretsManagerInstanceStartTrialInputBuilder.builder().build();
    }

    static GitLabSecretsManagerRefreshEntitlementInput secretsManagerRefreshEntitlementInput() {
        return GitLabSecretsManagerRefreshEntitlementInputBuilder.builder()
                .groupPath("x")
                .build();
    }

    static GitLabSecretsManagerStartTrialInput secretsManagerStartTrialInput() {
        return GitLabSecretsManagerStartTrialInputBuilder.builder()
                .groupPath("x")
                .build();
    }

    static GitLabSecurityAiFlowFeedbackCreateInput securityAiFlowFeedbackCreateInput() {
        return GitLabSecurityAiFlowFeedbackCreateInputBuilder.builder()
                .vulnerabilityId("x")
                .sentiment(GitLabSecurityAiFlowFeedbackSentiment.AGREE)
                .build();
    }

    static GitLabSecurityAttributeCreateInput securityAttributeCreateInput() {
        return GitLabSecurityAttributeCreateInputBuilder.builder()
                .attributes(List.of(GitLabSecurityAttributeInputBuilder.builder()
                        .name("x")
                        .description("x")
                        .color("x")
                        .build()))
                .categoryId("x")
                .namespaceId("x")
                .build();
    }

    static GitLabSecurityAttributeDestroyInput securityAttributeDestroyInput() {
        return GitLabSecurityAttributeDestroyInputBuilder.builder().id("x").build();
    }

    static GitLabSecurityAttributeInput securityAttributeInput() {
        return GitLabSecurityAttributeInputBuilder.builder()
                .name("x")
                .description("x")
                .color("x")
                .build();
    }

    static GitLabSecurityAttributeProjectUpdateInput securityAttributeProjectUpdateInput() {
        return GitLabSecurityAttributeProjectUpdateInputBuilder.builder()
                .projectId("x")
                .build();
    }

    static GitLabSecurityAttributeUpdateInput securityAttributeUpdateInput() {
        return GitLabSecurityAttributeUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabSecurityCategoryCreateInput securityCategoryCreateInput() {
        return GitLabSecurityCategoryCreateInputBuilder.builder()
                .name("x")
                .namespaceId("x")
                .build();
    }

    static GitLabSecurityCategoryDestroyInput securityCategoryDestroyInput() {
        return GitLabSecurityCategoryDestroyInputBuilder.builder().id("x").build();
    }

    static GitLabSecurityCategoryUpdateInput securityCategoryUpdateInput() {
        return GitLabSecurityCategoryUpdateInputBuilder.builder()
                .id("x")
                .namespaceId("x")
                .build();
    }

    static GitLabSecurityFindingConfirmInput securityFindingConfirmInput() {
        return GitLabSecurityFindingConfirmInputBuilder.builder()
                .projectPath("x")
                .uuid("x")
                .build();
    }

    static GitLabSecurityFindingCreateIssueInput securityFindingCreateIssueInput() {
        return GitLabSecurityFindingCreateIssueInputBuilder.builder()
                .uuid("x")
                .project("x")
                .build();
    }

    static GitLabSecurityFindingCreateMergeRequestInput securityFindingCreateMergeRequestInput() {
        return GitLabSecurityFindingCreateMergeRequestInputBuilder.builder()
                .uuid("x")
                .build();
    }

    static GitLabSecurityFindingCreateVulnerabilityInput securityFindingCreateVulnerabilityInput() {
        return GitLabSecurityFindingCreateVulnerabilityInputBuilder.builder()
                .uuid("x")
                .build();
    }

    static GitLabSecurityFindingDismissInput securityFindingDismissInput() {
        return GitLabSecurityFindingDismissInputBuilder.builder().uuid("x").build();
    }

    static GitLabSecurityFindingExternalIssueLinkCreateInput securityFindingExternalIssueLinkCreateInput() {
        return GitLabSecurityFindingExternalIssueLinkCreateInputBuilder.builder()
                .uuid("x")
                .linkType(GitLabVulnerabilityExternalIssueLinkType.CREATED)
                .project("x")
                .externalTracker(GitLabVulnerabilityExternalIssueLinkExternalTracker.JIRA)
                .build();
    }

    static GitLabSecurityFindingJiraIssueFormUrlCreateInput securityFindingJiraIssueFormUrlCreateInput() {
        return GitLabSecurityFindingJiraIssueFormUrlCreateInputBuilder.builder()
                .uuid("x")
                .project("x")
                .build();
    }

    static GitLabSecurityFindingResolveInput securityFindingResolveInput() {
        return GitLabSecurityFindingResolveInputBuilder.builder()
                .projectPath("x")
                .uuid("x")
                .build();
    }

    static GitLabSecurityFindingRevertToDetectedInput securityFindingRevertToDetectedInput() {
        return GitLabSecurityFindingRevertToDetectedInputBuilder.builder()
                .uuid("x")
                .build();
    }

    static GitLabSecurityFindingSeverityOverrideInput securityFindingSeverityOverrideInput() {
        return GitLabSecurityFindingSeverityOverrideInputBuilder.builder()
                .uuid("x")
                .severity(GitLabVulnerabilitySeverity.INFO)
                .build();
    }

    static GitLabSecurityMetricsMttrOverTimeFilter securityMetricsMttrOverTimeFilter() {
        return GitLabSecurityMetricsMttrOverTimeFilterBuilder.builder().build();
    }

    static GitLabSecurityMetricsRiskScoreFilter securityMetricsRiskScoreFilter() {
        return GitLabSecurityMetricsRiskScoreFilterBuilder.builder().build();
    }

    static GitLabSecurityMetricsVulnerabilitiesByAgeFilter securityMetricsVulnerabilitiesByAgeFilter() {
        return GitLabSecurityMetricsVulnerabilitiesByAgeFilterBuilder.builder().build();
    }

    static GitLabSecurityMetricsVulnerabilitiesByIdentifierFilter securityMetricsVulnerabilitiesByIdentifierFilter() {
        return GitLabSecurityMetricsVulnerabilitiesByIdentifierFilterBuilder.builder()
                .build();
    }

    static GitLabSecurityMetricsVulnerabilitiesOverTimeFilter securityMetricsVulnerabilitiesOverTimeFilter() {
        return GitLabSecurityMetricsVulnerabilitiesOverTimeFilterBuilder.builder()
                .build();
    }

    static GitLabSecurityMetricsVulnerabilitiesPerSeverityFilter securityMetricsVulnerabilitiesPerSeverityFilter() {
        return GitLabSecurityMetricsVulnerabilitiesPerSeverityFilterBuilder.builder()
                .build();
    }

    static GitLabSecurityPolicyProjectAssignInput securityPolicyProjectAssignInput() {
        return GitLabSecurityPolicyProjectAssignInputBuilder.builder()
                .securityPolicyProjectId("x")
                .build();
    }

    static GitLabSecurityPolicyProjectCreateAsyncInput securityPolicyProjectCreateAsyncInput() {
        return GitLabSecurityPolicyProjectCreateAsyncInputBuilder.builder()
                .fullPath("x")
                .build();
    }

    static GitLabSecurityPolicyProjectCreateInput securityPolicyProjectCreateInput() {
        return GitLabSecurityPolicyProjectCreateInputBuilder.builder().build();
    }

    static GitLabSecurityPolicyProjectUnassignInput securityPolicyProjectUnassignInput() {
        return GitLabSecurityPolicyProjectUnassignInputBuilder.builder().build();
    }

    static GitLabSecurityRefInput securityRefInput() {
        return GitLabSecurityRefInputBuilder.builder()
                .name("x")
                .refType(GitLabSecurityTrackedRefType.BRANCH)
                .build();
    }

    static GitLabSecurityRefsTrackInput securityRefsTrackInput() {
        return GitLabSecurityRefsTrackInputBuilder.builder()
                .projectPath("x")
                .refs(List.of(GitLabSecurityRefInputBuilder.builder()
                        .name("x")
                        .refType(GitLabSecurityTrackedRefType.BRANCH)
                        .build()))
                .build();
    }

    static GitLabSecurityRefsUntrackInput securityRefsUntrackInput() {
        return GitLabSecurityRefsUntrackInputBuilder.builder()
                .refIds(List.of("x"))
                .build();
    }

    static GitLabSecurityScanProfileAttachInput securityScanProfileAttachInput() {
        return GitLabSecurityScanProfileAttachInputBuilder.builder()
                .securityScanProfileId("x")
                .build();
    }

    static GitLabSecurityScanProfileAutoRemediationInput securityScanProfileAutoRemediationInput() {
        return GitLabSecurityScanProfileAutoRemediationInputBuilder.builder().build();
    }

    static GitLabSecurityScanProfileConfigurationInput securityScanProfileConfigurationInput() {
        return GitLabSecurityScanProfileConfigurationInputBuilder.builder().build();
    }

    static GitLabSecurityScanProfileCreateInput securityScanProfileCreateInput() {
        return GitLabSecurityScanProfileCreateInputBuilder.builder()
                .namespaceId("x")
                .scanType(GitLabSecurityScanProfileType.SAST)
                .name("x")
                .description("x")
                .triggers(List.of(GitLabSecurityScanProfileTriggerInputBuilder.builder()
                        .triggerType(GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE)
                        .build()))
                .build();
    }

    static GitLabSecurityScanProfileDeleteInput securityScanProfileDeleteInput() {
        return GitLabSecurityScanProfileDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabSecurityScanProfileDependencyScanningConfigurationInput
            securityScanProfileDependencyScanningConfigurationInput() {
        return GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder.builder()
                .build();
    }

    static GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInput
            securityScanProfileDependencyScanningPostProcessingConfigurationInput() {
        return GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInputBuilder.builder()
                .build();
    }

    static GitLabSecurityScanProfileDetachInput securityScanProfileDetachInput() {
        return GitLabSecurityScanProfileDetachInputBuilder.builder()
                .securityScanProfileId("x")
                .build();
    }

    static GitLabSecurityScanProfileRunInput securityScanProfileRunInput() {
        return GitLabSecurityScanProfileRunInputBuilder.builder()
                .projectPath("x")
                .build();
    }

    static GitLabSecurityScanProfileSastConfigurationInput securityScanProfileSastConfigurationInput() {
        return GitLabSecurityScanProfileSastConfigurationInputBuilder.builder().build();
    }

    static GitLabSecurityScanProfileSastFalsePositiveInput securityScanProfileSastFalsePositiveInput() {
        return GitLabSecurityScanProfileSastFalsePositiveInputBuilder.builder().build();
    }

    static GitLabSecurityScanProfileSastVulnerabilityResolutionInput
            securityScanProfileSastVulnerabilityResolutionInput() {
        return GitLabSecurityScanProfileSastVulnerabilityResolutionInputBuilder.builder()
                .build();
    }

    static GitLabSecurityScanProfileSecretDetectionConfigurationInput
            securityScanProfileSecretDetectionConfigurationInput() {
        return GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder.builder()
                .build();
    }

    static GitLabSecurityScanProfileSecretDetectionFalsePositiveInput
            securityScanProfileSecretDetectionFalsePositiveInput() {
        return GitLabSecurityScanProfileSecretDetectionFalsePositiveInputBuilder.builder()
                .build();
    }

    static GitLabSecurityScanProfileTriageAndRemediationConfigurationInput
            securityScanProfileTriageAndRemediationConfigurationInput() {
        return GitLabSecurityScanProfileTriageAndRemediationConfigurationInputBuilder.builder()
                .build();
    }

    static GitLabSecurityScanProfileTriggerInput securityScanProfileTriggerInput() {
        return GitLabSecurityScanProfileTriggerInputBuilder.builder()
                .triggerType(GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE)
                .build();
    }

    static GitLabSecurityScanProfileUpdateInput securityScanProfileUpdateInput() {
        return GitLabSecurityScanProfileUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabSecurityScanProfileVulnerabilityEnrichmentInput securityScanProfileVulnerabilityEnrichmentInput() {
        return GitLabSecurityScanProfileVulnerabilityEnrichmentInputBuilder.builder()
                .build();
    }

    static GitLabSecurityTrainingUpdateInput securityTrainingUpdateInput() {
        return GitLabSecurityTrainingUpdateInputBuilder.builder()
                .projectPath("x")
                .providerId("x")
                .isEnabled(true)
                .build();
    }

    static GitLabSecurityUpdateTrackedContextQuotaInput securityUpdateTrackedContextQuotaInput() {
        return GitLabSecurityUpdateTrackedContextQuotaInputBuilder.builder()
                .organizationId("x")
                .quota(1)
                .build();
    }

    static GitLabSentryErrorCollectionErrorsFilter sentryErrorCollectionErrorsFilter() {
        return GitLabSentryErrorCollectionErrorsFilterBuilder.builder().build();
    }

    static GitLabSetContainerScanningForRegistryInput setContainerScanningForRegistryInput() {
        return GitLabSetContainerScanningForRegistryInputBuilder.builder()
                .namespacePath("x")
                .enable(true)
                .build();
    }

    static GitLabSetCvsForContainerScanningInput setCvsForContainerScanningInput() {
        return GitLabSetCvsForContainerScanningInputBuilder.builder()
                .projectPath("x")
                .enable(true)
                .build();
    }

    static GitLabSetCvsForDependencyScanningInput setCvsForDependencyScanningInput() {
        return GitLabSetCvsForDependencyScanningInputBuilder.builder()
                .projectPath("x")
                .enable(true)
                .build();
    }

    static GitLabSetGroupCustomAttributeInput setGroupCustomAttributeInput() {
        return GitLabSetGroupCustomAttributeInputBuilder.builder()
                .groupPath("x")
                .key("x")
                .value("x")
                .build();
    }

    static GitLabSetGroupSecretPushProtectionInput setGroupSecretPushProtectionInput() {
        return GitLabSetGroupSecretPushProtectionInputBuilder.builder()
                .secretPushProtectionEnabled(true)
                .namespacePath("x")
                .build();
    }

    static GitLabSetGroupValidityChecksInput setGroupValidityChecksInput() {
        return GitLabSetGroupValidityChecksInputBuilder.builder()
                .validityChecksEnabled(true)
                .namespacePath("x")
                .build();
    }

    static GitLabSetLicenseConfigurationSourceInput setLicenseConfigurationSourceInput() {
        return GitLabSetLicenseConfigurationSourceInputBuilder.builder()
                .projectPath("x")
                .source(GitLabSecurityPreferredLicenseSourceConfiguration.SBOM)
                .build();
    }

    static GitLabSetLicenseScanningForCyclonedxInput setLicenseScanningForCyclonedxInput() {
        return GitLabSetLicenseScanningForCyclonedxInputBuilder.builder()
                .projectPath("x")
                .enable(true)
                .build();
    }

    static GitLabSetPagesForceHttpsInput setPagesForceHttpsInput() {
        return GitLabSetPagesForceHttpsInputBuilder.builder()
                .value(true)
                .projectPath("x")
                .build();
    }

    static GitLabSetPagesUseUniqueDomainInput setPagesUseUniqueDomainInput() {
        return GitLabSetPagesUseUniqueDomainInputBuilder.builder()
                .value(true)
                .projectPath("x")
                .build();
    }

    static GitLabSetPreReceiveSecretDetectionInput setPreReceiveSecretDetectionInput() {
        return GitLabSetPreReceiveSecretDetectionInputBuilder.builder()
                .namespacePath("x")
                .enable(true)
                .build();
    }

    static GitLabSetSecretPushProtectionInput setSecretPushProtectionInput() {
        return GitLabSetSecretPushProtectionInputBuilder.builder()
                .namespacePath("x")
                .enable(true)
                .build();
    }

    static GitLabSetValidityChecksInput setValidityChecksInput() {
        return GitLabSetValidityChecksInputBuilder.builder()
                .namespacePath("x")
                .enable(true)
                .build();
    }

    static GitLabSnippetBlobActionInputType snippetBlobActionInputType() {
        return GitLabSnippetBlobActionInputTypeBuilder.builder()
                .action(GitLabSnippetBlobActionEnum.CREATE)
                .filePath("x")
                .build();
    }

    static GitLabSnippetBlobsFilter snippetBlobsFilter() {
        return GitLabSnippetBlobsFilterBuilder.builder().build();
    }

    static GitLabSnippetNotesFilter snippetNotesFilter() {
        return GitLabSnippetNotesFilterBuilder.builder().build();
    }

    static GitLabSpendProfileCreateInput spendProfileCreateInput() {
        return GitLabSpendProfileCreateInputBuilder.builder()
                .name("x")
                .sharedCapEnabled(true)
                .build();
    }

    static GitLabSpendProfileDeleteInput spendProfileDeleteInput() {
        return GitLabSpendProfileDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabSpendProfileMembersAddInput spendProfileMembersAddInput() {
        return GitLabSpendProfileMembersAddInputBuilder.builder()
                .id("x")
                .userIds(List.of("x"))
                .build();
    }

    static GitLabSpendProfileMembersRemoveInput spendProfileMembersRemoveInput() {
        return GitLabSpendProfileMembersRemoveInputBuilder.builder()
                .id("x")
                .userIds(List.of("x"))
                .build();
    }

    static GitLabSpendProfileUpdateInput spendProfileUpdateInput() {
        return GitLabSpendProfileUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabStarProjectInput starProjectInput() {
        return GitLabStarProjectInputBuilder.builder()
                .projectId("x")
                .starred(true)
                .build();
    }

    static GitLabStartVulnerabilityWorkflowInput startVulnerabilityWorkflowInput() {
        return GitLabStartVulnerabilityWorkflowInputBuilder.builder()
                .projectId("x")
                .workflow(GitLabVulnerabilityDuoWorkflow.SAST_FP_DETECTION_V1)
                .build();
    }

    static GitLabStatusMappingInput statusMappingInput() {
        return GitLabStatusMappingInputBuilder.builder()
                .oldStatusId("x")
                .newStatusId("x")
                .build();
    }

    static GitLabSubscriptionActivateInput subscriptionActivateInput() {
        return GitLabSubscriptionActivateInputBuilder.builder()
                .activationCode("x")
                .build();
    }

    static GitLabSubscriptionBudgetCapsUserOverridesFilter subscriptionBudgetCapsUserOverridesFilter() {
        return GitLabSubscriptionBudgetCapsUserOverridesFilterBuilder.builder().build();
    }

    static GitLabSubscriptionSpendProfileMembersFilter subscriptionSpendProfileMembersFilter() {
        return GitLabSubscriptionSpendProfileMembersFilterBuilder.builder().build();
    }

    static GitLabSubscriptionUsageDailyUsageFilter subscriptionUsageDailyUsageFilter() {
        return GitLabSubscriptionUsageDailyUsageFilterBuilder.builder().build();
    }

    static GitLabSubscriptionUsageUserEventsFilter subscriptionUsageUserEventsFilter() {
        return GitLabSubscriptionUsageUserEventsFilterBuilder.builder().build();
    }

    static GitLabSubscriptionUsageUserUsedFlowTypesFilter subscriptionUsageUserUsedFlowTypesFilter() {
        return GitLabSubscriptionUsageUserUsedFlowTypesFilterBuilder.builder().build();
    }

    static GitLabSubscriptionUsageUsersUsageUsersFilter subscriptionUsageUsersUsageUsersFilter() {
        return GitLabSubscriptionUsageUsersUsageUsersFilterBuilder.builder().build();
    }

    static GitLabTagCreateInput tagCreateInput() {
        return GitLabTagCreateInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .ref("x")
                .build();
    }

    static GitLabTagDeleteInput tagDeleteInput() {
        return GitLabTagDeleteInputBuilder.builder().projectPath("x").name("x").build();
    }

    static GitLabTaskListToggleInput taskListToggleInput() {
        return GitLabTaskListToggleInputBuilder.builder()
                .checked(true)
                .lineSource("x")
                .lineSourcepos("x")
                .build();
    }

    static GitLabTerraformStateDeleteInput terraformStateDeleteInput() {
        return GitLabTerraformStateDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabTerraformStateDeletePermanentlyInput terraformStateDeletePermanentlyInput() {
        return GitLabTerraformStateDeletePermanentlyInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabTerraformStateLockInput terraformStateLockInput() {
        return GitLabTerraformStateLockInputBuilder.builder().id("x").build();
    }

    static GitLabTerraformStateRestoreInput terraformStateRestoreInput() {
        return GitLabTerraformStateRestoreInputBuilder.builder().id("x").build();
    }

    static GitLabTerraformStateUnlockInput terraformStateUnlockInput() {
        return GitLabTerraformStateUnlockInputBuilder.builder().id("x").build();
    }

    static GitLabTimeframe timeframe() {
        return GitLabTimeframeBuilder.builder()
                .start(LocalDate.of(2024, 5, 1))
                .end(LocalDate.of(2024, 5, 1))
                .build();
    }

    static GitLabTimelineEventCreateInput timelineEventCreateInput() {
        return GitLabTimelineEventCreateInputBuilder.builder()
                .incidentId("x")
                .note("x")
                .occurredAt(Instant.parse("2024-05-01T10:15:30Z"))
                .build();
    }

    static GitLabTimelineEventDestroyInput timelineEventDestroyInput() {
        return GitLabTimelineEventDestroyInputBuilder.builder().id("x").build();
    }

    static GitLabTimelineEventPromoteFromNoteInput timelineEventPromoteFromNoteInput() {
        return GitLabTimelineEventPromoteFromNoteInputBuilder.builder()
                .noteId("x")
                .build();
    }

    static GitLabTimelineEventTagCreateInput timelineEventTagCreateInput() {
        return GitLabTimelineEventTagCreateInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .build();
    }

    static GitLabTimelineEventUpdateInput timelineEventUpdateInput() {
        return GitLabTimelineEventUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabTimelogCategoryCreateInput timelogCategoryCreateInput() {
        return GitLabTimelogCategoryCreateInputBuilder.builder()
                .namespaceId("x")
                .name("x")
                .build();
    }

    static GitLabTimelogCreateInput timelogCreateInput() {
        return GitLabTimelogCreateInputBuilder.builder()
                .timeSpent("x")
                .summary("x")
                .issuableId("x")
                .build();
    }

    static GitLabTimelogDeleteInput timelogDeleteInput() {
        return GitLabTimelogDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabTimestampRange timestampRange() {
        return GitLabTimestampRangeBuilder.builder()
                .start(Instant.parse("2024-05-01T10:15:30Z"))
                .end(Instant.parse("2024-05-01T10:15:30Z"))
                .build();
    }

    static GitLabTodoCreateInput todoCreateInput() {
        return GitLabTodoCreateInputBuilder.builder().targetId("x").build();
    }

    static GitLabTodoDeleteAllDoneInput todoDeleteAllDoneInput() {
        return GitLabTodoDeleteAllDoneInputBuilder.builder().build();
    }

    static GitLabTodoDeleteManyInput todoDeleteManyInput() {
        return GitLabTodoDeleteManyInputBuilder.builder().ids(List.of("x")).build();
    }

    static GitLabTodoMarkDoneInput todoMarkDoneInput() {
        return GitLabTodoMarkDoneInputBuilder.builder().id("x").build();
    }

    static GitLabTodoResolveManyInput todoResolveManyInput() {
        return GitLabTodoResolveManyInputBuilder.builder().ids(List.of("x")).build();
    }

    static GitLabTodoRestoreInput todoRestoreInput() {
        return GitLabTodoRestoreInputBuilder.builder().id("x").build();
    }

    static GitLabTodoRestoreManyInput todoRestoreManyInput() {
        return GitLabTodoRestoreManyInputBuilder.builder().ids(List.of("x")).build();
    }

    static GitLabTodoSnoozeInput todoSnoozeInput() {
        return GitLabTodoSnoozeInputBuilder.builder()
                .id("x")
                .snoozeUntil(Instant.parse("2024-05-01T10:15:30Z"))
                .build();
    }

    static GitLabTodoSnoozeManyInput todoSnoozeManyInput() {
        return GitLabTodoSnoozeManyInputBuilder.builder()
                .ids(List.of("x"))
                .snoozeUntil(Instant.parse("2024-05-01T10:15:30Z"))
                .build();
    }

    static GitLabTodoUnSnoozeInput todoUnSnoozeInput() {
        return GitLabTodoUnSnoozeInputBuilder.builder().id("x").build();
    }

    static GitLabTodoUnsnoozeManyInput todoUnsnoozeManyInput() {
        return GitLabTodoUnsnoozeManyInputBuilder.builder().ids(List.of("x")).build();
    }

    static GitLabTodosMarkAllDoneInput todosMarkAllDoneInput() {
        return GitLabTodosMarkAllDoneInputBuilder.builder().build();
    }

    static GitLabTrackingEventInput trackingEventInput() {
        return GitLabTrackingEventInputBuilder.builder()
                .action("x")
                .category("x")
                .build();
    }

    static GitLabTreeLastCommitFilter treeLastCommitFilter() {
        return GitLabTreeLastCommitFilterBuilder.builder().build();
    }

    static GitLabTrialUsersUsageUsersFilter trialUsersUsageUsersFilter() {
        return GitLabTrialUsersUsageUsersFilterBuilder.builder().build();
    }

    static GitLabUnionedEpicFilterInput unionedEpicFilterInput() {
        return GitLabUnionedEpicFilterInputBuilder.builder().build();
    }

    static GitLabUnionedIssueFilterInput unionedIssueFilterInput() {
        return GitLabUnionedIssueFilterInputBuilder.builder().build();
    }

    static GitLabUnionedMergeRequestFilterInput unionedMergeRequestFilterInput() {
        return GitLabUnionedMergeRequestFilterInputBuilder.builder().build();
    }

    static GitLabUnionedWorkItemFilterInput unionedWorkItemFilterInput() {
        return GitLabUnionedWorkItemFilterInputBuilder.builder().build();
    }

    static GitLabUnlinkProjectComplianceViolationIssueInput unlinkProjectComplianceViolationIssueInput() {
        return GitLabUnlinkProjectComplianceViolationIssueInputBuilder.builder()
                .violationId("x")
                .projectPath("x")
                .issueIid("x")
                .build();
    }

    static GitLabUpdateAiToolRuleInput updateAiToolRuleInput() {
        return GitLabUpdateAiToolRuleInputBuilder.builder()
                .fullPath("x")
                .toolId("x")
                .build();
    }

    static GitLabUpdateAlertStatusInput updateAlertStatusInput() {
        return GitLabUpdateAlertStatusInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .status(GitLabAlertManagementStatus.TRIGGERED)
                .build();
    }

    static GitLabUpdateBoardEpicUserPreferencesInput updateBoardEpicUserPreferencesInput() {
        return GitLabUpdateBoardEpicUserPreferencesInputBuilder.builder()
                .boardId("x")
                .epicId("x")
                .collapsed(true)
                .build();
    }

    static GitLabUpdateBoardInput updateBoardInput() {
        return GitLabUpdateBoardInputBuilder.builder().id("x").build();
    }

    static GitLabUpdateBoardListInput updateBoardListInput() {
        return GitLabUpdateBoardListInputBuilder.builder().listId("x").build();
    }

    static GitLabUpdateComplianceFrameworkInput updateComplianceFrameworkInput() {
        return GitLabUpdateComplianceFrameworkInputBuilder.builder()
                .id("x")
                .params(GitLabComplianceFrameworkInputBuilder.builder().build())
                .build();
    }

    static GitLabUpdateComplianceRequirementInput updateComplianceRequirementInput() {
        return GitLabUpdateComplianceRequirementInputBuilder.builder()
                .id("x")
                .params(GitLabComplianceRequirementInputBuilder.builder().build())
                .build();
    }

    static GitLabUpdateComplianceRequirementsControlInput updateComplianceRequirementsControlInput() {
        return GitLabUpdateComplianceRequirementsControlInputBuilder.builder()
                .id("x")
                .params(GitLabComplianceRequirementsControlInputBuilder.builder()
                        .name("x")
                        .build())
                .build();
    }

    static GitLabUpdateContainerExpirationPolicyInput updateContainerExpirationPolicyInput() {
        return GitLabUpdateContainerExpirationPolicyInputBuilder.builder()
                .projectPath("x")
                .build();
    }

    static GitLabUpdateContainerProtectionRepositoryRuleInput updateContainerProtectionRepositoryRuleInput() {
        return GitLabUpdateContainerProtectionRepositoryRuleInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabUpdateContainerProtectionTagRuleInput updateContainerProtectionTagRuleInput() {
        return GitLabUpdateContainerProtectionTagRuleInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabUpdateCustomDashboardInput updateCustomDashboardInput() {
        return GitLabUpdateCustomDashboardInputBuilder.builder().id("x").build();
    }

    static GitLabUpdateDependencyProxyImageTtlGroupPolicyInput updateDependencyProxyImageTtlGroupPolicyInput() {
        return GitLabUpdateDependencyProxyImageTtlGroupPolicyInputBuilder.builder()
                .groupPath("x")
                .build();
    }

    static GitLabUpdateDependencyProxyPackagesSettingsInput updateDependencyProxyPackagesSettingsInput() {
        return GitLabUpdateDependencyProxyPackagesSettingsInputBuilder.builder()
                .projectPath("x")
                .build();
    }

    static GitLabUpdateDependencyProxySettingsInput updateDependencyProxySettingsInput() {
        return GitLabUpdateDependencyProxySettingsInputBuilder.builder()
                .groupPath("x")
                .build();
    }

    static GitLabUpdateDiffImagePositionInput updateDiffImagePositionInput() {
        return GitLabUpdateDiffImagePositionInputBuilder.builder().build();
    }

    static GitLabUpdateDuoWorkflowAgentPrivilegesInput updateDuoWorkflowAgentPrivilegesInput() {
        return GitLabUpdateDuoWorkflowAgentPrivilegesInputBuilder.builder()
                .workflowId("x")
                .build();
    }

    static GitLabUpdateDuoWorkflowToolCallApprovalsInput updateDuoWorkflowToolCallApprovalsInput() {
        return GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder.builder()
                .workflowId("x")
                .toolName("x")
                .build();
    }

    static GitLabUpdateDuoWorkflowWebSearchInput updateDuoWorkflowWebSearchInput() {
        return GitLabUpdateDuoWorkflowWebSearchInputBuilder.builder()
                .workflowId("x")
                .webSearchEnabled(true)
                .build();
    }

    static GitLabUpdateEpicBoardListInput updateEpicBoardListInput() {
        return GitLabUpdateEpicBoardListInputBuilder.builder().listId("x").build();
    }

    static GitLabUpdateEpicInput updateEpicInput() {
        return GitLabUpdateEpicInputBuilder.builder().iid("x").groupPath("x").build();
    }

    static GitLabUpdateImageDiffNoteInput updateImageDiffNoteInput() {
        return GitLabUpdateImageDiffNoteInputBuilder.builder().id("x").build();
    }

    static GitLabUpdateIssueInput updateIssueInput() {
        return GitLabUpdateIssueInputBuilder.builder().projectPath("x").iid("x").build();
    }

    static GitLabUpdateIterationInput updateIterationInput() {
        return GitLabUpdateIterationInputBuilder.builder()
                .groupPath("x")
                .id("x")
                .build();
    }

    static GitLabUpdateNamespacePackageSettingsInput updateNamespacePackageSettingsInput() {
        return GitLabUpdateNamespacePackageSettingsInputBuilder.builder()
                .namespacePath("x")
                .build();
    }

    static GitLabUpdateNoteInput updateNoteInput() {
        return GitLabUpdateNoteInputBuilder.builder().id("x").build();
    }

    static GitLabUpdatePackagesCleanupPolicyInput updatePackagesCleanupPolicyInput() {
        return GitLabUpdatePackagesCleanupPolicyInputBuilder.builder()
                .projectPath("x")
                .build();
    }

    static GitLabUpdatePackagesProtectionRuleInput updatePackagesProtectionRuleInput() {
        return GitLabUpdatePackagesProtectionRuleInputBuilder.builder().id("x").build();
    }

    static GitLabUpdateProjectComplianceViolationInput updateProjectComplianceViolationInput() {
        return GitLabUpdateProjectComplianceViolationInputBuilder.builder()
                .id("x")
                .status(GitLabComplianceViolationStatus.DETECTED)
                .build();
    }

    static GitLabUpdateRequirementInput updateRequirementInput() {
        return GitLabUpdateRequirementInputBuilder.builder().projectPath("x").build();
    }

    static GitLabUpdateSnippetInput updateSnippetInput() {
        return GitLabUpdateSnippetInputBuilder.builder().id("x").build();
    }

    static GitLabUpdateTerraformStateProtectionRuleInput updateTerraformStateProtectionRuleInput() {
        return GitLabUpdateTerraformStateProtectionRuleInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabUpdateValueStreamStageInput updateValueStreamStageInput() {
        return GitLabUpdateValueStreamStageInputBuilder.builder().build();
    }

    static GitLabUpdateVirtualRegistriesSettingInput updateVirtualRegistriesSettingInput() {
        return GitLabUpdateVirtualRegistriesSettingInputBuilder.builder()
                .fullPath("x")
                .build();
    }

    static GitLabUploadCreateInput uploadCreateInput() {
        return GitLabUploadCreateInputBuilder.builder()
                .file(Upload.of("a.txt", "text/plain", new byte[] {1}))
                .build();
    }

    static GitLabUploadDeleteInput uploadDeleteInput() {
        return GitLabUploadDeleteInputBuilder.builder()
                .secret("x")
                .filename("x")
                .build();
    }

    static GitLabUpsertFlatUserCapInput upsertFlatUserCapInput() {
        return GitLabUpsertFlatUserCapInputBuilder.builder().build();
    }

    static GitLabUpsertUserBudgetCapOverridesInput upsertUserBudgetCapOverridesInput() {
        return GitLabUpsertUserBudgetCapOverridesInputBuilder.builder()
                .overrides(List.of(
                        GitLabBudgetCapUserOverrideInputBuilder.builder().build()))
                .build();
    }

    static GitLabUserAchievementPrioritiesUpdateInput userAchievementPrioritiesUpdateInput() {
        return GitLabUserAchievementPrioritiesUpdateInputBuilder.builder()
                .userAchievementIds(List.of("x"))
                .build();
    }

    static GitLabUserAchievementsDeleteInput userAchievementsDeleteInput() {
        return GitLabUserAchievementsDeleteInputBuilder.builder()
                .userAchievementId("x")
                .build();
    }

    static GitLabUserAchievementsUpdateInput userAchievementsUpdateInput() {
        return GitLabUserAchievementsUpdateInputBuilder.builder()
                .userAchievementId("x")
                .build();
    }

    static GitLabUserAddOnAssignmentBulkCreateInput userAddOnAssignmentBulkCreateInput() {
        return GitLabUserAddOnAssignmentBulkCreateInputBuilder.builder()
                .addOnPurchaseId("x")
                .userIds(List.of("x"))
                .build();
    }

    static GitLabUserAddOnAssignmentBulkRemoveInput userAddOnAssignmentBulkRemoveInput() {
        return GitLabUserAddOnAssignmentBulkRemoveInputBuilder.builder()
                .addOnPurchaseId("x")
                .userIds(List.of("x"))
                .build();
    }

    static GitLabUserAddOnAssignmentCreateInput userAddOnAssignmentCreateInput() {
        return GitLabUserAddOnAssignmentCreateInputBuilder.builder()
                .addOnPurchaseId("x")
                .userId("x")
                .build();
    }

    static GitLabUserAddOnAssignmentRemoveInput userAddOnAssignmentRemoveInput() {
        return GitLabUserAddOnAssignmentRemoveInputBuilder.builder()
                .addOnPurchaseId("x")
                .userId("x")
                .build();
    }

    static GitLabUserCalloutCreateInput userCalloutCreateInput() {
        return GitLabUserCalloutCreateInputBuilder.builder().featureName("x").build();
    }

    static GitLabUserCalloutDeleteInput userCalloutDeleteInput() {
        return GitLabUserCalloutDeleteInputBuilder.builder().featureName("x").build();
    }

    static GitLabUserCoreAssignedMergeRequestsFilter userCoreAssignedMergeRequestsFilter() {
        return GitLabUserCoreAssignedMergeRequestsFilterBuilder.builder().build();
    }

    static GitLabUserCoreAuthoredMergeRequestsFilter userCoreAuthoredMergeRequestsFilter() {
        return GitLabUserCoreAuthoredMergeRequestsFilterBuilder.builder().build();
    }

    static GitLabUserCoreContributedProjectsFilter userCoreContributedProjectsFilter() {
        return GitLabUserCoreContributedProjectsFilterBuilder.builder().build();
    }

    static GitLabUserCoreEventsFilter userCoreEventsFilter() {
        return GitLabUserCoreEventsFilterBuilder.builder().build();
    }

    static GitLabUserCoreGroupCountFilter userCoreGroupCountFilter() {
        return GitLabUserCoreGroupCountFilterBuilder.builder().build();
    }

    static GitLabUserCoreGroupsFilter userCoreGroupsFilter() {
        return GitLabUserCoreGroupsFilterBuilder.builder().build();
    }

    static GitLabUserCoreOrganizationsFilter userCoreOrganizationsFilter() {
        return GitLabUserCoreOrganizationsFilterBuilder.builder().build();
    }

    static GitLabUserCorePersonalAccessTokensFilter userCorePersonalAccessTokensFilter() {
        return GitLabUserCorePersonalAccessTokensFilterBuilder.builder().build();
    }

    static GitLabUserCoreProjectCountFilter userCoreProjectCountFilter() {
        return GitLabUserCoreProjectCountFilterBuilder.builder().build();
    }

    static GitLabUserCoreReviewRequestedMergeRequestsFilter userCoreReviewRequestedMergeRequestsFilter() {
        return GitLabUserCoreReviewRequestedMergeRequestsFilterBuilder.builder().build();
    }

    static GitLabUserCoreSnippetsFilter userCoreSnippetsFilter() {
        return GitLabUserCoreSnippetsFilterBuilder.builder().build();
    }

    static GitLabUserCoreStarredProjectsFilter userCoreStarredProjectsFilter() {
        return GitLabUserCoreStarredProjectsFilterBuilder.builder().build();
    }

    static GitLabUserCoreTimelogsFilter userCoreTimelogsFilter() {
        return GitLabUserCoreTimelogsFilterBuilder.builder().build();
    }

    static GitLabUserCoreTodosFilter userCoreTodosFilter() {
        return GitLabUserCoreTodosFilterBuilder.builder().build();
    }

    static GitLabUserCoreUserAchievementsFilter userCoreUserAchievementsFilter() {
        return GitLabUserCoreUserAchievementsFilterBuilder.builder().build();
    }

    static GitLabUserCoreWorkspacesFilter userCoreWorkspacesFilter() {
        return GitLabUserCoreWorkspacesFilterBuilder.builder().build();
    }

    static GitLabUserCustomAttributeSetInput userCustomAttributeSetInput() {
        return GitLabUserCustomAttributeSetInputBuilder.builder()
                .userId("x")
                .key("x")
                .value("x")
                .build();
    }

    static GitLabUserGroupCalloutCreateInput userGroupCalloutCreateInput() {
        return GitLabUserGroupCalloutCreateInputBuilder.builder()
                .featureName("x")
                .groupId("x")
                .build();
    }

    static GitLabUserNamespaceMarkdownPathsAutocompleteSourcesPathFilter
            userNamespaceMarkdownPathsAutocompleteSourcesPathFilter() {
        return GitLabUserNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder.builder()
                .build();
    }

    static GitLabUserNamespaceMarkdownPathsMarkdownPreviewPathFilter
            userNamespaceMarkdownPathsMarkdownPreviewPathFilter() {
        return GitLabUserNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder.builder()
                .build();
    }

    static GitLabUserPreferencesUpdateInput userPreferencesUpdateInput() {
        return GitLabUserPreferencesUpdateInputBuilder.builder().build();
    }

    static GitLabUserSetNamespaceCommitEmailInput userSetNamespaceCommitEmailInput() {
        return GitLabUserSetNamespaceCommitEmailInputBuilder.builder()
                .namespaceId("x")
                .build();
    }

    static GitLabValueStreamCreateInput valueStreamCreateInput() {
        return GitLabValueStreamCreateInputBuilder.builder()
                .name("x")
                .namespacePath("x")
                .build();
    }

    static GitLabValueStreamDestroyInput valueStreamDestroyInput() {
        return GitLabValueStreamDestroyInputBuilder.builder().id("x").build();
    }

    static GitLabValueStreamSettingInput valueStreamSettingInput() {
        return GitLabValueStreamSettingInputBuilder.builder().build();
    }

    static GitLabValueStreamStageMetricsFilter valueStreamStageMetricsFilter() {
        return GitLabValueStreamStageMetricsFilterBuilder.builder().build();
    }

    static GitLabValueStreamStageMetricsItemsFilter valueStreamStageMetricsItemsFilter() {
        return GitLabValueStreamStageMetricsItemsFilterBuilder.builder().build();
    }

    static GitLabValueStreamStagesFilter valueStreamStagesFilter() {
        return GitLabValueStreamStagesFilterBuilder.builder().build();
    }

    static GitLabValueStreamUpdateInput valueStreamUpdateInput() {
        return GitLabValueStreamUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabVerificationStatusFilterInput verificationStatusFilterInput() {
        return GitLabVerificationStatusFilterInputBuilder.builder()
                .verificationStatus(GitLabRequirementStatusFilter.MISSING)
                .build();
    }

    static GitLabVerificationStatusInput verificationStatusInput() {
        return GitLabVerificationStatusInputBuilder.builder()
                .verificationStatus(GitLabTestReportState.PASSED)
                .build();
    }

    static GitLabVerifiedNamespaceCreateInput verifiedNamespaceCreateInput() {
        return GitLabVerifiedNamespaceCreateInputBuilder.builder()
                .namespacePath("x")
                .verificationLevel(GitLabCiCatalogResourceVerificationLevel.GITLAB_MAINTAINED)
                .build();
    }

    static GitLabVirtualRegistriesCleanupPolicyUpsertInput virtualRegistriesCleanupPolicyUpsertInput() {
        return GitLabVirtualRegistriesCleanupPolicyUpsertInputBuilder.builder()
                .fullPath("x")
                .build();
    }

    static GitLabVulnerabilitiesArchiveInput vulnerabilitiesArchiveInput() {
        return GitLabVulnerabilitiesArchiveInputBuilder.builder()
                .projectId("x")
                .date(LocalDate.of(2024, 5, 1))
                .build();
    }

    static GitLabVulnerabilitiesCreateIssueInput vulnerabilitiesCreateIssueInput() {
        return GitLabVulnerabilitiesCreateIssueInputBuilder.builder()
                .project("x")
                .vulnerabilityIds(List.of("x"))
                .build();
    }

    static GitLabVulnerabilitiesDismissInput vulnerabilitiesDismissInput() {
        return GitLabVulnerabilitiesDismissInputBuilder.builder()
                .vulnerabilityIds(List.of("x"))
                .build();
    }

    static GitLabVulnerabilitiesRemoveAllFromProjectInput vulnerabilitiesRemoveAllFromProjectInput() {
        return GitLabVulnerabilitiesRemoveAllFromProjectInputBuilder.builder()
                .projectIds(List.of("x"))
                .build();
    }

    static GitLabVulnerabilitiesSeverityOverrideInput vulnerabilitiesSeverityOverrideInput() {
        return GitLabVulnerabilitiesSeverityOverrideInputBuilder.builder()
                .vulnerabilityIds(List.of("x"))
                .severity(GitLabVulnerabilitySeverity.INFO)
                .comment("x")
                .build();
    }

    static GitLabVulnerabilityAutoRemediationInput vulnerabilityAutoRemediationInput() {
        return GitLabVulnerabilityAutoRemediationInputBuilder.builder()
                .vulnerabilityId("x")
                .build();
    }

    static GitLabVulnerabilityConfirmInput vulnerabilityConfirmInput() {
        return GitLabVulnerabilityConfirmInputBuilder.builder().id("x").build();
    }

    static GitLabVulnerabilityCountFilterInput vulnerabilityCountFilterInput() {
        return GitLabVulnerabilityCountFilterInputBuilder.builder()
                .severity(GitLabVulnerabilitySeverity.INFO)
                .count(1)
                .operator(GitLabComparisonOperator.LESS_THAN_OR_EQUAL_TO)
                .build();
    }

    static GitLabVulnerabilityCreateInput vulnerabilityCreateInput() {
        return GitLabVulnerabilityCreateInputBuilder.builder()
                .project("x")
                .name("x")
                .description("x")
                .scanner(GitLabVulnerabilityScannerInputBuilder.builder()
                        .id("x")
                        .name("x")
                        .url("x")
                        .version("x")
                        .build())
                .identifiers(List.of(GitLabVulnerabilityIdentifierInputBuilder.builder()
                        .name("x")
                        .url("x")
                        .build()))
                .build();
    }

    static GitLabVulnerabilityDependenciesFilter vulnerabilityDependenciesFilter() {
        return GitLabVulnerabilityDependenciesFilterBuilder.builder().build();
    }

    static GitLabVulnerabilityDismissFalsePositiveFlagInput vulnerabilityDismissFalsePositiveFlagInput() {
        return GitLabVulnerabilityDismissFalsePositiveFlagInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabVulnerabilityDismissInput vulnerabilityDismissInput() {
        return GitLabVulnerabilityDismissInputBuilder.builder().id("x").build();
    }

    static GitLabVulnerabilityExternalIssueLinkCreateInput vulnerabilityExternalIssueLinkCreateInput() {
        return GitLabVulnerabilityExternalIssueLinkCreateInputBuilder.builder()
                .id("x")
                .linkType(GitLabVulnerabilityExternalIssueLinkType.CREATED)
                .externalTracker(GitLabVulnerabilityExternalIssueLinkExternalTracker.JIRA)
                .build();
    }

    static GitLabVulnerabilityExternalIssueLinkDestroyInput vulnerabilityExternalIssueLinkDestroyInput() {
        return GitLabVulnerabilityExternalIssueLinkDestroyInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabVulnerabilityIdentifierInput vulnerabilityIdentifierInput() {
        return GitLabVulnerabilityIdentifierInputBuilder.builder()
                .name("x")
                .url("x")
                .build();
    }

    static GitLabVulnerabilityIssueLinkCreateInput vulnerabilityIssueLinkCreateInput() {
        return GitLabVulnerabilityIssueLinkCreateInputBuilder.builder()
                .issueId("x")
                .vulnerabilityIds(List.of("x"))
                .build();
    }

    static GitLabVulnerabilityIssueLinksFilter vulnerabilityIssueLinksFilter() {
        return GitLabVulnerabilityIssueLinksFilterBuilder.builder().build();
    }

    static GitLabVulnerabilityLinkMergeRequestInput vulnerabilityLinkMergeRequestInput() {
        return GitLabVulnerabilityLinkMergeRequestInputBuilder.builder()
                .vulnerabilityId("x")
                .mergeRequestId("x")
                .build();
    }

    static GitLabVulnerabilityManagementBundleStartTrialInput vulnerabilityManagementBundleStartTrialInput() {
        return GitLabVulnerabilityManagementBundleStartTrialInputBuilder.builder()
                .groupPath("x")
                .build();
    }

    static GitLabVulnerabilityNotesFilter vulnerabilityNotesFilter() {
        return GitLabVulnerabilityNotesFilterBuilder.builder().build();
    }

    static GitLabVulnerabilityResolveInput vulnerabilityResolveInput() {
        return GitLabVulnerabilityResolveInputBuilder.builder().id("x").build();
    }

    static GitLabVulnerabilityRevertToDetectedInput vulnerabilityRevertToDetectedInput() {
        return GitLabVulnerabilityRevertToDetectedInputBuilder.builder().id("x").build();
    }

    static GitLabVulnerabilityScannerInput vulnerabilityScannerInput() {
        return GitLabVulnerabilityScannerInputBuilder.builder()
                .id("x")
                .name("x")
                .url("x")
                .version("x")
                .build();
    }

    static GitLabVulnerabilityScannerVendorInput vulnerabilityScannerVendorInput() {
        return GitLabVulnerabilityScannerVendorInputBuilder.builder().name("x").build();
    }

    static GitLabVulnerabilityUnlinkMergeRequestInput vulnerabilityUnlinkMergeRequestInput() {
        return GitLabVulnerabilityUnlinkMergeRequestInputBuilder.builder()
                .vulnerabilityId("x")
                .mergeRequestId("x")
                .build();
    }

    static GitLabWikiPageCreateInput wikiPageCreateInput() {
        return GitLabWikiPageCreateInputBuilder.builder()
                .title("x")
                .content("x")
                .build();
    }

    static GitLabWikiPageDestroyInput wikiPageDestroyInput() {
        return GitLabWikiPageDestroyInputBuilder.builder().slug("x").build();
    }

    static GitLabWikiPageNotesFilter wikiPageNotesFilter() {
        return GitLabWikiPageNotesFilterBuilder.builder().build();
    }

    static GitLabWikiPageSubscribeInput wikiPageSubscribeInput() {
        return GitLabWikiPageSubscribeInputBuilder.builder()
                .id("x")
                .subscribed(true)
                .build();
    }

    static GitLabWikiPageUpdateInput wikiPageUpdateInput() {
        return GitLabWikiPageUpdateInputBuilder.builder().slug("x").build();
    }

    static GitLabWorkItemAddClosingMergeRequestInput workItemAddClosingMergeRequestInput() {
        return GitLabWorkItemAddClosingMergeRequestInputBuilder.builder()
                .id("x")
                .mergeRequestReference("x")
                .build();
    }

    static GitLabWorkItemAddLinkedItemsInput workItemAddLinkedItemsInput() {
        return GitLabWorkItemAddLinkedItemsInputBuilder.builder()
                .id("x")
                .workItemsIds(List.of("x"))
                .build();
    }

    static GitLabWorkItemAvailabilityToggleInput workItemAvailabilityToggleInput() {
        return GitLabWorkItemAvailabilityToggleInputBuilder.builder()
                .fullPath("x")
                .workItemTypeId("x")
                .action(GitLabWorkItemAvailabilityAction.ENABLE)
                .scope(GitLabWorkItemAvailabilityScope.THIS)
                .build();
    }

    static GitLabWorkItemBulkMoveInput workItemBulkMoveInput() {
        return GitLabWorkItemBulkMoveInputBuilder.builder()
                .ids(List.of("x"))
                .sourceFullPath("x")
                .targetFullPath("x")
                .build();
    }

    static GitLabWorkItemBulkUpdateInput workItemBulkUpdateInput() {
        return GitLabWorkItemBulkUpdateInputBuilder.builder()
                .ids(List.of("x"))
                .fullPath("x")
                .build();
    }

    static GitLabWorkItemConvertInput workItemConvertInput() {
        return GitLabWorkItemConvertInputBuilder.builder()
                .id("x")
                .workItemTypeId("x")
                .build();
    }

    static GitLabWorkItemConvertTaskInput workItemConvertTaskInput() {
        return GitLabWorkItemConvertTaskInputBuilder.builder()
                .lineNumberEnd(1)
                .lineNumberStart(1)
                .lockVersion(1)
                .title("x")
                .workItemTypeId("x")
                .build();
    }

    static GitLabWorkItemCreateFromTaskInput workItemCreateFromTaskInput() {
        return GitLabWorkItemCreateFromTaskInputBuilder.builder()
                .id("x")
                .workItemData(GitLabWorkItemConvertTaskInputBuilder.builder()
                        .lineNumberEnd(1)
                        .lineNumberStart(1)
                        .lockVersion(1)
                        .title("x")
                        .workItemTypeId("x")
                        .build())
                .build();
    }

    static GitLabWorkItemCreateInput workItemCreateInput() {
        return GitLabWorkItemCreateInputBuilder.builder()
                .title("x")
                .workItemTypeId("x")
                .build();
    }

    static GitLabWorkItemDecisionArchiveInput workItemDecisionArchiveInput() {
        return GitLabWorkItemDecisionArchiveInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemDecisionCreateInput workItemDecisionCreateInput() {
        return GitLabWorkItemDecisionCreateInputBuilder.builder()
                .workItemId("x")
                .build();
    }

    static GitLabWorkItemDecisionDeleteInput workItemDecisionDeleteInput() {
        return GitLabWorkItemDecisionDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemDecisionOptionInput workItemDecisionOptionInput() {
        return GitLabWorkItemDecisionOptionInputBuilder.builder().content("x").build();
    }

    static GitLabWorkItemDecisionOptionUpdateInput workItemDecisionOptionUpdateInput() {
        return GitLabWorkItemDecisionOptionUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemDecisionResolutionInput workItemDecisionResolutionInput() {
        return GitLabWorkItemDecisionResolutionInputBuilder.builder()
                .decision("x")
                .build();
    }

    static GitLabWorkItemDecisionResolveInput workItemDecisionResolveInput() {
        return GitLabWorkItemDecisionResolveInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemDecisionUpdateInput workItemDecisionUpdateInput() {
        return GitLabWorkItemDecisionUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemDeleteInput workItemDeleteInput() {
        return GitLabWorkItemDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemDescriptionTemplateContentInput workItemDescriptionTemplateContentInput() {
        return GitLabWorkItemDescriptionTemplateContentInputBuilder.builder()
                .name("x")
                .projectId(BigInteger.ONE)
                .build();
    }

    static GitLabWorkItemDuoWorkflowLinksFilter workItemDuoWorkflowLinksFilter() {
        return GitLabWorkItemDuoWorkflowLinksFilterBuilder.builder().build();
    }

    static GitLabWorkItemEnableAiPlanningInput workItemEnableAiPlanningInput() {
        return GitLabWorkItemEnableAiPlanningInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemExportInput workItemExportInput() {
        return GitLabWorkItemExportInputBuilder.builder().projectPath("x").build();
    }

    static GitLabWorkItemGenerateWorkplanInput workItemGenerateWorkplanInput() {
        return GitLabWorkItemGenerateWorkplanInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemHierarchyAddChildrenItemsInput workItemHierarchyAddChildrenItemsInput() {
        return GitLabWorkItemHierarchyAddChildrenItemsInputBuilder.builder()
                .childrenIds(List.of("x"))
                .id("x")
                .build();
    }

    static GitLabWorkItemReferenceFilter workItemReferenceFilter() {
        return GitLabWorkItemReferenceFilterBuilder.builder().build();
    }

    static GitLabWorkItemRelativeDateFiltersInput workItemRelativeDateFiltersInput() {
        return GitLabWorkItemRelativeDateFiltersInputBuilder.builder().build();
    }

    static GitLabWorkItemRelativeDateInput workItemRelativeDateInput() {
        return GitLabWorkItemRelativeDateInputBuilder.builder()
                .amount(1)
                .unit(GitLabWorkItemRelativeDateUnit.DAY)
                .build();
    }

    static GitLabWorkItemRemoveLinkedItemsInput workItemRemoveLinkedItemsInput() {
        return GitLabWorkItemRemoveLinkedItemsInputBuilder.builder()
                .id("x")
                .workItemsIds(List.of("x"))
                .build();
    }

    static GitLabWorkItemResolveDiscussionsInput workItemResolveDiscussionsInput() {
        return GitLabWorkItemResolveDiscussionsInputBuilder.builder()
                .noteableId("x")
                .build();
    }

    static GitLabWorkItemResolveWorkplanQuestionsInput workItemResolveWorkplanQuestionsInput() {
        return GitLabWorkItemResolveWorkplanQuestionsInputBuilder.builder()
                .id("x")
                .build();
    }

    static GitLabWorkItemResumeWorkplanInput workItemResumeWorkplanInput() {
        return GitLabWorkItemResumeWorkplanInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemSavedViewCreateInput workItemSavedViewCreateInput() {
        return GitLabWorkItemSavedViewCreateInputBuilder.builder()
                .namespacePath("x")
                .name("x")
                .filters(GitLabWorkItemSavedViewFilterInputBuilder.builder().build())
                .displaySettings(GitLabJson.of("text"))
                .sort(GitLabWorkItemSort.CLOSED_AT_ASC)
                .build();
    }

    static GitLabWorkItemSavedViewDeleteInput workItemSavedViewDeleteInput() {
        return GitLabWorkItemSavedViewDeleteInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemSavedViewFilterInput workItemSavedViewFilterInput() {
        return GitLabWorkItemSavedViewFilterInputBuilder.builder().build();
    }

    static GitLabWorkItemSavedViewNegatedFilterInput workItemSavedViewNegatedFilterInput() {
        return GitLabWorkItemSavedViewNegatedFilterInputBuilder.builder().build();
    }

    static GitLabWorkItemSavedViewReorderInput workItemSavedViewReorderInput() {
        return GitLabWorkItemSavedViewReorderInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemSavedViewSubscribeInput workItemSavedViewSubscribeInput() {
        return GitLabWorkItemSavedViewSubscribeInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemSavedViewUnionedFilterInput workItemSavedViewUnionedFilterInput() {
        return GitLabWorkItemSavedViewUnionedFilterInputBuilder.builder().build();
    }

    static GitLabWorkItemSavedViewUnsubscribeInput workItemSavedViewUnsubscribeInput() {
        return GitLabWorkItemSavedViewUnsubscribeInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemSavedViewUpdateInput workItemSavedViewUpdateInput() {
        return GitLabWorkItemSavedViewUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemSendToSoftwareFactoryInput workItemSendToSoftwareFactoryInput() {
        return GitLabWorkItemSendToSoftwareFactoryInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemSettingsUpdateInput workItemSettingsUpdateInput() {
        return GitLabWorkItemSettingsUpdateInputBuilder.builder().build();
    }

    static GitLabWorkItemStatusInput workItemStatusInput() {
        return GitLabWorkItemStatusInputBuilder.builder().build();
    }

    static GitLabWorkItemSubscribeInput workItemSubscribeInput() {
        return GitLabWorkItemSubscribeInputBuilder.builder()
                .id("x")
                .subscribed(true)
                .build();
    }

    static GitLabWorkItemTypeCreateInput workItemTypeCreateInput() {
        return GitLabWorkItemTypeCreateInputBuilder.builder()
                .name("x")
                .iconName("x")
                .build();
    }

    static GitLabWorkItemTypeUpdateInput workItemTypeUpdateInput() {
        return GitLabWorkItemTypeUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemUpdateInput workItemUpdateInput() {
        return GitLabWorkItemUpdateInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemUserPreferenceUpdateInput workItemUserPreferenceUpdateInput() {
        return GitLabWorkItemUserPreferenceUpdateInputBuilder.builder()
                .namespacePath("x")
                .build();
    }

    static GitLabWorkItemWidgetAgentPlanInput workItemWidgetAgentPlanInput() {
        return GitLabWorkItemWidgetAgentPlanInputBuilder.builder().build();
    }

    static GitLabWorkItemWidgetAssigneesInput workItemWidgetAssigneesInput() {
        return GitLabWorkItemWidgetAssigneesInputBuilder.builder()
                .assigneeIds(List.of("x"))
                .build();
    }

    static GitLabWorkItemWidgetAwardEmojiUpdateInput workItemWidgetAwardEmojiUpdateInput() {
        return GitLabWorkItemWidgetAwardEmojiUpdateInputBuilder.builder()
                .action(GitLabWorkItemAwardEmojiUpdateAction.ADD)
                .name("x")
                .build();
    }

    static GitLabWorkItemWidgetColorInput workItemWidgetColorInput() {
        return GitLabWorkItemWidgetColorInputBuilder.builder().color("x").build();
    }

    static GitLabWorkItemWidgetCrmContactsCreateInput workItemWidgetCrmContactsCreateInput() {
        return GitLabWorkItemWidgetCrmContactsCreateInputBuilder.builder()
                .contactIds(List.of("x"))
                .build();
    }

    static GitLabWorkItemWidgetCrmContactsUpdateInput workItemWidgetCrmContactsUpdateInput() {
        return GitLabWorkItemWidgetCrmContactsUpdateInputBuilder.builder()
                .contactIds(List.of("x"))
                .build();
    }

    static GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilter
            workItemWidgetCurrentUserTodosCurrentUserTodosFilter() {
        return GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilterBuilder.builder()
                .build();
    }

    static GitLabWorkItemWidgetCurrentUserTodosInput workItemWidgetCurrentUserTodosInput() {
        return GitLabWorkItemWidgetCurrentUserTodosInputBuilder.builder()
                .action(GitLabWorkItemTodoUpdateAction.MARK_AS_DONE)
                .build();
    }

    static GitLabWorkItemWidgetCustomFieldFilterInputType workItemWidgetCustomFieldFilterInputType() {
        return GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder().build();
    }

    static GitLabWorkItemWidgetCustomFieldValueInputType workItemWidgetCustomFieldValueInputType() {
        return GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder.builder()
                .customFieldId("x")
                .build();
    }

    static GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilter workItemWidgetCustomFieldsCustomFieldValuesFilter() {
        return GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilterBuilder.builder()
                .build();
    }

    static GitLabWorkItemWidgetDecisionLogDecisionsFilter workItemWidgetDecisionLogDecisionsFilter() {
        return GitLabWorkItemWidgetDecisionLogDecisionsFilterBuilder.builder().build();
    }

    static GitLabWorkItemWidgetDescriptionInput workItemWidgetDescriptionInput() {
        return GitLabWorkItemWidgetDescriptionInputBuilder.builder().build();
    }

    static GitLabWorkItemWidgetDevelopmentCreateInput workItemWidgetDevelopmentCreateInput() {
        return GitLabWorkItemWidgetDevelopmentCreateInputBuilder.builder()
                .mergeRequestIds(List.of("x"))
                .build();
    }

    static GitLabWorkItemWidgetEscalationPolicyInput workItemWidgetEscalationPolicyInput() {
        return GitLabWorkItemWidgetEscalationPolicyInputBuilder.builder().build();
    }

    static GitLabWorkItemWidgetEscalationStatusInput workItemWidgetEscalationStatusInput() {
        return GitLabWorkItemWidgetEscalationStatusInputBuilder.builder()
                .escalationStatus(GitLabIssueEscalationStatus.TRIGGERED)
                .build();
    }

    static GitLabWorkItemWidgetHealthStatusInput workItemWidgetHealthStatusInput() {
        return GitLabWorkItemWidgetHealthStatusInputBuilder.builder().build();
    }

    static GitLabWorkItemWidgetHierarchyChildrenFilter workItemWidgetHierarchyChildrenFilter() {
        return GitLabWorkItemWidgetHierarchyChildrenFilterBuilder.builder().build();
    }

    static GitLabWorkItemWidgetHierarchyCreateInput workItemWidgetHierarchyCreateInput() {
        return GitLabWorkItemWidgetHierarchyCreateInputBuilder.builder().build();
    }

    static GitLabWorkItemWidgetHierarchyUpdateInput workItemWidgetHierarchyUpdateInput() {
        return GitLabWorkItemWidgetHierarchyUpdateInputBuilder.builder().build();
    }

    static GitLabWorkItemWidgetIterationInput workItemWidgetIterationInput() {
        return GitLabWorkItemWidgetIterationInputBuilder.builder().build();
    }

    static GitLabWorkItemWidgetLabelsCreateInput workItemWidgetLabelsCreateInput() {
        return GitLabWorkItemWidgetLabelsCreateInputBuilder.builder()
                .labelIds(List.of("x"))
                .build();
    }

    static GitLabWorkItemWidgetLabelsUpdateInput workItemWidgetLabelsUpdateInput() {
        return GitLabWorkItemWidgetLabelsUpdateInputBuilder.builder().build();
    }

    static GitLabWorkItemWidgetLinkedItemsCreateInput workItemWidgetLinkedItemsCreateInput() {
        return GitLabWorkItemWidgetLinkedItemsCreateInputBuilder.builder()
                .workItemsIds(List.of("x"))
                .build();
    }

    static GitLabWorkItemWidgetLinkedItemsLinkedItemsFilter workItemWidgetLinkedItemsLinkedItemsFilter() {
        return GitLabWorkItemWidgetLinkedItemsLinkedItemsFilterBuilder.builder().build();
    }

    static GitLabWorkItemWidgetMilestoneInput workItemWidgetMilestoneInput() {
        return GitLabWorkItemWidgetMilestoneInputBuilder.builder().build();
    }

    static GitLabWorkItemWidgetNotesDiscussionsFilter workItemWidgetNotesDiscussionsFilter() {
        return GitLabWorkItemWidgetNotesDiscussionsFilterBuilder.builder().build();
    }

    static GitLabWorkItemWidgetNotesInput workItemWidgetNotesInput() {
        return GitLabWorkItemWidgetNotesInputBuilder.builder()
                .discussionLocked(true)
                .build();
    }

    static GitLabWorkItemWidgetNotesNotesFilter workItemWidgetNotesNotesFilter() {
        return GitLabWorkItemWidgetNotesNotesFilterBuilder.builder().build();
    }

    static GitLabWorkItemWidgetNotificationsUpdateInput workItemWidgetNotificationsUpdateInput() {
        return GitLabWorkItemWidgetNotificationsUpdateInputBuilder.builder()
                .subscribed(true)
                .build();
    }

    static GitLabWorkItemWidgetProgressInput workItemWidgetProgressInput() {
        return GitLabWorkItemWidgetProgressInputBuilder.builder()
                .currentValue(1)
                .build();
    }

    static GitLabWorkItemWidgetSeverityInput workItemWidgetSeverityInput() {
        return GitLabWorkItemWidgetSeverityInputBuilder.builder()
                .severity(GitLabIssuableSeverity.UNKNOWN)
                .build();
    }

    static GitLabWorkItemWidgetStartAndDueDateUpdateInput workItemWidgetStartAndDueDateUpdateInput() {
        return GitLabWorkItemWidgetStartAndDueDateUpdateInputBuilder.builder().build();
    }

    static GitLabWorkItemWidgetStatusFilterInput workItemWidgetStatusFilterInput() {
        return GitLabWorkItemWidgetStatusFilterInputBuilder.builder().build();
    }

    static GitLabWorkItemWidgetStatusInput workItemWidgetStatusInput() {
        return GitLabWorkItemWidgetStatusInputBuilder.builder().build();
    }

    static GitLabWorkItemWidgetTimeTrackingInput workItemWidgetTimeTrackingInput() {
        return GitLabWorkItemWidgetTimeTrackingInputBuilder.builder().build();
    }

    static GitLabWorkItemWidgetTimeTrackingTimelogInput workItemWidgetTimeTrackingTimelogInput() {
        return GitLabWorkItemWidgetTimeTrackingTimelogInputBuilder.builder()
                .timeSpent("x")
                .build();
    }

    static GitLabWorkItemWidgetWeightInput workItemWidgetWeightInput() {
        return GitLabWorkItemWidgetWeightInputBuilder.builder().build();
    }

    static GitLabWorkItemWidgetsFilter workItemWidgetsFilter() {
        return GitLabWorkItemWidgetsFilterBuilder.builder().build();
    }

    static GitLabWorkItemsCsvExportInput workItemsCsvExportInput() {
        return GitLabWorkItemsCsvExportInputBuilder.builder().projectPath("x").build();
    }

    static GitLabWorkItemsCsvImportInput workItemsCsvImportInput() {
        return GitLabWorkItemsCsvImportInputBuilder.builder()
                .projectPath("x")
                .file(Upload.of("a.txt", "text/plain", new byte[] {1}))
                .build();
    }

    static GitLabWorkItemsHierarchyReorderInput workItemsHierarchyReorderInput() {
        return GitLabWorkItemsHierarchyReorderInputBuilder.builder().id("x").build();
    }

    static GitLabWorkItemsReorderInput workItemsReorderInput() {
        return GitLabWorkItemsReorderInputBuilder.builder().id("x").build();
    }

    static GitLabWorkforceHierarchyUnitsFilter workforceHierarchyUnitsFilter() {
        return GitLabWorkforceHierarchyUnitsFilterBuilder.builder().build();
    }

    static GitLabWorkforceSyncCreateInput workforceSyncCreateInput() {
        return GitLabWorkforceSyncCreateInputBuilder.builder().groupPath("x").build();
    }

    static GitLabWorkspaceCreateInput workspaceCreateInput() {
        return GitLabWorkspaceCreateInputBuilder.builder()
                .clusterAgentId("x")
                .desiredState("x")
                .projectId("x")
                .build();
    }

    static GitLabWorkspaceUpdateInput workspaceUpdateInput() {
        return GitLabWorkspaceUpdateInputBuilder.builder()
                .id("x")
                .desiredState("x")
                .build();
    }

    static GitLabWorkspaceVariableInput workspaceVariableInput() {
        return GitLabWorkspaceVariableInputBuilder.builder().key("x").value("x").build();
    }
}
