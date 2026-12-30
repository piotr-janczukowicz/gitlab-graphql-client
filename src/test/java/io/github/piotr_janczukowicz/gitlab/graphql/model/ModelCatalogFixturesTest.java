package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@SuppressWarnings("PMD.NcssCount")
@UnitTest
class ModelCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAchievementsAwardInputIsCopied() {
        final GitLabAchievementsAwardInput fixture = ModelCatalogFixtures.achievementsAwardInput();

        assertThat(GitLabAchievementsAwardInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAchievementsCreateInputIsCopied() {
        final GitLabAchievementsCreateInput fixture = ModelCatalogFixtures.achievementsCreateInput();

        assertThat(GitLabAchievementsCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAchievementsDeleteInputIsCopied() {
        final GitLabAchievementsDeleteInput fixture = ModelCatalogFixtures.achievementsDeleteInput();

        assertThat(GitLabAchievementsDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAchievementsRevokeInputIsCopied() {
        final GitLabAchievementsRevokeInput fixture = ModelCatalogFixtures.achievementsRevokeInput();

        assertThat(GitLabAchievementsRevokeInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAchievementsUpdateInputIsCopied() {
        final GitLabAchievementsUpdateInput fixture = ModelCatalogFixtures.achievementsUpdateInput();

        assertThat(GitLabAchievementsUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOnUserAssignedMergeRequestsFilterIsCopied() {
        final GitLabAddOnUserAssignedMergeRequestsFilter fixture =
                ModelCatalogFixtures.addOnUserAssignedMergeRequestsFilter();

        assertThat(GitLabAddOnUserAssignedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOnUserAuthoredMergeRequestsFilterIsCopied() {
        final GitLabAddOnUserAuthoredMergeRequestsFilter fixture =
                ModelCatalogFixtures.addOnUserAuthoredMergeRequestsFilter();

        assertThat(GitLabAddOnUserAuthoredMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOnUserContributedProjectsFilterIsCopied() {
        final GitLabAddOnUserContributedProjectsFilter fixture =
                ModelCatalogFixtures.addOnUserContributedProjectsFilter();

        assertThat(GitLabAddOnUserContributedProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOnUserEventsFilterIsCopied() {
        final GitLabAddOnUserEventsFilter fixture = ModelCatalogFixtures.addOnUserEventsFilter();

        assertThat(GitLabAddOnUserEventsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOnUserGroupCountFilterIsCopied() {
        final GitLabAddOnUserGroupCountFilter fixture = ModelCatalogFixtures.addOnUserGroupCountFilter();

        assertThat(GitLabAddOnUserGroupCountFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOnUserGroupsFilterIsCopied() {
        final GitLabAddOnUserGroupsFilter fixture = ModelCatalogFixtures.addOnUserGroupsFilter();

        assertThat(GitLabAddOnUserGroupsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOnUserOrganizationsFilterIsCopied() {
        final GitLabAddOnUserOrganizationsFilter fixture = ModelCatalogFixtures.addOnUserOrganizationsFilter();

        assertThat(GitLabAddOnUserOrganizationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOnUserPersonalAccessTokensFilterIsCopied() {
        final GitLabAddOnUserPersonalAccessTokensFilter fixture =
                ModelCatalogFixtures.addOnUserPersonalAccessTokensFilter();

        assertThat(GitLabAddOnUserPersonalAccessTokensFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOnUserProjectCountFilterIsCopied() {
        final GitLabAddOnUserProjectCountFilter fixture = ModelCatalogFixtures.addOnUserProjectCountFilter();

        assertThat(GitLabAddOnUserProjectCountFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOnUserReviewRequestedMergeRequestsFilterIsCopied() {
        final GitLabAddOnUserReviewRequestedMergeRequestsFilter fixture =
                ModelCatalogFixtures.addOnUserReviewRequestedMergeRequestsFilter();

        assertThat(GitLabAddOnUserReviewRequestedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOnUserSnippetsFilterIsCopied() {
        final GitLabAddOnUserSnippetsFilter fixture = ModelCatalogFixtures.addOnUserSnippetsFilter();

        assertThat(GitLabAddOnUserSnippetsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOnUserStarredProjectsFilterIsCopied() {
        final GitLabAddOnUserStarredProjectsFilter fixture = ModelCatalogFixtures.addOnUserStarredProjectsFilter();

        assertThat(GitLabAddOnUserStarredProjectsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOnUserTimelogsFilterIsCopied() {
        final GitLabAddOnUserTimelogsFilter fixture = ModelCatalogFixtures.addOnUserTimelogsFilter();

        assertThat(GitLabAddOnUserTimelogsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOnUserTodosFilterIsCopied() {
        final GitLabAddOnUserTodosFilter fixture = ModelCatalogFixtures.addOnUserTodosFilter();

        assertThat(GitLabAddOnUserTodosFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOnUserUserAchievementsFilterIsCopied() {
        final GitLabAddOnUserUserAchievementsFilter fixture = ModelCatalogFixtures.addOnUserUserAchievementsFilter();

        assertThat(GitLabAddOnUserUserAchievementsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOnUserWorkspacesFilterIsCopied() {
        final GitLabAddOnUserWorkspacesFilter fixture = ModelCatalogFixtures.addOnUserWorkspacesFilter();

        assertThat(GitLabAddOnUserWorkspacesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddProjectToSecurityDashboardInputIsCopied() {
        final GitLabAddProjectToSecurityDashboardInput fixture =
                ModelCatalogFixtures.addProjectToSecurityDashboardInput();

        assertThat(GitLabAddProjectToSecurityDashboardInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAdminClearDuoAvailabilityInputIsCopied() {
        final GitLabAdminClearDuoAvailabilityInput fixture = ModelCatalogFixtures.adminClearDuoAvailabilityInput();

        assertThat(GitLabAdminClearDuoAvailabilityInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAdminRolesLdapSyncInputIsCopied() {
        final GitLabAdminRolesLdapSyncInput fixture = ModelCatalogFixtures.adminRolesLdapSyncInput();

        assertThat(GitLabAdminRolesLdapSyncInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAdminSetDuoAvailabilityInputIsCopied() {
        final GitLabAdminSetDuoAvailabilityInput fixture = ModelCatalogFixtures.adminSetDuoAvailabilityInput();

        assertThat(GitLabAdminSetDuoAvailabilityInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAdminSidekiqQueuesDeleteJobsInputIsCopied() {
        final GitLabAdminSidekiqQueuesDeleteJobsInput fixture =
                ModelCatalogFixtures.adminSidekiqQueuesDeleteJobsInput();

        assertThat(GitLabAdminSidekiqQueuesDeleteJobsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAgentPlatformMetricsFlowMetricsFilterIsCopied() {
        final GitLabAgentPlatformMetricsFlowMetricsFilter fixture =
                ModelCatalogFixtures.agentPlatformMetricsFlowMetricsFilter();

        assertThat(GitLabAgentPlatformMetricsFlowMetricsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAgentPlatformMetricsNotInputIsCopied() {
        final GitLabAgentPlatformMetricsNotInput fixture = ModelCatalogFixtures.agentPlatformMetricsNotInput();

        assertThat(GitLabAgentPlatformMetricsNotInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilterIsCopied() {
        final GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilter fixture =
                ModelCatalogFixtures.agentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilter();

        assertThat(GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenAgentPlatformSessionsAggregationResponseDurationMetricsQuantileFilterIsCopied() {
        final GitLabAgentPlatformSessionsAggregationResponseDurationMetricsQuantileFilter fixture =
                ModelCatalogFixtures.agentPlatformSessionsAggregationResponseDurationMetricsQuantileFilter();

        assertThat(GitLabAgentPlatformSessionsAggregationResponseDurationMetricsQuantileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAgentPlatformSessionsAggregationResponseDurationQuantileFilterIsCopied() {
        final GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilter fixture =
                ModelCatalogFixtures.agentPlatformSessionsAggregationResponseDurationQuantileFilter();

        assertThat(GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAgentPlatformSessionsAggregationScopeAggregatedFilterIsCopied() {
        final GitLabAgentPlatformSessionsAggregationScopeAggregatedFilter fixture =
                ModelCatalogFixtures.agentPlatformSessionsAggregationScopeAggregatedFilter();

        assertThat(GitLabAgentPlatformSessionsAggregationScopeAggregatedFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAggregationOrderIsCopied() {
        final GitLabAggregationOrder fixture = ModelCatalogFixtures.aggregationOrder();

        assertThat(GitLabAggregationOrderBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAggregationScopeInputIsCopied() {
        final GitLabAggregationScopeInput fixture = ModelCatalogFixtures.aggregationScopeInput();

        assertThat(GitLabAggregationScopeInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiActionInputIsCopied() {
        final GitLabAiActionInput fixture = ModelCatalogFixtures.aiActionInput();

        assertThat(GitLabAiActionInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiAdditionalContextInputIsCopied() {
        final GitLabAiAdditionalContextInput fixture = ModelCatalogFixtures.aiAdditionalContextInput();

        assertThat(GitLabAiAdditionalContextInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiAgenticChatInputIsCopied() {
        final GitLabAiAgenticChatInput fixture = ModelCatalogFixtures.aiAgenticChatInput();

        assertThat(GitLabAiAgenticChatInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogAgentCreateInputIsCopied() {
        final GitLabAiCatalogAgentCreateInput fixture = ModelCatalogFixtures.aiCatalogAgentCreateInput();

        assertThat(GitLabAiCatalogAgentCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogAgentDeleteInputIsCopied() {
        final GitLabAiCatalogAgentDeleteInput fixture = ModelCatalogFixtures.aiCatalogAgentDeleteInput();

        assertThat(GitLabAiCatalogAgentDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogAgentEffectiveVersionFilterIsCopied() {
        final GitLabAiCatalogAgentEffectiveVersionFilter fixture =
                ModelCatalogFixtures.aiCatalogAgentEffectiveVersionFilter();

        assertThat(GitLabAiCatalogAgentEffectiveVersionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogAgentLatestVersionFilterIsCopied() {
        final GitLabAiCatalogAgentLatestVersionFilter fixture =
                ModelCatalogFixtures.aiCatalogAgentLatestVersionFilter();

        assertThat(GitLabAiCatalogAgentLatestVersionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogAgentUpdateInputIsCopied() {
        final GitLabAiCatalogAgentUpdateInput fixture = ModelCatalogFixtures.aiCatalogAgentUpdateInput();

        assertThat(GitLabAiCatalogAgentUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogFlowCreateInputIsCopied() {
        final GitLabAiCatalogFlowCreateInput fixture = ModelCatalogFixtures.aiCatalogFlowCreateInput();

        assertThat(GitLabAiCatalogFlowCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogFlowDeleteInputIsCopied() {
        final GitLabAiCatalogFlowDeleteInput fixture = ModelCatalogFixtures.aiCatalogFlowDeleteInput();

        assertThat(GitLabAiCatalogFlowDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogFlowEffectiveVersionFilterIsCopied() {
        final GitLabAiCatalogFlowEffectiveVersionFilter fixture =
                ModelCatalogFixtures.aiCatalogFlowEffectiveVersionFilter();

        assertThat(GitLabAiCatalogFlowEffectiveVersionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogFlowLatestVersionFilterIsCopied() {
        final GitLabAiCatalogFlowLatestVersionFilter fixture = ModelCatalogFixtures.aiCatalogFlowLatestVersionFilter();

        assertThat(GitLabAiCatalogFlowLatestVersionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogFlowUpdateInputIsCopied() {
        final GitLabAiCatalogFlowUpdateInput fixture = ModelCatalogFixtures.aiCatalogFlowUpdateInput();

        assertThat(GitLabAiCatalogFlowUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogItemConsumerBulkCreateInputIsCopied() {
        final GitLabAiCatalogItemConsumerBulkCreateInput fixture =
                ModelCatalogFixtures.aiCatalogItemConsumerBulkCreateInput();

        assertThat(GitLabAiCatalogItemConsumerBulkCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogItemConsumerCreateInputIsCopied() {
        final GitLabAiCatalogItemConsumerCreateInput fixture = ModelCatalogFixtures.aiCatalogItemConsumerCreateInput();

        assertThat(GitLabAiCatalogItemConsumerCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogItemConsumerDeleteInputIsCopied() {
        final GitLabAiCatalogItemConsumerDeleteInput fixture = ModelCatalogFixtures.aiCatalogItemConsumerDeleteInput();

        assertThat(GitLabAiCatalogItemConsumerDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogItemConsumerUpdateInputIsCopied() {
        final GitLabAiCatalogItemConsumerUpdateInput fixture = ModelCatalogFixtures.aiCatalogItemConsumerUpdateInput();

        assertThat(GitLabAiCatalogItemConsumerUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogItemConsumerVariableInputIsCopied() {
        final GitLabAiCatalogItemConsumerVariableInput fixture =
                ModelCatalogFixtures.aiCatalogItemConsumerVariableInput();

        assertThat(GitLabAiCatalogItemConsumerVariableInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogItemEffectiveVersionFilterIsCopied() {
        final GitLabAiCatalogItemEffectiveVersionFilter fixture =
                ModelCatalogFixtures.aiCatalogItemEffectiveVersionFilter();

        assertThat(GitLabAiCatalogItemEffectiveVersionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogItemLatestVersionFilterIsCopied() {
        final GitLabAiCatalogItemLatestVersionFilter fixture = ModelCatalogFixtures.aiCatalogItemLatestVersionFilter();

        assertThat(GitLabAiCatalogItemLatestVersionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogItemReportInputIsCopied() {
        final GitLabAiCatalogItemReportInput fixture = ModelCatalogFixtures.aiCatalogItemReportInput();

        assertThat(GitLabAiCatalogItemReportInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogItemStarInputIsCopied() {
        final GitLabAiCatalogItemStarInput fixture = ModelCatalogFixtures.aiCatalogItemStarInput();

        assertThat(GitLabAiCatalogItemStarInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogItemVersionRestoreInputIsCopied() {
        final GitLabAiCatalogItemVersionRestoreInput fixture = ModelCatalogFixtures.aiCatalogItemVersionRestoreInput();

        assertThat(GitLabAiCatalogItemVersionRestoreInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogMcpServerBlockStatusFilterIsCopied() {
        final GitLabAiCatalogMcpServerBlockStatusFilter fixture =
                ModelCatalogFixtures.aiCatalogMcpServerBlockStatusFilter();

        assertThat(GitLabAiCatalogMcpServerBlockStatusFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogMcpServerCreateInputIsCopied() {
        final GitLabAiCatalogMcpServerCreateInput fixture = ModelCatalogFixtures.aiCatalogMcpServerCreateInput();

        assertThat(GitLabAiCatalogMcpServerCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogMcpServerSetBlockInputIsCopied() {
        final GitLabAiCatalogMcpServerSetBlockInput fixture = ModelCatalogFixtures.aiCatalogMcpServerSetBlockInput();

        assertThat(GitLabAiCatalogMcpServerSetBlockInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogMcpServerUpdateInputIsCopied() {
        final GitLabAiCatalogMcpServerUpdateInput fixture = ModelCatalogFixtures.aiCatalogMcpServerUpdateInput();

        assertThat(GitLabAiCatalogMcpServerUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogSkillEffectiveVersionFilterIsCopied() {
        final GitLabAiCatalogSkillEffectiveVersionFilter fixture =
                ModelCatalogFixtures.aiCatalogSkillEffectiveVersionFilter();

        assertThat(GitLabAiCatalogSkillEffectiveVersionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogSkillLatestVersionFilterIsCopied() {
        final GitLabAiCatalogSkillLatestVersionFilter fixture =
                ModelCatalogFixtures.aiCatalogSkillLatestVersionFilter();

        assertThat(GitLabAiCatalogSkillLatestVersionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogSoftwareFactoryEffectiveVersionFilterIsCopied() {
        final GitLabAiCatalogSoftwareFactoryEffectiveVersionFilter fixture =
                ModelCatalogFixtures.aiCatalogSoftwareFactoryEffectiveVersionFilter();

        assertThat(GitLabAiCatalogSoftwareFactoryEffectiveVersionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogSoftwareFactoryLatestVersionFilterIsCopied() {
        final GitLabAiCatalogSoftwareFactoryLatestVersionFilter fixture =
                ModelCatalogFixtures.aiCatalogSoftwareFactoryLatestVersionFilter();

        assertThat(GitLabAiCatalogSoftwareFactoryLatestVersionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogThirdPartyFlowCreateInputIsCopied() {
        final GitLabAiCatalogThirdPartyFlowCreateInput fixture =
                ModelCatalogFixtures.aiCatalogThirdPartyFlowCreateInput();

        assertThat(GitLabAiCatalogThirdPartyFlowCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogThirdPartyFlowDeleteInputIsCopied() {
        final GitLabAiCatalogThirdPartyFlowDeleteInput fixture =
                ModelCatalogFixtures.aiCatalogThirdPartyFlowDeleteInput();

        assertThat(GitLabAiCatalogThirdPartyFlowDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogThirdPartyFlowEffectiveVersionFilterIsCopied() {
        final GitLabAiCatalogThirdPartyFlowEffectiveVersionFilter fixture =
                ModelCatalogFixtures.aiCatalogThirdPartyFlowEffectiveVersionFilter();

        assertThat(GitLabAiCatalogThirdPartyFlowEffectiveVersionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogThirdPartyFlowLatestVersionFilterIsCopied() {
        final GitLabAiCatalogThirdPartyFlowLatestVersionFilter fixture =
                ModelCatalogFixtures.aiCatalogThirdPartyFlowLatestVersionFilter();

        assertThat(GitLabAiCatalogThirdPartyFlowLatestVersionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogThirdPartyFlowUpdateInputIsCopied() {
        final GitLabAiCatalogThirdPartyFlowUpdateInput fixture =
                ModelCatalogFixtures.aiCatalogThirdPartyFlowUpdateInput();

        assertThat(GitLabAiCatalogThirdPartyFlowUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogTriggerConditionsGroupInputIsCopied() {
        final GitLabAiCatalogTriggerConditionsGroupInput fixture =
                ModelCatalogFixtures.aiCatalogTriggerConditionsGroupInput();

        assertThat(GitLabAiCatalogTriggerConditionsGroupInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogTriggerConditionsInputIsCopied() {
        final GitLabAiCatalogTriggerConditionsInput fixture = ModelCatalogFixtures.aiCatalogTriggerConditionsInput();

        assertThat(GitLabAiCatalogTriggerConditionsInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCatalogTriggerConditionsRuleItemInputIsCopied() {
        final GitLabAiCatalogTriggerConditionsRuleItemInput fixture =
                ModelCatalogFixtures.aiCatalogTriggerConditionsRuleItemInput();

        assertThat(GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiChatInputIsCopied() {
        final GitLabAiChatInput fixture = ModelCatalogFixtures.aiChatInput();

        assertThat(GitLabAiChatInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiCurrentFileInputIsCopied() {
        final GitLabAiCurrentFileInput fixture = ModelCatalogFixtures.aiCurrentFileInput();

        assertThat(GitLabAiCurrentFileInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiDomainSettingsInstanceUpdateInputIsCopied() {
        final GitLabAiDomainSettingsInstanceUpdateInput fixture =
                ModelCatalogFixtures.aiDomainSettingsInstanceUpdateInput();

        assertThat(GitLabAiDomainSettingsInstanceUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiDomainSettingsNamespaceUpdateInputIsCopied() {
        final GitLabAiDomainSettingsNamespaceUpdateInput fixture =
                ModelCatalogFixtures.aiDomainSettingsNamespaceUpdateInput();

        assertThat(GitLabAiDomainSettingsNamespaceUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiDuoWorkflowCreateInputIsCopied() {
        final GitLabAiDuoWorkflowCreateInput fixture = ModelCatalogFixtures.aiDuoWorkflowCreateInput();

        assertThat(GitLabAiDuoWorkflowCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiExplainVulnerabilityInputIsCopied() {
        final GitLabAiExplainVulnerabilityInput fixture = ModelCatalogFixtures.aiExplainVulnerabilityInput();

        assertThat(GitLabAiExplainVulnerabilityInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiFeatureSettingModelAllowlistUpdateInputIsCopied() {
        final GitLabAiFeatureSettingModelAllowlistUpdateInput fixture =
                ModelCatalogFixtures.aiFeatureSettingModelAllowlistUpdateInput();

        assertThat(GitLabAiFeatureSettingModelAllowlistUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiFeatureSettingUpdateInputIsCopied() {
        final GitLabAiFeatureSettingUpdateInput fixture = ModelCatalogFixtures.aiFeatureSettingUpdateInput();

        assertThat(GitLabAiFeatureSettingUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiFlowScheduleCreateInputIsCopied() {
        final GitLabAiFlowScheduleCreateInput fixture = ModelCatalogFixtures.aiFlowScheduleCreateInput();

        assertThat(GitLabAiFlowScheduleCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiFlowScheduleDeleteInputIsCopied() {
        final GitLabAiFlowScheduleDeleteInput fixture = ModelCatalogFixtures.aiFlowScheduleDeleteInput();

        assertThat(GitLabAiFlowScheduleDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiFlowScheduleUpdateInputIsCopied() {
        final GitLabAiFlowScheduleUpdateInput fixture = ModelCatalogFixtures.aiFlowScheduleUpdateInput();

        assertThat(GitLabAiFlowScheduleUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiFlowTriggerCreateInputIsCopied() {
        final GitLabAiFlowTriggerCreateInput fixture = ModelCatalogFixtures.aiFlowTriggerCreateInput();

        assertThat(GitLabAiFlowTriggerCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiFlowTriggerDeleteInputIsCopied() {
        final GitLabAiFlowTriggerDeleteInput fixture = ModelCatalogFixtures.aiFlowTriggerDeleteInput();

        assertThat(GitLabAiFlowTriggerDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiFlowTriggerTypeSessionsFilterIsCopied() {
        final GitLabAiFlowTriggerTypeSessionsFilter fixture = ModelCatalogFixtures.aiFlowTriggerTypeSessionsFilter();

        assertThat(GitLabAiFlowTriggerTypeSessionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiFlowTriggerUpdateInputIsCopied() {
        final GitLabAiFlowTriggerUpdateInput fixture = ModelCatalogFixtures.aiFlowTriggerUpdateInput();

        assertThat(GitLabAiFlowTriggerUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiGenerateCommitMessageInputIsCopied() {
        final GitLabAiGenerateCommitMessageInput fixture = ModelCatalogFixtures.aiGenerateCommitMessageInput();

        assertThat(GitLabAiGenerateCommitMessageInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiGenerateDescriptionInputIsCopied() {
        final GitLabAiGenerateDescriptionInput fixture = ModelCatalogFixtures.aiGenerateDescriptionInput();

        assertThat(GitLabAiGenerateDescriptionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiGovernanceMetricsConnectedAgentsFilterIsCopied() {
        final GitLabAiGovernanceMetricsConnectedAgentsFilter fixture =
                ModelCatalogFixtures.aiGovernanceMetricsConnectedAgentsFilter();

        assertThat(GitLabAiGovernanceMetricsConnectedAgentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiGovernanceMetricsTopProjectsFilterIsCopied() {
        final GitLabAiGovernanceMetricsTopProjectsFilter fixture =
                ModelCatalogFixtures.aiGovernanceMetricsTopProjectsFilter();

        assertThat(GitLabAiGovernanceMetricsTopProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiGovernanceMetricsTopUsersFilterIsCopied() {
        final GitLabAiGovernanceMetricsTopUsersFilter fixture =
                ModelCatalogFixtures.aiGovernanceMetricsTopUsersFilter();

        assertThat(GitLabAiGovernanceMetricsTopUsersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiGovernanceSessionNegatedFilterInputIsCopied() {
        final GitLabAiGovernanceSessionNegatedFilterInput fixture =
                ModelCatalogFixtures.aiGovernanceSessionNegatedFilterInput();

        assertThat(GitLabAiGovernanceSessionNegatedFilterInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiGovernanceSessionNoteLinksFilterIsCopied() {
        final GitLabAiGovernanceSessionNoteLinksFilter fixture =
                ModelCatalogFixtures.aiGovernanceSessionNoteLinksFilter();

        assertThat(GitLabAiGovernanceSessionNoteLinksFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiInstanceUsageDataAllFilterIsCopied() {
        final GitLabAiInstanceUsageDataAllFilter fixture = ModelCatalogFixtures.aiInstanceUsageDataAllFilter();

        assertThat(GitLabAiInstanceUsageDataAllFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiMetricsAgentPlatformFilterIsCopied() {
        final GitLabAiMetricsAgentPlatformFilter fixture = ModelCatalogFixtures.aiMetricsAgentPlatformFilter();

        assertThat(GitLabAiMetricsAgentPlatformFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiMetricsCodeSuggestionsFilterIsCopied() {
        final GitLabAiMetricsCodeSuggestionsFilter fixture = ModelCatalogFixtures.aiMetricsCodeSuggestionsFilter();

        assertThat(GitLabAiMetricsCodeSuggestionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiModelBoundaryBlockedModelInputIsCopied() {
        final GitLabAiModelBoundaryBlockedModelInput fixture = ModelCatalogFixtures.aiModelBoundaryBlockedModelInput();

        assertThat(GitLabAiModelBoundaryBlockedModelInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiModelBoundaryUpdateInputIsCopied() {
        final GitLabAiModelBoundaryUpdateInput fixture = ModelCatalogFixtures.aiModelBoundaryUpdateInput();

        assertThat(GitLabAiModelBoundaryUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiModelSelectionNamespaceModelAllowlistUpdateInputIsCopied() {
        final GitLabAiModelSelectionNamespaceModelAllowlistUpdateInput fixture =
                ModelCatalogFixtures.aiModelSelectionNamespaceModelAllowlistUpdateInput();

        assertThat(GitLabAiModelSelectionNamespaceModelAllowlistUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiModelSelectionNamespaceUpdateInputIsCopied() {
        final GitLabAiModelSelectionNamespaceUpdateInput fixture =
                ModelCatalogFixtures.aiModelSelectionNamespaceUpdateInput();

        assertThat(GitLabAiModelSelectionNamespaceUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiProjectMemoryDeleteInputIsCopied() {
        final GitLabAiProjectMemoryDeleteInput fixture = ModelCatalogFixtures.aiProjectMemoryDeleteInput();

        assertThat(GitLabAiProjectMemoryDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiProjectMemorySaveInputIsCopied() {
        final GitLabAiProjectMemorySaveInput fixture = ModelCatalogFixtures.aiProjectMemorySaveInput();

        assertThat(GitLabAiProjectMemorySaveInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiResolveVulnerabilityInputIsCopied() {
        final GitLabAiResolveVulnerabilityInput fixture = ModelCatalogFixtures.aiResolveVulnerabilityInput();

        assertThat(GitLabAiResolveVulnerabilityInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiSelfHostedModelConnectionCheckInputIsCopied() {
        final GitLabAiSelfHostedModelConnectionCheckInput fixture =
                ModelCatalogFixtures.aiSelfHostedModelConnectionCheckInput();

        assertThat(GitLabAiSelfHostedModelConnectionCheckInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiSelfHostedModelCreateInputIsCopied() {
        final GitLabAiSelfHostedModelCreateInput fixture = ModelCatalogFixtures.aiSelfHostedModelCreateInput();

        assertThat(GitLabAiSelfHostedModelCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiSelfHostedModelDeleteInputIsCopied() {
        final GitLabAiSelfHostedModelDeleteInput fixture = ModelCatalogFixtures.aiSelfHostedModelDeleteInput();

        assertThat(GitLabAiSelfHostedModelDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiSelfHostedModelUpdateInputIsCopied() {
        final GitLabAiSelfHostedModelUpdateInput fixture = ModelCatalogFixtures.aiSelfHostedModelUpdateInput();

        assertThat(GitLabAiSelfHostedModelUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiSummarizeNewMergeRequestInputIsCopied() {
        final GitLabAiSummarizeNewMergeRequestInput fixture = ModelCatalogFixtures.aiSummarizeNewMergeRequestInput();

        assertThat(GitLabAiSummarizeNewMergeRequestInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiSummarizeReviewInputIsCopied() {
        final GitLabAiSummarizeReviewInput fixture = ModelCatalogFixtures.aiSummarizeReviewInput();

        assertThat(GitLabAiSummarizeReviewInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiUsageDataAllFilterIsCopied() {
        final GitLabAiUsageDataAllFilter fixture = ModelCatalogFixtures.aiUsageDataAllFilter();

        assertThat(GitLabAiUsageDataAllFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiUsageDataCodeSuggestionEventsFilterIsCopied() {
        final GitLabAiUsageDataCodeSuggestionEventsFilter fixture =
                ModelCatalogFixtures.aiUsageDataCodeSuggestionEventsFilter();

        assertThat(GitLabAiUsageDataCodeSuggestionEventsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiUserMemoryUpdateInputIsCopied() {
        final GitLabAiUserMemoryUpdateInput fixture = ModelCatalogFixtures.aiUserMemoryUpdateInput();

        assertThat(GitLabAiUserMemoryUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAlertManagementAlertNotesFilterIsCopied() {
        final GitLabAlertManagementAlertNotesFilter fixture = ModelCatalogFixtures.alertManagementAlertNotesFilter();

        assertThat(GitLabAlertManagementAlertNotesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAlertManagementAlertTodosFilterIsCopied() {
        final GitLabAlertManagementAlertTodosFilter fixture = ModelCatalogFixtures.alertManagementAlertTodosFilter();

        assertThat(GitLabAlertManagementAlertTodosFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAlertManagementPayloadAlertFieldInputIsCopied() {
        final GitLabAlertManagementPayloadAlertFieldInput fixture =
                ModelCatalogFixtures.alertManagementPayloadAlertFieldInput();

        assertThat(GitLabAlertManagementPayloadAlertFieldInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAlertSetAssigneesInputIsCopied() {
        final GitLabAlertSetAssigneesInput fixture = ModelCatalogFixtures.alertSetAssigneesInput();

        assertThat(GitLabAlertSetAssigneesInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAlertTodoCreateInputIsCopied() {
        final GitLabAlertTodoCreateInput fixture = ModelCatalogFixtures.alertTodoCreateInput();

        assertThat(GitLabAlertTodoCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsAgentPlatformCreditsSyncedAtFilterIsCopied() {
        final GitLabAnalyticsAgentPlatformCreditsSyncedAtFilter fixture =
                ModelCatalogFixtures.analyticsAgentPlatformCreditsSyncedAtFilter();

        assertThat(GitLabAnalyticsAgentPlatformCreditsSyncedAtFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsAgentPlatformSessionsFilterIsCopied() {
        final GitLabAnalyticsAgentPlatformSessionsFilter fixture =
                ModelCatalogFixtures.analyticsAgentPlatformSessionsFilter();

        assertThat(GitLabAnalyticsAgentPlatformSessionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsContributionsFilterIsCopied() {
        final GitLabAnalyticsContributionsFilter fixture = ModelCatalogFixtures.analyticsContributionsFilter();

        assertThat(GitLabAnalyticsContributionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsDeploymentsFilterIsCopied() {
        final GitLabAnalyticsDeploymentsFilter fixture = ModelCatalogFixtures.analyticsDeploymentsFilter();

        assertThat(GitLabAnalyticsDeploymentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsDoraMetricsFilterIsCopied() {
        final GitLabAnalyticsDoraMetricsFilter fixture = ModelCatalogFixtures.analyticsDoraMetricsFilter();

        assertThat(GitLabAnalyticsDoraMetricsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsDuoCodeSuggestionsFilterIsCopied() {
        final GitLabAnalyticsDuoCodeSuggestionsFilter fixture =
                ModelCatalogFixtures.analyticsDuoCodeSuggestionsFilter();

        assertThat(GitLabAnalyticsDuoCodeSuggestionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsDuoToolCallsFilterIsCopied() {
        final GitLabAnalyticsDuoToolCallsFilter fixture = ModelCatalogFixtures.analyticsDuoToolCallsFilter();

        assertThat(GitLabAnalyticsDuoToolCallsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsDuoUsageEventsFilterIsCopied() {
        final GitLabAnalyticsDuoUsageEventsFilter fixture = ModelCatalogFixtures.analyticsDuoUsageEventsFilter();

        assertThat(GitLabAnalyticsDuoUsageEventsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsDuoWorkflowsFilterIsCopied() {
        final GitLabAnalyticsDuoWorkflowsFilter fixture = ModelCatalogFixtures.analyticsDuoWorkflowsFilter();

        assertThat(GitLabAnalyticsDuoWorkflowsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsMergeRequestsFilterIsCopied() {
        final GitLabAnalyticsMergeRequestsFilter fixture = ModelCatalogFixtures.analyticsMergeRequestsFilter();

        assertThat(GitLabAnalyticsMergeRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsPipelinesFilterIsCopied() {
        final GitLabAnalyticsPipelinesFilter fixture = ModelCatalogFixtures.analyticsPipelinesFilter();

        assertThat(GitLabAnalyticsPipelinesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyzerFilterInputIsCopied() {
        final GitLabAnalyzerFilterInput fixture = ModelCatalogFixtures.analyzerFilterInput();

        assertThat(GitLabAnalyzerFilterInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnthropicComplianceIntegrationCreateInputIsCopied() {
        final GitLabAnthropicComplianceIntegrationCreateInput fixture =
                ModelCatalogFixtures.anthropicComplianceIntegrationCreateInput();

        assertThat(GitLabAnthropicComplianceIntegrationCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnthropicComplianceIntegrationDeleteInputIsCopied() {
        final GitLabAnthropicComplianceIntegrationDeleteInput fixture =
                ModelCatalogFixtures.anthropicComplianceIntegrationDeleteInput();

        assertThat(GitLabAnthropicComplianceIntegrationDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnthropicComplianceIntegrationUpdateInputIsCopied() {
        final GitLabAnthropicComplianceIntegrationUpdateInput fixture =
                ModelCatalogFixtures.anthropicComplianceIntegrationUpdateInput();

        assertThat(GitLabAnthropicComplianceIntegrationUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApprovalProjectRuleDeleteInputIsCopied() {
        final GitLabApprovalProjectRuleDeleteInput fixture = ModelCatalogFixtures.approvalProjectRuleDeleteInput();

        assertThat(GitLabApprovalProjectRuleDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApprovalProjectRuleUpdateInputIsCopied() {
        final GitLabApprovalProjectRuleUpdateInput fixture = ModelCatalogFixtures.approvalProjectRuleUpdateInput();

        assertThat(GitLabApprovalProjectRuleUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApproveDeploymentInputIsCopied() {
        final GitLabApproveDeploymentInput fixture = ModelCatalogFixtures.approveDeploymentInput();

        assertThat(GitLabApproveDeploymentInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralActivateInputIsCopied() {
        final GitLabArtifactCentralActivateInput fixture = ModelCatalogFixtures.artifactCentralActivateInput();

        assertThat(GitLabArtifactCentralActivateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralArtifactDeleteInputIsCopied() {
        final GitLabArtifactCentralArtifactDeleteInput fixture =
                ModelCatalogFixtures.artifactCentralArtifactDeleteInput();

        assertThat(GitLabArtifactCentralArtifactDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralContainerTagDeleteInputIsCopied() {
        final GitLabArtifactCentralContainerTagDeleteInput fixture =
                ModelCatalogFixtures.artifactCentralContainerTagDeleteInput();

        assertThat(GitLabArtifactCentralContainerTagDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralDebianPackageDetailsVersionsFilterIsCopied() {
        final GitLabArtifactCentralDebianPackageDetailsVersionsFilter fixture =
                ModelCatalogFixtures.artifactCentralDebianPackageDetailsVersionsFilter();

        assertThat(GitLabArtifactCentralDebianPackageDetailsVersionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralDebianPackageVersionsFilterIsCopied() {
        final GitLabArtifactCentralDebianPackageVersionsFilter fixture =
                ModelCatalogFixtures.artifactCentralDebianPackageVersionsFilter();

        assertThat(GitLabArtifactCentralDebianPackageVersionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralDebianSettingsInputIsCopied() {
        final GitLabArtifactCentralDebianSettingsInput fixture =
                ModelCatalogFixtures.artifactCentralDebianSettingsInput();

        assertThat(GitLabArtifactCentralDebianSettingsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralDebianSigningKeyCreateInputIsCopied() {
        final GitLabArtifactCentralDebianSigningKeyCreateInput fixture =
                ModelCatalogFixtures.artifactCentralDebianSigningKeyCreateInput();

        assertThat(GitLabArtifactCentralDebianSigningKeyCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralDebianSigningKeyDeleteInputIsCopied() {
        final GitLabArtifactCentralDebianSigningKeyDeleteInput fixture =
                ModelCatalogFixtures.artifactCentralDebianSigningKeyDeleteInput();

        assertThat(GitLabArtifactCentralDebianSigningKeyDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralDebianSigningKeySetDefaultInputIsCopied() {
        final GitLabArtifactCentralDebianSigningKeySetDefaultInput fixture =
                ModelCatalogFixtures.artifactCentralDebianSigningKeySetDefaultInput();

        assertThat(GitLabArtifactCentralDebianSigningKeySetDefaultInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralDisableInputIsCopied() {
        final GitLabArtifactCentralDisableInput fixture = ModelCatalogFixtures.artifactCentralDisableInput();

        assertThat(GitLabArtifactCentralDisableInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralEnableInputIsCopied() {
        final GitLabArtifactCentralEnableInput fixture = ModelCatalogFixtures.artifactCentralEnableInput();

        assertThat(GitLabArtifactCentralEnableInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralGoPackageDetailsVersionsFilterIsCopied() {
        final GitLabArtifactCentralGoPackageDetailsVersionsFilter fixture =
                ModelCatalogFixtures.artifactCentralGoPackageDetailsVersionsFilter();

        assertThat(GitLabArtifactCentralGoPackageDetailsVersionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralGoPackageVersionsFilterIsCopied() {
        final GitLabArtifactCentralGoPackageVersionsFilter fixture =
                ModelCatalogFixtures.artifactCentralGoPackageVersionsFilter();

        assertThat(GitLabArtifactCentralGoPackageVersionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralImageManifestSelectionFilterIsCopied() {
        final GitLabArtifactCentralImageManifestSelectionFilter fixture =
                ModelCatalogFixtures.artifactCentralImageManifestSelectionFilter();

        assertThat(GitLabArtifactCentralImageManifestSelectionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralImageManifestsFilterIsCopied() {
        final GitLabArtifactCentralImageManifestsFilter fixture =
                ModelCatalogFixtures.artifactCentralImageManifestsFilter();

        assertThat(GitLabArtifactCentralImageManifestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralImageMatchingManifestsCountFilterIsCopied() {
        final GitLabArtifactCentralImageMatchingManifestsCountFilter fixture =
                ModelCatalogFixtures.artifactCentralImageMatchingManifestsCountFilter();

        assertThat(GitLabArtifactCentralImageMatchingManifestsCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralManifestDeleteInputIsCopied() {
        final GitLabArtifactCentralManifestDeleteInput fixture =
                ModelCatalogFixtures.artifactCentralManifestDeleteInput();

        assertThat(GitLabArtifactCentralManifestDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralManifestsBulkDeleteInputIsCopied() {
        final GitLabArtifactCentralManifestsBulkDeleteInput fixture =
                ModelCatalogFixtures.artifactCentralManifestsBulkDeleteInput();

        assertThat(GitLabArtifactCentralManifestsBulkDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralMavenPackageDetailsMatchingVersionsCountFilterIsCopied() {
        final GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilter fixture =
                ModelCatalogFixtures.artifactCentralMavenPackageDetailsMatchingVersionsCountFilter();

        assertThat(GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralMavenPackageDetailsVersionSelectionFilterIsCopied() {
        final GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilter fixture =
                ModelCatalogFixtures.artifactCentralMavenPackageDetailsVersionSelectionFilter();

        assertThat(GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralMavenPackageDetailsVersionsFilterIsCopied() {
        final GitLabArtifactCentralMavenPackageDetailsVersionsFilter fixture =
                ModelCatalogFixtures.artifactCentralMavenPackageDetailsVersionsFilter();

        assertThat(GitLabArtifactCentralMavenPackageDetailsVersionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralMavenPackageVersionsFilterIsCopied() {
        final GitLabArtifactCentralMavenPackageVersionsFilter fixture =
                ModelCatalogFixtures.artifactCentralMavenPackageVersionsFilter();

        assertThat(GitLabArtifactCentralMavenPackageVersionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralNpmDistTagDeleteInputIsCopied() {
        final GitLabArtifactCentralNpmDistTagDeleteInput fixture =
                ModelCatalogFixtures.artifactCentralNpmDistTagDeleteInput();

        assertThat(GitLabArtifactCentralNpmDistTagDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralNpmPackageDetailsMatchingVersionsCountFilterIsCopied() {
        final GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilter fixture =
                ModelCatalogFixtures.artifactCentralNpmPackageDetailsMatchingVersionsCountFilter();

        assertThat(GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralNpmPackageDetailsVersionSelectionFilterIsCopied() {
        final GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilter fixture =
                ModelCatalogFixtures.artifactCentralNpmPackageDetailsVersionSelectionFilter();

        assertThat(GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralNpmPackageDetailsVersionsFilterIsCopied() {
        final GitLabArtifactCentralNpmPackageDetailsVersionsFilter fixture =
                ModelCatalogFixtures.artifactCentralNpmPackageDetailsVersionsFilter();

        assertThat(GitLabArtifactCentralNpmPackageDetailsVersionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralNpmPackageVersionsFilterIsCopied() {
        final GitLabArtifactCentralNpmPackageVersionsFilter fixture =
                ModelCatalogFixtures.artifactCentralNpmPackageVersionsFilter();

        assertThat(GitLabArtifactCentralNpmPackageVersionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRemoteCredentialsInputIsCopied() {
        final GitLabArtifactCentralRemoteCredentialsInput fixture =
                ModelCatalogFixtures.artifactCentralRemoteCredentialsInput();

        assertThat(GitLabArtifactCentralRemoteCredentialsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRemoteSettingsInputIsCopied() {
        final GitLabArtifactCentralRemoteSettingsInput fixture =
                ModelCatalogFixtures.artifactCentralRemoteSettingsInput();

        assertThat(GitLabArtifactCentralRemoteSettingsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRepositoryArtifactsDeleteInputIsCopied() {
        final GitLabArtifactCentralRepositoryArtifactsDeleteInput fixture =
                ModelCatalogFixtures.artifactCentralRepositoryArtifactsDeleteInput();

        assertThat(GitLabArtifactCentralRepositoryArtifactsDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRepositoryCreateInputIsCopied() {
        final GitLabArtifactCentralRepositoryCreateInput fixture =
                ModelCatalogFixtures.artifactCentralRepositoryCreateInput();

        assertThat(GitLabArtifactCentralRepositoryCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRepositoryDeleteInputIsCopied() {
        final GitLabArtifactCentralRepositoryDeleteInput fixture =
                ModelCatalogFixtures.artifactCentralRepositoryDeleteInput();

        assertThat(GitLabArtifactCentralRepositoryDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRepositoryDetailsImagesFilterIsCopied() {
        final GitLabArtifactCentralRepositoryDetailsImagesFilter fixture =
                ModelCatalogFixtures.artifactCentralRepositoryDetailsImagesFilter();

        assertThat(GitLabArtifactCentralRepositoryDetailsImagesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRepositoryDetailsPackagesFilterIsCopied() {
        final GitLabArtifactCentralRepositoryDetailsPackagesFilter fixture =
                ModelCatalogFixtures.artifactCentralRepositoryDetailsPackagesFilter();

        assertThat(GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRepositoryTestConnectionInputIsCopied() {
        final GitLabArtifactCentralRepositoryTestConnectionInput fixture =
                ModelCatalogFixtures.artifactCentralRepositoryTestConnectionInput();

        assertThat(GitLabArtifactCentralRepositoryTestConnectionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRepositoryUpdateInputIsCopied() {
        final GitLabArtifactCentralRepositoryUpdateInput fixture =
                ModelCatalogFixtures.artifactCentralRepositoryUpdateInput();

        assertThat(GitLabArtifactCentralRepositoryUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRoleAssignmentInputIsCopied() {
        final GitLabArtifactCentralRoleAssignmentInput fixture =
                ModelCatalogFixtures.artifactCentralRoleAssignmentInput();

        assertThat(GitLabArtifactCentralRoleAssignmentInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRoleBulkGrantInputIsCopied() {
        final GitLabArtifactCentralRoleBulkGrantInput fixture =
                ModelCatalogFixtures.artifactCentralRoleBulkGrantInput();

        assertThat(GitLabArtifactCentralRoleBulkGrantInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRoleBulkRevokeInputIsCopied() {
        final GitLabArtifactCentralRoleBulkRevokeInput fixture =
                ModelCatalogFixtures.artifactCentralRoleBulkRevokeInput();

        assertThat(GitLabArtifactCentralRoleBulkRevokeInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRoleGrantInputIsCopied() {
        final GitLabArtifactCentralRoleGrantInput fixture = ModelCatalogFixtures.artifactCentralRoleGrantInput();

        assertThat(GitLabArtifactCentralRoleGrantInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRoleRevocationInputIsCopied() {
        final GitLabArtifactCentralRoleRevocationInput fixture =
                ModelCatalogFixtures.artifactCentralRoleRevocationInput();

        assertThat(GitLabArtifactCentralRoleRevocationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRoleRevokeInputIsCopied() {
        final GitLabArtifactCentralRoleRevokeInput fixture = ModelCatalogFixtures.artifactCentralRoleRevokeInput();

        assertThat(GitLabArtifactCentralRoleRevokeInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRpmPackageDetailsVersionsFilterIsCopied() {
        final GitLabArtifactCentralRpmPackageDetailsVersionsFilter fixture =
                ModelCatalogFixtures.artifactCentralRpmPackageDetailsVersionsFilter();

        assertThat(GitLabArtifactCentralRpmPackageDetailsVersionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRpmPackageVersionsFilterIsCopied() {
        final GitLabArtifactCentralRpmPackageVersionsFilter fixture =
                ModelCatalogFixtures.artifactCentralRpmPackageVersionsFilter();

        assertThat(GitLabArtifactCentralRpmPackageVersionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRpmSettingsInputIsCopied() {
        final GitLabArtifactCentralRpmSettingsInput fixture = ModelCatalogFixtures.artifactCentralRpmSettingsInput();

        assertThat(GitLabArtifactCentralRpmSettingsInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRpmSigningKeyCreateInputIsCopied() {
        final GitLabArtifactCentralRpmSigningKeyCreateInput fixture =
                ModelCatalogFixtures.artifactCentralRpmSigningKeyCreateInput();

        assertThat(GitLabArtifactCentralRpmSigningKeyCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRpmSigningKeyDeleteInputIsCopied() {
        final GitLabArtifactCentralRpmSigningKeyDeleteInput fixture =
                ModelCatalogFixtures.artifactCentralRpmSigningKeyDeleteInput();

        assertThat(GitLabArtifactCentralRpmSigningKeyDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralRpmSigningKeySetDefaultInputIsCopied() {
        final GitLabArtifactCentralRpmSigningKeySetDefaultInput fixture =
                ModelCatalogFixtures.artifactCentralRpmSigningKeySetDefaultInput();

        assertThat(GitLabArtifactCentralRpmSigningKeySetDefaultInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralStartTrialInputIsCopied() {
        final GitLabArtifactCentralStartTrialInput fixture = ModelCatalogFixtures.artifactCentralStartTrialInput();

        assertThat(GitLabArtifactCentralStartTrialInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralUpstreamRepositoryDissociateInputIsCopied() {
        final GitLabArtifactCentralUpstreamRepositoryDissociateInput fixture =
                ModelCatalogFixtures.artifactCentralUpstreamRepositoryDissociateInput();

        assertThat(GitLabArtifactCentralUpstreamRepositoryDissociateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralUpstreamTestConnectionInputIsCopied() {
        final GitLabArtifactCentralUpstreamTestConnectionInput fixture =
                ModelCatalogFixtures.artifactCentralUpstreamTestConnectionInput();

        assertThat(GitLabArtifactCentralUpstreamTestConnectionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralVersionDeleteInputIsCopied() {
        final GitLabArtifactCentralVersionDeleteInput fixture =
                ModelCatalogFixtures.artifactCentralVersionDeleteInput();

        assertThat(GitLabArtifactCentralVersionDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCentralVersionsBulkDeleteInputIsCopied() {
        final GitLabArtifactCentralVersionsBulkDeleteInput fixture =
                ModelCatalogFixtures.artifactCentralVersionsBulkDeleteInput();

        assertThat(GitLabArtifactCentralVersionsBulkDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactDestroyInputIsCopied() {
        final GitLabArtifactDestroyInput fixture = ModelCatalogFixtures.artifactDestroyInput();

        assertThat(GitLabArtifactDestroyInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryActivateInputIsCopied() {
        final GitLabArtifactRegistryActivateInput fixture = ModelCatalogFixtures.artifactRegistryActivateInput();

        assertThat(GitLabArtifactRegistryActivateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryArtifactDeleteInputIsCopied() {
        final GitLabArtifactRegistryArtifactDeleteInput fixture =
                ModelCatalogFixtures.artifactRegistryArtifactDeleteInput();

        assertThat(GitLabArtifactRegistryArtifactDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryContainerTagDeleteInputIsCopied() {
        final GitLabArtifactRegistryContainerTagDeleteInput fixture =
                ModelCatalogFixtures.artifactRegistryContainerTagDeleteInput();

        assertThat(GitLabArtifactRegistryContainerTagDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryDebianSigningKeyCreateInputIsCopied() {
        final GitLabArtifactRegistryDebianSigningKeyCreateInput fixture =
                ModelCatalogFixtures.artifactRegistryDebianSigningKeyCreateInput();

        assertThat(GitLabArtifactRegistryDebianSigningKeyCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryDisableInputIsCopied() {
        final GitLabArtifactRegistryDisableInput fixture = ModelCatalogFixtures.artifactRegistryDisableInput();

        assertThat(GitLabArtifactRegistryDisableInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryEnableInputIsCopied() {
        final GitLabArtifactRegistryEnableInput fixture = ModelCatalogFixtures.artifactRegistryEnableInput();

        assertThat(GitLabArtifactRegistryEnableInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryManifestDeleteInputIsCopied() {
        final GitLabArtifactRegistryManifestDeleteInput fixture =
                ModelCatalogFixtures.artifactRegistryManifestDeleteInput();

        assertThat(GitLabArtifactRegistryManifestDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryManifestsBulkDeleteInputIsCopied() {
        final GitLabArtifactRegistryManifestsBulkDeleteInput fixture =
                ModelCatalogFixtures.artifactRegistryManifestsBulkDeleteInput();

        assertThat(GitLabArtifactRegistryManifestsBulkDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryNpmDistTagDeleteInputIsCopied() {
        final GitLabArtifactRegistryNpmDistTagDeleteInput fixture =
                ModelCatalogFixtures.artifactRegistryNpmDistTagDeleteInput();

        assertThat(GitLabArtifactRegistryNpmDistTagDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryRepositoryArtifactsDeleteInputIsCopied() {
        final GitLabArtifactRegistryRepositoryArtifactsDeleteInput fixture =
                ModelCatalogFixtures.artifactRegistryRepositoryArtifactsDeleteInput();

        assertThat(GitLabArtifactRegistryRepositoryArtifactsDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryRepositoryCreateInputIsCopied() {
        final GitLabArtifactRegistryRepositoryCreateInput fixture =
                ModelCatalogFixtures.artifactRegistryRepositoryCreateInput();

        assertThat(GitLabArtifactRegistryRepositoryCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryRepositoryDeleteInputIsCopied() {
        final GitLabArtifactRegistryRepositoryDeleteInput fixture =
                ModelCatalogFixtures.artifactRegistryRepositoryDeleteInput();

        assertThat(GitLabArtifactRegistryRepositoryDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryRepositoryTestConnectionInputIsCopied() {
        final GitLabArtifactRegistryRepositoryTestConnectionInput fixture =
                ModelCatalogFixtures.artifactRegistryRepositoryTestConnectionInput();

        assertThat(GitLabArtifactRegistryRepositoryTestConnectionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryRepositoryUpdateInputIsCopied() {
        final GitLabArtifactRegistryRepositoryUpdateInput fixture =
                ModelCatalogFixtures.artifactRegistryRepositoryUpdateInput();

        assertThat(GitLabArtifactRegistryRepositoryUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryRoleBulkGrantInputIsCopied() {
        final GitLabArtifactRegistryRoleBulkGrantInput fixture =
                ModelCatalogFixtures.artifactRegistryRoleBulkGrantInput();

        assertThat(GitLabArtifactRegistryRoleBulkGrantInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryRoleBulkRevokeInputIsCopied() {
        final GitLabArtifactRegistryRoleBulkRevokeInput fixture =
                ModelCatalogFixtures.artifactRegistryRoleBulkRevokeInput();

        assertThat(GitLabArtifactRegistryRoleBulkRevokeInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryRoleGrantInputIsCopied() {
        final GitLabArtifactRegistryRoleGrantInput fixture = ModelCatalogFixtures.artifactRegistryRoleGrantInput();

        assertThat(GitLabArtifactRegistryRoleGrantInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryRoleRevokeInputIsCopied() {
        final GitLabArtifactRegistryRoleRevokeInput fixture = ModelCatalogFixtures.artifactRegistryRoleRevokeInput();

        assertThat(GitLabArtifactRegistryRoleRevokeInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryRpmSigningKeyCreateInputIsCopied() {
        final GitLabArtifactRegistryRpmSigningKeyCreateInput fixture =
                ModelCatalogFixtures.artifactRegistryRpmSigningKeyCreateInput();

        assertThat(GitLabArtifactRegistryRpmSigningKeyCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryRpmSigningKeyDeleteInputIsCopied() {
        final GitLabArtifactRegistryRpmSigningKeyDeleteInput fixture =
                ModelCatalogFixtures.artifactRegistryRpmSigningKeyDeleteInput();

        assertThat(GitLabArtifactRegistryRpmSigningKeyDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryRpmSigningKeySetDefaultInputIsCopied() {
        final GitLabArtifactRegistryRpmSigningKeySetDefaultInput fixture =
                ModelCatalogFixtures.artifactRegistryRpmSigningKeySetDefaultInput();

        assertThat(GitLabArtifactRegistryRpmSigningKeySetDefaultInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryStartTrialInputIsCopied() {
        final GitLabArtifactRegistryStartTrialInput fixture = ModelCatalogFixtures.artifactRegistryStartTrialInput();

        assertThat(GitLabArtifactRegistryStartTrialInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryUpstreamRepositoryDissociateInputIsCopied() {
        final GitLabArtifactRegistryUpstreamRepositoryDissociateInput fixture =
                ModelCatalogFixtures.artifactRegistryUpstreamRepositoryDissociateInput();

        assertThat(GitLabArtifactRegistryUpstreamRepositoryDissociateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryUpstreamTestConnectionInputIsCopied() {
        final GitLabArtifactRegistryUpstreamTestConnectionInput fixture =
                ModelCatalogFixtures.artifactRegistryUpstreamTestConnectionInput();

        assertThat(GitLabArtifactRegistryUpstreamTestConnectionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryVersionDeleteInputIsCopied() {
        final GitLabArtifactRegistryVersionDeleteInput fixture =
                ModelCatalogFixtures.artifactRegistryVersionDeleteInput();

        assertThat(GitLabArtifactRegistryVersionDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactRegistryVersionsBulkDeleteInputIsCopied() {
        final GitLabArtifactRegistryVersionsBulkDeleteInput fixture =
                ModelCatalogFixtures.artifactRegistryVersionsBulkDeleteInput();

        assertThat(GitLabArtifactRegistryVersionsBulkDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAscpComponentCreateInputIsCopied() {
        final GitLabAscpComponentCreateInput fixture = ModelCatalogFixtures.ascpComponentCreateInput();

        assertThat(GitLabAscpComponentCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAscpScanCreateInputIsCopied() {
        final GitLabAscpScanCreateInput fixture = ModelCatalogFixtures.ascpScanCreateInput();

        assertThat(GitLabAscpScanCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAscpSecurityContextCreateInputIsCopied() {
        final GitLabAscpSecurityContextCreateInput fixture = ModelCatalogFixtures.ascpSecurityContextCreateInput();

        assertThat(GitLabAscpSecurityContextCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAscpSecurityGuidelineInputIsCopied() {
        final GitLabAscpSecurityGuidelineInput fixture = ModelCatalogFixtures.ascpSecurityGuidelineInput();

        assertThat(GitLabAscpSecurityGuidelineInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAttributeFilterInputIsCopied() {
        final GitLabAttributeFilterInput fixture = ModelCatalogFixtures.attributeFilterInput();

        assertThat(GitLabAttributeFilterInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsAmazonS3ConfigurationCreateInputIsCopied() {
        final GitLabAuditEventsAmazonS3ConfigurationCreateInput fixture =
                ModelCatalogFixtures.auditEventsAmazonS3ConfigurationCreateInput();

        assertThat(GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsAmazonS3ConfigurationDeleteInputIsCopied() {
        final GitLabAuditEventsAmazonS3ConfigurationDeleteInput fixture =
                ModelCatalogFixtures.auditEventsAmazonS3ConfigurationDeleteInput();

        assertThat(GitLabAuditEventsAmazonS3ConfigurationDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsAmazonS3ConfigurationUpdateInputIsCopied() {
        final GitLabAuditEventsAmazonS3ConfigurationUpdateInput fixture =
                ModelCatalogFixtures.auditEventsAmazonS3ConfigurationUpdateInput();

        assertThat(GitLabAuditEventsAmazonS3ConfigurationUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsGroupDestinationDenylistEventsAddInputIsCopied() {
        final GitLabAuditEventsGroupDestinationDenylistEventsAddInput fixture =
                ModelCatalogFixtures.auditEventsGroupDestinationDenylistEventsAddInput();

        assertThat(GitLabAuditEventsGroupDestinationDenylistEventsAddInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsGroupDestinationDenylistEventsDeleteInputIsCopied() {
        final GitLabAuditEventsGroupDestinationDenylistEventsDeleteInput fixture =
                ModelCatalogFixtures.auditEventsGroupDestinationDenylistEventsDeleteInput();

        assertThat(GitLabAuditEventsGroupDestinationDenylistEventsDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsGroupDestinationEventsAddInputIsCopied() {
        final GitLabAuditEventsGroupDestinationEventsAddInput fixture =
                ModelCatalogFixtures.auditEventsGroupDestinationEventsAddInput();

        assertThat(GitLabAuditEventsGroupDestinationEventsAddInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsGroupDestinationEventsDeleteInputIsCopied() {
        final GitLabAuditEventsGroupDestinationEventsDeleteInput fixture =
                ModelCatalogFixtures.auditEventsGroupDestinationEventsDeleteInput();

        assertThat(GitLabAuditEventsGroupDestinationEventsDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsGroupDestinationNamespaceFilterCreateInputIsCopied() {
        final GitLabAuditEventsGroupDestinationNamespaceFilterCreateInput fixture =
                ModelCatalogFixtures.auditEventsGroupDestinationNamespaceFilterCreateInput();

        assertThat(GitLabAuditEventsGroupDestinationNamespaceFilterCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsGroupDestinationNamespaceFilterDeleteInputIsCopied() {
        final GitLabAuditEventsGroupDestinationNamespaceFilterDeleteInput fixture =
                ModelCatalogFixtures.auditEventsGroupDestinationNamespaceFilterDeleteInput();

        assertThat(GitLabAuditEventsGroupDestinationNamespaceFilterDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsInstanceAmazonS3ConfigurationCreateInputIsCopied() {
        final GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInput fixture =
                ModelCatalogFixtures.auditEventsInstanceAmazonS3ConfigurationCreateInput();

        assertThat(GitLabAuditEventsInstanceAmazonS3ConfigurationCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsInstanceAmazonS3ConfigurationDeleteInputIsCopied() {
        final GitLabAuditEventsInstanceAmazonS3ConfigurationDeleteInput fixture =
                ModelCatalogFixtures.auditEventsInstanceAmazonS3ConfigurationDeleteInput();

        assertThat(GitLabAuditEventsInstanceAmazonS3ConfigurationDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsInstanceAmazonS3ConfigurationUpdateInputIsCopied() {
        final GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInput fixture =
                ModelCatalogFixtures.auditEventsInstanceAmazonS3ConfigurationUpdateInput();

        assertThat(GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsInstanceDestinationDenylistEventsAddInputIsCopied() {
        final GitLabAuditEventsInstanceDestinationDenylistEventsAddInput fixture =
                ModelCatalogFixtures.auditEventsInstanceDestinationDenylistEventsAddInput();

        assertThat(GitLabAuditEventsInstanceDestinationDenylistEventsAddInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsInstanceDestinationDenylistEventsDeleteInputIsCopied() {
        final GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInput fixture =
                ModelCatalogFixtures.auditEventsInstanceDestinationDenylistEventsDeleteInput();

        assertThat(GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsInstanceDestinationEventsAddInputIsCopied() {
        final GitLabAuditEventsInstanceDestinationEventsAddInput fixture =
                ModelCatalogFixtures.auditEventsInstanceDestinationEventsAddInput();

        assertThat(GitLabAuditEventsInstanceDestinationEventsAddInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsInstanceDestinationEventsDeleteInputIsCopied() {
        final GitLabAuditEventsInstanceDestinationEventsDeleteInput fixture =
                ModelCatalogFixtures.auditEventsInstanceDestinationEventsDeleteInput();

        assertThat(GitLabAuditEventsInstanceDestinationEventsDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsInstanceDestinationNamespaceFilterCreateInputIsCopied() {
        final GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInput fixture =
                ModelCatalogFixtures.auditEventsInstanceDestinationNamespaceFilterCreateInput();

        assertThat(GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsInstanceDestinationNamespaceFilterDeleteInputIsCopied() {
        final GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInput fixture =
                ModelCatalogFixtures.auditEventsInstanceDestinationNamespaceFilterDeleteInput();

        assertThat(GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsStreamingDestinationEventsAddInputIsCopied() {
        final GitLabAuditEventsStreamingDestinationEventsAddInput fixture =
                ModelCatalogFixtures.auditEventsStreamingDestinationEventsAddInput();

        assertThat(GitLabAuditEventsStreamingDestinationEventsAddInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsStreamingDestinationEventsRemoveInputIsCopied() {
        final GitLabAuditEventsStreamingDestinationEventsRemoveInput fixture =
                ModelCatalogFixtures.auditEventsStreamingDestinationEventsRemoveInput();

        assertThat(GitLabAuditEventsStreamingDestinationEventsRemoveInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsStreamingDestinationInstanceEventsAddInputIsCopied() {
        final GitLabAuditEventsStreamingDestinationInstanceEventsAddInput fixture =
                ModelCatalogFixtures.auditEventsStreamingDestinationInstanceEventsAddInput();

        assertThat(GitLabAuditEventsStreamingDestinationInstanceEventsAddInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsStreamingDestinationInstanceEventsRemoveInputIsCopied() {
        final GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInput fixture =
                ModelCatalogFixtures.auditEventsStreamingDestinationInstanceEventsRemoveInput();

        assertThat(GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsStreamingHeadersCreateInputIsCopied() {
        final GitLabAuditEventsStreamingHeadersCreateInput fixture =
                ModelCatalogFixtures.auditEventsStreamingHeadersCreateInput();

        assertThat(GitLabAuditEventsStreamingHeadersCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsStreamingHeadersDestroyInputIsCopied() {
        final GitLabAuditEventsStreamingHeadersDestroyInput fixture =
                ModelCatalogFixtures.auditEventsStreamingHeadersDestroyInput();

        assertThat(GitLabAuditEventsStreamingHeadersDestroyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsStreamingHeadersUpdateInputIsCopied() {
        final GitLabAuditEventsStreamingHeadersUpdateInput fixture =
                ModelCatalogFixtures.auditEventsStreamingHeadersUpdateInput();

        assertThat(GitLabAuditEventsStreamingHeadersUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsStreamingHttpNamespaceFiltersAddInputIsCopied() {
        final GitLabAuditEventsStreamingHttpNamespaceFiltersAddInput fixture =
                ModelCatalogFixtures.auditEventsStreamingHttpNamespaceFiltersAddInput();

        assertThat(GitLabAuditEventsStreamingHttpNamespaceFiltersAddInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsStreamingHttpNamespaceFiltersDeleteInputIsCopied() {
        final GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInput fixture =
                ModelCatalogFixtures.auditEventsStreamingHttpNamespaceFiltersDeleteInput();

        assertThat(GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsStreamingInstanceHeadersCreateInputIsCopied() {
        final GitLabAuditEventsStreamingInstanceHeadersCreateInput fixture =
                ModelCatalogFixtures.auditEventsStreamingInstanceHeadersCreateInput();

        assertThat(GitLabAuditEventsStreamingInstanceHeadersCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsStreamingInstanceHeadersDestroyInputIsCopied() {
        final GitLabAuditEventsStreamingInstanceHeadersDestroyInput fixture =
                ModelCatalogFixtures.auditEventsStreamingInstanceHeadersDestroyInput();

        assertThat(GitLabAuditEventsStreamingInstanceHeadersDestroyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsStreamingInstanceHeadersUpdateInputIsCopied() {
        final GitLabAuditEventsStreamingInstanceHeadersUpdateInput fixture =
                ModelCatalogFixtures.auditEventsStreamingInstanceHeadersUpdateInput();

        assertThat(GitLabAuditEventsStreamingInstanceHeadersUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutocompletedUserAssignedMergeRequestsFilterIsCopied() {
        final GitLabAutocompletedUserAssignedMergeRequestsFilter fixture =
                ModelCatalogFixtures.autocompletedUserAssignedMergeRequestsFilter();

        assertThat(GitLabAutocompletedUserAssignedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutocompletedUserAuthoredMergeRequestsFilterIsCopied() {
        final GitLabAutocompletedUserAuthoredMergeRequestsFilter fixture =
                ModelCatalogFixtures.autocompletedUserAuthoredMergeRequestsFilter();

        assertThat(GitLabAutocompletedUserAuthoredMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutocompletedUserContributedProjectsFilterIsCopied() {
        final GitLabAutocompletedUserContributedProjectsFilter fixture =
                ModelCatalogFixtures.autocompletedUserContributedProjectsFilter();

        assertThat(GitLabAutocompletedUserContributedProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutocompletedUserEventsFilterIsCopied() {
        final GitLabAutocompletedUserEventsFilter fixture = ModelCatalogFixtures.autocompletedUserEventsFilter();

        assertThat(GitLabAutocompletedUserEventsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutocompletedUserGroupCountFilterIsCopied() {
        final GitLabAutocompletedUserGroupCountFilter fixture =
                ModelCatalogFixtures.autocompletedUserGroupCountFilter();

        assertThat(GitLabAutocompletedUserGroupCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutocompletedUserGroupsFilterIsCopied() {
        final GitLabAutocompletedUserGroupsFilter fixture = ModelCatalogFixtures.autocompletedUserGroupsFilter();

        assertThat(GitLabAutocompletedUserGroupsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutocompletedUserOrganizationsFilterIsCopied() {
        final GitLabAutocompletedUserOrganizationsFilter fixture =
                ModelCatalogFixtures.autocompletedUserOrganizationsFilter();

        assertThat(GitLabAutocompletedUserOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutocompletedUserPersonalAccessTokensFilterIsCopied() {
        final GitLabAutocompletedUserPersonalAccessTokensFilter fixture =
                ModelCatalogFixtures.autocompletedUserPersonalAccessTokensFilter();

        assertThat(GitLabAutocompletedUserPersonalAccessTokensFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutocompletedUserProjectCountFilterIsCopied() {
        final GitLabAutocompletedUserProjectCountFilter fixture =
                ModelCatalogFixtures.autocompletedUserProjectCountFilter();

        assertThat(GitLabAutocompletedUserProjectCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutocompletedUserReviewRequestedMergeRequestsFilterIsCopied() {
        final GitLabAutocompletedUserReviewRequestedMergeRequestsFilter fixture =
                ModelCatalogFixtures.autocompletedUserReviewRequestedMergeRequestsFilter();

        assertThat(GitLabAutocompletedUserReviewRequestedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutocompletedUserSnippetsFilterIsCopied() {
        final GitLabAutocompletedUserSnippetsFilter fixture = ModelCatalogFixtures.autocompletedUserSnippetsFilter();

        assertThat(GitLabAutocompletedUserSnippetsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutocompletedUserStarredProjectsFilterIsCopied() {
        final GitLabAutocompletedUserStarredProjectsFilter fixture =
                ModelCatalogFixtures.autocompletedUserStarredProjectsFilter();

        assertThat(GitLabAutocompletedUserStarredProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutocompletedUserTimelogsFilterIsCopied() {
        final GitLabAutocompletedUserTimelogsFilter fixture = ModelCatalogFixtures.autocompletedUserTimelogsFilter();

        assertThat(GitLabAutocompletedUserTimelogsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutocompletedUserTodosFilterIsCopied() {
        final GitLabAutocompletedUserTodosFilter fixture = ModelCatalogFixtures.autocompletedUserTodosFilter();

        assertThat(GitLabAutocompletedUserTodosFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutocompletedUserUserAchievementsFilterIsCopied() {
        final GitLabAutocompletedUserUserAchievementsFilter fixture =
                ModelCatalogFixtures.autocompletedUserUserAchievementsFilter();

        assertThat(GitLabAutocompletedUserUserAchievementsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutocompletedUserWorkspacesFilterIsCopied() {
        final GitLabAutocompletedUserWorkspacesFilter fixture =
                ModelCatalogFixtures.autocompletedUserWorkspacesFilter();

        assertThat(GitLabAutocompletedUserWorkspacesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAwardEmojiAddInputIsCopied() {
        final GitLabAwardEmojiAddInput fixture = ModelCatalogFixtures.awardEmojiAddInput();

        assertThat(GitLabAwardEmojiAddInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAwardEmojiRemoveInputIsCopied() {
        final GitLabAwardEmojiRemoveInput fixture = ModelCatalogFixtures.awardEmojiRemoveInput();

        assertThat(GitLabAwardEmojiRemoveInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAwardEmojiToggleInputIsCopied() {
        final GitLabAwardEmojiToggleInput fixture = ModelCatalogFixtures.awardEmojiToggleInput();

        assertThat(GitLabAwardEmojiToggleInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBaseGroupsResolverNegatedParamsIsCopied() {
        final GitLabBaseGroupsResolverNegatedParams fixture = ModelCatalogFixtures.baseGroupsResolverNegatedParams();

        assertThat(GitLabBaseGroupsResolverNegatedParamsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBoardEpicAncestorsFilterIsCopied() {
        final GitLabBoardEpicAncestorsFilter fixture = ModelCatalogFixtures.boardEpicAncestorsFilter();

        assertThat(GitLabBoardEpicAncestorsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBoardEpicChildrenFilterIsCopied() {
        final GitLabBoardEpicChildrenFilter fixture = ModelCatalogFixtures.boardEpicChildrenFilter();

        assertThat(GitLabBoardEpicChildrenFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBoardEpicCreateInputIsCopied() {
        final GitLabBoardEpicCreateInput fixture = ModelCatalogFixtures.boardEpicCreateInput();

        assertThat(GitLabBoardEpicCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBoardEpicCurrentUserTodosFilterIsCopied() {
        final GitLabBoardEpicCurrentUserTodosFilter fixture = ModelCatalogFixtures.boardEpicCurrentUserTodosFilter();

        assertThat(GitLabBoardEpicCurrentUserTodosFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBoardEpicLinkedWorkItemsFilterIsCopied() {
        final GitLabBoardEpicLinkedWorkItemsFilter fixture = ModelCatalogFixtures.boardEpicLinkedWorkItemsFilter();

        assertThat(GitLabBoardEpicLinkedWorkItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBoardEpicNotesFilterIsCopied() {
        final GitLabBoardEpicNotesFilter fixture = ModelCatalogFixtures.boardEpicNotesFilter();

        assertThat(GitLabBoardEpicNotesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBoardEpicReferenceFilterIsCopied() {
        final GitLabBoardEpicReferenceFilter fixture = ModelCatalogFixtures.boardEpicReferenceFilter();

        assertThat(GitLabBoardEpicReferenceFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBoardEpicsFilterIsCopied() {
        final GitLabBoardEpicsFilter fixture = ModelCatalogFixtures.boardEpicsFilter();

        assertThat(GitLabBoardEpicsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBoardIssueInputIsCopied() {
        final GitLabBoardIssueInput fixture = ModelCatalogFixtures.boardIssueInput();

        assertThat(GitLabBoardIssueInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBoardListCreateInputIsCopied() {
        final GitLabBoardListCreateInput fixture = ModelCatalogFixtures.boardListCreateInput();

        assertThat(GitLabBoardListCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBoardListIssuesFilterIsCopied() {
        final GitLabBoardListIssuesFilter fixture = ModelCatalogFixtures.boardListIssuesFilter();

        assertThat(GitLabBoardListIssuesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBoardListUpdateLimitMetricsInputIsCopied() {
        final GitLabBoardListUpdateLimitMetricsInput fixture = ModelCatalogFixtures.boardListUpdateLimitMetricsInput();

        assertThat(GitLabBoardListUpdateLimitMetricsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBoardListsFilterIsCopied() {
        final GitLabBoardListsFilter fixture = ModelCatalogFixtures.boardListsFilter();

        assertThat(GitLabBoardListsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchDeleteInputIsCopied() {
        final GitLabBranchDeleteInput fixture = ModelCatalogFixtures.branchDeleteInput();

        assertThat(GitLabBranchDeleteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchProtectionInputIsCopied() {
        final GitLabBranchProtectionInput fixture = ModelCatalogFixtures.branchProtectionInput();

        assertThat(GitLabBranchProtectionInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchRuleApprovalProjectRuleCreateInputIsCopied() {
        final GitLabBranchRuleApprovalProjectRuleCreateInput fixture =
                ModelCatalogFixtures.branchRuleApprovalProjectRuleCreateInput();

        assertThat(GitLabBranchRuleApprovalProjectRuleCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchRuleCreateInputIsCopied() {
        final GitLabBranchRuleCreateInput fixture = ModelCatalogFixtures.branchRuleCreateInput();

        assertThat(GitLabBranchRuleCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchRuleDeleteInputIsCopied() {
        final GitLabBranchRuleDeleteInput fixture = ModelCatalogFixtures.branchRuleDeleteInput();

        assertThat(GitLabBranchRuleDeleteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchRuleExternalStatusCheckCreateInputIsCopied() {
        final GitLabBranchRuleExternalStatusCheckCreateInput fixture =
                ModelCatalogFixtures.branchRuleExternalStatusCheckCreateInput();

        assertThat(GitLabBranchRuleExternalStatusCheckCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchRuleExternalStatusCheckDestroyInputIsCopied() {
        final GitLabBranchRuleExternalStatusCheckDestroyInput fixture =
                ModelCatalogFixtures.branchRuleExternalStatusCheckDestroyInput();

        assertThat(GitLabBranchRuleExternalStatusCheckDestroyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchRuleExternalStatusCheckUpdateInputIsCopied() {
        final GitLabBranchRuleExternalStatusCheckUpdateInput fixture =
                ModelCatalogFixtures.branchRuleExternalStatusCheckUpdateInput();

        assertThat(GitLabBranchRuleExternalStatusCheckUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchRuleSquashOptionCreateInputIsCopied() {
        final GitLabBranchRuleSquashOptionCreateInput fixture =
                ModelCatalogFixtures.branchRuleSquashOptionCreateInput();

        assertThat(GitLabBranchRuleSquashOptionCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchRuleSquashOptionDeleteInputIsCopied() {
        final GitLabBranchRuleSquashOptionDeleteInput fixture =
                ModelCatalogFixtures.branchRuleSquashOptionDeleteInput();

        assertThat(GitLabBranchRuleSquashOptionDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchRuleSquashOptionUpdateInputIsCopied() {
        final GitLabBranchRuleSquashOptionUpdateInput fixture =
                ModelCatalogFixtures.branchRuleSquashOptionUpdateInput();

        assertThat(GitLabBranchRuleSquashOptionUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchRuleUpdateInputIsCopied() {
        final GitLabBranchRuleUpdateInput fixture = ModelCatalogFixtures.branchRuleUpdateInput();

        assertThat(GitLabBranchRuleUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBudgetCapUserOverrideInputIsCopied() {
        final GitLabBudgetCapUserOverrideInput fixture = ModelCatalogFixtures.budgetCapUserOverrideInput();

        assertThat(GitLabBudgetCapUserOverrideInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkDestroyJobArtifactsInputIsCopied() {
        final GitLabBulkDestroyJobArtifactsInput fixture = ModelCatalogFixtures.bulkDestroyJobArtifactsInput();

        assertThat(GitLabBulkDestroyJobArtifactsInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkEnableDevopsAdoptionNamespacesInputIsCopied() {
        final GitLabBulkEnableDevopsAdoptionNamespacesInput fixture =
                ModelCatalogFixtures.bulkEnableDevopsAdoptionNamespacesInput();

        assertThat(GitLabBulkEnableDevopsAdoptionNamespacesInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkRunnerDeleteInputIsCopied() {
        final GitLabBulkRunnerDeleteInput fixture = ModelCatalogFixtures.bulkRunnerDeleteInput();

        assertThat(GitLabBulkRunnerDeleteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkSetVulnerabilityFindingsCustomRiskScoresInputIsCopied() {
        final GitLabBulkSetVulnerabilityFindingsCustomRiskScoresInput fixture =
                ModelCatalogFixtures.bulkSetVulnerabilityFindingsCustomRiskScoresInput();

        assertThat(GitLabBulkSetVulnerabilityFindingsCustomRiskScoresInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkSetVulnerabilityFindingsDueDatesInputIsCopied() {
        final GitLabBulkSetVulnerabilityFindingsDueDatesInput fixture =
                ModelCatalogFixtures.bulkSetVulnerabilityFindingsDueDatesInput();

        assertThat(GitLabBulkSetVulnerabilityFindingsDueDatesInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkToolRuleInputIsCopied() {
        final GitLabBulkToolRuleInput fixture = ModelCatalogFixtures.bulkToolRuleInput();

        assertThat(GitLabBulkToolRuleInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkUpdateAiToolRulesInputIsCopied() {
        final GitLabBulkUpdateAiToolRulesInput fixture = ModelCatalogFixtures.bulkUpdateAiToolRulesInput();

        assertThat(GitLabBulkUpdateAiToolRulesInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkUpdateSecurityAttributesInputIsCopied() {
        final GitLabBulkUpdateSecurityAttributesInput fixture =
                ModelCatalogFixtures.bulkUpdateSecurityAttributesInput();

        assertThat(GitLabBulkUpdateSecurityAttributesInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCancelVulnerabilityWorkflowInputIsCopied() {
        final GitLabCancelVulnerabilityWorkflowInput fixture = ModelCatalogFixtures.cancelVulnerabilityWorkflowInput();

        assertThat(GitLabCancelVulnerabilityWorkflowInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCatalogResourcesCreateInputIsCopied() {
        final GitLabCatalogResourcesCreateInput fixture = ModelCatalogFixtures.catalogResourcesCreateInput();

        assertThat(GitLabCatalogResourcesCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCatalogResourcesDestroyInputIsCopied() {
        final GitLabCatalogResourcesDestroyInput fixture = ModelCatalogFixtures.catalogResourcesDestroyInput();

        assertThat(GitLabCatalogResourcesDestroyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdApplicationCreateInputIsCopied() {
        final GitLabCdApplicationCreateInput fixture = ModelCatalogFixtures.cdApplicationCreateInput();

        assertThat(GitLabCdApplicationCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdApplicationFlowDefinitionCreateInputIsCopied() {
        final GitLabCdApplicationFlowDefinitionCreateInput fixture =
                ModelCatalogFixtures.cdApplicationFlowDefinitionCreateInput();

        assertThat(GitLabCdApplicationFlowDefinitionCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdApplicationLinkCreateInputIsCopied() {
        final GitLabCdApplicationLinkCreateInput fixture = ModelCatalogFixtures.cdApplicationLinkCreateInput();

        assertThat(GitLabCdApplicationLinkCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdApplicationLinkDeleteInputIsCopied() {
        final GitLabCdApplicationLinkDeleteInput fixture = ModelCatalogFixtures.cdApplicationLinkDeleteInput();

        assertThat(GitLabCdApplicationLinkDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdApplicationLinkUpdateInputIsCopied() {
        final GitLabCdApplicationLinkUpdateInput fixture = ModelCatalogFixtures.cdApplicationLinkUpdateInput();

        assertThat(GitLabCdApplicationLinkUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdApplicationRolloutsFilterIsCopied() {
        final GitLabCdApplicationRolloutsFilter fixture = ModelCatalogFixtures.cdApplicationRolloutsFilter();

        assertThat(GitLabCdApplicationRolloutsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdApplicationServicesFilterIsCopied() {
        final GitLabCdApplicationServicesFilter fixture = ModelCatalogFixtures.cdApplicationServicesFilter();

        assertThat(GitLabCdApplicationServicesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdApplicationUpdateInputIsCopied() {
        final GitLabCdApplicationUpdateInput fixture = ModelCatalogFixtures.cdApplicationUpdateInput();

        assertThat(GitLabCdApplicationUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdApplicationVersionSetsFilterIsCopied() {
        final GitLabCdApplicationVersionSetsFilter fixture = ModelCatalogFixtures.cdApplicationVersionSetsFilter();

        assertThat(GitLabCdApplicationVersionSetsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdArtifactSourceCreateInputIsCopied() {
        final GitLabCdArtifactSourceCreateInput fixture = ModelCatalogFixtures.cdArtifactSourceCreateInput();

        assertThat(GitLabCdArtifactSourceCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdArtifactSourceInputIsCopied() {
        final GitLabCdArtifactSourceInput fixture = ModelCatalogFixtures.cdArtifactSourceInput();

        assertThat(GitLabCdArtifactSourceInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdEnvironmentCreateInputIsCopied() {
        final GitLabCdEnvironmentCreateInput fixture = ModelCatalogFixtures.cdEnvironmentCreateInput();

        assertThat(GitLabCdEnvironmentCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdEnvironmentDriverBindingCreateInputIsCopied() {
        final GitLabCdEnvironmentDriverBindingCreateInput fixture =
                ModelCatalogFixtures.cdEnvironmentDriverBindingCreateInput();

        assertThat(GitLabCdEnvironmentDriverBindingCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdEnvironmentDriverBindingInputIsCopied() {
        final GitLabCdEnvironmentDriverBindingInput fixture = ModelCatalogFixtures.cdEnvironmentDriverBindingInput();

        assertThat(GitLabCdEnvironmentDriverBindingInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdEnvironmentUpdateInputIsCopied() {
        final GitLabCdEnvironmentUpdateInput fixture = ModelCatalogFixtures.cdEnvironmentUpdateInput();

        assertThat(GitLabCdEnvironmentUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdRolloutCreateInputIsCopied() {
        final GitLabCdRolloutCreateInput fixture = ModelCatalogFixtures.cdRolloutCreateInput();

        assertThat(GitLabCdRolloutCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdRolloutGateResolveInputIsCopied() {
        final GitLabCdRolloutGateResolveInput fixture = ModelCatalogFixtures.cdRolloutGateResolveInput();

        assertThat(GitLabCdRolloutGateResolveInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdServiceCreateInputIsCopied() {
        final GitLabCdServiceCreateInput fixture = ModelCatalogFixtures.cdServiceCreateInput();

        assertThat(GitLabCdServiceCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdServiceInputIsCopied() {
        final GitLabCdServiceInput fixture = ModelCatalogFixtures.cdServiceInput();

        assertThat(GitLabCdServiceInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdServiceUpdateInputIsCopied() {
        final GitLabCdServiceUpdateInput fixture = ModelCatalogFixtures.cdServiceUpdateInput();

        assertThat(GitLabCdServiceUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdVersionCreateInputIsCopied() {
        final GitLabCdVersionCreateInput fixture = ModelCatalogFixtures.cdVersionCreateInput();

        assertThat(GitLabCdVersionCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdVersionSetCreateInputIsCopied() {
        final GitLabCdVersionSetCreateInput fixture = ModelCatalogFixtures.cdVersionSetCreateInput();

        assertThat(GitLabCdVersionSetCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCdVersionSetRolloutsFilterIsCopied() {
        final GitLabCdVersionSetRolloutsFilter fixture = ModelCatalogFixtures.cdVersionSetRolloutsFilter();

        assertThat(GitLabCdVersionSetRolloutsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiCatalogBundledResourceVersionsFilterIsCopied() {
        final GitLabCiCatalogBundledResourceVersionsFilter fixture =
                ModelCatalogFixtures.ciCatalogBundledResourceVersionsFilter();

        assertThat(GitLabCiCatalogBundledResourceVersionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiCatalogResourceProjectComponentUsagesFilterIsCopied() {
        final GitLabCiCatalogResourceProjectComponentUsagesFilter fixture =
                ModelCatalogFixtures.ciCatalogResourceProjectComponentUsagesFilter();

        assertThat(GitLabCiCatalogResourceProjectComponentUsagesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiCatalogResourceVersionsFilterIsCopied() {
        final GitLabCiCatalogResourceVersionsFilter fixture = ModelCatalogFixtures.ciCatalogResourceVersionsFilter();

        assertThat(GitLabCiCatalogResourceVersionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiInputsInputIsCopied() {
        final GitLabCiInputsInput fixture = ModelCatalogFixtures.ciInputsInput();

        assertThat(GitLabCiInputsInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobAnalyticsStatisticsCountFilterIsCopied() {
        final GitLabCiJobAnalyticsStatisticsCountFilter fixture =
                ModelCatalogFixtures.ciJobAnalyticsStatisticsCountFilter();

        assertThat(GitLabCiJobAnalyticsStatisticsCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobAnalyticsStatisticsRateFilterIsCopied() {
        final GitLabCiJobAnalyticsStatisticsRateFilter fixture =
                ModelCatalogFixtures.ciJobAnalyticsStatisticsRateFilter();

        assertThat(GitLabCiJobAnalyticsStatisticsRateFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobTokenScopeAddGroupOrProjectInputIsCopied() {
        final GitLabCiJobTokenScopeAddGroupOrProjectInput fixture =
                ModelCatalogFixtures.ciJobTokenScopeAddGroupOrProjectInput();

        assertThat(GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobTokenScopeAddProjectInputIsCopied() {
        final GitLabCiJobTokenScopeAddProjectInput fixture = ModelCatalogFixtures.ciJobTokenScopeAddProjectInput();

        assertThat(GitLabCiJobTokenScopeAddProjectInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobTokenScopeRemoveGroupInputIsCopied() {
        final GitLabCiJobTokenScopeRemoveGroupInput fixture = ModelCatalogFixtures.ciJobTokenScopeRemoveGroupInput();

        assertThat(GitLabCiJobTokenScopeRemoveGroupInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobTokenScopeRemoveProjectInputIsCopied() {
        final GitLabCiJobTokenScopeRemoveProjectInput fixture =
                ModelCatalogFixtures.ciJobTokenScopeRemoveProjectInput();

        assertThat(GitLabCiJobTokenScopeRemoveProjectInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobTokenScopeUpdatePoliciesInputIsCopied() {
        final GitLabCiJobTokenScopeUpdatePoliciesInput fixture =
                ModelCatalogFixtures.ciJobTokenScopeUpdatePoliciesInput();

        assertThat(GitLabCiJobTokenScopeUpdatePoliciesInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobTraceHtmlSummaryFilterIsCopied() {
        final GitLabCiJobTraceHtmlSummaryFilter fixture = ModelCatalogFixtures.ciJobTraceHtmlSummaryFilter();

        assertThat(GitLabCiJobTraceHtmlSummaryFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiLintInputIsCopied() {
        final GitLabCiLintInput fixture = ModelCatalogFixtures.ciLintInput();

        assertThat(GitLabCiLintInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiRunnerGkeProvisioningProvisioningStepsFilterIsCopied() {
        final GitLabCiRunnerGkeProvisioningProvisioningStepsFilter fixture =
                ModelCatalogFixtures.ciRunnerGkeProvisioningProvisioningStepsFilter();

        assertThat(GitLabCiRunnerGkeProvisioningProvisioningStepsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiRunnerGoogleCloudProvisioningProvisioningStepsFilterIsCopied() {
        final GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilter fixture =
                ModelCatalogFixtures.ciRunnerGoogleCloudProvisioningProvisioningStepsFilter();

        assertThat(GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiRunnerJobCountFilterIsCopied() {
        final GitLabCiRunnerJobCountFilter fixture = ModelCatalogFixtures.ciRunnerJobCountFilter();

        assertThat(GitLabCiRunnerJobCountFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiRunnerJobsFilterIsCopied() {
        final GitLabCiRunnerJobsFilter fixture = ModelCatalogFixtures.ciRunnerJobsFilter();

        assertThat(GitLabCiRunnerJobsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiRunnerManagersFilterIsCopied() {
        final GitLabCiRunnerManagersFilter fixture = ModelCatalogFixtures.ciRunnerManagersFilter();

        assertThat(GitLabCiRunnerManagersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiRunnerProjectsFilterIsCopied() {
        final GitLabCiRunnerProjectsFilter fixture = ModelCatalogFixtures.ciRunnerProjectsFilter();

        assertThat(GitLabCiRunnerProjectsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiVariableInputIsCopied() {
        final GitLabCiVariableInput fixture = ModelCatalogFixtures.ciVariableInput();

        assertThat(GitLabCiVariableInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiVariablesSecretsMigrationRetryDuoSessionInputIsCopied() {
        final GitLabCiVariablesSecretsMigrationRetryDuoSessionInput fixture =
                ModelCatalogFixtures.ciVariablesSecretsMigrationRetryDuoSessionInput();

        assertThat(GitLabCiVariablesSecretsMigrationRetryDuoSessionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiVariablesSecretsMigrationStartInputIsCopied() {
        final GitLabCiVariablesSecretsMigrationStartInput fixture =
                ModelCatalogFixtures.ciVariablesSecretsMigrationStartInput();

        assertThat(GitLabCiVariablesSecretsMigrationStartInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiVariablesSecretsMigrationStartWithDuoInputIsCopied() {
        final GitLabCiVariablesSecretsMigrationStartWithDuoInput fixture =
                ModelCatalogFixtures.ciVariablesSecretsMigrationStartWithDuoInput();

        assertThat(GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiVariablesSecretsMigrationVariableInputIsCopied() {
        final GitLabCiVariablesSecretsMigrationVariableInput fixture =
                ModelCatalogFixtures.ciVariablesSecretsMigrationVariableInput();

        assertThat(GitLabCiVariablesSecretsMigrationVariableInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClusterAgentDeleteInputIsCopied() {
        final GitLabClusterAgentDeleteInput fixture = ModelCatalogFixtures.clusterAgentDeleteInput();

        assertThat(GitLabClusterAgentDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClusterAgentTokenCreateInputIsCopied() {
        final GitLabClusterAgentTokenCreateInput fixture = ModelCatalogFixtures.clusterAgentTokenCreateInput();

        assertThat(GitLabClusterAgentTokenCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClusterAgentTokenRevokeInputIsCopied() {
        final GitLabClusterAgentTokenRevokeInput fixture = ModelCatalogFixtures.clusterAgentTokenRevokeInput();

        assertThat(GitLabClusterAgentTokenRevokeInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClusterAgentUrlConfigurationCreateInputIsCopied() {
        final GitLabClusterAgentUrlConfigurationCreateInput fixture =
                ModelCatalogFixtures.clusterAgentUrlConfigurationCreateInput();

        assertThat(GitLabClusterAgentUrlConfigurationCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClusterAgentUrlConfigurationDeleteInputIsCopied() {
        final GitLabClusterAgentUrlConfigurationDeleteInput fixture =
                ModelCatalogFixtures.clusterAgentUrlConfigurationDeleteInput();

        assertThat(GitLabClusterAgentUrlConfigurationDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClusterAgentWorkspacesFilterIsCopied() {
        final GitLabClusterAgentWorkspacesFilter fixture = ModelCatalogFixtures.clusterAgentWorkspacesFilter();

        assertThat(GitLabClusterAgentWorkspacesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitActionIsCopied() {
        final GitLabCommitAction fixture = ModelCatalogFixtures.commitAction();

        assertThat(GitLabCommitActionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitCreateInputIsCopied() {
        final GitLabCommitCreateInput fixture = ModelCatalogFixtures.commitCreateInput();

        assertThat(GitLabCommitCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitLatestPipelineFilterIsCopied() {
        final GitLabCommitLatestPipelineFilter fixture = ModelCatalogFixtures.commitLatestPipelineFilter();

        assertThat(GitLabCommitLatestPipelineFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitNotesFilterIsCopied() {
        final GitLabCommitNotesFilter fixture = ModelCatalogFixtures.commitNotesFilter();

        assertThat(GitLabCommitNotesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitPipelinesFilterIsCopied() {
        final GitLabCommitPipelinesFilter fixture = ModelCatalogFixtures.commitPipelinesFilter();

        assertThat(GitLabCommitPipelinesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitReferencesContainingBranchesFilterIsCopied() {
        final GitLabCommitReferencesContainingBranchesFilter fixture =
                ModelCatalogFixtures.commitReferencesContainingBranchesFilter();

        assertThat(GitLabCommitReferencesContainingBranchesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitReferencesContainingTagsFilterIsCopied() {
        final GitLabCommitReferencesContainingTagsFilter fixture =
                ModelCatalogFixtures.commitReferencesContainingTagsFilter();

        assertThat(GitLabCommitReferencesContainingTagsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitReferencesTippingBranchesFilterIsCopied() {
        final GitLabCommitReferencesTippingBranchesFilter fixture =
                ModelCatalogFixtures.commitReferencesTippingBranchesFilter();

        assertThat(GitLabCommitReferencesTippingBranchesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitReferencesTippingTagsFilterIsCopied() {
        final GitLabCommitReferencesTippingTagsFilter fixture =
                ModelCatalogFixtures.commitReferencesTippingTagsFilter();

        assertThat(GitLabCommitReferencesTippingTagsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenComplianceFrameworkFiltersIsCopied() {
        final GitLabComplianceFrameworkFilters fixture = ModelCatalogFixtures.complianceFrameworkFilters();

        assertThat(GitLabComplianceFrameworkFiltersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenComplianceFrameworkInputIsCopied() {
        final GitLabComplianceFrameworkInput fixture = ModelCatalogFixtures.complianceFrameworkInput();

        assertThat(GitLabComplianceFrameworkInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenComplianceFrameworkProjectInputIsCopied() {
        final GitLabComplianceFrameworkProjectInput fixture = ModelCatalogFixtures.complianceFrameworkProjectInput();

        assertThat(GitLabComplianceFrameworkProjectInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenComplianceRequirementInputIsCopied() {
        final GitLabComplianceRequirementInput fixture = ModelCatalogFixtures.complianceRequirementInput();

        assertThat(GitLabComplianceRequirementInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenComplianceRequirementsControlInputIsCopied() {
        final GitLabComplianceRequirementsControlInput fixture =
                ModelCatalogFixtures.complianceRequirementsControlInput();

        assertThat(GitLabComplianceRequirementsControlInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenComplianceStandardsAdherenceInputIsCopied() {
        final GitLabComplianceStandardsAdherenceInput fixture =
                ModelCatalogFixtures.complianceStandardsAdherenceInput();

        assertThat(GitLabComplianceStandardsAdherenceInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenComplianceStandardsProjectAdherenceInputIsCopied() {
        final GitLabComplianceStandardsProjectAdherenceInput fixture =
                ModelCatalogFixtures.complianceStandardsProjectAdherenceInput();

        assertThat(GitLabComplianceStandardsProjectAdherenceInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenConfigureContainerScanningInputIsCopied() {
        final GitLabConfigureContainerScanningInput fixture = ModelCatalogFixtures.configureContainerScanningInput();

        assertThat(GitLabConfigureContainerScanningInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenConfigureDependencyScanningInputIsCopied() {
        final GitLabConfigureDependencyScanningInput fixture = ModelCatalogFixtures.configureDependencyScanningInput();

        assertThat(GitLabConfigureDependencyScanningInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenConfigureSastIacInputIsCopied() {
        final GitLabConfigureSastIacInput fixture = ModelCatalogFixtures.configureSastIacInput();

        assertThat(GitLabConfigureSastIacInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenConfigureSastInputIsCopied() {
        final GitLabConfigureSastInput fixture = ModelCatalogFixtures.configureSastInput();

        assertThat(GitLabConfigureSastInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenConfigureSecretDetectionInputIsCopied() {
        final GitLabConfigureSecretDetectionInput fixture = ModelCatalogFixtures.configureSecretDetectionInput();

        assertThat(GitLabConfigureSecretDetectionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerCacheEntryDeleteInputIsCopied() {
        final GitLabContainerCacheEntryDeleteInput fixture = ModelCatalogFixtures.containerCacheEntryDeleteInput();

        assertThat(GitLabContainerCacheEntryDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerRepositoryDetailsTagsFilterIsCopied() {
        final GitLabContainerRepositoryDetailsTagsFilter fixture =
                ModelCatalogFixtures.containerRepositoryDetailsTagsFilter();

        assertThat(GitLabContainerRepositoryDetailsTagsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerUpstreamCacheDeleteInputIsCopied() {
        final GitLabContainerUpstreamCacheDeleteInput fixture =
                ModelCatalogFixtures.containerUpstreamCacheDeleteInput();

        assertThat(GitLabContainerUpstreamCacheDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerUpstreamCreateInputIsCopied() {
        final GitLabContainerUpstreamCreateInput fixture = ModelCatalogFixtures.containerUpstreamCreateInput();

        assertThat(GitLabContainerUpstreamCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerUpstreamDeleteInputIsCopied() {
        final GitLabContainerUpstreamDeleteInput fixture = ModelCatalogFixtures.containerUpstreamDeleteInput();

        assertThat(GitLabContainerUpstreamDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerUpstreamDetailsCacheEntriesFilterIsCopied() {
        final GitLabContainerUpstreamDetailsCacheEntriesFilter fixture =
                ModelCatalogFixtures.containerUpstreamDetailsCacheEntriesFilter();

        assertThat(GitLabContainerUpstreamDetailsCacheEntriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerUpstreamTestInputIsCopied() {
        final GitLabContainerUpstreamTestInput fixture = ModelCatalogFixtures.containerUpstreamTestInput();

        assertThat(GitLabContainerUpstreamTestInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerUpstreamUpdateInputIsCopied() {
        final GitLabContainerUpstreamUpdateInput fixture = ModelCatalogFixtures.containerUpstreamUpdateInput();

        assertThat(GitLabContainerUpstreamUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerVirtualRegistryCacheDeleteInputIsCopied() {
        final GitLabContainerVirtualRegistryCacheDeleteInput fixture =
                ModelCatalogFixtures.containerVirtualRegistryCacheDeleteInput();

        assertThat(GitLabContainerVirtualRegistryCacheDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerVirtualRegistryCreateInputIsCopied() {
        final GitLabContainerVirtualRegistryCreateInput fixture =
                ModelCatalogFixtures.containerVirtualRegistryCreateInput();

        assertThat(GitLabContainerVirtualRegistryCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerVirtualRegistryDeleteInputIsCopied() {
        final GitLabContainerVirtualRegistryDeleteInput fixture =
                ModelCatalogFixtures.containerVirtualRegistryDeleteInput();

        assertThat(GitLabContainerVirtualRegistryDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerVirtualRegistryUpdateInputIsCopied() {
        final GitLabContainerVirtualRegistryUpdateInput fixture =
                ModelCatalogFixtures.containerVirtualRegistryUpdateInput();

        assertThat(GitLabContainerVirtualRegistryUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerVirtualRegistryUpstreamCreateInputIsCopied() {
        final GitLabContainerVirtualRegistryUpstreamCreateInput fixture =
                ModelCatalogFixtures.containerVirtualRegistryUpstreamCreateInput();

        assertThat(GitLabContainerVirtualRegistryUpstreamCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerVirtualRegistryUpstreamDeleteInputIsCopied() {
        final GitLabContainerVirtualRegistryUpstreamDeleteInput fixture =
                ModelCatalogFixtures.containerVirtualRegistryUpstreamDeleteInput();

        assertThat(GitLabContainerVirtualRegistryUpstreamDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerVirtualRegistryUpstreamUpdateInputIsCopied() {
        final GitLabContainerVirtualRegistryUpstreamUpdateInput fixture =
                ModelCatalogFixtures.containerVirtualRegistryUpstreamUpdateInput();

        assertThat(GitLabContainerVirtualRegistryUpstreamUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContributionsAggregationResponseDimensionsCreatedAtFilterIsCopied() {
        final GitLabContributionsAggregationResponseDimensionsCreatedAtFilter fixture =
                ModelCatalogFixtures.contributionsAggregationResponseDimensionsCreatedAtFilter();

        assertThat(GitLabContributionsAggregationResponseDimensionsCreatedAtFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContributionsAggregationScopeAggregatedFilterIsCopied() {
        final GitLabContributionsAggregationScopeAggregatedFilter fixture =
                ModelCatalogFixtures.contributionsAggregationScopeAggregatedFilter();

        assertThat(GitLabContributionsAggregationScopeAggregatedFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCorpusCreateInputIsCopied() {
        final GitLabCorpusCreateInput fixture = ModelCatalogFixtures.corpusCreateInput();

        assertThat(GitLabCorpusCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCountableVulnerabilityDependenciesFilterIsCopied() {
        final GitLabCountableVulnerabilityDependenciesFilter fixture =
                ModelCatalogFixtures.countableVulnerabilityDependenciesFilter();

        assertThat(GitLabCountableVulnerabilityDependenciesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCountableVulnerabilityIssueLinksFilterIsCopied() {
        final GitLabCountableVulnerabilityIssueLinksFilter fixture =
                ModelCatalogFixtures.countableVulnerabilityIssueLinksFilter();

        assertThat(GitLabCountableVulnerabilityIssueLinksFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCountableVulnerabilityNotesFilterIsCopied() {
        final GitLabCountableVulnerabilityNotesFilter fixture =
                ModelCatalogFixtures.countableVulnerabilityNotesFilter();

        assertThat(GitLabCountableVulnerabilityNotesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateAlertIssueInputIsCopied() {
        final GitLabCreateAlertIssueInput fixture = ModelCatalogFixtures.createAlertIssueInput();

        assertThat(GitLabCreateAlertIssueInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateAnnotationInputIsCopied() {
        final GitLabCreateAnnotationInput fixture = ModelCatalogFixtures.createAnnotationInput();

        assertThat(GitLabCreateAnnotationInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateBoardInputIsCopied() {
        final GitLabCreateBoardInput fixture = ModelCatalogFixtures.createBoardInput();

        assertThat(GitLabCreateBoardInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateBranchInputIsCopied() {
        final GitLabCreateBranchInput fixture = ModelCatalogFixtures.createBranchInput();

        assertThat(GitLabCreateBranchInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateClusterAgentInputIsCopied() {
        final GitLabCreateClusterAgentInput fixture = ModelCatalogFixtures.createClusterAgentInput();

        assertThat(GitLabCreateClusterAgentInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateComplianceFrameworkFromTemplateInputIsCopied() {
        final GitLabCreateComplianceFrameworkFromTemplateInput fixture =
                ModelCatalogFixtures.createComplianceFrameworkFromTemplateInput();

        assertThat(GitLabCreateComplianceFrameworkFromTemplateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateComplianceFrameworkInputIsCopied() {
        final GitLabCreateComplianceFrameworkInput fixture = ModelCatalogFixtures.createComplianceFrameworkInput();

        assertThat(GitLabCreateComplianceFrameworkInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateComplianceRequirementInputIsCopied() {
        final GitLabCreateComplianceRequirementInput fixture = ModelCatalogFixtures.createComplianceRequirementInput();

        assertThat(GitLabCreateComplianceRequirementInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateComplianceRequirementsControlInputIsCopied() {
        final GitLabCreateComplianceRequirementsControlInput fixture =
                ModelCatalogFixtures.createComplianceRequirementsControlInput();

        assertThat(GitLabCreateComplianceRequirementsControlInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateContainerProtectionRepositoryRuleInputIsCopied() {
        final GitLabCreateContainerProtectionRepositoryRuleInput fixture =
                ModelCatalogFixtures.createContainerProtectionRepositoryRuleInput();

        assertThat(GitLabCreateContainerProtectionRepositoryRuleInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateContainerProtectionTagRuleInputIsCopied() {
        final GitLabCreateContainerProtectionTagRuleInput fixture =
                ModelCatalogFixtures.createContainerProtectionTagRuleInput();

        assertThat(GitLabCreateContainerProtectionTagRuleInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCustomDashboardInputIsCopied() {
        final GitLabCreateCustomDashboardInput fixture = ModelCatalogFixtures.createCustomDashboardInput();

        assertThat(GitLabCreateCustomDashboardInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCustomEmojiInputIsCopied() {
        final GitLabCreateCustomEmojiInput fixture = ModelCatalogFixtures.createCustomEmojiInput();

        assertThat(GitLabCreateCustomEmojiInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateDiffNoteInputIsCopied() {
        final GitLabCreateDiffNoteInput fixture = ModelCatalogFixtures.createDiffNoteInput();

        assertThat(GitLabCreateDiffNoteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateDiscussionInputIsCopied() {
        final GitLabCreateDiscussionInput fixture = ModelCatalogFixtures.createDiscussionInput();

        assertThat(GitLabCreateDiscussionInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateEpicInputIsCopied() {
        final GitLabCreateEpicInput fixture = ModelCatalogFixtures.createEpicInput();

        assertThat(GitLabCreateEpicInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateFunctionalVerificationWorkflowInputIsCopied() {
        final GitLabCreateFunctionalVerificationWorkflowInput fixture =
                ModelCatalogFixtures.createFunctionalVerificationWorkflowInput();

        assertThat(GitLabCreateFunctionalVerificationWorkflowInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateImageDiffNoteInputIsCopied() {
        final GitLabCreateImageDiffNoteInput fixture = ModelCatalogFixtures.createImageDiffNoteInput();

        assertThat(GitLabCreateImageDiffNoteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateIssueInputIsCopied() {
        final GitLabCreateIssueInput fixture = ModelCatalogFixtures.createIssueInput();

        assertThat(GitLabCreateIssueInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateIterationInputIsCopied() {
        final GitLabCreateIterationInput fixture = ModelCatalogFixtures.createIterationInput();

        assertThat(GitLabCreateIterationInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateLatestDiffNoteInputIsCopied() {
        final GitLabCreateLatestDiffNoteInput fixture = ModelCatalogFixtures.createLatestDiffNoteInput();

        assertThat(GitLabCreateLatestDiffNoteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateNoteInputIsCopied() {
        final GitLabCreateNoteInput fixture = ModelCatalogFixtures.createNoteInput();

        assertThat(GitLabCreateNoteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePackagesProtectionRuleInputIsCopied() {
        final GitLabCreatePackagesProtectionRuleInput fixture =
                ModelCatalogFixtures.createPackagesProtectionRuleInput();

        assertThat(GitLabCreatePackagesProtectionRuleInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRequirementInputIsCopied() {
        final GitLabCreateRequirementInput fixture = ModelCatalogFixtures.createRequirementInput();

        assertThat(GitLabCreateRequirementInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateSnippetInputIsCopied() {
        final GitLabCreateSnippetInput fixture = ModelCatalogFixtures.createSnippetInput();

        assertThat(GitLabCreateSnippetInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateTerraformStateProtectionRuleInputIsCopied() {
        final GitLabCreateTerraformStateProtectionRuleInput fixture =
                ModelCatalogFixtures.createTerraformStateProtectionRuleInput();

        assertThat(GitLabCreateTerraformStateProtectionRuleInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateTestCaseInputIsCopied() {
        final GitLabCreateTestCaseInput fixture = ModelCatalogFixtures.createTestCaseInput();

        assertThat(GitLabCreateTestCaseInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateValueStreamStageInputIsCopied() {
        final GitLabCreateValueStreamStageInput fixture = ModelCatalogFixtures.createValueStreamStageInput();

        assertThat(GitLabCreateValueStreamStageInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserAiUserMemoryFilterIsCopied() {
        final GitLabCurrentUserAiUserMemoryFilter fixture = ModelCatalogFixtures.currentUserAiUserMemoryFilter();

        assertThat(GitLabCurrentUserAiUserMemoryFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserAssignedMergeRequestsFilterIsCopied() {
        final GitLabCurrentUserAssignedMergeRequestsFilter fixture =
                ModelCatalogFixtures.currentUserAssignedMergeRequestsFilter();

        assertThat(GitLabCurrentUserAssignedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserAssigneeOrReviewerMergeRequestsFilterIsCopied() {
        final GitLabCurrentUserAssigneeOrReviewerMergeRequestsFilter fixture =
                ModelCatalogFixtures.currentUserAssigneeOrReviewerMergeRequestsFilter();

        assertThat(GitLabCurrentUserAssigneeOrReviewerMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserAuthoredMergeRequestsFilterIsCopied() {
        final GitLabCurrentUserAuthoredMergeRequestsFilter fixture =
                ModelCatalogFixtures.currentUserAuthoredMergeRequestsFilter();

        assertThat(GitLabCurrentUserAuthoredMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserContributedProjectsFilterIsCopied() {
        final GitLabCurrentUserContributedProjectsFilter fixture =
                ModelCatalogFixtures.currentUserContributedProjectsFilter();

        assertThat(GitLabCurrentUserContributedProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserCreditsUsageFilterIsCopied() {
        final GitLabCurrentUserCreditsUsageFilter fixture = ModelCatalogFixtures.currentUserCreditsUsageFilter();

        assertThat(GitLabCurrentUserCreditsUsageFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserEventsFilterIsCopied() {
        final GitLabCurrentUserEventsFilter fixture = ModelCatalogFixtures.currentUserEventsFilter();

        assertThat(GitLabCurrentUserEventsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserGroupCountFilterIsCopied() {
        final GitLabCurrentUserGroupCountFilter fixture = ModelCatalogFixtures.currentUserGroupCountFilter();

        assertThat(GitLabCurrentUserGroupCountFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserGroupsFilterIsCopied() {
        final GitLabCurrentUserGroupsFilter fixture = ModelCatalogFixtures.currentUserGroupsFilter();

        assertThat(GitLabCurrentUserGroupsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserOrganizationsFilterIsCopied() {
        final GitLabCurrentUserOrganizationsFilter fixture = ModelCatalogFixtures.currentUserOrganizationsFilter();

        assertThat(GitLabCurrentUserOrganizationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserPersonalAccessTokensFilterIsCopied() {
        final GitLabCurrentUserPersonalAccessTokensFilter fixture =
                ModelCatalogFixtures.currentUserPersonalAccessTokensFilter();

        assertThat(GitLabCurrentUserPersonalAccessTokensFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserProjectCountFilterIsCopied() {
        final GitLabCurrentUserProjectCountFilter fixture = ModelCatalogFixtures.currentUserProjectCountFilter();

        assertThat(GitLabCurrentUserProjectCountFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserReviewRequestedMergeRequestsFilterIsCopied() {
        final GitLabCurrentUserReviewRequestedMergeRequestsFilter fixture =
                ModelCatalogFixtures.currentUserReviewRequestedMergeRequestsFilter();

        assertThat(GitLabCurrentUserReviewRequestedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserRunnersFilterIsCopied() {
        final GitLabCurrentUserRunnersFilter fixture = ModelCatalogFixtures.currentUserRunnersFilter();

        assertThat(GitLabCurrentUserRunnersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserSnippetsFilterIsCopied() {
        final GitLabCurrentUserSnippetsFilter fixture = ModelCatalogFixtures.currentUserSnippetsFilter();

        assertThat(GitLabCurrentUserSnippetsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserStarredProjectsFilterIsCopied() {
        final GitLabCurrentUserStarredProjectsFilter fixture = ModelCatalogFixtures.currentUserStarredProjectsFilter();

        assertThat(GitLabCurrentUserStarredProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserTimelogsFilterIsCopied() {
        final GitLabCurrentUserTimelogsFilter fixture = ModelCatalogFixtures.currentUserTimelogsFilter();

        assertThat(GitLabCurrentUserTimelogsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserTodosFilterIsCopied() {
        final GitLabCurrentUserTodosFilter fixture = ModelCatalogFixtures.currentUserTodosFilter();

        assertThat(GitLabCurrentUserTodosFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserUserAchievementsFilterIsCopied() {
        final GitLabCurrentUserUserAchievementsFilter fixture =
                ModelCatalogFixtures.currentUserUserAchievementsFilter();

        assertThat(GitLabCurrentUserUserAchievementsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserWorkItemPreferencesFilterIsCopied() {
        final GitLabCurrentUserWorkItemPreferencesFilter fixture =
                ModelCatalogFixtures.currentUserWorkItemPreferencesFilter();

        assertThat(GitLabCurrentUserWorkItemPreferencesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserWorkItemsFilterIsCopied() {
        final GitLabCurrentUserWorkItemsFilter fixture = ModelCatalogFixtures.currentUserWorkItemsFilter();

        assertThat(GitLabCurrentUserWorkItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserWorkspacesFilterIsCopied() {
        final GitLabCurrentUserWorkspacesFilter fixture = ModelCatalogFixtures.currentUserWorkspacesFilter();

        assertThat(GitLabCurrentUserWorkspacesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomFieldArchiveInputIsCopied() {
        final GitLabCustomFieldArchiveInput fixture = ModelCatalogFixtures.customFieldArchiveInput();

        assertThat(GitLabCustomFieldArchiveInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomFieldCreateInputIsCopied() {
        final GitLabCustomFieldCreateInput fixture = ModelCatalogFixtures.customFieldCreateInput();

        assertThat(GitLabCustomFieldCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomFieldSelectOptionInputIsCopied() {
        final GitLabCustomFieldSelectOptionInput fixture = ModelCatalogFixtures.customFieldSelectOptionInput();

        assertThat(GitLabCustomFieldSelectOptionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomFieldUnarchiveInputIsCopied() {
        final GitLabCustomFieldUnarchiveInput fixture = ModelCatalogFixtures.customFieldUnarchiveInput();

        assertThat(GitLabCustomFieldUnarchiveInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomFieldUpdateInputIsCopied() {
        final GitLabCustomFieldUpdateInput fixture = ModelCatalogFixtures.customFieldUpdateInput();

        assertThat(GitLabCustomFieldUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomerRelationsContactCreateInputIsCopied() {
        final GitLabCustomerRelationsContactCreateInput fixture =
                ModelCatalogFixtures.customerRelationsContactCreateInput();

        assertThat(GitLabCustomerRelationsContactCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomerRelationsContactUpdateInputIsCopied() {
        final GitLabCustomerRelationsContactUpdateInput fixture =
                ModelCatalogFixtures.customerRelationsContactUpdateInput();

        assertThat(GitLabCustomerRelationsContactUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomerRelationsOrganizationCreateInputIsCopied() {
        final GitLabCustomerRelationsOrganizationCreateInput fixture =
                ModelCatalogFixtures.customerRelationsOrganizationCreateInput();

        assertThat(GitLabCustomerRelationsOrganizationCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomerRelationsOrganizationUpdateInputIsCopied() {
        final GitLabCustomerRelationsOrganizationUpdateInput fixture =
                ModelCatalogFixtures.customerRelationsOrganizationUpdateInput();

        assertThat(GitLabCustomerRelationsOrganizationUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDastOnDemandScanCreateInputIsCopied() {
        final GitLabDastOnDemandScanCreateInput fixture = ModelCatalogFixtures.dastOnDemandScanCreateInput();

        assertThat(GitLabDastOnDemandScanCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDastProfileCadenceInputIsCopied() {
        final GitLabDastProfileCadenceInput fixture = ModelCatalogFixtures.dastProfileCadenceInput();

        assertThat(GitLabDastProfileCadenceInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDastProfileCreateInputIsCopied() {
        final GitLabDastProfileCreateInput fixture = ModelCatalogFixtures.dastProfileCreateInput();

        assertThat(GitLabDastProfileCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDastProfileDeleteInputIsCopied() {
        final GitLabDastProfileDeleteInput fixture = ModelCatalogFixtures.dastProfileDeleteInput();

        assertThat(GitLabDastProfileDeleteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDastProfileRunInputIsCopied() {
        final GitLabDastProfileRunInput fixture = ModelCatalogFixtures.dastProfileRunInput();

        assertThat(GitLabDastProfileRunInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDastProfileScheduleInputIsCopied() {
        final GitLabDastProfileScheduleInput fixture = ModelCatalogFixtures.dastProfileScheduleInput();

        assertThat(GitLabDastProfileScheduleInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDastProfileUpdateInputIsCopied() {
        final GitLabDastProfileUpdateInput fixture = ModelCatalogFixtures.dastProfileUpdateInput();

        assertThat(GitLabDastProfileUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDastScannerProfileCreateInputIsCopied() {
        final GitLabDastScannerProfileCreateInput fixture = ModelCatalogFixtures.dastScannerProfileCreateInput();

        assertThat(GitLabDastScannerProfileCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDastScannerProfileDeleteInputIsCopied() {
        final GitLabDastScannerProfileDeleteInput fixture = ModelCatalogFixtures.dastScannerProfileDeleteInput();

        assertThat(GitLabDastScannerProfileDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDastScannerProfileUpdateInputIsCopied() {
        final GitLabDastScannerProfileUpdateInput fixture = ModelCatalogFixtures.dastScannerProfileUpdateInput();

        assertThat(GitLabDastScannerProfileUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDastSiteProfileAuthInputIsCopied() {
        final GitLabDastSiteProfileAuthInput fixture = ModelCatalogFixtures.dastSiteProfileAuthInput();

        assertThat(GitLabDastSiteProfileAuthInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDastSiteProfileCreateInputIsCopied() {
        final GitLabDastSiteProfileCreateInput fixture = ModelCatalogFixtures.dastSiteProfileCreateInput();

        assertThat(GitLabDastSiteProfileCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDastSiteProfileDeleteInputIsCopied() {
        final GitLabDastSiteProfileDeleteInput fixture = ModelCatalogFixtures.dastSiteProfileDeleteInput();

        assertThat(GitLabDastSiteProfileDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDastSiteProfileUpdateInputIsCopied() {
        final GitLabDastSiteProfileUpdateInput fixture = ModelCatalogFixtures.dastSiteProfileUpdateInput();

        assertThat(GitLabDastSiteProfileUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDastSiteTokenCreateInputIsCopied() {
        final GitLabDastSiteTokenCreateInput fixture = ModelCatalogFixtures.dastSiteTokenCreateInput();

        assertThat(GitLabDastSiteTokenCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDastSiteValidationCreateInputIsCopied() {
        final GitLabDastSiteValidationCreateInput fixture = ModelCatalogFixtures.dastSiteValidationCreateInput();

        assertThat(GitLabDastSiteValidationCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDastSiteValidationRevokeInputIsCopied() {
        final GitLabDastSiteValidationRevokeInput fixture = ModelCatalogFixtures.dastSiteValidationRevokeInput();

        assertThat(GitLabDastSiteValidationRevokeInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteAnnotationInputIsCopied() {
        final GitLabDeleteAnnotationInput fixture = ModelCatalogFixtures.deleteAnnotationInput();

        assertThat(GitLabDeleteAnnotationInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteContainerProtectionRepositoryRuleInputIsCopied() {
        final GitLabDeleteContainerProtectionRepositoryRuleInput fixture =
                ModelCatalogFixtures.deleteContainerProtectionRepositoryRuleInput();

        assertThat(GitLabDeleteContainerProtectionRepositoryRuleInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteContainerProtectionTagRuleInputIsCopied() {
        final GitLabDeleteContainerProtectionTagRuleInput fixture =
                ModelCatalogFixtures.deleteContainerProtectionTagRuleInput();

        assertThat(GitLabDeleteContainerProtectionTagRuleInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteConversationThreadInputIsCopied() {
        final GitLabDeleteConversationThreadInput fixture = ModelCatalogFixtures.deleteConversationThreadInput();

        assertThat(GitLabDeleteConversationThreadInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteCustomDashboardInputIsCopied() {
        final GitLabDeleteCustomDashboardInput fixture = ModelCatalogFixtures.deleteCustomDashboardInput();

        assertThat(GitLabDeleteCustomDashboardInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteDuoWorkflowsWorkflowInputIsCopied() {
        final GitLabDeleteDuoWorkflowsWorkflowInput fixture = ModelCatalogFixtures.deleteDuoWorkflowsWorkflowInput();

        assertThat(GitLabDeleteDuoWorkflowsWorkflowInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteGroupCustomAttributeInputIsCopied() {
        final GitLabDeleteGroupCustomAttributeInput fixture = ModelCatalogFixtures.deleteGroupCustomAttributeInput();

        assertThat(GitLabDeleteGroupCustomAttributeInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeletePackagesProtectionRuleInputIsCopied() {
        final GitLabDeletePackagesProtectionRuleInput fixture =
                ModelCatalogFixtures.deletePackagesProtectionRuleInput();

        assertThat(GitLabDeletePackagesProtectionRuleInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeletePagesDeploymentInputIsCopied() {
        final GitLabDeletePagesDeploymentInput fixture = ModelCatalogFixtures.deletePagesDeploymentInput();

        assertThat(GitLabDeletePagesDeploymentInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteProjectCustomAttributeInputIsCopied() {
        final GitLabDeleteProjectCustomAttributeInput fixture =
                ModelCatalogFixtures.deleteProjectCustomAttributeInput();

        assertThat(GitLabDeleteProjectCustomAttributeInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteTerraformStateProtectionRuleInputIsCopied() {
        final GitLabDeleteTerraformStateProtectionRuleInput fixture =
                ModelCatalogFixtures.deleteTerraformStateProtectionRuleInput();

        assertThat(GitLabDeleteTerraformStateProtectionRuleInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteUserCustomAttributeInputIsCopied() {
        final GitLabDeleteUserCustomAttributeInput fixture = ModelCatalogFixtures.deleteUserCustomAttributeInput();

        assertThat(GitLabDeleteUserCustomAttributeInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependencyAggregationDependencyPathsFilterIsCopied() {
        final GitLabDependencyAggregationDependencyPathsFilter fixture =
                ModelCatalogFixtures.dependencyAggregationDependencyPathsFilter();

        assertThat(GitLabDependencyAggregationDependencyPathsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependencyDependencyPathsFilterIsCopied() {
        final GitLabDependencyDependencyPathsFilter fixture = ModelCatalogFixtures.dependencyDependencyPathsFilter();

        assertThat(GitLabDependencyDependencyPathsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependencyFirewallEnableInputIsCopied() {
        final GitLabDependencyFirewallEnableInput fixture = ModelCatalogFixtures.dependencyFirewallEnableInput();

        assertThat(GitLabDependencyFirewallEnableInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentsAggregationResponseDeploymentDurationQuantileFilterIsCopied() {
        final GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilter fixture =
                ModelCatalogFixtures.deploymentsAggregationResponseDeploymentDurationQuantileFilter();

        assertThat(GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentsAggregationResponseDimensionsCreatedAtFilterIsCopied() {
        final GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilter fixture =
                ModelCatalogFixtures.deploymentsAggregationResponseDimensionsCreatedAtFilter();

        assertThat(GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentsAggregationResponseDimensionsFinishedAtFilterIsCopied() {
        final GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilter fixture =
                ModelCatalogFixtures.deploymentsAggregationResponseDimensionsFinishedAtFilter();

        assertThat(GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentsAggregationResponseDurationMetricsQuantileFilterIsCopied() {
        final GitLabDeploymentsAggregationResponseDurationMetricsQuantileFilter fixture =
                ModelCatalogFixtures.deploymentsAggregationResponseDurationMetricsQuantileFilter();

        assertThat(GitLabDeploymentsAggregationResponseDurationMetricsQuantileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentsAggregationScopeAggregatedFilterIsCopied() {
        final GitLabDeploymentsAggregationScopeAggregatedFilter fixture =
                ModelCatalogFixtures.deploymentsAggregationScopeAggregatedFilter();

        assertThat(GitLabDeploymentsAggregationScopeAggregatedFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentsOrderByInputIsCopied() {
        final GitLabDeploymentsOrderByInput fixture = ModelCatalogFixtures.deploymentsOrderByInput();

        assertThat(GitLabDeploymentsOrderByInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDescriptionVersionDiffFilterIsCopied() {
        final GitLabDescriptionVersionDiffFilter fixture = ModelCatalogFixtures.descriptionVersionDiffFilter();

        assertThat(GitLabDescriptionVersionDiffFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDesignCollectionDesignFilterIsCopied() {
        final GitLabDesignCollectionDesignFilter fixture = ModelCatalogFixtures.designCollectionDesignFilter();

        assertThat(GitLabDesignCollectionDesignFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDesignCollectionDesignsFilterIsCopied() {
        final GitLabDesignCollectionDesignsFilter fixture = ModelCatalogFixtures.designCollectionDesignsFilter();

        assertThat(GitLabDesignCollectionDesignsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDesignCollectionVersionFilterIsCopied() {
        final GitLabDesignCollectionVersionFilter fixture = ModelCatalogFixtures.designCollectionVersionFilter();

        assertThat(GitLabDesignCollectionVersionFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDesignCollectionVersionsFilterIsCopied() {
        final GitLabDesignCollectionVersionsFilter fixture = ModelCatalogFixtures.designCollectionVersionsFilter();

        assertThat(GitLabDesignCollectionVersionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDesignCurrentUserTodosFilterIsCopied() {
        final GitLabDesignCurrentUserTodosFilter fixture = ModelCatalogFixtures.designCurrentUserTodosFilter();

        assertThat(GitLabDesignCurrentUserTodosFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDesignManagementDeleteInputIsCopied() {
        final GitLabDesignManagementDeleteInput fixture = ModelCatalogFixtures.designManagementDeleteInput();

        assertThat(GitLabDesignManagementDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDesignManagementMoveInputIsCopied() {
        final GitLabDesignManagementMoveInput fixture = ModelCatalogFixtures.designManagementMoveInput();

        assertThat(GitLabDesignManagementMoveInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDesignManagementUpdateInputIsCopied() {
        final GitLabDesignManagementUpdateInput fixture = ModelCatalogFixtures.designManagementUpdateInput();

        assertThat(GitLabDesignManagementUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDesignManagementUploadInputIsCopied() {
        final GitLabDesignManagementUploadInput fixture = ModelCatalogFixtures.designManagementUploadInput();

        assertThat(GitLabDesignManagementUploadInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDesignNotesFilterIsCopied() {
        final GitLabDesignNotesFilter fixture = ModelCatalogFixtures.designNotesFilter();

        assertThat(GitLabDesignNotesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDesignVersionDesignAtVersionFilterIsCopied() {
        final GitLabDesignVersionDesignAtVersionFilter fixture =
                ModelCatalogFixtures.designVersionDesignAtVersionFilter();

        assertThat(GitLabDesignVersionDesignAtVersionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDesignVersionDesignsAtVersionFilterIsCopied() {
        final GitLabDesignVersionDesignsAtVersionFilter fixture =
                ModelCatalogFixtures.designVersionDesignsAtVersionFilter();

        assertThat(GitLabDesignVersionDesignsAtVersionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDesignVersionsFilterIsCopied() {
        final GitLabDesignVersionsFilter fixture = ModelCatalogFixtures.designVersionsFilter();

        assertThat(GitLabDesignVersionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDestroyBoardInputIsCopied() {
        final GitLabDestroyBoardInput fixture = ModelCatalogFixtures.destroyBoardInput();

        assertThat(GitLabDestroyBoardInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDestroyBoardListInputIsCopied() {
        final GitLabDestroyBoardListInput fixture = ModelCatalogFixtures.destroyBoardListInput();

        assertThat(GitLabDestroyBoardListInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDestroyComplianceFrameworkInputIsCopied() {
        final GitLabDestroyComplianceFrameworkInput fixture = ModelCatalogFixtures.destroyComplianceFrameworkInput();

        assertThat(GitLabDestroyComplianceFrameworkInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDestroyComplianceRequirementInputIsCopied() {
        final GitLabDestroyComplianceRequirementInput fixture =
                ModelCatalogFixtures.destroyComplianceRequirementInput();

        assertThat(GitLabDestroyComplianceRequirementInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDestroyComplianceRequirementsControlInputIsCopied() {
        final GitLabDestroyComplianceRequirementsControlInput fixture =
                ModelCatalogFixtures.destroyComplianceRequirementsControlInput();

        assertThat(GitLabDestroyComplianceRequirementsControlInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDestroyContainerRepositoryInputIsCopied() {
        final GitLabDestroyContainerRepositoryInput fixture = ModelCatalogFixtures.destroyContainerRepositoryInput();

        assertThat(GitLabDestroyContainerRepositoryInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDestroyContainerRepositoryTagsInputIsCopied() {
        final GitLabDestroyContainerRepositoryTagsInput fixture =
                ModelCatalogFixtures.destroyContainerRepositoryTagsInput();

        assertThat(GitLabDestroyContainerRepositoryTagsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDestroyCustomEmojiInputIsCopied() {
        final GitLabDestroyCustomEmojiInput fixture = ModelCatalogFixtures.destroyCustomEmojiInput();

        assertThat(GitLabDestroyCustomEmojiInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDestroyEpicBoardInputIsCopied() {
        final GitLabDestroyEpicBoardInput fixture = ModelCatalogFixtures.destroyEpicBoardInput();

        assertThat(GitLabDestroyEpicBoardInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDestroyNoteInputIsCopied() {
        final GitLabDestroyNoteInput fixture = ModelCatalogFixtures.destroyNoteInput();

        assertThat(GitLabDestroyNoteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDestroyPackageFileInputIsCopied() {
        final GitLabDestroyPackageFileInput fixture = ModelCatalogFixtures.destroyPackageFileInput();

        assertThat(GitLabDestroyPackageFileInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDestroyPackageFilesInputIsCopied() {
        final GitLabDestroyPackageFilesInput fixture = ModelCatalogFixtures.destroyPackageFilesInput();

        assertThat(GitLabDestroyPackageFilesInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDestroyPackageInputIsCopied() {
        final GitLabDestroyPackageInput fixture = ModelCatalogFixtures.destroyPackageInput();

        assertThat(GitLabDestroyPackageInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDestroyPackagesInputIsCopied() {
        final GitLabDestroyPackagesInput fixture = ModelCatalogFixtures.destroyPackagesInput();

        assertThat(GitLabDestroyPackagesInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDestroySnippetInputIsCopied() {
        final GitLabDestroySnippetInput fixture = ModelCatalogFixtures.destroySnippetInput();

        assertThat(GitLabDestroySnippetInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDevfileValidateInputIsCopied() {
        final GitLabDevfileValidateInput fixture = ModelCatalogFixtures.devfileValidateInput();

        assertThat(GitLabDevfileValidateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDevopsAdoptionEnabledNamespaceSnapshotsFilterIsCopied() {
        final GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilter fixture =
                ModelCatalogFixtures.devopsAdoptionEnabledNamespaceSnapshotsFilter();

        assertThat(GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiffImagePositionInputIsCopied() {
        final GitLabDiffImagePositionInput fixture = ModelCatalogFixtures.diffImagePositionInput();

        assertThat(GitLabDiffImagePositionInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiffPathsInputIsCopied() {
        final GitLabDiffPathsInput fixture = ModelCatalogFixtures.diffPathsInput();

        assertThat(GitLabDiffPathsInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiffPositionInputIsCopied() {
        final GitLabDiffPositionInput fixture = ModelCatalogFixtures.diffPositionInput();

        assertThat(GitLabDiffPositionInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDisableDevopsAdoptionNamespaceInputIsCopied() {
        final GitLabDisableDevopsAdoptionNamespaceInput fixture =
                ModelCatalogFixtures.disableDevopsAdoptionNamespaceInput();

        assertThat(GitLabDisableDevopsAdoptionNamespaceInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiscussionToggleResolveInputIsCopied() {
        final GitLabDiscussionToggleResolveInput fixture = ModelCatalogFixtures.discussionToggleResolveInput();

        assertThat(GitLabDiscussionToggleResolveInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDismissPolicyViolationsInputIsCopied() {
        final GitLabDismissPolicyViolationsInput fixture = ModelCatalogFixtures.dismissPolicyViolationsInput();

        assertThat(GitLabDismissPolicyViolationsInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDoraMetricsAggregationResponseDimensionsDateFilterIsCopied() {
        final GitLabDoraMetricsAggregationResponseDimensionsDateFilter fixture =
                ModelCatalogFixtures.doraMetricsAggregationResponseDimensionsDateFilter();

        assertThat(GitLabDoraMetricsAggregationResponseDimensionsDateFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDoraMetricsAggregationResponseDimensionsGroupFilterIsCopied() {
        final GitLabDoraMetricsAggregationResponseDimensionsGroupFilter fixture =
                ModelCatalogFixtures.doraMetricsAggregationResponseDimensionsGroupFilter();

        assertThat(GitLabDoraMetricsAggregationResponseDimensionsGroupFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilterIsCopied() {
        final GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilter fixture =
                ModelCatalogFixtures.doraMetricsAggregationResponseLeadTimeForChangesQuantileFilter();

        assertThat(GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilterIsCopied() {
        final GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilter fixture =
                ModelCatalogFixtures.doraMetricsAggregationResponseTimeToRestoreServiceQuantileFilter();

        assertThat(GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDoraMetricsAggregationScopeAggregatedFilterIsCopied() {
        final GitLabDoraMetricsAggregationScopeAggregatedFilter fixture =
                ModelCatalogFixtures.doraMetricsAggregationScopeAggregatedFilter();

        assertThat(GitLabDoraMetricsAggregationScopeAggregatedFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDoraMetricsFilterIsCopied() {
        final GitLabDoraMetricsFilter fixture = ModelCatalogFixtures.doraMetricsFilter();

        assertThat(GitLabDoraMetricsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDoraProjectFilterInputIsCopied() {
        final GitLabDoraProjectFilterInput fixture = ModelCatalogFixtures.doraProjectFilterInput();

        assertThat(GitLabDoraProjectFilterInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilterIsCopied() {
        final GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilter fixture =
                ModelCatalogFixtures.duoCodeSuggestionsAggregationResponseDimensionsTimestampFilter();

        assertThat(GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilterIsCopied() {
        final GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilter fixture =
                ModelCatalogFixtures.duoCodeSuggestionsAggregationResponseSuggestionSizeSumFilter();

        assertThat(GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoCodeSuggestionsAggregationScopeAggregatedFilterIsCopied() {
        final GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilter fixture =
                ModelCatalogFixtures.duoCodeSuggestionsAggregationScopeAggregatedFilter();

        assertThat(GitLabDuoCodeSuggestionsAggregationScopeAggregatedFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoContextExclusionSettingsInputIsCopied() {
        final GitLabDuoContextExclusionSettingsInput fixture = ModelCatalogFixtures.duoContextExclusionSettingsInput();

        assertThat(GitLabDuoContextExclusionSettingsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoSettingsUpdateInputIsCopied() {
        final GitLabDuoSettingsUpdateInput fixture = ModelCatalogFixtures.duoSettingsUpdateInput();

        assertThat(GitLabDuoSettingsUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoToolCallsAggregationResponseDimensionsGroupFilterIsCopied() {
        final GitLabDuoToolCallsAggregationResponseDimensionsGroupFilter fixture =
                ModelCatalogFixtures.duoToolCallsAggregationResponseDimensionsGroupFilter();

        assertThat(GitLabDuoToolCallsAggregationResponseDimensionsGroupFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoToolCallsAggregationResponseDimensionsTimestampFilterIsCopied() {
        final GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilter fixture =
                ModelCatalogFixtures.duoToolCallsAggregationResponseDimensionsTimestampFilter();

        assertThat(GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoToolCallsAggregationScopeAggregatedFilterIsCopied() {
        final GitLabDuoToolCallsAggregationScopeAggregatedFilter fixture =
                ModelCatalogFixtures.duoToolCallsAggregationScopeAggregatedFilter();

        assertThat(GitLabDuoToolCallsAggregationScopeAggregatedFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoUsageEventsAggregationResponseDimensionsGroupFilterIsCopied() {
        final GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilter fixture =
                ModelCatalogFixtures.duoUsageEventsAggregationResponseDimensionsGroupFilter();

        assertThat(GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoUsageEventsAggregationResponseDimensionsTimestampFilterIsCopied() {
        final GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilter fixture =
                ModelCatalogFixtures.duoUsageEventsAggregationResponseDimensionsTimestampFilter();

        assertThat(GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoUsageEventsAggregationResponseTotalCountFilterIsCopied() {
        final GitLabDuoUsageEventsAggregationResponseTotalCountFilter fixture =
                ModelCatalogFixtures.duoUsageEventsAggregationResponseTotalCountFilter();

        assertThat(GitLabDuoUsageEventsAggregationResponseTotalCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoUsageEventsAggregationScopeAggregatedFilterIsCopied() {
        final GitLabDuoUsageEventsAggregationScopeAggregatedFilter fixture =
                ModelCatalogFixtures.duoUsageEventsAggregationScopeAggregatedFilter();

        assertThat(GitLabDuoUsageEventsAggregationScopeAggregatedFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoUserFeedbackInputIsCopied() {
        final GitLabDuoUserFeedbackInput fixture = ModelCatalogFixtures.duoUserFeedbackInput();

        assertThat(GitLabDuoUserFeedbackInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowEventMessagesFilterIsCopied() {
        final GitLabDuoWorkflowEventMessagesFilter fixture = ModelCatalogFixtures.duoWorkflowEventMessagesFilter();

        assertThat(GitLabDuoWorkflowEventMessagesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowFirstCheckpointFilterIsCopied() {
        final GitLabDuoWorkflowFirstCheckpointFilter fixture = ModelCatalogFixtures.duoWorkflowFirstCheckpointFilter();

        assertThat(GitLabDuoWorkflowFirstCheckpointFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowInverseWorkflowLinksFilterIsCopied() {
        final GitLabDuoWorkflowInverseWorkflowLinksFilter fixture =
                ModelCatalogFixtures.duoWorkflowInverseWorkflowLinksFilter();

        assertThat(GitLabDuoWorkflowInverseWorkflowLinksFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowLatestCheckpointFilterIsCopied() {
        final GitLabDuoWorkflowLatestCheckpointFilter fixture =
                ModelCatalogFixtures.duoWorkflowLatestCheckpointFilter();

        assertThat(GitLabDuoWorkflowLatestCheckpointFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowMergeRequestLinksFilterIsCopied() {
        final GitLabDuoWorkflowMergeRequestLinksFilter fixture =
                ModelCatalogFixtures.duoWorkflowMergeRequestLinksFilter();

        assertThat(GitLabDuoWorkflowMergeRequestLinksFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowNoteLinksFilterIsCopied() {
        final GitLabDuoWorkflowNoteLinksFilter fixture = ModelCatalogFixtures.duoWorkflowNoteLinksFilter();

        assertThat(GitLabDuoWorkflowNoteLinksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowPipelineLinksFilterIsCopied() {
        final GitLabDuoWorkflowPipelineLinksFilter fixture = ModelCatalogFixtures.duoWorkflowPipelineLinksFilter();

        assertThat(GitLabDuoWorkflowPipelineLinksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowSessionArtifactNegatedFilterInputIsCopied() {
        final GitLabDuoWorkflowSessionArtifactNegatedFilterInput fixture =
                ModelCatalogFixtures.duoWorkflowSessionArtifactNegatedFilterInput();

        assertThat(GitLabDuoWorkflowSessionArtifactNegatedFilterInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowToolAccessPolicyFilterIsCopied() {
        final GitLabDuoWorkflowToolAccessPolicyFilter fixture =
                ModelCatalogFixtures.duoWorkflowToolAccessPolicyFilter();

        assertThat(GitLabDuoWorkflowToolAccessPolicyFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowWorkItemLinksFilterIsCopied() {
        final GitLabDuoWorkflowWorkItemLinksFilter fixture = ModelCatalogFixtures.duoWorkflowWorkItemLinksFilter();

        assertThat(GitLabDuoWorkflowWorkItemLinksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowWorkflowLinksFilterIsCopied() {
        final GitLabDuoWorkflowWorkflowLinksFilter fixture = ModelCatalogFixtures.duoWorkflowWorkflowLinksFilter();

        assertThat(GitLabDuoWorkflowWorkflowLinksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowsAggregationResponseClosedMrCountMetricsQuantileFilterIsCopied() {
        final GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsQuantileFilter fixture =
                ModelCatalogFixtures.duoWorkflowsAggregationResponseClosedMrCountMetricsQuantileFilter();

        assertThat(GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsQuantileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenDuoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilterIsCopied() {
        final GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilter fixture =
                ModelCatalogFixtures.duoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilter();

        assertThat(GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilterIsCopied() {
        final GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilter fixture =
                ModelCatalogFixtures.duoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilter();

        assertThat(GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowsAggregationResponseDimensionsCreatedAtFilterIsCopied() {
        final GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilter fixture =
                ModelCatalogFixtures.duoWorkflowsAggregationResponseDimensionsCreatedAtFilter();

        assertThat(GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowsAggregationResponseDimensionsGroupFilterIsCopied() {
        final GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilter fixture =
                ModelCatalogFixtures.duoWorkflowsAggregationResponseDimensionsGroupFilter();

        assertThat(GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowsAggregationResponseDimensionsUserTierFilterIsCopied() {
        final GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilter fixture =
                ModelCatalogFixtures.duoWorkflowsAggregationResponseDimensionsUserTierFilter();

        assertThat(GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilterIsCopied() {
        final GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilter fixture =
                ModelCatalogFixtures.duoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilter();

        assertThat(GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowsAggregationResponseOpenMrCountMetricsQuantileFilterIsCopied() {
        final GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsQuantileFilter fixture =
                ModelCatalogFixtures.duoWorkflowsAggregationResponseOpenMrCountMetricsQuantileFilter();

        assertThat(GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsQuantileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowsAggregationResponseTotalCountFilterIsCopied() {
        final GitLabDuoWorkflowsAggregationResponseTotalCountFilter fixture =
                ModelCatalogFixtures.duoWorkflowsAggregationResponseTotalCountFilter();

        assertThat(GitLabDuoWorkflowsAggregationResponseTotalCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowsAggregationScopeAggregatedFilterIsCopied() {
        final GitLabDuoWorkflowsAggregationScopeAggregatedFilter fixture =
                ModelCatalogFixtures.duoWorkflowsAggregationScopeAggregatedFilter();

        assertThat(GitLabDuoWorkflowsAggregationScopeAggregatedFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEchoCreateInputIsCopied() {
        final GitLabEchoCreateInput fixture = ModelCatalogFixtures.echoCreateInput();

        assertThat(GitLabEchoCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnableDevopsAdoptionNamespaceInputIsCopied() {
        final GitLabEnableDevopsAdoptionNamespaceInput fixture =
                ModelCatalogFixtures.enableDevopsAdoptionNamespaceInput();

        assertThat(GitLabEnableDevopsAdoptionNamespaceInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnvironmentCreateInputIsCopied() {
        final GitLabEnvironmentCreateInput fixture = ModelCatalogFixtures.environmentCreateInput();

        assertThat(GitLabEnvironmentCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnvironmentDeleteInputIsCopied() {
        final GitLabEnvironmentDeleteInput fixture = ModelCatalogFixtures.environmentDeleteInput();

        assertThat(GitLabEnvironmentDeleteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnvironmentDeploymentsFilterIsCopied() {
        final GitLabEnvironmentDeploymentsFilter fixture = ModelCatalogFixtures.environmentDeploymentsFilter();

        assertThat(GitLabEnvironmentDeploymentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnvironmentStopInputIsCopied() {
        final GitLabEnvironmentStopInput fixture = ModelCatalogFixtures.environmentStopInput();

        assertThat(GitLabEnvironmentStopInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnvironmentUpdateInputIsCopied() {
        final GitLabEnvironmentUpdateInput fixture = ModelCatalogFixtures.environmentUpdateInput();

        assertThat(GitLabEnvironmentUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnvironmentsCanaryIngressUpdateInputIsCopied() {
        final GitLabEnvironmentsCanaryIngressUpdateInput fixture =
                ModelCatalogFixtures.environmentsCanaryIngressUpdateInput();

        assertThat(GitLabEnvironmentsCanaryIngressUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicAddIssueInputIsCopied() {
        final GitLabEpicAddIssueInput fixture = ModelCatalogFixtures.epicAddIssueInput();

        assertThat(GitLabEpicAddIssueInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicAncestorsFilterIsCopied() {
        final GitLabEpicAncestorsFilter fixture = ModelCatalogFixtures.epicAncestorsFilter();

        assertThat(GitLabEpicAncestorsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicBoardCreateInputIsCopied() {
        final GitLabEpicBoardCreateInput fixture = ModelCatalogFixtures.epicBoardCreateInput();

        assertThat(GitLabEpicBoardCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicBoardListCreateInputIsCopied() {
        final GitLabEpicBoardListCreateInput fixture = ModelCatalogFixtures.epicBoardListCreateInput();

        assertThat(GitLabEpicBoardListCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicBoardListDestroyInputIsCopied() {
        final GitLabEpicBoardListDestroyInput fixture = ModelCatalogFixtures.epicBoardListDestroyInput();

        assertThat(GitLabEpicBoardListDestroyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicBoardListsFilterIsCopied() {
        final GitLabEpicBoardListsFilter fixture = ModelCatalogFixtures.epicBoardListsFilter();

        assertThat(GitLabEpicBoardListsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicBoardUpdateInputIsCopied() {
        final GitLabEpicBoardUpdateInput fixture = ModelCatalogFixtures.epicBoardUpdateInput();

        assertThat(GitLabEpicBoardUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicChildrenFilterIsCopied() {
        final GitLabEpicChildrenFilter fixture = ModelCatalogFixtures.epicChildrenFilter();

        assertThat(GitLabEpicChildrenFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicCurrentUserTodosFilterIsCopied() {
        final GitLabEpicCurrentUserTodosFilter fixture = ModelCatalogFixtures.epicCurrentUserTodosFilter();

        assertThat(GitLabEpicCurrentUserTodosFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicFiltersIsCopied() {
        final GitLabEpicFilters fixture = ModelCatalogFixtures.epicFilters();

        assertThat(GitLabEpicFiltersBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicIssueAlertManagementAlertsFilterIsCopied() {
        final GitLabEpicIssueAlertManagementAlertsFilter fixture =
                ModelCatalogFixtures.epicIssueAlertManagementAlertsFilter();

        assertThat(GitLabEpicIssueAlertManagementAlertsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicIssueCurrentUserTodosFilterIsCopied() {
        final GitLabEpicIssueCurrentUserTodosFilter fixture = ModelCatalogFixtures.epicIssueCurrentUserTodosFilter();

        assertThat(GitLabEpicIssueCurrentUserTodosFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicIssueLinkedWorkItemsFilterIsCopied() {
        final GitLabEpicIssueLinkedWorkItemsFilter fixture = ModelCatalogFixtures.epicIssueLinkedWorkItemsFilter();

        assertThat(GitLabEpicIssueLinkedWorkItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicIssueNotesFilterIsCopied() {
        final GitLabEpicIssueNotesFilter fixture = ModelCatalogFixtures.epicIssueNotesFilter();

        assertThat(GitLabEpicIssueNotesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicIssueReferenceFilterIsCopied() {
        final GitLabEpicIssueReferenceFilter fixture = ModelCatalogFixtures.epicIssueReferenceFilter();

        assertThat(GitLabEpicIssueReferenceFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicLinkedWorkItemsFilterIsCopied() {
        final GitLabEpicLinkedWorkItemsFilter fixture = ModelCatalogFixtures.epicLinkedWorkItemsFilter();

        assertThat(GitLabEpicLinkedWorkItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicListEpicsFilterIsCopied() {
        final GitLabEpicListEpicsFilter fixture = ModelCatalogFixtures.epicListEpicsFilter();

        assertThat(GitLabEpicListEpicsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicMoveListInputIsCopied() {
        final GitLabEpicMoveListInput fixture = ModelCatalogFixtures.epicMoveListInput();

        assertThat(GitLabEpicMoveListInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicNotesFilterIsCopied() {
        final GitLabEpicNotesFilter fixture = ModelCatalogFixtures.epicNotesFilter();

        assertThat(GitLabEpicNotesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicReferenceFilterIsCopied() {
        final GitLabEpicReferenceFilter fixture = ModelCatalogFixtures.epicReferenceFilter();

        assertThat(GitLabEpicReferenceFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicSetSubscriptionInputIsCopied() {
        final GitLabEpicSetSubscriptionInput fixture = ModelCatalogFixtures.epicSetSubscriptionInput();

        assertThat(GitLabEpicSetSubscriptionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicTreeNodeFieldsInputTypeIsCopied() {
        final GitLabEpicTreeNodeFieldsInputType fixture = ModelCatalogFixtures.epicTreeNodeFieldsInputType();

        assertThat(GitLabEpicTreeNodeFieldsInputTypeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicTreeReorderInputIsCopied() {
        final GitLabEpicTreeReorderInput fixture = ModelCatalogFixtures.epicTreeReorderInput();

        assertThat(GitLabEpicTreeReorderInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEscalationPolicyCreateInputIsCopied() {
        final GitLabEscalationPolicyCreateInput fixture = ModelCatalogFixtures.escalationPolicyCreateInput();

        assertThat(GitLabEscalationPolicyCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEscalationPolicyDestroyInputIsCopied() {
        final GitLabEscalationPolicyDestroyInput fixture = ModelCatalogFixtures.escalationPolicyDestroyInput();

        assertThat(GitLabEscalationPolicyDestroyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEscalationPolicyUpdateInputIsCopied() {
        final GitLabEscalationPolicyUpdateInput fixture = ModelCatalogFixtures.escalationPolicyUpdateInput();

        assertThat(GitLabEscalationPolicyUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEscalationRuleInputIsCopied() {
        final GitLabEscalationRuleInput fixture = ModelCatalogFixtures.escalationRuleInput();

        assertThat(GitLabEscalationRuleInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExportRequirementsInputIsCopied() {
        final GitLabExportRequirementsInput fixture = ModelCatalogFixtures.exportRequirementsInput();

        assertThat(GitLabExportRequirementsInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExternalAuditEventDestinationCreateInputIsCopied() {
        final GitLabExternalAuditEventDestinationCreateInput fixture =
                ModelCatalogFixtures.externalAuditEventDestinationCreateInput();

        assertThat(GitLabExternalAuditEventDestinationCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExternalAuditEventDestinationDestroyInputIsCopied() {
        final GitLabExternalAuditEventDestinationDestroyInput fixture =
                ModelCatalogFixtures.externalAuditEventDestinationDestroyInput();

        assertThat(GitLabExternalAuditEventDestinationDestroyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExternalAuditEventDestinationUpdateInputIsCopied() {
        final GitLabExternalAuditEventDestinationUpdateInput fixture =
                ModelCatalogFixtures.externalAuditEventDestinationUpdateInput();

        assertThat(GitLabExternalAuditEventDestinationUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFindingCustomRiskScoresSetInputIsCopied() {
        final GitLabFindingCustomRiskScoresSetInput fixture = ModelCatalogFixtures.findingCustomRiskScoresSetInput();

        assertThat(GitLabFindingCustomRiskScoresSetInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFindingDueDatesSetInputIsCopied() {
        final GitLabFindingDueDatesSetInput fixture = ModelCatalogFixtures.findingDueDatesSetInput();

        assertThat(GitLabFindingDueDatesSetInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeAbuseReportUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeAbuseReportUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeAbuseReportUploadRegistriesFilter();

        assertThat(GitLabGeoNodeAbuseReportUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeAchievementUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeAchievementUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeAchievementUploadRegistriesFilter();

        assertThat(GitLabGeoNodeAchievementUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeAlertManagementMetricImageUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeAlertManagementMetricImageUploadRegistriesFilter();

        assertThat(GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeAppearanceUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeAppearanceUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeAppearanceUploadRegistriesFilter();

        assertThat(GitLabGeoNodeAppearanceUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeBulkImportExportUploadUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeBulkImportExportUploadUploadRegistriesFilter();

        assertThat(GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeCiSecureFileRegistriesFilterIsCopied() {
        final GitLabGeoNodeCiSecureFileRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeCiSecureFileRegistriesFilter();

        assertThat(GitLabGeoNodeCiSecureFileRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeContainerRepositoryRegistriesFilterIsCopied() {
        final GitLabGeoNodeContainerRepositoryRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeContainerRepositoryRegistriesFilter();

        assertThat(GitLabGeoNodeContainerRepositoryRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeDependencyListExportPartUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeDependencyListExportPartUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeDependencyListExportPartUploadRegistriesFilter();

        assertThat(GitLabGeoNodeDependencyListExportPartUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeDependencyListExportUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeDependencyListExportUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeDependencyListExportUploadRegistriesFilter();

        assertThat(GitLabGeoNodeDependencyListExportUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeDependencyProxyBlobRegistriesFilterIsCopied() {
        final GitLabGeoNodeDependencyProxyBlobRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeDependencyProxyBlobRegistriesFilter();

        assertThat(GitLabGeoNodeDependencyProxyBlobRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeDependencyProxyManifestRegistriesFilterIsCopied() {
        final GitLabGeoNodeDependencyProxyManifestRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeDependencyProxyManifestRegistriesFilter();

        assertThat(GitLabGeoNodeDependencyProxyManifestRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeDesignManagementActionUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeDesignManagementActionUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeDesignManagementActionUploadRegistriesFilter();

        assertThat(GitLabGeoNodeDesignManagementActionUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeDesignManagementRepositoryRegistriesFilterIsCopied() {
        final GitLabGeoNodeDesignManagementRepositoryRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeDesignManagementRepositoryRegistriesFilter();

        assertThat(GitLabGeoNodeDesignManagementRepositoryRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeDuoWorkflowsSessionFileRegistriesFilterIsCopied() {
        final GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeDuoWorkflowsSessionFileRegistriesFilter();

        assertThat(GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeGroupUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeGroupUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeGroupUploadRegistriesFilter();

        assertThat(GitLabGeoNodeGroupUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeGroupWikiRepositoryRegistriesFilterIsCopied() {
        final GitLabGeoNodeGroupWikiRepositoryRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeGroupWikiRepositoryRegistriesFilter();

        assertThat(GitLabGeoNodeGroupWikiRepositoryRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeImportExportUploadUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeImportExportUploadUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeImportExportUploadUploadRegistriesFilter();

        assertThat(GitLabGeoNodeImportExportUploadUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeIssuableMetricImageUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeIssuableMetricImageUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeIssuableMetricImageUploadRegistriesFilter();

        assertThat(GitLabGeoNodeIssuableMetricImageUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeJobArtifactRegistriesFilterIsCopied() {
        final GitLabGeoNodeJobArtifactRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeJobArtifactRegistriesFilter();

        assertThat(GitLabGeoNodeJobArtifactRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeLfsObjectRegistriesFilterIsCopied() {
        final GitLabGeoNodeLfsObjectRegistriesFilter fixture = ModelCatalogFixtures.geoNodeLfsObjectRegistriesFilter();

        assertThat(GitLabGeoNodeLfsObjectRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeMergeRequestDiffRegistriesFilterIsCopied() {
        final GitLabGeoNodeMergeRequestDiffRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeMergeRequestDiffRegistriesFilter();

        assertThat(GitLabGeoNodeMergeRequestDiffRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeOrganizationDetailUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeOrganizationDetailUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeOrganizationDetailUploadRegistriesFilter();

        assertThat(GitLabGeoNodeOrganizationDetailUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodePackageFileRegistriesFilterIsCopied() {
        final GitLabGeoNodePackageFileRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodePackageFileRegistriesFilter();

        assertThat(GitLabGeoNodePackageFileRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodePackagesDebianProjectComponentFileRegistriesFilterIsCopied() {
        final GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodePackagesDebianProjectComponentFileRegistriesFilter();

        assertThat(GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodePackagesHelmMetadataCacheRegistriesFilterIsCopied() {
        final GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodePackagesHelmMetadataCacheRegistriesFilter();

        assertThat(GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodePackagesNugetSymbolRegistriesFilterIsCopied() {
        final GitLabGeoNodePackagesNugetSymbolRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodePackagesNugetSymbolRegistriesFilter();

        assertThat(GitLabGeoNodePackagesNugetSymbolRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodePagesDeploymentRegistriesFilterIsCopied() {
        final GitLabGeoNodePagesDeploymentRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodePagesDeploymentRegistriesFilter();

        assertThat(GitLabGeoNodePagesDeploymentRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodePersonalSnippetUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodePersonalSnippetUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodePersonalSnippetUploadRegistriesFilter();

        assertThat(GitLabGeoNodePersonalSnippetUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodePipelineArtifactRegistriesFilterIsCopied() {
        final GitLabGeoNodePipelineArtifactRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodePipelineArtifactRegistriesFilter();

        assertThat(GitLabGeoNodePipelineArtifactRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeProjectImportExportRelationExportUploadUploadRegistriesFilter();

        assertThat(GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeProjectRepositoryRegistriesFilterIsCopied() {
        final GitLabGeoNodeProjectRepositoryRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeProjectRepositoryRegistriesFilter();

        assertThat(GitLabGeoNodeProjectRepositoryRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeProjectTopicUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeProjectTopicUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeProjectTopicUploadRegistriesFilter();

        assertThat(GitLabGeoNodeProjectTopicUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeProjectUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeProjectUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeProjectUploadRegistriesFilter();

        assertThat(GitLabGeoNodeProjectUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeProjectWikiRepositoryRegistriesFilterIsCopied() {
        final GitLabGeoNodeProjectWikiRepositoryRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeProjectWikiRepositoryRegistriesFilter();

        assertThat(GitLabGeoNodeProjectWikiRepositoryRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeSnippetRepositoryRegistriesFilterIsCopied() {
        final GitLabGeoNodeSnippetRepositoryRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeSnippetRepositoryRegistriesFilter();

        assertThat(GitLabGeoNodeSnippetRepositoryRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeTerraformStateVersionRegistriesFilterIsCopied() {
        final GitLabGeoNodeTerraformStateVersionRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeTerraformStateVersionRegistriesFilter();

        assertThat(GitLabGeoNodeTerraformStateVersionRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeUploadRegistriesFilter fixture = ModelCatalogFixtures.geoNodeUploadRegistriesFilter();

        assertThat(GitLabGeoNodeUploadRegistriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeUserPermissionExportUploadUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeUserPermissionExportUploadUploadRegistriesFilter();

        assertThat(GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeUserUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeUserUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeUserUploadRegistriesFilter();

        assertThat(GitLabGeoNodeUserUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeVulnerabilityArchiveExportUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeVulnerabilityArchiveExportUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeVulnerabilityArchiveExportUploadRegistriesFilter();

        assertThat(GitLabGeoNodeVulnerabilityArchiveExportUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeVulnerabilityExportPartUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeVulnerabilityExportPartUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeVulnerabilityExportPartUploadRegistriesFilter();

        assertThat(GitLabGeoNodeVulnerabilityExportPartUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeVulnerabilityExportUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeVulnerabilityExportUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeVulnerabilityExportUploadRegistriesFilter();

        assertThat(GitLabGeoNodeVulnerabilityExportUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeVulnerabilityRemediationUploadRegistriesFilterIsCopied() {
        final GitLabGeoNodeVulnerabilityRemediationUploadRegistriesFilter fixture =
                ModelCatalogFixtures.geoNodeVulnerabilityRemediationUploadRegistriesFilter();

        assertThat(GitLabGeoNodeVulnerabilityRemediationUploadRegistriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoRegistriesBulkUpdateInputIsCopied() {
        final GitLabGeoRegistriesBulkUpdateInput fixture = ModelCatalogFixtures.geoRegistriesBulkUpdateInput();

        assertThat(GitLabGeoRegistriesBulkUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoRegistriesUpdateInputIsCopied() {
        final GitLabGeoRegistriesUpdateInput fixture = ModelCatalogFixtures.geoRegistriesUpdateInput();

        assertThat(GitLabGeoRegistriesUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGoogleCloudArtifactRegistryRepositoryArtifactsFilterIsCopied() {
        final GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilter fixture =
                ModelCatalogFixtures.googleCloudArtifactRegistryRepositoryArtifactsFilter();

        assertThat(GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGoogleCloudLoggingConfigurationCreateInputIsCopied() {
        final GitLabGoogleCloudLoggingConfigurationCreateInput fixture =
                ModelCatalogFixtures.googleCloudLoggingConfigurationCreateInput();

        assertThat(GitLabGoogleCloudLoggingConfigurationCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGoogleCloudLoggingConfigurationDestroyInputIsCopied() {
        final GitLabGoogleCloudLoggingConfigurationDestroyInput fixture =
                ModelCatalogFixtures.googleCloudLoggingConfigurationDestroyInput();

        assertThat(GitLabGoogleCloudLoggingConfigurationDestroyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGoogleCloudLoggingConfigurationUpdateInputIsCopied() {
        final GitLabGoogleCloudLoggingConfigurationUpdateInput fixture =
                ModelCatalogFixtures.googleCloudLoggingConfigurationUpdateInput();

        assertThat(GitLabGoogleCloudLoggingConfigurationUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGoogleCloudNodePoolIsCopied() {
        final GitLabGoogleCloudNodePool fixture = ModelCatalogFixtures.googleCloudNodePool();

        assertThat(GitLabGoogleCloudNodePoolBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGoogleCloudNodePoolLabelIsCopied() {
        final GitLabGoogleCloudNodePoolLabel fixture = ModelCatalogFixtures.googleCloudNodePoolLabel();

        assertThat(GitLabGoogleCloudNodePoolLabelBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGovernPolicyCreateInputIsCopied() {
        final GitLabGovernPolicyCreateInput fixture = ModelCatalogFixtures.governPolicyCreateInput();

        assertThat(GitLabGovernPolicyCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGovernPolicyDeleteInputIsCopied() {
        final GitLabGovernPolicyDeleteInput fixture = ModelCatalogFixtures.governPolicyDeleteInput();

        assertThat(GitLabGovernPolicyDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGovernPolicyUpdateInputIsCopied() {
        final GitLabGovernPolicyUpdateInput fixture = ModelCatalogFixtures.governPolicyUpdateInput();

        assertThat(GitLabGovernPolicyUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGranularScopeInputIsCopied() {
        final GitLabGranularScopeInput fixture = ModelCatalogFixtures.granularScopeInput();

        assertThat(GitLabGranularScopeInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAchievementsFilterIsCopied() {
        final GitLabGroupAchievementsFilter fixture = ModelCatalogFixtures.groupAchievementsFilter();

        assertThat(GitLabGroupAchievementsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAddOnEligibleUsersFilterIsCopied() {
        final GitLabGroupAddOnEligibleUsersFilter fixture = ModelCatalogFixtures.groupAddOnEligibleUsersFilter();

        assertThat(GitLabGroupAddOnEligibleUsersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAiAgentIdentitiesFilterIsCopied() {
        final GitLabGroupAiAgentIdentitiesFilter fixture = ModelCatalogFixtures.groupAiAgentIdentitiesFilter();

        assertThat(GitLabGroupAiAgentIdentitiesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAiCatalogItemsFilterIsCopied() {
        final GitLabGroupAiCatalogItemsFilter fixture = ModelCatalogFixtures.groupAiCatalogItemsFilter();

        assertThat(GitLabGroupAiCatalogItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAiDomainSettingsFilterIsCopied() {
        final GitLabGroupAiDomainSettingsFilter fixture = ModelCatalogFixtures.groupAiDomainSettingsFilter();

        assertThat(GitLabGroupAiDomainSettingsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAiGovernanceMetricsFilterIsCopied() {
        final GitLabGroupAiGovernanceMetricsFilter fixture = ModelCatalogFixtures.groupAiGovernanceMetricsFilter();

        assertThat(GitLabGroupAiGovernanceMetricsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAiGovernanceSessionsFilterIsCopied() {
        final GitLabGroupAiGovernanceSessionsFilter fixture = ModelCatalogFixtures.groupAiGovernanceSessionsFilter();

        assertThat(GitLabGroupAiGovernanceSessionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAiGovernanceToolCallsFilterIsCopied() {
        final GitLabGroupAiGovernanceToolCallsFilter fixture = ModelCatalogFixtures.groupAiGovernanceToolCallsFilter();

        assertThat(GitLabGroupAiGovernanceToolCallsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAiMetricsFilterIsCopied() {
        final GitLabGroupAiMetricsFilter fixture = ModelCatalogFixtures.groupAiMetricsFilter();

        assertThat(GitLabGroupAiMetricsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAiUserMetricsFilterIsCopied() {
        final GitLabGroupAiUserMetricsFilter fixture = ModelCatalogFixtures.groupAiUserMetricsFilter();

        assertThat(GitLabGroupAiUserMetricsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupApprovalPoliciesFilterIsCopied() {
        final GitLabGroupApprovalPoliciesFilter fixture = ModelCatalogFixtures.groupApprovalPoliciesFilter();

        assertThat(GitLabGroupApprovalPoliciesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAuditEventStreamingDestinationsCreateInputIsCopied() {
        final GitLabGroupAuditEventStreamingDestinationsCreateInput fixture =
                ModelCatalogFixtures.groupAuditEventStreamingDestinationsCreateInput();

        assertThat(GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAuditEventStreamingDestinationsDeleteInputIsCopied() {
        final GitLabGroupAuditEventStreamingDestinationsDeleteInput fixture =
                ModelCatalogFixtures.groupAuditEventStreamingDestinationsDeleteInput();

        assertThat(GitLabGroupAuditEventStreamingDestinationsDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAuditEventStreamingDestinationsUpdateInputIsCopied() {
        final GitLabGroupAuditEventStreamingDestinationsUpdateInput fixture =
                ModelCatalogFixtures.groupAuditEventStreamingDestinationsUpdateInput();

        assertThat(GitLabGroupAuditEventStreamingDestinationsUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAutocompleteUsersFilterIsCopied() {
        final GitLabGroupAutocompleteUsersFilter fixture = ModelCatalogFixtures.groupAutocompleteUsersFilter();

        assertThat(GitLabGroupAutocompleteUsersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAvailableSecurityScanProfilesFilterIsCopied() {
        final GitLabGroupAvailableSecurityScanProfilesFilter fixture =
                ModelCatalogFixtures.groupAvailableSecurityScanProfilesFilter();

        assertThat(GitLabGroupAvailableSecurityScanProfilesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupBillableMembersCountFilterIsCopied() {
        final GitLabGroupBillableMembersCountFilter fixture = ModelCatalogFixtures.groupBillableMembersCountFilter();

        assertThat(GitLabGroupBillableMembersCountFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupBoardsFilterIsCopied() {
        final GitLabGroupBoardsFilter fixture = ModelCatalogFixtures.groupBoardsFilter();

        assertThat(GitLabGroupBoardsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupCiQueueingHistoryFilterIsCopied() {
        final GitLabGroupCiQueueingHistoryFilter fixture = ModelCatalogFixtures.groupCiQueueingHistoryFilter();

        assertThat(GitLabGroupCiQueueingHistoryFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupCiVariablesFilterIsCopied() {
        final GitLabGroupCiVariablesFilter fixture = ModelCatalogFixtures.groupCiVariablesFilter();

        assertThat(GitLabGroupCiVariablesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupClusterAgentsFilterIsCopied() {
        final GitLabGroupClusterAgentsFilter fixture = ModelCatalogFixtures.groupClusterAgentsFilter();

        assertThat(GitLabGroupClusterAgentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupComplianceFrameworksFilterIsCopied() {
        final GitLabGroupComplianceFrameworksFilter fixture = ModelCatalogFixtures.groupComplianceFrameworksFilter();

        assertThat(GitLabGroupComplianceFrameworksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupComponentsFilterIsCopied() {
        final GitLabGroupComponentsFilter fixture = ModelCatalogFixtures.groupComponentsFilter();

        assertThat(GitLabGroupComponentsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupContactStateCountsFilterIsCopied() {
        final GitLabGroupContactStateCountsFilter fixture = ModelCatalogFixtures.groupContactStateCountsFilter();

        assertThat(GitLabGroupContactStateCountsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupContactsFilterIsCopied() {
        final GitLabGroupContactsFilter fixture = ModelCatalogFixtures.groupContactsFilter();

        assertThat(GitLabGroupContactsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupContainerRepositoriesFilterIsCopied() {
        final GitLabGroupContainerRepositoriesFilter fixture = ModelCatalogFixtures.groupContainerRepositoriesFilter();

        assertThat(GitLabGroupContainerRepositoriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupCustomEmojiFilterIsCopied() {
        final GitLabGroupCustomEmojiFilter fixture = ModelCatalogFixtures.groupCustomEmojiFilter();

        assertThat(GitLabGroupCustomEmojiFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupCustomFieldsFilterIsCopied() {
        final GitLabGroupCustomFieldsFilter fixture = ModelCatalogFixtures.groupCustomFieldsFilter();

        assertThat(GitLabGroupCustomFieldsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupCustomizableDashboardVisualizationsFilterIsCopied() {
        final GitLabGroupCustomizableDashboardVisualizationsFilter fixture =
                ModelCatalogFixtures.groupCustomizableDashboardVisualizationsFilter();

        assertThat(GitLabGroupCustomizableDashboardVisualizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupCustomizableDashboardsFilterIsCopied() {
        final GitLabGroupCustomizableDashboardsFilter fixture =
                ModelCatalogFixtures.groupCustomizableDashboardsFilter();

        assertThat(GitLabGroupCustomizableDashboardsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDataTransferFilterIsCopied() {
        final GitLabGroupDataTransferFilter fixture = ModelCatalogFixtures.groupDataTransferFilter();

        assertThat(GitLabGroupDataTransferFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDependenciesFilterIsCopied() {
        final GitLabGroupDependenciesFilter fixture = ModelCatalogFixtures.groupDependenciesFilter();

        assertThat(GitLabGroupDependenciesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDependencyAggregationsFilterIsCopied() {
        final GitLabGroupDependencyAggregationsFilter fixture =
                ModelCatalogFixtures.groupDependencyAggregationsFilter();

        assertThat(GitLabGroupDependencyAggregationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDependencyFirewallActivitySummaryFilterIsCopied() {
        final GitLabGroupDependencyFirewallActivitySummaryFilter fixture =
                ModelCatalogFixtures.groupDependencyFirewallActivitySummaryFilter();

        assertThat(GitLabGroupDependencyFirewallActivitySummaryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDependencyFirewallRuleActivityFilterIsCopied() {
        final GitLabGroupDependencyFirewallRuleActivityFilter fixture =
                ModelCatalogFixtures.groupDependencyFirewallRuleActivityFilter();

        assertThat(GitLabGroupDependencyFirewallRuleActivityFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDependencyLocationsFilterIsCopied() {
        final GitLabGroupDependencyLocationsFilter fixture = ModelCatalogFixtures.groupDependencyLocationsFilter();

        assertThat(GitLabGroupDependencyLocationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDescendantGroupsFilterIsCopied() {
        final GitLabGroupDescendantGroupsFilter fixture = ModelCatalogFixtures.groupDescendantGroupsFilter();

        assertThat(GitLabGroupDescendantGroupsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDoraMetricsFilterIsCopied() {
        final GitLabGroupDoraMetricsFilter fixture = ModelCatalogFixtures.groupDoraMetricsFilter();

        assertThat(GitLabGroupDoraMetricsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDoraPerformanceScoreCountsFilterIsCopied() {
        final GitLabGroupDoraPerformanceScoreCountsFilter fixture =
                ModelCatalogFixtures.groupDoraPerformanceScoreCountsFilter();

        assertThat(GitLabGroupDoraPerformanceScoreCountsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDoraProjectsFilterIsCopied() {
        final GitLabGroupDoraProjectsFilter fixture = ModelCatalogFixtures.groupDoraProjectsFilter();

        assertThat(GitLabGroupDoraProjectsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDuoWorkflowSessionArtifactsFilterIsCopied() {
        final GitLabGroupDuoWorkflowSessionArtifactsFilter fixture =
                ModelCatalogFixtures.groupDuoWorkflowSessionArtifactsFilter();

        assertThat(GitLabGroupDuoWorkflowSessionArtifactsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDuoWorkflowWorkflowsFilterIsCopied() {
        final GitLabGroupDuoWorkflowWorkflowsFilter fixture = ModelCatalogFixtures.groupDuoWorkflowWorkflowsFilter();

        assertThat(GitLabGroupDuoWorkflowWorkflowsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupEnvironmentScopesFilterIsCopied() {
        final GitLabGroupEnvironmentScopesFilter fixture = ModelCatalogFixtures.groupEnvironmentScopesFilter();

        assertThat(GitLabGroupEnvironmentScopesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupEpicFilterIsCopied() {
        final GitLabGroupEpicFilter fixture = ModelCatalogFixtures.groupEpicFilter();

        assertThat(GitLabGroupEpicFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupEpicsFilterIsCopied() {
        final GitLabGroupEpicsFilter fixture = ModelCatalogFixtures.groupEpicsFilter();

        assertThat(GitLabGroupEpicsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupGitlabSubscriptionsPreviewBillableUserChangeFilterIsCopied() {
        final GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilter fixture =
                ModelCatalogFixtures.groupGitlabSubscriptionsPreviewBillableUserChangeFilter();

        assertThat(GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupGroupMembersCountFilterIsCopied() {
        final GitLabGroupGroupMembersCountFilter fixture = ModelCatalogFixtures.groupGroupMembersCountFilter();

        assertThat(GitLabGroupGroupMembersCountFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupGroupMembersFilterIsCopied() {
        final GitLabGroupGroupMembersFilter fixture = ModelCatalogFixtures.groupGroupMembersFilter();

        assertThat(GitLabGroupGroupMembersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupHookWebhookEventFilterIsCopied() {
        final GitLabGroupHookWebhookEventFilter fixture = ModelCatalogFixtures.groupHookWebhookEventFilter();

        assertThat(GitLabGroupHookWebhookEventFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupHookWebhookEventsFilterIsCopied() {
        final GitLabGroupHookWebhookEventsFilter fixture = ModelCatalogFixtures.groupHookWebhookEventsFilter();

        assertThat(GitLabGroupHookWebhookEventsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupImportSourceUsersFilterIsCopied() {
        final GitLabGroupImportSourceUsersFilter fixture = ModelCatalogFixtures.groupImportSourceUsersFilter();

        assertThat(GitLabGroupImportSourceUsersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIssuesFilterIsCopied() {
        final GitLabGroupIssuesFilter fixture = ModelCatalogFixtures.groupIssuesFilter();

        assertThat(GitLabGroupIssuesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIterationCadencesFilterIsCopied() {
        final GitLabGroupIterationCadencesFilter fixture = ModelCatalogFixtures.groupIterationCadencesFilter();

        assertThat(GitLabGroupIterationCadencesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIterationsFilterIsCopied() {
        final GitLabGroupIterationsFilter fixture = ModelCatalogFixtures.groupIterationsFilter();

        assertThat(GitLabGroupIterationsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupLabelsFilterIsCopied() {
        final GitLabGroupLabelsFilter fixture = ModelCatalogFixtures.groupLabelsFilter();

        assertThat(GitLabGroupLabelsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMemberBulkUpdateInputIsCopied() {
        final GitLabGroupMemberBulkUpdateInput fixture = ModelCatalogFixtures.groupMemberBulkUpdateInput();

        assertThat(GitLabGroupMemberBulkUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMemberRolesFilterIsCopied() {
        final GitLabGroupMemberRolesFilter fixture = ModelCatalogFixtures.groupMemberRolesFilter();

        assertThat(GitLabGroupMemberRolesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMembersExportInputIsCopied() {
        final GitLabGroupMembersExportInput fixture = ModelCatalogFixtures.groupMembersExportInput();

        assertThat(GitLabGroupMembersExportInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMergeRequestsFilterIsCopied() {
        final GitLabGroupMergeRequestsFilter fixture = ModelCatalogFixtures.groupMergeRequestsFilter();

        assertThat(GitLabGroupMergeRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMilestonesFilterIsCopied() {
        final GitLabGroupMilestonesFilter fixture = ModelCatalogFixtures.groupMilestonesFilter();

        assertThat(GitLabGroupMilestonesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilterIsCopied() {
        final GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilter fixture =
                ModelCatalogFixtures.groupNamespaceMarkdownPathsAutocompleteSourcesPathFilter();

        assertThat(GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupNamespaceMarkdownPathsMarkdownPreviewPathFilterIsCopied() {
        final GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilter fixture =
                ModelCatalogFixtures.groupNamespaceMarkdownPathsMarkdownPreviewPathFilter();

        assertThat(GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupOrganizationStateCountsFilterIsCopied() {
        final GitLabGroupOrganizationStateCountsFilter fixture =
                ModelCatalogFixtures.groupOrganizationStateCountsFilter();

        assertThat(GitLabGroupOrganizationStateCountsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupOrganizationsFilterIsCopied() {
        final GitLabGroupOrganizationsFilter fixture = ModelCatalogFixtures.groupOrganizationsFilter();

        assertThat(GitLabGroupOrganizationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupPackagesFilterIsCopied() {
        final GitLabGroupPackagesFilter fixture = ModelCatalogFixtures.groupPackagesFilter();

        assertThat(GitLabGroupPackagesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupPagesDeploymentsFilterIsCopied() {
        final GitLabGroupPagesDeploymentsFilter fixture = ModelCatalogFixtures.groupPagesDeploymentsFilter();

        assertThat(GitLabGroupPagesDeploymentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupPipelineAnalyticsFilterIsCopied() {
        final GitLabGroupPipelineAnalyticsFilter fixture = ModelCatalogFixtures.groupPipelineAnalyticsFilter();

        assertThat(GitLabGroupPipelineAnalyticsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupPipelineExecutionPoliciesFilterIsCopied() {
        final GitLabGroupPipelineExecutionPoliciesFilter fixture =
                ModelCatalogFixtures.groupPipelineExecutionPoliciesFilter();

        assertThat(GitLabGroupPipelineExecutionPoliciesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupPipelineExecutionSchedulePoliciesFilterIsCopied() {
        final GitLabGroupPipelineExecutionSchedulePoliciesFilter fixture =
                ModelCatalogFixtures.groupPipelineExecutionSchedulePoliciesFilter();

        assertThat(GitLabGroupPipelineExecutionSchedulePoliciesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupProjectComplianceRequirementsStatusFilterIsCopied() {
        final GitLabGroupProjectComplianceRequirementsStatusFilter fixture =
                ModelCatalogFixtures.groupProjectComplianceRequirementsStatusFilter();

        assertThat(GitLabGroupProjectComplianceRequirementsStatusFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupProjectComplianceStandardsAdherenceFilterIsCopied() {
        final GitLabGroupProjectComplianceStandardsAdherenceFilter fixture =
                ModelCatalogFixtures.groupProjectComplianceStandardsAdherenceFilter();

        assertThat(GitLabGroupProjectComplianceStandardsAdherenceFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupProjectComplianceViolationsFilterIsCopied() {
        final GitLabGroupProjectComplianceViolationsFilter fixture =
                ModelCatalogFixtures.groupProjectComplianceViolationsFilter();

        assertThat(GitLabGroupProjectComplianceViolationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupProjectRequirementComplianceStatusInputIsCopied() {
        final GitLabGroupProjectRequirementComplianceStatusInput fixture =
                ModelCatalogFixtures.groupProjectRequirementComplianceStatusInput();

        assertThat(GitLabGroupProjectRequirementComplianceStatusInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupProjectsFilterIsCopied() {
        final GitLabGroupProjectsFilter fixture = ModelCatalogFixtures.groupProjectsFilter();

        assertThat(GitLabGroupProjectsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupReleasesFilterIsCopied() {
        final GitLabGroupReleasesFilter fixture = ModelCatalogFixtures.groupReleasesFilter();

        assertThat(GitLabGroupReleasesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupRunnersFilterIsCopied() {
        final GitLabGroupRunnersFilter fixture = ModelCatalogFixtures.groupRunnersFilter();

        assertThat(GitLabGroupRunnersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSavedRepliesFilterIsCopied() {
        final GitLabGroupSavedRepliesFilter fixture = ModelCatalogFixtures.groupSavedRepliesFilter();

        assertThat(GitLabGroupSavedRepliesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSavedReplyCreateInputIsCopied() {
        final GitLabGroupSavedReplyCreateInput fixture = ModelCatalogFixtures.groupSavedReplyCreateInput();

        assertThat(GitLabGroupSavedReplyCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSavedReplyDestroyInputIsCopied() {
        final GitLabGroupSavedReplyDestroyInput fixture = ModelCatalogFixtures.groupSavedReplyDestroyInput();

        assertThat(GitLabGroupSavedReplyDestroyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSavedReplyUpdateInputIsCopied() {
        final GitLabGroupSavedReplyUpdateInput fixture = ModelCatalogFixtures.groupSavedReplyUpdateInput();

        assertThat(GitLabGroupSavedReplyUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSavedViewsFilterIsCopied() {
        final GitLabGroupSavedViewsFilter fixture = ModelCatalogFixtures.groupSavedViewsFilter();

        assertThat(GitLabGroupSavedViewsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupScanExecutionPoliciesFilterIsCopied() {
        final GitLabGroupScanExecutionPoliciesFilter fixture = ModelCatalogFixtures.groupScanExecutionPoliciesFilter();

        assertThat(GitLabGroupScanExecutionPoliciesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupScanResultPoliciesFilterIsCopied() {
        final GitLabGroupScanResultPoliciesFilter fixture = ModelCatalogFixtures.groupScanResultPoliciesFilter();

        assertThat(GitLabGroupScanResultPoliciesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSecretCreateInputIsCopied() {
        final GitLabGroupSecretCreateInput fixture = ModelCatalogFixtures.groupSecretCreateInput();

        assertThat(GitLabGroupSecretCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSecretDeleteInputIsCopied() {
        final GitLabGroupSecretDeleteInput fixture = ModelCatalogFixtures.groupSecretDeleteInput();

        assertThat(GitLabGroupSecretDeleteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSecretUpdateInputIsCopied() {
        final GitLabGroupSecretUpdateInput fixture = ModelCatalogFixtures.groupSecretUpdateInput();

        assertThat(GitLabGroupSecretUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSecretsManagerDeprovisionInputIsCopied() {
        final GitLabGroupSecretsManagerDeprovisionInput fixture =
                ModelCatalogFixtures.groupSecretsManagerDeprovisionInput();

        assertThat(GitLabGroupSecretsManagerDeprovisionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSecretsManagerInitializeInputIsCopied() {
        final GitLabGroupSecretsManagerInitializeInput fixture =
                ModelCatalogFixtures.groupSecretsManagerInitializeInput();

        assertThat(GitLabGroupSecretsManagerInitializeInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSecretsPermissionDeleteInputIsCopied() {
        final GitLabGroupSecretsPermissionDeleteInput fixture =
                ModelCatalogFixtures.groupSecretsPermissionDeleteInput();

        assertThat(GitLabGroupSecretsPermissionDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSecretsPermissionUpdateInputIsCopied() {
        final GitLabGroupSecretsPermissionUpdateInput fixture =
                ModelCatalogFixtures.groupSecretsPermissionUpdateInput();

        assertThat(GitLabGroupSecretsPermissionUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSecurityMetricsFilterIsCopied() {
        final GitLabGroupSecurityMetricsFilter fixture = ModelCatalogFixtures.groupSecurityMetricsFilter();

        assertThat(GitLabGroupSecurityMetricsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSecurityPoliciesFilterIsCopied() {
        final GitLabGroupSecurityPoliciesFilter fixture = ModelCatalogFixtures.groupSecurityPoliciesFilter();

        assertThat(GitLabGroupSecurityPoliciesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSecurityPolicyProjectSuggestionsFilterIsCopied() {
        final GitLabGroupSecurityPolicyProjectSuggestionsFilter fixture =
                ModelCatalogFixtures.groupSecurityPolicyProjectSuggestionsFilter();

        assertThat(GitLabGroupSecurityPolicyProjectSuggestionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSharedGroupsFilterIsCopied() {
        final GitLabGroupSharedGroupsFilter fixture = ModelCatalogFixtures.groupSharedGroupsFilter();

        assertThat(GitLabGroupSharedGroupsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSharedProjectsFilterIsCopied() {
        final GitLabGroupSharedProjectsFilter fixture = ModelCatalogFixtures.groupSharedProjectsFilter();

        assertThat(GitLabGroupSharedProjectsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupStandardRoleFilterIsCopied() {
        final GitLabGroupStandardRoleFilter fixture = ModelCatalogFixtures.groupStandardRoleFilter();

        assertThat(GitLabGroupStandardRoleFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupStandardRolesFilterIsCopied() {
        final GitLabGroupStandardRolesFilter fixture = ModelCatalogFixtures.groupStandardRolesFilter();

        assertThat(GitLabGroupStandardRolesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupStatusesFilterIsCopied() {
        final GitLabGroupStatusesFilter fixture = ModelCatalogFixtures.groupStatusesFilter();

        assertThat(GitLabGroupStatusesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupTimelogsFilterIsCopied() {
        final GitLabGroupTimelogsFilter fixture = ModelCatalogFixtures.groupTimelogsFilter();

        assertThat(GitLabGroupTimelogsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupTransferInputIsCopied() {
        final GitLabGroupTransferInput fixture = ModelCatalogFixtures.groupTransferInput();

        assertThat(GitLabGroupTransferInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupTriageAndRemediationCoverageCountersFilterIsCopied() {
        final GitLabGroupTriageAndRemediationCoverageCountersFilter fixture =
                ModelCatalogFixtures.groupTriageAndRemediationCoverageCountersFilter();

        assertThat(GitLabGroupTriageAndRemediationCoverageCountersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupTriageAndRemediationCreditEstimateFilterIsCopied() {
        final GitLabGroupTriageAndRemediationCreditEstimateFilter fixture =
                ModelCatalogFixtures.groupTriageAndRemediationCreditEstimateFilter();

        assertThat(GitLabGroupTriageAndRemediationCreditEstimateFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupUpdateInputIsCopied() {
        final GitLabGroupUpdateInput fixture = ModelCatalogFixtures.groupUpdateInput();

        assertThat(GitLabGroupUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterIsCopied() {
        final GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilter fixture =
                ModelCatalogFixtures.groupValueStreamAnalyticsFlowMetricsCycleTimeFilter();

        assertThat(GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilterIsCopied() {
        final GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilter fixture =
                ModelCatalogFixtures.groupValueStreamAnalyticsFlowMetricsDeploymentCountFilter();

        assertThat(GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupValueStreamAnalyticsFlowMetricsIssueCountFilterIsCopied() {
        final GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilter fixture =
                ModelCatalogFixtures.groupValueStreamAnalyticsFlowMetricsIssueCountFilter();

        assertThat(GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterIsCopied() {
        final GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter fixture =
                ModelCatalogFixtures.groupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter();

        assertThat(GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterIsCopied() {
        final GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilter fixture =
                ModelCatalogFixtures.groupValueStreamAnalyticsFlowMetricsLeadTimeFilter();

        assertThat(GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterIsCopied() {
        final GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilter fixture =
                ModelCatalogFixtures.groupValueStreamAnalyticsFlowMetricsTimeToMergeFilter();

        assertThat(GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupValueStreamsFilterIsCopied() {
        final GitLabGroupValueStreamsFilter fixture = ModelCatalogFixtures.groupValueStreamsFilter();

        assertThat(GitLabGroupValueStreamsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupVirtualRegistriesContainerUpstreamsFilterIsCopied() {
        final GitLabGroupVirtualRegistriesContainerUpstreamsFilter fixture =
                ModelCatalogFixtures.groupVirtualRegistriesContainerUpstreamsFilter();

        assertThat(GitLabGroupVirtualRegistriesContainerUpstreamsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupVirtualRegistriesPackagesMavenUpstreamsFilterIsCopied() {
        final GitLabGroupVirtualRegistriesPackagesMavenUpstreamsFilter fixture =
                ModelCatalogFixtures.groupVirtualRegistriesPackagesMavenUpstreamsFilter();

        assertThat(GitLabGroupVirtualRegistriesPackagesMavenUpstreamsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupVulnerabilitiesFilterIsCopied() {
        final GitLabGroupVulnerabilitiesFilter fixture = ModelCatalogFixtures.groupVulnerabilitiesFilter();

        assertThat(GitLabGroupVulnerabilitiesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupVulnerabilityGradesFilterIsCopied() {
        final GitLabGroupVulnerabilityGradesFilter fixture = ModelCatalogFixtures.groupVulnerabilityGradesFilter();

        assertThat(GitLabGroupVulnerabilityGradesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupVulnerabilityManagementPoliciesFilterIsCopied() {
        final GitLabGroupVulnerabilityManagementPoliciesFilter fixture =
                ModelCatalogFixtures.groupVulnerabilityManagementPoliciesFilter();

        assertThat(GitLabGroupVulnerabilityManagementPoliciesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupVulnerabilitySeveritiesCountFilterIsCopied() {
        final GitLabGroupVulnerabilitySeveritiesCountFilter fixture =
                ModelCatalogFixtures.groupVulnerabilitySeveritiesCountFilter();

        assertThat(GitLabGroupVulnerabilitySeveritiesCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWikiPagesFilterIsCopied() {
        final GitLabGroupWikiPagesFilter fixture = ModelCatalogFixtures.groupWikiPagesFilter();

        assertThat(GitLabGroupWikiPagesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemDescriptionTemplatesFilterIsCopied() {
        final GitLabGroupWorkItemDescriptionTemplatesFilter fixture =
                ModelCatalogFixtures.groupWorkItemDescriptionTemplatesFilter();

        assertThat(GitLabGroupWorkItemDescriptionTemplatesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemStateCountsFilterIsCopied() {
        final GitLabGroupWorkItemStateCountsFilter fixture = ModelCatalogFixtures.groupWorkItemStateCountsFilter();

        assertThat(GitLabGroupWorkItemStateCountsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemTypesFilterIsCopied() {
        final GitLabGroupWorkItemTypesFilter fixture = ModelCatalogFixtures.groupWorkItemTypesFilter();

        assertThat(GitLabGroupWorkItemTypesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsFilterIsCopied() {
        final GitLabGroupWorkItemsFilter fixture = ModelCatalogFixtures.groupWorkItemsFilter();

        assertThat(GitLabGroupWorkItemsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsWidgetsFilterIsCopied() {
        final GitLabGroupWorkItemsWidgetsFilter fixture = ModelCatalogFixtures.groupWorkItemsWidgetsFilter();

        assertThat(GitLabGroupWorkItemsWidgetsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkforceSyncDefectsFilterIsCopied() {
        final GitLabGroupWorkforceSyncDefectsFilter fixture = ModelCatalogFixtures.groupWorkforceSyncDefectsFilter();

        assertThat(GitLabGroupWorkforceSyncDefectsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenHierarchyFilterInputIsCopied() {
        final GitLabHierarchyFilterInput fixture = ModelCatalogFixtures.hierarchyFilterInput();

        assertThat(GitLabHierarchyFilterInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenHttpIntegrationCreateInputIsCopied() {
        final GitLabHttpIntegrationCreateInput fixture = ModelCatalogFixtures.httpIntegrationCreateInput();

        assertThat(GitLabHttpIntegrationCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenHttpIntegrationDestroyInputIsCopied() {
        final GitLabHttpIntegrationDestroyInput fixture = ModelCatalogFixtures.httpIntegrationDestroyInput();

        assertThat(GitLabHttpIntegrationDestroyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenHttpIntegrationResetTokenInputIsCopied() {
        final GitLabHttpIntegrationResetTokenInput fixture = ModelCatalogFixtures.httpIntegrationResetTokenInput();

        assertThat(GitLabHttpIntegrationResetTokenInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenHttpIntegrationUpdateInputIsCopied() {
        final GitLabHttpIntegrationUpdateInput fixture = ModelCatalogFixtures.httpIntegrationUpdateInput();

        assertThat(GitLabHttpIntegrationUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImportSourceUserCancelReassignmentInputIsCopied() {
        final GitLabImportSourceUserCancelReassignmentInput fixture =
                ModelCatalogFixtures.importSourceUserCancelReassignmentInput();

        assertThat(GitLabImportSourceUserCancelReassignmentInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImportSourceUserKeepAllAsPlaceholderInputIsCopied() {
        final GitLabImportSourceUserKeepAllAsPlaceholderInput fixture =
                ModelCatalogFixtures.importSourceUserKeepAllAsPlaceholderInput();

        assertThat(GitLabImportSourceUserKeepAllAsPlaceholderInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImportSourceUserKeepAsPlaceholderInputIsCopied() {
        final GitLabImportSourceUserKeepAsPlaceholderInput fixture =
                ModelCatalogFixtures.importSourceUserKeepAsPlaceholderInput();

        assertThat(GitLabImportSourceUserKeepAsPlaceholderInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImportSourceUserReassignInputIsCopied() {
        final GitLabImportSourceUserReassignInput fixture = ModelCatalogFixtures.importSourceUserReassignInput();

        assertThat(GitLabImportSourceUserReassignInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImportSourceUserResendNotificationInputIsCopied() {
        final GitLabImportSourceUserResendNotificationInput fixture =
                ModelCatalogFixtures.importSourceUserResendNotificationInput();

        assertThat(GitLabImportSourceUserResendNotificationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImportSourceUserRetryFailedReassignmentInputIsCopied() {
        final GitLabImportSourceUserRetryFailedReassignmentInput fixture =
                ModelCatalogFixtures.importSourceUserRetryFailedReassignmentInput();

        assertThat(GitLabImportSourceUserRetryFailedReassignmentInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImportSourceUserRevokeInputIsCopied() {
        final GitLabImportSourceUserRevokeInput fixture = ModelCatalogFixtures.importSourceUserRevokeInput();

        assertThat(GitLabImportSourceUserRevokeInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImportSourceUserUndoKeepAsPlaceholderInputIsCopied() {
        final GitLabImportSourceUserUndoKeepAsPlaceholderInput fixture =
                ModelCatalogFixtures.importSourceUserUndoKeepAsPlaceholderInput();

        assertThat(GitLabImportSourceUserUndoKeepAsPlaceholderInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceAuditEventStreamingDestinationsCreateInputIsCopied() {
        final GitLabInstanceAuditEventStreamingDestinationsCreateInput fixture =
                ModelCatalogFixtures.instanceAuditEventStreamingDestinationsCreateInput();

        assertThat(GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceAuditEventStreamingDestinationsDeleteInputIsCopied() {
        final GitLabInstanceAuditEventStreamingDestinationsDeleteInput fixture =
                ModelCatalogFixtures.instanceAuditEventStreamingDestinationsDeleteInput();

        assertThat(GitLabInstanceAuditEventStreamingDestinationsDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceAuditEventStreamingDestinationsUpdateInputIsCopied() {
        final GitLabInstanceAuditEventStreamingDestinationsUpdateInput fixture =
                ModelCatalogFixtures.instanceAuditEventStreamingDestinationsUpdateInput();

        assertThat(GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceExternalAuditEventDestinationCreateInputIsCopied() {
        final GitLabInstanceExternalAuditEventDestinationCreateInput fixture =
                ModelCatalogFixtures.instanceExternalAuditEventDestinationCreateInput();

        assertThat(GitLabInstanceExternalAuditEventDestinationCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceExternalAuditEventDestinationDestroyInputIsCopied() {
        final GitLabInstanceExternalAuditEventDestinationDestroyInput fixture =
                ModelCatalogFixtures.instanceExternalAuditEventDestinationDestroyInput();

        assertThat(GitLabInstanceExternalAuditEventDestinationDestroyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceExternalAuditEventDestinationUpdateInputIsCopied() {
        final GitLabInstanceExternalAuditEventDestinationUpdateInput fixture =
                ModelCatalogFixtures.instanceExternalAuditEventDestinationUpdateInput();

        assertThat(GitLabInstanceExternalAuditEventDestinationUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceGoogleCloudLoggingConfigurationCreateInputIsCopied() {
        final GitLabInstanceGoogleCloudLoggingConfigurationCreateInput fixture =
                ModelCatalogFixtures.instanceGoogleCloudLoggingConfigurationCreateInput();

        assertThat(GitLabInstanceGoogleCloudLoggingConfigurationCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceGoogleCloudLoggingConfigurationDestroyInputIsCopied() {
        final GitLabInstanceGoogleCloudLoggingConfigurationDestroyInput fixture =
                ModelCatalogFixtures.instanceGoogleCloudLoggingConfigurationDestroyInput();

        assertThat(GitLabInstanceGoogleCloudLoggingConfigurationDestroyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceGoogleCloudLoggingConfigurationUpdateInputIsCopied() {
        final GitLabInstanceGoogleCloudLoggingConfigurationUpdateInput fixture =
                ModelCatalogFixtures.instanceGoogleCloudLoggingConfigurationUpdateInput();

        assertThat(GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceSecretsManagerEnrollInputIsCopied() {
        final GitLabInstanceSecretsManagerEnrollInput fixture =
                ModelCatalogFixtures.instanceSecretsManagerEnrollInput();

        assertThat(GitLabInstanceSecretsManagerEnrollInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceSecretsManagerUnenrollInputIsCopied() {
        final GitLabInstanceSecretsManagerUnenrollInput fixture =
                ModelCatalogFixtures.instanceSecretsManagerUnenrollInput();

        assertThat(GitLabInstanceSecretsManagerUnenrollInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceSecurityDashboardClusterAgentsFilterIsCopied() {
        final GitLabInstanceSecurityDashboardClusterAgentsFilter fixture =
                ModelCatalogFixtures.instanceSecurityDashboardClusterAgentsFilter();

        assertThat(GitLabInstanceSecurityDashboardClusterAgentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceSecurityDashboardProjectsFilterIsCopied() {
        final GitLabInstanceSecurityDashboardProjectsFilter fixture =
                ModelCatalogFixtures.instanceSecurityDashboardProjectsFilter();

        assertThat(GitLabInstanceSecurityDashboardProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceSecurityDashboardVulnerabilityGradesFilterIsCopied() {
        final GitLabInstanceSecurityDashboardVulnerabilityGradesFilter fixture =
                ModelCatalogFixtures.instanceSecurityDashboardVulnerabilityGradesFilter();

        assertThat(GitLabInstanceSecurityDashboardVulnerabilityGradesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceSecurityDashboardVulnerabilitySeveritiesCountFilterIsCopied() {
        final GitLabInstanceSecurityDashboardVulnerabilitySeveritiesCountFilter fixture =
                ModelCatalogFixtures.instanceSecurityDashboardVulnerabilitySeveritiesCountFilter();

        assertThat(GitLabInstanceSecurityDashboardVulnerabilitySeveritiesCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIntegrationExclusionCreateInputIsCopied() {
        final GitLabIntegrationExclusionCreateInput fixture = ModelCatalogFixtures.integrationExclusionCreateInput();

        assertThat(GitLabIntegrationExclusionCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIntegrationExclusionDeleteInputIsCopied() {
        final GitLabIntegrationExclusionDeleteInput fixture = ModelCatalogFixtures.integrationExclusionDeleteInput();

        assertThat(GitLabIntegrationExclusionDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssuableResourceLinkCreateInputIsCopied() {
        final GitLabIssuableResourceLinkCreateInput fixture = ModelCatalogFixtures.issuableResourceLinkCreateInput();

        assertThat(GitLabIssuableResourceLinkCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssuableResourceLinkDestroyInputIsCopied() {
        final GitLabIssuableResourceLinkDestroyInput fixture = ModelCatalogFixtures.issuableResourceLinkDestroyInput();

        assertThat(GitLabIssuableResourceLinkDestroyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueAlertManagementAlertsFilterIsCopied() {
        final GitLabIssueAlertManagementAlertsFilter fixture = ModelCatalogFixtures.issueAlertManagementAlertsFilter();

        assertThat(GitLabIssueAlertManagementAlertsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueCurrentUserTodosFilterIsCopied() {
        final GitLabIssueCurrentUserTodosFilter fixture = ModelCatalogFixtures.issueCurrentUserTodosFilter();

        assertThat(GitLabIssueCurrentUserTodosFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueLinkAlertsInputIsCopied() {
        final GitLabIssueLinkAlertsInput fixture = ModelCatalogFixtures.issueLinkAlertsInput();

        assertThat(GitLabIssueLinkAlertsInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueLinkedWorkItemsFilterIsCopied() {
        final GitLabIssueLinkedWorkItemsFilter fixture = ModelCatalogFixtures.issueLinkedWorkItemsFilter();

        assertThat(GitLabIssueLinkedWorkItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueMoveInputIsCopied() {
        final GitLabIssueMoveInput fixture = ModelCatalogFixtures.issueMoveInput();

        assertThat(GitLabIssueMoveInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueMoveListInputIsCopied() {
        final GitLabIssueMoveListInput fixture = ModelCatalogFixtures.issueMoveListInput();

        assertThat(GitLabIssueMoveListInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueNotesFilterIsCopied() {
        final GitLabIssueNotesFilter fixture = ModelCatalogFixtures.issueNotesFilter();

        assertThat(GitLabIssueNotesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueReferenceFilterIsCopied() {
        final GitLabIssueReferenceFilter fixture = ModelCatalogFixtures.issueReferenceFilter();

        assertThat(GitLabIssueReferenceFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSetAssigneesInputIsCopied() {
        final GitLabIssueSetAssigneesInput fixture = ModelCatalogFixtures.issueSetAssigneesInput();

        assertThat(GitLabIssueSetAssigneesInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSetConfidentialInputIsCopied() {
        final GitLabIssueSetConfidentialInput fixture = ModelCatalogFixtures.issueSetConfidentialInput();

        assertThat(GitLabIssueSetConfidentialInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSetCrmContactsInputIsCopied() {
        final GitLabIssueSetCrmContactsInput fixture = ModelCatalogFixtures.issueSetCrmContactsInput();

        assertThat(GitLabIssueSetCrmContactsInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSetDueDateInputIsCopied() {
        final GitLabIssueSetDueDateInput fixture = ModelCatalogFixtures.issueSetDueDateInput();

        assertThat(GitLabIssueSetDueDateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSetEpicInputIsCopied() {
        final GitLabIssueSetEpicInput fixture = ModelCatalogFixtures.issueSetEpicInput();

        assertThat(GitLabIssueSetEpicInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSetEscalationPolicyInputIsCopied() {
        final GitLabIssueSetEscalationPolicyInput fixture = ModelCatalogFixtures.issueSetEscalationPolicyInput();

        assertThat(GitLabIssueSetEscalationPolicyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSetEscalationStatusInputIsCopied() {
        final GitLabIssueSetEscalationStatusInput fixture = ModelCatalogFixtures.issueSetEscalationStatusInput();

        assertThat(GitLabIssueSetEscalationStatusInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSetIterationInputIsCopied() {
        final GitLabIssueSetIterationInput fixture = ModelCatalogFixtures.issueSetIterationInput();

        assertThat(GitLabIssueSetIterationInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSetLockedInputIsCopied() {
        final GitLabIssueSetLockedInput fixture = ModelCatalogFixtures.issueSetLockedInput();

        assertThat(GitLabIssueSetLockedInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSetSeverityInputIsCopied() {
        final GitLabIssueSetSeverityInput fixture = ModelCatalogFixtures.issueSetSeverityInput();

        assertThat(GitLabIssueSetSeverityInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSetSubscriptionInputIsCopied() {
        final GitLabIssueSetSubscriptionInput fixture = ModelCatalogFixtures.issueSetSubscriptionInput();

        assertThat(GitLabIssueSetSubscriptionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSetWeightInputIsCopied() {
        final GitLabIssueSetWeightInput fixture = ModelCatalogFixtures.issueSetWeightInput();

        assertThat(GitLabIssueSetWeightInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueUnlinkAlertInputIsCopied() {
        final GitLabIssueUnlinkAlertInput fixture = ModelCatalogFixtures.issueUnlinkAlertInput();

        assertThat(GitLabIssueUnlinkAlertInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenItemConsumerTargetInputIsCopied() {
        final GitLabItemConsumerTargetInput fixture = ModelCatalogFixtures.itemConsumerTargetInput();

        assertThat(GitLabItemConsumerTargetInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIterationCadenceCreateInputIsCopied() {
        final GitLabIterationCadenceCreateInput fixture = ModelCatalogFixtures.iterationCadenceCreateInput();

        assertThat(GitLabIterationCadenceCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIterationCadenceDestroyInputIsCopied() {
        final GitLabIterationCadenceDestroyInput fixture = ModelCatalogFixtures.iterationCadenceDestroyInput();

        assertThat(GitLabIterationCadenceDestroyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIterationCadenceUpdateInputIsCopied() {
        final GitLabIterationCadenceUpdateInput fixture = ModelCatalogFixtures.iterationCadenceUpdateInput();

        assertThat(GitLabIterationCadenceUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIterationCreateInputIsCopied() {
        final GitLabIterationCreateInput fixture = ModelCatalogFixtures.iterationCreateInput();

        assertThat(GitLabIterationCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIterationDeleteInputIsCopied() {
        final GitLabIterationDeleteInput fixture = ModelCatalogFixtures.iterationDeleteInput();

        assertThat(GitLabIterationDeleteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIterationReportFilterIsCopied() {
        final GitLabIterationReportFilter fixture = ModelCatalogFixtures.iterationReportFilter();

        assertThat(GitLabIterationReportFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenJiraImportStartInputIsCopied() {
        final GitLabJiraImportStartInput fixture = ModelCatalogFixtures.jiraImportStartInput();

        assertThat(GitLabJiraImportStartInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenJiraImportUsersInputIsCopied() {
        final GitLabJiraImportUsersInput fixture = ModelCatalogFixtures.jiraImportUsersInput();

        assertThat(GitLabJiraImportUsersInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenJiraServiceProjectsFilterIsCopied() {
        final GitLabJiraServiceProjectsFilter fixture = ModelCatalogFixtures.jiraServiceProjectsFilter();

        assertThat(GitLabJiraServiceProjectsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenJiraUsersMappingInputTypeIsCopied() {
        final GitLabJiraUsersMappingInputType fixture = ModelCatalogFixtures.jiraUsersMappingInputType();

        assertThat(GitLabJiraUsersMappingInputTypeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenJobArtifactsDestroyInputIsCopied() {
        final GitLabJobArtifactsDestroyInput fixture = ModelCatalogFixtures.jobArtifactsDestroyInput();

        assertThat(GitLabJobArtifactsDestroyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenJobCancelInputIsCopied() {
        final GitLabJobCancelInput fixture = ModelCatalogFixtures.jobCancelInput();

        assertThat(GitLabJobCancelInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenJobPlayInputIsCopied() {
        final GitLabJobPlayInput fixture = ModelCatalogFixtures.jobPlayInput();

        assertThat(GitLabJobPlayInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenJobRetryInputIsCopied() {
        final GitLabJobRetryInput fixture = ModelCatalogFixtures.jobRetryInput();

        assertThat(GitLabJobRetryInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenJobUnscheduleInputIsCopied() {
        final GitLabJobUnscheduleInput fixture = ModelCatalogFixtures.jobUnscheduleInput();

        assertThat(GitLabJobUnscheduleInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLabelCreateInputIsCopied() {
        final GitLabLabelCreateInput fixture = ModelCatalogFixtures.labelCreateInput();

        assertThat(GitLabLabelCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLabelUpdateInputIsCopied() {
        final GitLabLabelUpdateInput fixture = ModelCatalogFixtures.labelUpdateInput();

        assertThat(GitLabLabelUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLdapAdminRoleLinkCreateInputIsCopied() {
        final GitLabLdapAdminRoleLinkCreateInput fixture = ModelCatalogFixtures.ldapAdminRoleLinkCreateInput();

        assertThat(GitLabLdapAdminRoleLinkCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLdapAdminRoleLinkDestroyInputIsCopied() {
        final GitLabLdapAdminRoleLinkDestroyInput fixture = ModelCatalogFixtures.ldapAdminRoleLinkDestroyInput();

        assertThat(GitLabLdapAdminRoleLinkDestroyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLifecycleAttachWorkItemTypeInputIsCopied() {
        final GitLabLifecycleAttachWorkItemTypeInput fixture = ModelCatalogFixtures.lifecycleAttachWorkItemTypeInput();

        assertThat(GitLabLifecycleAttachWorkItemTypeInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLifecycleCreateInputIsCopied() {
        final GitLabLifecycleCreateInput fixture = ModelCatalogFixtures.lifecycleCreateInput();

        assertThat(GitLabLifecycleCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLifecycleDeleteInputIsCopied() {
        final GitLabLifecycleDeleteInput fixture = ModelCatalogFixtures.lifecycleDeleteInput();

        assertThat(GitLabLifecycleDeleteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLifecycleUpdateInputIsCopied() {
        final GitLabLifecycleUpdateInput fixture = ModelCatalogFixtures.lifecycleUpdateInput();

        assertThat(GitLabLifecycleUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLinkProjectComplianceViolationIssueInputIsCopied() {
        final GitLabLinkProjectComplianceViolationIssueInput fixture =
                ModelCatalogFixtures.linkProjectComplianceViolationIssueInput();

        assertThat(GitLabLinkProjectComplianceViolationIssueInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarkAsSpamSnippetInputIsCopied() {
        final GitLabMarkAsSpamSnippetInput fixture = ModelCatalogFixtures.markAsSpamSnippetInput();

        assertThat(GitLabMarkAsSpamSnippetInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarkdownPathsAutocompleteSourcesPathFilterIsCopied() {
        final GitLabMarkdownPathsAutocompleteSourcesPathFilter fixture =
                ModelCatalogFixtures.markdownPathsAutocompleteSourcesPathFilter();

        assertThat(GitLabMarkdownPathsAutocompleteSourcesPathFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarkdownPathsMarkdownPreviewPathFilterIsCopied() {
        final GitLabMarkdownPathsMarkdownPreviewPathFilter fixture =
                ModelCatalogFixtures.markdownPathsMarkdownPreviewPathFilter();

        assertThat(GitLabMarkdownPathsMarkdownPreviewPathFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMavenCacheEntryDeleteInputIsCopied() {
        final GitLabMavenCacheEntryDeleteInput fixture = ModelCatalogFixtures.mavenCacheEntryDeleteInput();

        assertThat(GitLabMavenCacheEntryDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMavenUpstreamCacheDeleteInputIsCopied() {
        final GitLabMavenUpstreamCacheDeleteInput fixture = ModelCatalogFixtures.mavenUpstreamCacheDeleteInput();

        assertThat(GitLabMavenUpstreamCacheDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMavenUpstreamCreateInputIsCopied() {
        final GitLabMavenUpstreamCreateInput fixture = ModelCatalogFixtures.mavenUpstreamCreateInput();

        assertThat(GitLabMavenUpstreamCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMavenUpstreamDeleteInputIsCopied() {
        final GitLabMavenUpstreamDeleteInput fixture = ModelCatalogFixtures.mavenUpstreamDeleteInput();

        assertThat(GitLabMavenUpstreamDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMavenUpstreamDetailsCacheEntriesFilterIsCopied() {
        final GitLabMavenUpstreamDetailsCacheEntriesFilter fixture =
                ModelCatalogFixtures.mavenUpstreamDetailsCacheEntriesFilter();

        assertThat(GitLabMavenUpstreamDetailsCacheEntriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMavenUpstreamUpdateInputIsCopied() {
        final GitLabMavenUpstreamUpdateInput fixture = ModelCatalogFixtures.mavenUpstreamUpdateInput();

        assertThat(GitLabMavenUpstreamUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMavenVirtualRegistryCacheDeleteInputIsCopied() {
        final GitLabMavenVirtualRegistryCacheDeleteInput fixture =
                ModelCatalogFixtures.mavenVirtualRegistryCacheDeleteInput();

        assertThat(GitLabMavenVirtualRegistryCacheDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMavenVirtualRegistryCreateInputIsCopied() {
        final GitLabMavenVirtualRegistryCreateInput fixture = ModelCatalogFixtures.mavenVirtualRegistryCreateInput();

        assertThat(GitLabMavenVirtualRegistryCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMavenVirtualRegistryDeleteInputIsCopied() {
        final GitLabMavenVirtualRegistryDeleteInput fixture = ModelCatalogFixtures.mavenVirtualRegistryDeleteInput();

        assertThat(GitLabMavenVirtualRegistryDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMavenVirtualRegistryUpdateInputIsCopied() {
        final GitLabMavenVirtualRegistryUpdateInput fixture = ModelCatalogFixtures.mavenVirtualRegistryUpdateInput();

        assertThat(GitLabMavenVirtualRegistryUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMavenVirtualRegistryUpstreamDeleteInputIsCopied() {
        final GitLabMavenVirtualRegistryUpstreamDeleteInput fixture =
                ModelCatalogFixtures.mavenVirtualRegistryUpstreamDeleteInput();

        assertThat(GitLabMavenVirtualRegistryUpstreamDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMavenVirtualRegistryUpstreamUpdateInputIsCopied() {
        final GitLabMavenVirtualRegistryUpstreamUpdateInput fixture =
                ModelCatalogFixtures.mavenVirtualRegistryUpstreamUpdateInput();

        assertThat(GitLabMavenVirtualRegistryUpstreamUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMemberRoleAdminCreateInputIsCopied() {
        final GitLabMemberRoleAdminCreateInput fixture = ModelCatalogFixtures.memberRoleAdminCreateInput();

        assertThat(GitLabMemberRoleAdminCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMemberRoleAdminDeleteInputIsCopied() {
        final GitLabMemberRoleAdminDeleteInput fixture = ModelCatalogFixtures.memberRoleAdminDeleteInput();

        assertThat(GitLabMemberRoleAdminDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMemberRoleAdminUpdateInputIsCopied() {
        final GitLabMemberRoleAdminUpdateInput fixture = ModelCatalogFixtures.memberRoleAdminUpdateInput();

        assertThat(GitLabMemberRoleAdminUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMemberRoleCreateInputIsCopied() {
        final GitLabMemberRoleCreateInput fixture = ModelCatalogFixtures.memberRoleCreateInput();

        assertThat(GitLabMemberRoleCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMemberRoleDeleteInputIsCopied() {
        final GitLabMemberRoleDeleteInput fixture = ModelCatalogFixtures.memberRoleDeleteInput();

        assertThat(GitLabMemberRoleDeleteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMemberRoleToUserAssignInputIsCopied() {
        final GitLabMemberRoleToUserAssignInput fixture = ModelCatalogFixtures.memberRoleToUserAssignInput();

        assertThat(GitLabMemberRoleToUserAssignInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMemberRoleUpdateInputIsCopied() {
        final GitLabMemberRoleUpdateInput fixture = ModelCatalogFixtures.memberRoleUpdateInput();

        assertThat(GitLabMemberRoleUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeAccessLevelInputIsCopied() {
        final GitLabMergeAccessLevelInput fixture = ModelCatalogFixtures.mergeAccessLevelInput();

        assertThat(GitLabMergeAccessLevelInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAcceptInputIsCopied() {
        final GitLabMergeRequestAcceptInput fixture = ModelCatalogFixtures.mergeRequestAcceptInput();

        assertThat(GitLabMergeRequestAcceptInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAssigneeAssignedMergeRequestsFilterIsCopied() {
        final GitLabMergeRequestAssigneeAssignedMergeRequestsFilter fixture =
                ModelCatalogFixtures.mergeRequestAssigneeAssignedMergeRequestsFilter();

        assertThat(GitLabMergeRequestAssigneeAssignedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAssigneeAuthoredMergeRequestsFilterIsCopied() {
        final GitLabMergeRequestAssigneeAuthoredMergeRequestsFilter fixture =
                ModelCatalogFixtures.mergeRequestAssigneeAuthoredMergeRequestsFilter();

        assertThat(GitLabMergeRequestAssigneeAuthoredMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAssigneeContributedProjectsFilterIsCopied() {
        final GitLabMergeRequestAssigneeContributedProjectsFilter fixture =
                ModelCatalogFixtures.mergeRequestAssigneeContributedProjectsFilter();

        assertThat(GitLabMergeRequestAssigneeContributedProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAssigneeEventsFilterIsCopied() {
        final GitLabMergeRequestAssigneeEventsFilter fixture = ModelCatalogFixtures.mergeRequestAssigneeEventsFilter();

        assertThat(GitLabMergeRequestAssigneeEventsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAssigneeGroupCountFilterIsCopied() {
        final GitLabMergeRequestAssigneeGroupCountFilter fixture =
                ModelCatalogFixtures.mergeRequestAssigneeGroupCountFilter();

        assertThat(GitLabMergeRequestAssigneeGroupCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAssigneeGroupsFilterIsCopied() {
        final GitLabMergeRequestAssigneeGroupsFilter fixture = ModelCatalogFixtures.mergeRequestAssigneeGroupsFilter();

        assertThat(GitLabMergeRequestAssigneeGroupsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAssigneeOrganizationsFilterIsCopied() {
        final GitLabMergeRequestAssigneeOrganizationsFilter fixture =
                ModelCatalogFixtures.mergeRequestAssigneeOrganizationsFilter();

        assertThat(GitLabMergeRequestAssigneeOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAssigneePersonalAccessTokensFilterIsCopied() {
        final GitLabMergeRequestAssigneePersonalAccessTokensFilter fixture =
                ModelCatalogFixtures.mergeRequestAssigneePersonalAccessTokensFilter();

        assertThat(GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAssigneeProjectCountFilterIsCopied() {
        final GitLabMergeRequestAssigneeProjectCountFilter fixture =
                ModelCatalogFixtures.mergeRequestAssigneeProjectCountFilter();

        assertThat(GitLabMergeRequestAssigneeProjectCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAssigneeReviewRequestedMergeRequestsFilterIsCopied() {
        final GitLabMergeRequestAssigneeReviewRequestedMergeRequestsFilter fixture =
                ModelCatalogFixtures.mergeRequestAssigneeReviewRequestedMergeRequestsFilter();

        assertThat(GitLabMergeRequestAssigneeReviewRequestedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAssigneeSnippetsFilterIsCopied() {
        final GitLabMergeRequestAssigneeSnippetsFilter fixture =
                ModelCatalogFixtures.mergeRequestAssigneeSnippetsFilter();

        assertThat(GitLabMergeRequestAssigneeSnippetsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAssigneeStarredProjectsFilterIsCopied() {
        final GitLabMergeRequestAssigneeStarredProjectsFilter fixture =
                ModelCatalogFixtures.mergeRequestAssigneeStarredProjectsFilter();

        assertThat(GitLabMergeRequestAssigneeStarredProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAssigneeTimelogsFilterIsCopied() {
        final GitLabMergeRequestAssigneeTimelogsFilter fixture =
                ModelCatalogFixtures.mergeRequestAssigneeTimelogsFilter();

        assertThat(GitLabMergeRequestAssigneeTimelogsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAssigneeTodosFilterIsCopied() {
        final GitLabMergeRequestAssigneeTodosFilter fixture = ModelCatalogFixtures.mergeRequestAssigneeTodosFilter();

        assertThat(GitLabMergeRequestAssigneeTodosFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAssigneeUserAchievementsFilterIsCopied() {
        final GitLabMergeRequestAssigneeUserAchievementsFilter fixture =
                ModelCatalogFixtures.mergeRequestAssigneeUserAchievementsFilter();

        assertThat(GitLabMergeRequestAssigneeUserAchievementsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAssigneeWorkspacesFilterIsCopied() {
        final GitLabMergeRequestAssigneeWorkspacesFilter fixture =
                ModelCatalogFixtures.mergeRequestAssigneeWorkspacesFilter();

        assertThat(GitLabMergeRequestAssigneeWorkspacesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAuthorAssignedMergeRequestsFilterIsCopied() {
        final GitLabMergeRequestAuthorAssignedMergeRequestsFilter fixture =
                ModelCatalogFixtures.mergeRequestAuthorAssignedMergeRequestsFilter();

        assertThat(GitLabMergeRequestAuthorAssignedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAuthorAuthoredMergeRequestsFilterIsCopied() {
        final GitLabMergeRequestAuthorAuthoredMergeRequestsFilter fixture =
                ModelCatalogFixtures.mergeRequestAuthorAuthoredMergeRequestsFilter();

        assertThat(GitLabMergeRequestAuthorAuthoredMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAuthorContributedProjectsFilterIsCopied() {
        final GitLabMergeRequestAuthorContributedProjectsFilter fixture =
                ModelCatalogFixtures.mergeRequestAuthorContributedProjectsFilter();

        assertThat(GitLabMergeRequestAuthorContributedProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAuthorEventsFilterIsCopied() {
        final GitLabMergeRequestAuthorEventsFilter fixture = ModelCatalogFixtures.mergeRequestAuthorEventsFilter();

        assertThat(GitLabMergeRequestAuthorEventsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAuthorGroupCountFilterIsCopied() {
        final GitLabMergeRequestAuthorGroupCountFilter fixture =
                ModelCatalogFixtures.mergeRequestAuthorGroupCountFilter();

        assertThat(GitLabMergeRequestAuthorGroupCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAuthorGroupsFilterIsCopied() {
        final GitLabMergeRequestAuthorGroupsFilter fixture = ModelCatalogFixtures.mergeRequestAuthorGroupsFilter();

        assertThat(GitLabMergeRequestAuthorGroupsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAuthorOrganizationsFilterIsCopied() {
        final GitLabMergeRequestAuthorOrganizationsFilter fixture =
                ModelCatalogFixtures.mergeRequestAuthorOrganizationsFilter();

        assertThat(GitLabMergeRequestAuthorOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAuthorPersonalAccessTokensFilterIsCopied() {
        final GitLabMergeRequestAuthorPersonalAccessTokensFilter fixture =
                ModelCatalogFixtures.mergeRequestAuthorPersonalAccessTokensFilter();

        assertThat(GitLabMergeRequestAuthorPersonalAccessTokensFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAuthorProjectCountFilterIsCopied() {
        final GitLabMergeRequestAuthorProjectCountFilter fixture =
                ModelCatalogFixtures.mergeRequestAuthorProjectCountFilter();

        assertThat(GitLabMergeRequestAuthorProjectCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAuthorReviewRequestedMergeRequestsFilterIsCopied() {
        final GitLabMergeRequestAuthorReviewRequestedMergeRequestsFilter fixture =
                ModelCatalogFixtures.mergeRequestAuthorReviewRequestedMergeRequestsFilter();

        assertThat(GitLabMergeRequestAuthorReviewRequestedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAuthorSnippetsFilterIsCopied() {
        final GitLabMergeRequestAuthorSnippetsFilter fixture = ModelCatalogFixtures.mergeRequestAuthorSnippetsFilter();

        assertThat(GitLabMergeRequestAuthorSnippetsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAuthorStarredProjectsFilterIsCopied() {
        final GitLabMergeRequestAuthorStarredProjectsFilter fixture =
                ModelCatalogFixtures.mergeRequestAuthorStarredProjectsFilter();

        assertThat(GitLabMergeRequestAuthorStarredProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAuthorTimelogsFilterIsCopied() {
        final GitLabMergeRequestAuthorTimelogsFilter fixture = ModelCatalogFixtures.mergeRequestAuthorTimelogsFilter();

        assertThat(GitLabMergeRequestAuthorTimelogsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAuthorTodosFilterIsCopied() {
        final GitLabMergeRequestAuthorTodosFilter fixture = ModelCatalogFixtures.mergeRequestAuthorTodosFilter();

        assertThat(GitLabMergeRequestAuthorTodosFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAuthorUserAchievementsFilterIsCopied() {
        final GitLabMergeRequestAuthorUserAchievementsFilter fixture =
                ModelCatalogFixtures.mergeRequestAuthorUserAchievementsFilter();

        assertThat(GitLabMergeRequestAuthorUserAchievementsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAuthorWorkspacesFilterIsCopied() {
        final GitLabMergeRequestAuthorWorkspacesFilter fixture =
                ModelCatalogFixtures.mergeRequestAuthorWorkspacesFilter();

        assertThat(GitLabMergeRequestAuthorWorkspacesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestBypassSecurityPolicyInputIsCopied() {
        final GitLabMergeRequestBypassSecurityPolicyInput fixture =
                ModelCatalogFixtures.mergeRequestBypassSecurityPolicyInput();

        assertThat(GitLabMergeRequestBypassSecurityPolicyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestConflictFileResolutionInputIsCopied() {
        final GitLabMergeRequestConflictFileResolutionInput fixture =
                ModelCatalogFixtures.mergeRequestConflictFileResolutionInput();

        assertThat(GitLabMergeRequestConflictFileResolutionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestConflictSectionResolutionInputIsCopied() {
        final GitLabMergeRequestConflictSectionResolutionInput fixture =
                ModelCatalogFixtures.mergeRequestConflictSectionResolutionInput();

        assertThat(GitLabMergeRequestConflictSectionResolutionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestCreateInputIsCopied() {
        final GitLabMergeRequestCreateInput fixture = ModelCatalogFixtures.mergeRequestCreateInput();

        assertThat(GitLabMergeRequestCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestCreateWorkItemRelationsInputIsCopied() {
        final GitLabMergeRequestCreateWorkItemRelationsInput fixture =
                ModelCatalogFixtures.mergeRequestCreateWorkItemRelationsInput();

        assertThat(GitLabMergeRequestCreateWorkItemRelationsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestCurrentUserTodosFilterIsCopied() {
        final GitLabMergeRequestCurrentUserTodosFilter fixture =
                ModelCatalogFixtures.mergeRequestCurrentUserTodosFilter();

        assertThat(GitLabMergeRequestCurrentUserTodosFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestDestroyRequestedChangesInputIsCopied() {
        final GitLabMergeRequestDestroyRequestedChangesInput fixture =
                ModelCatalogFixtures.mergeRequestDestroyRequestedChangesInput();

        assertThat(GitLabMergeRequestDestroyRequestedChangesInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestDestroyWorkItemRelationsInputIsCopied() {
        final GitLabMergeRequestDestroyWorkItemRelationsInput fixture =
                ModelCatalogFixtures.mergeRequestDestroyWorkItemRelationsInput();

        assertThat(GitLabMergeRequestDestroyWorkItemRelationsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestDiffStatsFilterIsCopied() {
        final GitLabMergeRequestDiffStatsFilter fixture = ModelCatalogFixtures.mergeRequestDiffStatsFilter();

        assertThat(GitLabMergeRequestDiffStatsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestDiffsFilterIsCopied() {
        final GitLabMergeRequestDiffsFilter fixture = ModelCatalogFixtures.mergeRequestDiffsFilter();

        assertThat(GitLabMergeRequestDiffsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestDiscussionsWithActivityFilterIsCopied() {
        final GitLabMergeRequestDiscussionsWithActivityFilter fixture =
                ModelCatalogFixtures.mergeRequestDiscussionsWithActivityFilter();

        assertThat(GitLabMergeRequestDiscussionsWithActivityFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestDuoWorkflowLinksFilterIsCopied() {
        final GitLabMergeRequestDuoWorkflowLinksFilter fixture =
                ModelCatalogFixtures.mergeRequestDuoWorkflowLinksFilter();

        assertThat(GitLabMergeRequestDuoWorkflowLinksFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestFindingReportsComparerFilterIsCopied() {
        final GitLabMergeRequestFindingReportsComparerFilter fixture =
                ModelCatalogFixtures.mergeRequestFindingReportsComparerFilter();

        assertThat(GitLabMergeRequestFindingReportsComparerFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestLinkedWorkItemsFilterIsCopied() {
        final GitLabMergeRequestLinkedWorkItemsFilter fixture =
                ModelCatalogFixtures.mergeRequestLinkedWorkItemsFilter();

        assertThat(GitLabMergeRequestLinkedWorkItemsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestNotesFilterIsCopied() {
        final GitLabMergeRequestNotesFilter fixture = ModelCatalogFixtures.mergeRequestNotesFilter();

        assertThat(GitLabMergeRequestNotesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestParticipantAssignedMergeRequestsFilterIsCopied() {
        final GitLabMergeRequestParticipantAssignedMergeRequestsFilter fixture =
                ModelCatalogFixtures.mergeRequestParticipantAssignedMergeRequestsFilter();

        assertThat(GitLabMergeRequestParticipantAssignedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestParticipantAuthoredMergeRequestsFilterIsCopied() {
        final GitLabMergeRequestParticipantAuthoredMergeRequestsFilter fixture =
                ModelCatalogFixtures.mergeRequestParticipantAuthoredMergeRequestsFilter();

        assertThat(GitLabMergeRequestParticipantAuthoredMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestParticipantContributedProjectsFilterIsCopied() {
        final GitLabMergeRequestParticipantContributedProjectsFilter fixture =
                ModelCatalogFixtures.mergeRequestParticipantContributedProjectsFilter();

        assertThat(GitLabMergeRequestParticipantContributedProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestParticipantEventsFilterIsCopied() {
        final GitLabMergeRequestParticipantEventsFilter fixture =
                ModelCatalogFixtures.mergeRequestParticipantEventsFilter();

        assertThat(GitLabMergeRequestParticipantEventsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestParticipantGroupCountFilterIsCopied() {
        final GitLabMergeRequestParticipantGroupCountFilter fixture =
                ModelCatalogFixtures.mergeRequestParticipantGroupCountFilter();

        assertThat(GitLabMergeRequestParticipantGroupCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestParticipantGroupsFilterIsCopied() {
        final GitLabMergeRequestParticipantGroupsFilter fixture =
                ModelCatalogFixtures.mergeRequestParticipantGroupsFilter();

        assertThat(GitLabMergeRequestParticipantGroupsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestParticipantOrganizationsFilterIsCopied() {
        final GitLabMergeRequestParticipantOrganizationsFilter fixture =
                ModelCatalogFixtures.mergeRequestParticipantOrganizationsFilter();

        assertThat(GitLabMergeRequestParticipantOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestParticipantPersonalAccessTokensFilterIsCopied() {
        final GitLabMergeRequestParticipantPersonalAccessTokensFilter fixture =
                ModelCatalogFixtures.mergeRequestParticipantPersonalAccessTokensFilter();

        assertThat(GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestParticipantProjectCountFilterIsCopied() {
        final GitLabMergeRequestParticipantProjectCountFilter fixture =
                ModelCatalogFixtures.mergeRequestParticipantProjectCountFilter();

        assertThat(GitLabMergeRequestParticipantProjectCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestParticipantReviewRequestedMergeRequestsFilterIsCopied() {
        final GitLabMergeRequestParticipantReviewRequestedMergeRequestsFilter fixture =
                ModelCatalogFixtures.mergeRequestParticipantReviewRequestedMergeRequestsFilter();

        assertThat(GitLabMergeRequestParticipantReviewRequestedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestParticipantSnippetsFilterIsCopied() {
        final GitLabMergeRequestParticipantSnippetsFilter fixture =
                ModelCatalogFixtures.mergeRequestParticipantSnippetsFilter();

        assertThat(GitLabMergeRequestParticipantSnippetsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestParticipantStarredProjectsFilterIsCopied() {
        final GitLabMergeRequestParticipantStarredProjectsFilter fixture =
                ModelCatalogFixtures.mergeRequestParticipantStarredProjectsFilter();

        assertThat(GitLabMergeRequestParticipantStarredProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestParticipantTimelogsFilterIsCopied() {
        final GitLabMergeRequestParticipantTimelogsFilter fixture =
                ModelCatalogFixtures.mergeRequestParticipantTimelogsFilter();

        assertThat(GitLabMergeRequestParticipantTimelogsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestParticipantTodosFilterIsCopied() {
        final GitLabMergeRequestParticipantTodosFilter fixture =
                ModelCatalogFixtures.mergeRequestParticipantTodosFilter();

        assertThat(GitLabMergeRequestParticipantTodosFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestParticipantUserAchievementsFilterIsCopied() {
        final GitLabMergeRequestParticipantUserAchievementsFilter fixture =
                ModelCatalogFixtures.mergeRequestParticipantUserAchievementsFilter();

        assertThat(GitLabMergeRequestParticipantUserAchievementsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestParticipantWorkspacesFilterIsCopied() {
        final GitLabMergeRequestParticipantWorkspacesFilter fixture =
                ModelCatalogFixtures.mergeRequestParticipantWorkspacesFilter();

        assertThat(GitLabMergeRequestParticipantWorkspacesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestPipelineCreateInputIsCopied() {
        final GitLabMergeRequestPipelineCreateInput fixture = ModelCatalogFixtures.mergeRequestPipelineCreateInput();

        assertThat(GitLabMergeRequestPipelineCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestPipelinesFilterIsCopied() {
        final GitLabMergeRequestPipelinesFilter fixture = ModelCatalogFixtures.mergeRequestPipelinesFilter();

        assertThat(GitLabMergeRequestPipelinesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReferenceFilterIsCopied() {
        final GitLabMergeRequestReferenceFilter fixture = ModelCatalogFixtures.mergeRequestReferenceFilter();

        assertThat(GitLabMergeRequestReferenceFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestRequestChangesInputIsCopied() {
        final GitLabMergeRequestRequestChangesInput fixture = ModelCatalogFixtures.mergeRequestRequestChangesInput();

        assertThat(GitLabMergeRequestRequestChangesInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestResolveConflictsInputIsCopied() {
        final GitLabMergeRequestResolveConflictsInput fixture =
                ModelCatalogFixtures.mergeRequestResolveConflictsInput();

        assertThat(GitLabMergeRequestResolveConflictsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestResourceLabelEventsFilterIsCopied() {
        final GitLabMergeRequestResourceLabelEventsFilter fixture =
                ModelCatalogFixtures.mergeRequestResourceLabelEventsFilter();

        assertThat(GitLabMergeRequestResourceLabelEventsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestResyncSecurityPoliciesInputIsCopied() {
        final GitLabMergeRequestResyncSecurityPoliciesInput fixture =
                ModelCatalogFixtures.mergeRequestResyncSecurityPoliciesInput();

        assertThat(GitLabMergeRequestResyncSecurityPoliciesInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerAssignedMergeRequestsFilterIsCopied() {
        final GitLabMergeRequestReviewerAssignedMergeRequestsFilter fixture =
                ModelCatalogFixtures.mergeRequestReviewerAssignedMergeRequestsFilter();

        assertThat(GitLabMergeRequestReviewerAssignedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerAuthoredMergeRequestsFilterIsCopied() {
        final GitLabMergeRequestReviewerAuthoredMergeRequestsFilter fixture =
                ModelCatalogFixtures.mergeRequestReviewerAuthoredMergeRequestsFilter();

        assertThat(GitLabMergeRequestReviewerAuthoredMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerContributedProjectsFilterIsCopied() {
        final GitLabMergeRequestReviewerContributedProjectsFilter fixture =
                ModelCatalogFixtures.mergeRequestReviewerContributedProjectsFilter();

        assertThat(GitLabMergeRequestReviewerContributedProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerEventsFilterIsCopied() {
        final GitLabMergeRequestReviewerEventsFilter fixture = ModelCatalogFixtures.mergeRequestReviewerEventsFilter();

        assertThat(GitLabMergeRequestReviewerEventsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerGroupCountFilterIsCopied() {
        final GitLabMergeRequestReviewerGroupCountFilter fixture =
                ModelCatalogFixtures.mergeRequestReviewerGroupCountFilter();

        assertThat(GitLabMergeRequestReviewerGroupCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerGroupsFilterIsCopied() {
        final GitLabMergeRequestReviewerGroupsFilter fixture = ModelCatalogFixtures.mergeRequestReviewerGroupsFilter();

        assertThat(GitLabMergeRequestReviewerGroupsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerOrganizationsFilterIsCopied() {
        final GitLabMergeRequestReviewerOrganizationsFilter fixture =
                ModelCatalogFixtures.mergeRequestReviewerOrganizationsFilter();

        assertThat(GitLabMergeRequestReviewerOrganizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerPersonalAccessTokensFilterIsCopied() {
        final GitLabMergeRequestReviewerPersonalAccessTokensFilter fixture =
                ModelCatalogFixtures.mergeRequestReviewerPersonalAccessTokensFilter();

        assertThat(GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerProjectCountFilterIsCopied() {
        final GitLabMergeRequestReviewerProjectCountFilter fixture =
                ModelCatalogFixtures.mergeRequestReviewerProjectCountFilter();

        assertThat(GitLabMergeRequestReviewerProjectCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerRereviewInputIsCopied() {
        final GitLabMergeRequestReviewerRereviewInput fixture =
                ModelCatalogFixtures.mergeRequestReviewerRereviewInput();

        assertThat(GitLabMergeRequestReviewerRereviewInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerReviewRequestedMergeRequestsFilterIsCopied() {
        final GitLabMergeRequestReviewerReviewRequestedMergeRequestsFilter fixture =
                ModelCatalogFixtures.mergeRequestReviewerReviewRequestedMergeRequestsFilter();

        assertThat(GitLabMergeRequestReviewerReviewRequestedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerSnippetsFilterIsCopied() {
        final GitLabMergeRequestReviewerSnippetsFilter fixture =
                ModelCatalogFixtures.mergeRequestReviewerSnippetsFilter();

        assertThat(GitLabMergeRequestReviewerSnippetsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerStarredProjectsFilterIsCopied() {
        final GitLabMergeRequestReviewerStarredProjectsFilter fixture =
                ModelCatalogFixtures.mergeRequestReviewerStarredProjectsFilter();

        assertThat(GitLabMergeRequestReviewerStarredProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerTimelogsFilterIsCopied() {
        final GitLabMergeRequestReviewerTimelogsFilter fixture =
                ModelCatalogFixtures.mergeRequestReviewerTimelogsFilter();

        assertThat(GitLabMergeRequestReviewerTimelogsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerTodosFilterIsCopied() {
        final GitLabMergeRequestReviewerTodosFilter fixture = ModelCatalogFixtures.mergeRequestReviewerTodosFilter();

        assertThat(GitLabMergeRequestReviewerTodosFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerUserAchievementsFilterIsCopied() {
        final GitLabMergeRequestReviewerUserAchievementsFilter fixture =
                ModelCatalogFixtures.mergeRequestReviewerUserAchievementsFilter();

        assertThat(GitLabMergeRequestReviewerUserAchievementsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerWorkspacesFilterIsCopied() {
        final GitLabMergeRequestReviewerWorkspacesFilter fixture =
                ModelCatalogFixtures.mergeRequestReviewerWorkspacesFilter();

        assertThat(GitLabMergeRequestReviewerWorkspacesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestSavedViewCreateInputIsCopied() {
        final GitLabMergeRequestSavedViewCreateInput fixture = ModelCatalogFixtures.mergeRequestSavedViewCreateInput();

        assertThat(GitLabMergeRequestSavedViewCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestSavedViewDeleteInputIsCopied() {
        final GitLabMergeRequestSavedViewDeleteInput fixture = ModelCatalogFixtures.mergeRequestSavedViewDeleteInput();

        assertThat(GitLabMergeRequestSavedViewDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestSavedViewFilterInputIsCopied() {
        final GitLabMergeRequestSavedViewFilterInput fixture = ModelCatalogFixtures.mergeRequestSavedViewFilterInput();

        assertThat(GitLabMergeRequestSavedViewFilterInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestSavedViewNegatedFilterInputIsCopied() {
        final GitLabMergeRequestSavedViewNegatedFilterInput fixture =
                ModelCatalogFixtures.mergeRequestSavedViewNegatedFilterInput();

        assertThat(GitLabMergeRequestSavedViewNegatedFilterInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestSavedViewUpdateInputIsCopied() {
        final GitLabMergeRequestSavedViewUpdateInput fixture = ModelCatalogFixtures.mergeRequestSavedViewUpdateInput();

        assertThat(GitLabMergeRequestSavedViewUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestSetAssigneesInputIsCopied() {
        final GitLabMergeRequestSetAssigneesInput fixture = ModelCatalogFixtures.mergeRequestSetAssigneesInput();

        assertThat(GitLabMergeRequestSetAssigneesInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestSetBlockingMergeRequestsInputIsCopied() {
        final GitLabMergeRequestSetBlockingMergeRequestsInput fixture =
                ModelCatalogFixtures.mergeRequestSetBlockingMergeRequestsInput();

        assertThat(GitLabMergeRequestSetBlockingMergeRequestsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestSetDraftInputIsCopied() {
        final GitLabMergeRequestSetDraftInput fixture = ModelCatalogFixtures.mergeRequestSetDraftInput();

        assertThat(GitLabMergeRequestSetDraftInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestSetLabelsInputIsCopied() {
        final GitLabMergeRequestSetLabelsInput fixture = ModelCatalogFixtures.mergeRequestSetLabelsInput();

        assertThat(GitLabMergeRequestSetLabelsInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestSetLockedInputIsCopied() {
        final GitLabMergeRequestSetLockedInput fixture = ModelCatalogFixtures.mergeRequestSetLockedInput();

        assertThat(GitLabMergeRequestSetLockedInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestSetMilestoneInputIsCopied() {
        final GitLabMergeRequestSetMilestoneInput fixture = ModelCatalogFixtures.mergeRequestSetMilestoneInput();

        assertThat(GitLabMergeRequestSetMilestoneInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestSetReviewersInputIsCopied() {
        final GitLabMergeRequestSetReviewersInput fixture = ModelCatalogFixtures.mergeRequestSetReviewersInput();

        assertThat(GitLabMergeRequestSetReviewersInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestSetSubscriptionInputIsCopied() {
        final GitLabMergeRequestSetSubscriptionInput fixture = ModelCatalogFixtures.mergeRequestSetSubscriptionInput();

        assertThat(GitLabMergeRequestSetSubscriptionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestUpdateApprovalRuleInputIsCopied() {
        final GitLabMergeRequestUpdateApprovalRuleInput fixture =
                ModelCatalogFixtures.mergeRequestUpdateApprovalRuleInput();

        assertThat(GitLabMergeRequestUpdateApprovalRuleInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestUpdateInputIsCopied() {
        final GitLabMergeRequestUpdateInput fixture = ModelCatalogFixtures.mergeRequestUpdateInput();

        assertThat(GitLabMergeRequestUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestWorkItemRelationsFilterIsCopied() {
        final GitLabMergeRequestWorkItemRelationsFilter fixture =
                ModelCatalogFixtures.mergeRequestWorkItemRelationsFilter();

        assertThat(GitLabMergeRequestWorkItemRelationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenMergeRequestsAggregationResponseCodeReviewTimeMetricsQuantileFilterIsCopied() {
        final GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsQuantileFilter fixture =
                ModelCatalogFixtures.mergeRequestsAggregationResponseCodeReviewTimeMetricsQuantileFilter();

        assertThat(GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsQuantileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestsAggregationResponseDimensionsCreatedAtFilterIsCopied() {
        final GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilter fixture =
                ModelCatalogFixtures.mergeRequestsAggregationResponseDimensionsCreatedAtFilter();

        assertThat(GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestsAggregationResponseDimensionsGroupFilterIsCopied() {
        final GitLabMergeRequestsAggregationResponseDimensionsGroupFilter fixture =
                ModelCatalogFixtures.mergeRequestsAggregationResponseDimensionsGroupFilter();

        assertThat(GitLabMergeRequestsAggregationResponseDimensionsGroupFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestsAggregationResponseDimensionsMetricMergedAtFilterIsCopied() {
        final GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilter fixture =
                ModelCatalogFixtures.mergeRequestsAggregationResponseDimensionsMetricMergedAtFilter();

        assertThat(GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilterIsCopied() {
        final GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilter fixture =
                ModelCatalogFixtures.mergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilter();

        assertThat(GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilterIsCopied() {
        final GitLabMergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilter fixture =
                ModelCatalogFixtures.mergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilter();

        assertThat(GitLabMergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestsAggregationResponseTimeToMergeQuantileFilterIsCopied() {
        final GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilter fixture =
                ModelCatalogFixtures.mergeRequestsAggregationResponseTimeToMergeQuantileFilter();

        assertThat(GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestsAggregationScopeAggregatedFilterIsCopied() {
        final GitLabMergeRequestsAggregationScopeAggregatedFilter fixture =
                ModelCatalogFixtures.mergeRequestsAggregationScopeAggregatedFilter();

        assertThat(GitLabMergeRequestsAggregationScopeAggregatedFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestsCsvExportInputIsCopied() {
        final GitLabMergeRequestsCsvExportInput fixture = ModelCatalogFixtures.mergeRequestsCsvExportInput();

        assertThat(GitLabMergeRequestsCsvExportInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestsResolverNegatedParamsIsCopied() {
        final GitLabMergeRequestsResolverNegatedParams fixture =
                ModelCatalogFixtures.mergeRequestsResolverNegatedParams();

        assertThat(GitLabMergeRequestsResolverNegatedParamsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeTrainCarsFilterIsCopied() {
        final GitLabMergeTrainCarsFilter fixture = ModelCatalogFixtures.mergeTrainCarsFilter();

        assertThat(GitLabMergeTrainCarsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeTrainsDeleteCarInputIsCopied() {
        final GitLabMergeTrainsDeleteCarInput fixture = ModelCatalogFixtures.mergeTrainsDeleteCarInput();

        assertThat(GitLabMergeTrainsDeleteCarInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMilestoneReportFilterIsCopied() {
        final GitLabMilestoneReportFilter fixture = ModelCatalogFixtures.milestoneReportFilter();

        assertThat(GitLabMilestoneReportFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlCandidateLatestMetricHistoryFilterIsCopied() {
        final GitLabMlCandidateLatestMetricHistoryFilter fixture =
                ModelCatalogFixtures.mlCandidateLatestMetricHistoryFilter();

        assertThat(GitLabMlCandidateLatestMetricHistoryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlCandidateMetricsFilterIsCopied() {
        final GitLabMlCandidateMetricsFilter fixture = ModelCatalogFixtures.mlCandidateMetricsFilter();

        assertThat(GitLabMlCandidateMetricsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlModelCreateInputIsCopied() {
        final GitLabMlModelCreateInput fixture = ModelCatalogFixtures.mlModelCreateInput();

        assertThat(GitLabMlModelCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlModelDeleteInputIsCopied() {
        final GitLabMlModelDeleteInput fixture = ModelCatalogFixtures.mlModelDeleteInput();

        assertThat(GitLabMlModelDeleteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlModelDestroyInputIsCopied() {
        final GitLabMlModelDestroyInput fixture = ModelCatalogFixtures.mlModelDestroyInput();

        assertThat(GitLabMlModelDestroyInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlModelEditInputIsCopied() {
        final GitLabMlModelEditInput fixture = ModelCatalogFixtures.mlModelEditInput();

        assertThat(GitLabMlModelEditInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlModelVersionCreateInputIsCopied() {
        final GitLabMlModelVersionCreateInput fixture = ModelCatalogFixtures.mlModelVersionCreateInput();

        assertThat(GitLabMlModelVersionCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlModelVersionDeleteInputIsCopied() {
        final GitLabMlModelVersionDeleteInput fixture = ModelCatalogFixtures.mlModelVersionDeleteInput();

        assertThat(GitLabMlModelVersionDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlModelVersionEditInputIsCopied() {
        final GitLabMlModelVersionEditInput fixture = ModelCatalogFixtures.mlModelVersionEditInput();

        assertThat(GitLabMlModelVersionEditInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlModelVersionFilterIsCopied() {
        final GitLabMlModelVersionFilter fixture = ModelCatalogFixtures.mlModelVersionFilter();

        assertThat(GitLabMlModelVersionFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlModelVersionsFilterIsCopied() {
        final GitLabMlModelVersionsFilter fixture = ModelCatalogFixtures.mlModelVersionsFilter();

        assertThat(GitLabMlModelVersionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceAchievementsFilterIsCopied() {
        final GitLabNamespaceAchievementsFilter fixture = ModelCatalogFixtures.namespaceAchievementsFilter();

        assertThat(GitLabNamespaceAchievementsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceAddOnEligibleUsersFilterIsCopied() {
        final GitLabNamespaceAddOnEligibleUsersFilter fixture =
                ModelCatalogFixtures.namespaceAddOnEligibleUsersFilter();

        assertThat(GitLabNamespaceAddOnEligibleUsersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceAiDomainSettingsFilterIsCopied() {
        final GitLabNamespaceAiDomainSettingsFilter fixture = ModelCatalogFixtures.namespaceAiDomainSettingsFilter();

        assertThat(GitLabNamespaceAiDomainSettingsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceApprovalPoliciesFilterIsCopied() {
        final GitLabNamespaceApprovalPoliciesFilter fixture = ModelCatalogFixtures.namespaceApprovalPoliciesFilter();

        assertThat(GitLabNamespaceApprovalPoliciesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceBanDestroyInputIsCopied() {
        final GitLabNamespaceBanDestroyInput fixture = ModelCatalogFixtures.namespaceBanDestroyInput();

        assertThat(GitLabNamespaceBanDestroyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceCiCdSettingsUpdateInputIsCopied() {
        final GitLabNamespaceCiCdSettingsUpdateInput fixture = ModelCatalogFixtures.namespaceCiCdSettingsUpdateInput();

        assertThat(GitLabNamespaceCiCdSettingsUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceComplianceFrameworksFilterIsCopied() {
        final GitLabNamespaceComplianceFrameworksFilter fixture =
                ModelCatalogFixtures.namespaceComplianceFrameworksFilter();

        assertThat(GitLabNamespaceComplianceFrameworksFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceCreateRemoteDevelopmentClusterAgentMappingInputIsCopied() {
        final GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInput fixture =
                ModelCatalogFixtures.namespaceCreateRemoteDevelopmentClusterAgentMappingInput();

        assertThat(GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceCustomFieldsFilterIsCopied() {
        final GitLabNamespaceCustomFieldsFilter fixture = ModelCatalogFixtures.namespaceCustomFieldsFilter();

        assertThat(GitLabNamespaceCustomFieldsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputIsCopied() {
        final GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInput fixture =
                ModelCatalogFixtures.namespaceDeleteRemoteDevelopmentClusterAgentMappingInput();

        assertThat(GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceImportSourceUsersFilterIsCopied() {
        final GitLabNamespaceImportSourceUsersFilter fixture = ModelCatalogFixtures.namespaceImportSourceUsersFilter();

        assertThat(GitLabNamespaceImportSourceUsersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceMilestonesFilterIsCopied() {
        final GitLabNamespaceMilestonesFilter fixture = ModelCatalogFixtures.namespaceMilestonesFilter();

        assertThat(GitLabNamespaceMilestonesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespacePagesDeploymentsFilterIsCopied() {
        final GitLabNamespacePagesDeploymentsFilter fixture = ModelCatalogFixtures.namespacePagesDeploymentsFilter();

        assertThat(GitLabNamespacePagesDeploymentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespacePipelineExecutionPoliciesFilterIsCopied() {
        final GitLabNamespacePipelineExecutionPoliciesFilter fixture =
                ModelCatalogFixtures.namespacePipelineExecutionPoliciesFilter();

        assertThat(GitLabNamespacePipelineExecutionPoliciesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespacePipelineExecutionSchedulePoliciesFilterIsCopied() {
        final GitLabNamespacePipelineExecutionSchedulePoliciesFilter fixture =
                ModelCatalogFixtures.namespacePipelineExecutionSchedulePoliciesFilter();

        assertThat(GitLabNamespacePipelineExecutionSchedulePoliciesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceProjectsFilterIsCopied() {
        final GitLabNamespaceProjectsFilter fixture = ModelCatalogFixtures.namespaceProjectsFilter();

        assertThat(GitLabNamespaceProjectsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceSavedViewsFilterIsCopied() {
        final GitLabNamespaceSavedViewsFilter fixture = ModelCatalogFixtures.namespaceSavedViewsFilter();

        assertThat(GitLabNamespaceSavedViewsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceScanExecutionPoliciesFilterIsCopied() {
        final GitLabNamespaceScanExecutionPoliciesFilter fixture =
                ModelCatalogFixtures.namespaceScanExecutionPoliciesFilter();

        assertThat(GitLabNamespaceScanExecutionPoliciesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceScanResultPoliciesFilterIsCopied() {
        final GitLabNamespaceScanResultPoliciesFilter fixture =
                ModelCatalogFixtures.namespaceScanResultPoliciesFilter();

        assertThat(GitLabNamespaceScanResultPoliciesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceSecretsManagerEnrollInputIsCopied() {
        final GitLabNamespaceSecretsManagerEnrollInput fixture =
                ModelCatalogFixtures.namespaceSecretsManagerEnrollInput();

        assertThat(GitLabNamespaceSecretsManagerEnrollInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceSecretsManagerUnenrollInputIsCopied() {
        final GitLabNamespaceSecretsManagerUnenrollInput fixture =
                ModelCatalogFixtures.namespaceSecretsManagerUnenrollInput();

        assertThat(GitLabNamespaceSecretsManagerUnenrollInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceSecurityPoliciesFilterIsCopied() {
        final GitLabNamespaceSecurityPoliciesFilter fixture = ModelCatalogFixtures.namespaceSecurityPoliciesFilter();

        assertThat(GitLabNamespaceSecurityPoliciesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceSettingsUpdateInputIsCopied() {
        final GitLabNamespaceSettingsUpdateInput fixture = ModelCatalogFixtures.namespaceSettingsUpdateInput();

        assertThat(GitLabNamespaceSettingsUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceStatusesFilterIsCopied() {
        final GitLabNamespaceStatusesFilter fixture = ModelCatalogFixtures.namespaceStatusesFilter();

        assertThat(GitLabNamespaceStatusesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceVulnerabilityManagementPoliciesFilterIsCopied() {
        final GitLabNamespaceVulnerabilityManagementPoliciesFilter fixture =
                ModelCatalogFixtures.namespaceVulnerabilityManagementPoliciesFilter();

        assertThat(GitLabNamespaceVulnerabilityManagementPoliciesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceWorkItemDescriptionTemplatesFilterIsCopied() {
        final GitLabNamespaceWorkItemDescriptionTemplatesFilter fixture =
                ModelCatalogFixtures.namespaceWorkItemDescriptionTemplatesFilter();

        assertThat(GitLabNamespaceWorkItemDescriptionTemplatesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceWorkItemStateCountsFilterIsCopied() {
        final GitLabNamespaceWorkItemStateCountsFilter fixture =
                ModelCatalogFixtures.namespaceWorkItemStateCountsFilter();

        assertThat(GitLabNamespaceWorkItemStateCountsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceWorkItemTypesFilterIsCopied() {
        final GitLabNamespaceWorkItemTypesFilter fixture = ModelCatalogFixtures.namespaceWorkItemTypesFilter();

        assertThat(GitLabNamespaceWorkItemTypesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceWorkItemsFilterIsCopied() {
        final GitLabNamespaceWorkItemsFilter fixture = ModelCatalogFixtures.namespaceWorkItemsFilter();

        assertThat(GitLabNamespaceWorkItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceWorkItemsWidgetsFilterIsCopied() {
        final GitLabNamespaceWorkItemsWidgetsFilter fixture = ModelCatalogFixtures.namespaceWorkItemsWidgetsFilter();

        assertThat(GitLabNamespaceWorkItemsWidgetsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespacesRegenerateNewWorkItemEmailAddressInputIsCopied() {
        final GitLabNamespacesRegenerateNewWorkItemEmailAddressInput fixture =
                ModelCatalogFixtures.namespacesRegenerateNewWorkItemEmailAddressInput();

        assertThat(GitLabNamespacesRegenerateNewWorkItemEmailAddressInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNegatedBoardIssueInputIsCopied() {
        final GitLabNegatedBoardIssueInput fixture = ModelCatalogFixtures.negatedBoardIssueInput();

        assertThat(GitLabNegatedBoardIssueInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNegatedComplianceFrameworkFiltersIsCopied() {
        final GitLabNegatedComplianceFrameworkFilters fixture =
                ModelCatalogFixtures.negatedComplianceFrameworkFilters();

        assertThat(GitLabNegatedComplianceFrameworkFiltersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNegatedEpicBoardIssueInputIsCopied() {
        final GitLabNegatedEpicBoardIssueInput fixture = ModelCatalogFixtures.negatedEpicBoardIssueInput();

        assertThat(GitLabNegatedEpicBoardIssueInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNegatedEpicFilterInputIsCopied() {
        final GitLabNegatedEpicFilterInput fixture = ModelCatalogFixtures.negatedEpicFilterInput();

        assertThat(GitLabNegatedEpicFilterInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNegatedIssueFilterInputIsCopied() {
        final GitLabNegatedIssueFilterInput fixture = ModelCatalogFixtures.negatedIssueFilterInput();

        assertThat(GitLabNegatedIssueFilterInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNegatedValueStreamAnalyticsIssuableFilterInputIsCopied() {
        final GitLabNegatedValueStreamAnalyticsIssuableFilterInput fixture =
                ModelCatalogFixtures.negatedValueStreamAnalyticsIssuableFilterInput();

        assertThat(GitLabNegatedValueStreamAnalyticsIssuableFilterInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNegatedWorkItemFilterInputIsCopied() {
        final GitLabNegatedWorkItemFilterInput fixture = ModelCatalogFixtures.negatedWorkItemFilterInput();

        assertThat(GitLabNegatedWorkItemFilterInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNoteConvertToThreadInputIsCopied() {
        final GitLabNoteConvertToThreadInput fixture = ModelCatalogFixtures.noteConvertToThreadInput();

        assertThat(GitLabNoteConvertToThreadInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNoteDuoWorkflowLinksFilterIsCopied() {
        final GitLabNoteDuoWorkflowLinksFilter fixture = ModelCatalogFixtures.noteDuoWorkflowLinksFilter();

        assertThat(GitLabNoteDuoWorkflowLinksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOncallRotationActivePeriodInputTypeIsCopied() {
        final GitLabOncallRotationActivePeriodInputType fixture =
                ModelCatalogFixtures.oncallRotationActivePeriodInputType();

        assertThat(GitLabOncallRotationActivePeriodInputTypeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOncallRotationCreateInputIsCopied() {
        final GitLabOncallRotationCreateInput fixture = ModelCatalogFixtures.oncallRotationCreateInput();

        assertThat(GitLabOncallRotationCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOncallRotationDateInputTypeIsCopied() {
        final GitLabOncallRotationDateInputType fixture = ModelCatalogFixtures.oncallRotationDateInputType();

        assertThat(GitLabOncallRotationDateInputTypeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOncallRotationDestroyInputIsCopied() {
        final GitLabOncallRotationDestroyInput fixture = ModelCatalogFixtures.oncallRotationDestroyInput();

        assertThat(GitLabOncallRotationDestroyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOncallRotationLengthInputTypeIsCopied() {
        final GitLabOncallRotationLengthInputType fixture = ModelCatalogFixtures.oncallRotationLengthInputType();

        assertThat(GitLabOncallRotationLengthInputTypeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOncallRotationUpdateInputIsCopied() {
        final GitLabOncallRotationUpdateInput fixture = ModelCatalogFixtures.oncallRotationUpdateInput();

        assertThat(GitLabOncallRotationUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOncallScheduleCreateInputIsCopied() {
        final GitLabOncallScheduleCreateInput fixture = ModelCatalogFixtures.oncallScheduleCreateInput();

        assertThat(GitLabOncallScheduleCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOncallScheduleDestroyInputIsCopied() {
        final GitLabOncallScheduleDestroyInput fixture = ModelCatalogFixtures.oncallScheduleDestroyInput();

        assertThat(GitLabOncallScheduleDestroyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOncallScheduleUpdateInputIsCopied() {
        final GitLabOncallScheduleUpdateInput fixture = ModelCatalogFixtures.oncallScheduleUpdateInput();

        assertThat(GitLabOncallScheduleUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOncallUserInputTypeIsCopied() {
        final GitLabOncallUserInputType fixture = ModelCatalogFixtures.oncallUserInputType();

        assertThat(GitLabOncallUserInputTypeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrbitExcludedGroupCreateInputIsCopied() {
        final GitLabOrbitExcludedGroupCreateInput fixture = ModelCatalogFixtures.orbitExcludedGroupCreateInput();

        assertThat(GitLabOrbitExcludedGroupCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrbitExcludedGroupDestroyInputIsCopied() {
        final GitLabOrbitExcludedGroupDestroyInput fixture = ModelCatalogFixtures.orbitExcludedGroupDestroyInput();

        assertThat(GitLabOrbitExcludedGroupDestroyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrbitGroupsFilterIsCopied() {
        final GitLabOrbitGroupsFilter fixture = ModelCatalogFixtures.orbitGroupsFilter();

        assertThat(GitLabOrbitGroupsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrbitInstanceStartTrialInputIsCopied() {
        final GitLabOrbitInstanceStartTrialInput fixture = ModelCatalogFixtures.orbitInstanceStartTrialInput();

        assertThat(GitLabOrbitInstanceStartTrialInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrbitMemberGroupsFilterIsCopied() {
        final GitLabOrbitMemberGroupsFilter fixture = ModelCatalogFixtures.orbitMemberGroupsFilter();

        assertThat(GitLabOrbitMemberGroupsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrbitStartTrialInputIsCopied() {
        final GitLabOrbitStartTrialInput fixture = ModelCatalogFixtures.orbitStartTrialInput();

        assertThat(GitLabOrbitStartTrialInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrbitUpdateInputIsCopied() {
        final GitLabOrbitUpdateInput fixture = ModelCatalogFixtures.orbitUpdateInput();

        assertThat(GitLabOrbitUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationArtifactCentralRepositoriesFilterIsCopied() {
        final GitLabOrganizationArtifactCentralRepositoriesFilter fixture =
                ModelCatalogFixtures.organizationArtifactCentralRepositoriesFilter();

        assertThat(GitLabOrganizationArtifactCentralRepositoriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationArtifactRegistryRepositoriesFilterIsCopied() {
        final GitLabOrganizationArtifactRegistryRepositoriesFilter fixture =
                ModelCatalogFixtures.organizationArtifactRegistryRepositoriesFilter();

        assertThat(GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationCdApplicationsFilterIsCopied() {
        final GitLabOrganizationCdApplicationsFilter fixture = ModelCatalogFixtures.organizationCdApplicationsFilter();

        assertThat(GitLabOrganizationCdApplicationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationCdEnvironmentsFilterIsCopied() {
        final GitLabOrganizationCdEnvironmentsFilter fixture = ModelCatalogFixtures.organizationCdEnvironmentsFilter();

        assertThat(GitLabOrganizationCdEnvironmentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationConfirmInputIsCopied() {
        final GitLabOrganizationConfirmInput fixture = ModelCatalogFixtures.organizationConfirmInput();

        assertThat(GitLabOrganizationConfirmInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationCreateClusterAgentMappingInputIsCopied() {
        final GitLabOrganizationCreateClusterAgentMappingInput fixture =
                ModelCatalogFixtures.organizationCreateClusterAgentMappingInput();

        assertThat(GitLabOrganizationCreateClusterAgentMappingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationCreateInputIsCopied() {
        final GitLabOrganizationCreateInput fixture = ModelCatalogFixtures.organizationCreateInput();

        assertThat(GitLabOrganizationCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationDeleteClusterAgentMappingInputIsCopied() {
        final GitLabOrganizationDeleteClusterAgentMappingInput fixture =
                ModelCatalogFixtures.organizationDeleteClusterAgentMappingInput();

        assertThat(GitLabOrganizationDeleteClusterAgentMappingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationDeleteInputIsCopied() {
        final GitLabOrganizationDeleteInput fixture = ModelCatalogFixtures.organizationDeleteInput();

        assertThat(GitLabOrganizationDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationGroupsFilterIsCopied() {
        final GitLabOrganizationGroupsFilter fixture = ModelCatalogFixtures.organizationGroupsFilter();

        assertThat(GitLabOrganizationGroupsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationOrganizationUsersFilterIsCopied() {
        final GitLabOrganizationOrganizationUsersFilter fixture =
                ModelCatalogFixtures.organizationOrganizationUsersFilter();

        assertThat(GitLabOrganizationOrganizationUsersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationProjectsFilterIsCopied() {
        final GitLabOrganizationProjectsFilter fixture = ModelCatalogFixtures.organizationProjectsFilter();

        assertThat(GitLabOrganizationProjectsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationRestoreInputIsCopied() {
        final GitLabOrganizationRestoreInput fixture = ModelCatalogFixtures.organizationRestoreInput();

        assertThat(GitLabOrganizationRestoreInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationSecurityMetricsFilterIsCopied() {
        final GitLabOrganizationSecurityMetricsFilter fixture =
                ModelCatalogFixtures.organizationSecurityMetricsFilter();

        assertThat(GitLabOrganizationSecurityMetricsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationUpdateInputIsCopied() {
        final GitLabOrganizationUpdateInput fixture = ModelCatalogFixtures.organizationUpdateInput();

        assertThat(GitLabOrganizationUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationUserCreateInputIsCopied() {
        final GitLabOrganizationUserCreateInput fixture = ModelCatalogFixtures.organizationUserCreateInput();

        assertThat(GitLabOrganizationUserCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationUserDeleteInputIsCopied() {
        final GitLabOrganizationUserDeleteInput fixture = ModelCatalogFixtures.organizationUserDeleteInput();

        assertThat(GitLabOrganizationUserDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationUserUpdateInputIsCopied() {
        final GitLabOrganizationUserUpdateInput fixture = ModelCatalogFixtures.organizationUserUpdateInput();

        assertThat(GitLabOrganizationUserUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationWorkItemTypesFilterIsCopied() {
        final GitLabOrganizationWorkItemTypesFilter fixture = ModelCatalogFixtures.organizationWorkItemTypesFilter();

        assertThat(GitLabOrganizationWorkItemTypesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageMetadataAdvisorySyncStatusPurlTypesFilterIsCopied() {
        final GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilter fixture =
                ModelCatalogFixtures.packageMetadataAdvisorySyncStatusPurlTypesFilter();

        assertThat(GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPagesMarkOnboardingCompleteInputIsCopied() {
        final GitLabPagesMarkOnboardingCompleteInput fixture = ModelCatalogFixtures.pagesMarkOnboardingCompleteInput();

        assertThat(GitLabPagesMarkOnboardingCompleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPersonalAccessTokenCreateInputIsCopied() {
        final GitLabPersonalAccessTokenCreateInput fixture = ModelCatalogFixtures.personalAccessTokenCreateInput();

        assertThat(GitLabPersonalAccessTokenCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPersonalAccessTokenRevokeInputIsCopied() {
        final GitLabPersonalAccessTokenRevokeInput fixture = ModelCatalogFixtures.personalAccessTokenRevokeInput();

        assertThat(GitLabPersonalAccessTokenRevokeInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPersonalAccessTokenRotateInputIsCopied() {
        final GitLabPersonalAccessTokenRotateInput fixture = ModelCatalogFixtures.personalAccessTokenRotateInput();

        assertThat(GitLabPersonalAccessTokenRotateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineAnalyticsPeriodCountFilterIsCopied() {
        final GitLabPipelineAnalyticsPeriodCountFilter fixture =
                ModelCatalogFixtures.pipelineAnalyticsPeriodCountFilter();

        assertThat(GitLabPipelineAnalyticsPeriodCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineCancelInputIsCopied() {
        final GitLabPipelineCancelInput fixture = ModelCatalogFixtures.pipelineCancelInput();

        assertThat(GitLabPipelineCancelInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineCreateInputIsCopied() {
        final GitLabPipelineCreateInput fixture = ModelCatalogFixtures.pipelineCreateInput();

        assertThat(GitLabPipelineCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineDestroyInputIsCopied() {
        final GitLabPipelineDestroyInput fixture = ModelCatalogFixtures.pipelineDestroyInput();

        assertThat(GitLabPipelineDestroyInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineDuoWorkflowLinksFilterIsCopied() {
        final GitLabPipelineDuoWorkflowLinksFilter fixture = ModelCatalogFixtures.pipelineDuoWorkflowLinksFilter();

        assertThat(GitLabPipelineDuoWorkflowLinksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineExecutionSchedulePolicyTestRunInputIsCopied() {
        final GitLabPipelineExecutionSchedulePolicyTestRunInput fixture =
                ModelCatalogFixtures.pipelineExecutionSchedulePolicyTestRunInput();

        assertThat(GitLabPipelineExecutionSchedulePolicyTestRunInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineJobFilterIsCopied() {
        final GitLabPipelineJobFilter fixture = ModelCatalogFixtures.pipelineJobFilter();

        assertThat(GitLabPipelineJobFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineJobsFilterIsCopied() {
        final GitLabPipelineJobsFilter fixture = ModelCatalogFixtures.pipelineJobsFilter();

        assertThat(GitLabPipelineJobsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineRetryInputIsCopied() {
        final GitLabPipelineRetryInput fixture = ModelCatalogFixtures.pipelineRetryInput();

        assertThat(GitLabPipelineRetryInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineScheduleCreateInputIsCopied() {
        final GitLabPipelineScheduleCreateInput fixture = ModelCatalogFixtures.pipelineScheduleCreateInput();

        assertThat(GitLabPipelineScheduleCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineScheduleDeleteInputIsCopied() {
        final GitLabPipelineScheduleDeleteInput fixture = ModelCatalogFixtures.pipelineScheduleDeleteInput();

        assertThat(GitLabPipelineScheduleDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineSchedulePlayInputIsCopied() {
        final GitLabPipelineSchedulePlayInput fixture = ModelCatalogFixtures.pipelineSchedulePlayInput();

        assertThat(GitLabPipelineSchedulePlayInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineScheduleTakeOwnershipInputIsCopied() {
        final GitLabPipelineScheduleTakeOwnershipInput fixture =
                ModelCatalogFixtures.pipelineScheduleTakeOwnershipInput();

        assertThat(GitLabPipelineScheduleTakeOwnershipInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineScheduleUpdateInputIsCopied() {
        final GitLabPipelineScheduleUpdateInput fixture = ModelCatalogFixtures.pipelineScheduleUpdateInput();

        assertThat(GitLabPipelineScheduleUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineScheduleVariableInputIsCopied() {
        final GitLabPipelineScheduleVariableInput fixture = ModelCatalogFixtures.pipelineScheduleVariableInput();

        assertThat(GitLabPipelineScheduleVariableInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineSecurityReportFindingsFilterIsCopied() {
        final GitLabPipelineSecurityReportFindingsFilter fixture =
                ModelCatalogFixtures.pipelineSecurityReportFindingsFilter();

        assertThat(GitLabPipelineSecurityReportFindingsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineShaFilterIsCopied() {
        final GitLabPipelineShaFilter fixture = ModelCatalogFixtures.pipelineShaFilter();

        assertThat(GitLabPipelineShaFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineTriggerCreateInputIsCopied() {
        final GitLabPipelineTriggerCreateInput fixture = ModelCatalogFixtures.pipelineTriggerCreateInput();

        assertThat(GitLabPipelineTriggerCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineTriggerDeleteInputIsCopied() {
        final GitLabPipelineTriggerDeleteInput fixture = ModelCatalogFixtures.pipelineTriggerDeleteInput();

        assertThat(GitLabPipelineTriggerDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineTriggerUpdateInputIsCopied() {
        final GitLabPipelineTriggerUpdateInput fixture = ModelCatalogFixtures.pipelineTriggerUpdateInput();

        assertThat(GitLabPipelineTriggerUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelinesAggregationResponseDimensionsFinishedAtFilterIsCopied() {
        final GitLabPipelinesAggregationResponseDimensionsFinishedAtFilter fixture =
                ModelCatalogFixtures.pipelinesAggregationResponseDimensionsFinishedAtFilter();

        assertThat(GitLabPipelinesAggregationResponseDimensionsFinishedAtFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelinesAggregationResponseDimensionsStartedAtFilterIsCopied() {
        final GitLabPipelinesAggregationResponseDimensionsStartedAtFilter fixture =
                ModelCatalogFixtures.pipelinesAggregationResponseDimensionsStartedAtFilter();

        assertThat(GitLabPipelinesAggregationResponseDimensionsStartedAtFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelinesAggregationResponseDurationMetricsQuantileFilterIsCopied() {
        final GitLabPipelinesAggregationResponseDurationMetricsQuantileFilter fixture =
                ModelCatalogFixtures.pipelinesAggregationResponseDurationMetricsQuantileFilter();

        assertThat(GitLabPipelinesAggregationResponseDurationMetricsQuantileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelinesAggregationResponseDurationQuantileFilterIsCopied() {
        final GitLabPipelinesAggregationResponseDurationQuantileFilter fixture =
                ModelCatalogFixtures.pipelinesAggregationResponseDurationQuantileFilter();

        assertThat(GitLabPipelinesAggregationResponseDurationQuantileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelinesAggregationResponseOutcomeRateFilterIsCopied() {
        final GitLabPipelinesAggregationResponseOutcomeRateFilter fixture =
                ModelCatalogFixtures.pipelinesAggregationResponseOutcomeRateFilter();

        assertThat(GitLabPipelinesAggregationResponseOutcomeRateFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelinesAggregationResponseSourceRateFilterIsCopied() {
        final GitLabPipelinesAggregationResponseSourceRateFilter fixture =
                ModelCatalogFixtures.pipelinesAggregationResponseSourceRateFilter();

        assertThat(GitLabPipelinesAggregationResponseSourceRateFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelinesAggregationResponseTotalCountFilterIsCopied() {
        final GitLabPipelinesAggregationResponseTotalCountFilter fixture =
                ModelCatalogFixtures.pipelinesAggregationResponseTotalCountFilter();

        assertThat(GitLabPipelinesAggregationResponseTotalCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelinesAggregationScopeAggregatedFilterIsCopied() {
        final GitLabPipelinesAggregationScopeAggregatedFilter fixture =
                ModelCatalogFixtures.pipelinesAggregationScopeAggregatedFilter();

        assertThat(GitLabPipelinesAggregationScopeAggregatedFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPolicyStoreImpactFilterIsCopied() {
        final GitLabPolicyStoreImpactFilter fixture = ModelCatalogFixtures.policyStoreImpactFilter();

        assertThat(GitLabPolicyStoreImpactFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPolicyStorePoliciesFilterIsCopied() {
        final GitLabPolicyStorePoliciesFilter fixture = ModelCatalogFixtures.policyStorePoliciesFilter();

        assertThat(GitLabPolicyStorePoliciesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPolicyStorePolicyEvaluationsFilterIsCopied() {
        final GitLabPolicyStorePolicyEvaluationsFilter fixture =
                ModelCatalogFixtures.policyStorePolicyEvaluationsFilter();

        assertThat(GitLabPolicyStorePolicyEvaluationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPrincipalInputIsCopied() {
        final GitLabPrincipalInput fixture = ModelCatalogFixtures.principalInput();

        assertThat(GitLabPrincipalInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProcessUserBillablePromotionRequestInputIsCopied() {
        final GitLabProcessUserBillablePromotionRequestInput fixture =
                ModelCatalogFixtures.processUserBillablePromotionRequestInput();

        assertThat(GitLabProcessUserBillablePromotionRequestInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProgressFilterInputIsCopied() {
        final GitLabProgressFilterInput fixture = ModelCatalogFixtures.progressFilterInput();

        assertThat(GitLabProgressFilterInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAiAgentIdentitiesFilterIsCopied() {
        final GitLabProjectAiAgentIdentitiesFilter fixture = ModelCatalogFixtures.projectAiAgentIdentitiesFilter();

        assertThat(GitLabProjectAiAgentIdentitiesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAiCatalogItemConsumerForItemFilterIsCopied() {
        final GitLabProjectAiCatalogItemConsumerForItemFilter fixture =
                ModelCatalogFixtures.projectAiCatalogItemConsumerForItemFilter();

        assertThat(GitLabProjectAiCatalogItemConsumerForItemFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAiCatalogItemFilterIsCopied() {
        final GitLabProjectAiCatalogItemFilter fixture = ModelCatalogFixtures.projectAiCatalogItemFilter();

        assertThat(GitLabProjectAiCatalogItemFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAiCatalogItemsFilterIsCopied() {
        final GitLabProjectAiCatalogItemsFilter fixture = ModelCatalogFixtures.projectAiCatalogItemsFilter();

        assertThat(GitLabProjectAiCatalogItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAiFlowTriggersFilterIsCopied() {
        final GitLabProjectAiFlowTriggersFilter fixture = ModelCatalogFixtures.projectAiFlowTriggersFilter();

        assertThat(GitLabProjectAiFlowTriggersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAiGovernanceMetricsFilterIsCopied() {
        final GitLabProjectAiGovernanceMetricsFilter fixture = ModelCatalogFixtures.projectAiGovernanceMetricsFilter();

        assertThat(GitLabProjectAiGovernanceMetricsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAiGovernanceSessionsFilterIsCopied() {
        final GitLabProjectAiGovernanceSessionsFilter fixture =
                ModelCatalogFixtures.projectAiGovernanceSessionsFilter();

        assertThat(GitLabProjectAiGovernanceSessionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAiGovernanceToolCallsFilterIsCopied() {
        final GitLabProjectAiGovernanceToolCallsFilter fixture =
                ModelCatalogFixtures.projectAiGovernanceToolCallsFilter();

        assertThat(GitLabProjectAiGovernanceToolCallsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAiMemoriesFilterIsCopied() {
        final GitLabProjectAiMemoriesFilter fixture = ModelCatalogFixtures.projectAiMemoriesFilter();

        assertThat(GitLabProjectAiMemoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAiMetricsFilterIsCopied() {
        final GitLabProjectAiMetricsFilter fixture = ModelCatalogFixtures.projectAiMetricsFilter();

        assertThat(GitLabProjectAiMetricsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAiUserMetricsFilterIsCopied() {
        final GitLabProjectAiUserMetricsFilter fixture = ModelCatalogFixtures.projectAiUserMetricsFilter();

        assertThat(GitLabProjectAiUserMetricsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAlertManagementAlertFilterIsCopied() {
        final GitLabProjectAlertManagementAlertFilter fixture =
                ModelCatalogFixtures.projectAlertManagementAlertFilter();

        assertThat(GitLabProjectAlertManagementAlertFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAlertManagementAlertStatusCountsFilterIsCopied() {
        final GitLabProjectAlertManagementAlertStatusCountsFilter fixture =
                ModelCatalogFixtures.projectAlertManagementAlertStatusCountsFilter();

        assertThat(GitLabProjectAlertManagementAlertStatusCountsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAlertManagementAlertsFilterIsCopied() {
        final GitLabProjectAlertManagementAlertsFilter fixture =
                ModelCatalogFixtures.projectAlertManagementAlertsFilter();

        assertThat(GitLabProjectAlertManagementAlertsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAlertManagementHttpIntegrationsFilterIsCopied() {
        final GitLabProjectAlertManagementHttpIntegrationsFilter fixture =
                ModelCatalogFixtures.projectAlertManagementHttpIntegrationsFilter();

        assertThat(GitLabProjectAlertManagementHttpIntegrationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAlertManagementIntegrationsFilterIsCopied() {
        final GitLabProjectAlertManagementIntegrationsFilter fixture =
                ModelCatalogFixtures.projectAlertManagementIntegrationsFilter();

        assertThat(GitLabProjectAlertManagementIntegrationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectApprovalPoliciesFilterIsCopied() {
        final GitLabProjectApprovalPoliciesFilter fixture = ModelCatalogFixtures.projectApprovalPoliciesFilter();

        assertThat(GitLabProjectApprovalPoliciesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAscpComponentsFilterIsCopied() {
        final GitLabProjectAscpComponentsFilter fixture = ModelCatalogFixtures.projectAscpComponentsFilter();

        assertThat(GitLabProjectAscpComponentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAscpScansFilterIsCopied() {
        final GitLabProjectAscpScansFilter fixture = ModelCatalogFixtures.projectAscpScansFilter();

        assertThat(GitLabProjectAscpScansFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAutocompleteUsersFilterIsCopied() {
        final GitLabProjectAutocompleteUsersFilter fixture = ModelCatalogFixtures.projectAutocompleteUsersFilter();

        assertThat(GitLabProjectAutocompleteUsersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAvailableDeployKeysFilterIsCopied() {
        final GitLabProjectAvailableDeployKeysFilter fixture = ModelCatalogFixtures.projectAvailableDeployKeysFilter();

        assertThat(GitLabProjectAvailableDeployKeysFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectBlobsRemoveInputIsCopied() {
        final GitLabProjectBlobsRemoveInput fixture = ModelCatalogFixtures.projectBlobsRemoveInput();

        assertThat(GitLabProjectBlobsRemoveInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectBoardsFilterIsCopied() {
        final GitLabProjectBoardsFilter fixture = ModelCatalogFixtures.projectBoardsFilter();

        assertThat(GitLabProjectBoardsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectBranchRulesFilterIsCopied() {
        final GitLabProjectBranchRulesFilter fixture = ModelCatalogFixtures.projectBranchRulesFilter();

        assertThat(GitLabProjectBranchRulesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCiCdSettingsUpdateInputIsCopied() {
        final GitLabProjectCiCdSettingsUpdateInput fixture = ModelCatalogFixtures.projectCiCdSettingsUpdateInput();

        assertThat(GitLabProjectCiCdSettingsUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCiConfigVariablesFilterIsCopied() {
        final GitLabProjectCiConfigVariablesFilter fixture = ModelCatalogFixtures.projectCiConfigVariablesFilter();

        assertThat(GitLabProjectCiConfigVariablesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCiPipelineCreationInputsFilterIsCopied() {
        final GitLabProjectCiPipelineCreationInputsFilter fixture =
                ModelCatalogFixtures.projectCiPipelineCreationInputsFilter();

        assertThat(GitLabProjectCiPipelineCreationInputsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCiVariablesFilterIsCopied() {
        final GitLabProjectCiVariablesFilter fixture = ModelCatalogFixtures.projectCiVariablesFilter();

        assertThat(GitLabProjectCiVariablesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectClusterAgentFilterIsCopied() {
        final GitLabProjectClusterAgentFilter fixture = ModelCatalogFixtures.projectClusterAgentFilter();

        assertThat(GitLabProjectClusterAgentFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectClusterAgentsFilterIsCopied() {
        final GitLabProjectClusterAgentsFilter fixture = ModelCatalogFixtures.projectClusterAgentsFilter();

        assertThat(GitLabProjectClusterAgentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectComplianceControlStatusFilterIsCopied() {
        final GitLabProjectComplianceControlStatusFilter fixture =
                ModelCatalogFixtures.projectComplianceControlStatusFilter();

        assertThat(GitLabProjectComplianceControlStatusFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectComplianceControlStatusInputIsCopied() {
        final GitLabProjectComplianceControlStatusInput fixture =
                ModelCatalogFixtures.projectComplianceControlStatusInput();

        assertThat(GitLabProjectComplianceControlStatusInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectComplianceFrameworksFilterIsCopied() {
        final GitLabProjectComplianceFrameworksFilter fixture =
                ModelCatalogFixtures.projectComplianceFrameworksFilter();

        assertThat(GitLabProjectComplianceFrameworksFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectComplianceRequirementStatusesFilterIsCopied() {
        final GitLabProjectComplianceRequirementStatusesFilter fixture =
                ModelCatalogFixtures.projectComplianceRequirementStatusesFilter();

        assertThat(GitLabProjectComplianceRequirementStatusesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectComplianceStandardsAdherenceFilterIsCopied() {
        final GitLabProjectComplianceStandardsAdherenceFilter fixture =
                ModelCatalogFixtures.projectComplianceStandardsAdherenceFilter();

        assertThat(GitLabProjectComplianceStandardsAdherenceFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectComplianceViolationFilterInputIsCopied() {
        final GitLabProjectComplianceViolationFilterInput fixture =
                ModelCatalogFixtures.projectComplianceViolationFilterInput();

        assertThat(GitLabProjectComplianceViolationFilterInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectComplianceViolationNotesFilterIsCopied() {
        final GitLabProjectComplianceViolationNotesFilter fixture =
                ModelCatalogFixtures.projectComplianceViolationNotesFilter();

        assertThat(GitLabProjectComplianceViolationNotesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectComponentsFilterIsCopied() {
        final GitLabProjectComponentsFilter fixture = ModelCatalogFixtures.projectComponentsFilter();

        assertThat(GitLabProjectComponentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectContainerRepositoriesFilterIsCopied() {
        final GitLabProjectContainerRepositoriesFilter fixture =
                ModelCatalogFixtures.projectContainerRepositoriesFilter();

        assertThat(GitLabProjectContainerRepositoriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCustomAttributeSetInputIsCopied() {
        final GitLabProjectCustomAttributeSetInput fixture = ModelCatalogFixtures.projectCustomAttributeSetInput();

        assertThat(GitLabProjectCustomAttributeSetInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCustomizableDashboardVisualizationsFilterIsCopied() {
        final GitLabProjectCustomizableDashboardVisualizationsFilter fixture =
                ModelCatalogFixtures.projectCustomizableDashboardVisualizationsFilter();

        assertThat(GitLabProjectCustomizableDashboardVisualizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCustomizableDashboardsFilterIsCopied() {
        final GitLabProjectCustomizableDashboardsFilter fixture =
                ModelCatalogFixtures.projectCustomizableDashboardsFilter();

        assertThat(GitLabProjectCustomizableDashboardsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDastProfileFilterIsCopied() {
        final GitLabProjectDastProfileFilter fixture = ModelCatalogFixtures.projectDastProfileFilter();

        assertThat(GitLabProjectDastProfileFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDastProfilesFilterIsCopied() {
        final GitLabProjectDastProfilesFilter fixture = ModelCatalogFixtures.projectDastProfilesFilter();

        assertThat(GitLabProjectDastProfilesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDastSiteValidationsFilterIsCopied() {
        final GitLabProjectDastSiteValidationsFilter fixture = ModelCatalogFixtures.projectDastSiteValidationsFilter();

        assertThat(GitLabProjectDastSiteValidationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDataTransferFilterIsCopied() {
        final GitLabProjectDataTransferFilter fixture = ModelCatalogFixtures.projectDataTransferFilter();

        assertThat(GitLabProjectDataTransferFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDependenciesFilterIsCopied() {
        final GitLabProjectDependenciesFilter fixture = ModelCatalogFixtures.projectDependenciesFilter();

        assertThat(GitLabProjectDependenciesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDependencyFirewallActivitySummaryFilterIsCopied() {
        final GitLabProjectDependencyFirewallActivitySummaryFilter fixture =
                ModelCatalogFixtures.projectDependencyFirewallActivitySummaryFilter();

        assertThat(GitLabProjectDependencyFirewallActivitySummaryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDependencyFirewallRuleActivityFilterIsCopied() {
        final GitLabProjectDependencyFirewallRuleActivityFilter fixture =
                ModelCatalogFixtures.projectDependencyFirewallRuleActivityFilter();

        assertThat(GitLabProjectDependencyFirewallRuleActivityFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDependencyPathsFilterIsCopied() {
        final GitLabProjectDependencyPathsFilter fixture = ModelCatalogFixtures.projectDependencyPathsFilter();

        assertThat(GitLabProjectDependencyPathsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDependencyTrackedRefsFilterIsCopied() {
        final GitLabProjectDependencyTrackedRefsFilter fixture =
                ModelCatalogFixtures.projectDependencyTrackedRefsFilter();

        assertThat(GitLabProjectDependencyTrackedRefsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDuoWorkflowSessionArtifactsFilterIsCopied() {
        final GitLabProjectDuoWorkflowSessionArtifactsFilter fixture =
                ModelCatalogFixtures.projectDuoWorkflowSessionArtifactsFilter();

        assertThat(GitLabProjectDuoWorkflowSessionArtifactsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDuoWorkflowWorkflowsFilterIsCopied() {
        final GitLabProjectDuoWorkflowWorkflowsFilter fixture =
                ModelCatalogFixtures.projectDuoWorkflowWorkflowsFilter();

        assertThat(GitLabProjectDuoWorkflowWorkflowsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectEnvironmentFilterIsCopied() {
        final GitLabProjectEnvironmentFilter fixture = ModelCatalogFixtures.projectEnvironmentFilter();

        assertThat(GitLabProjectEnvironmentFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectEnvironmentsFilterIsCopied() {
        final GitLabProjectEnvironmentsFilter fixture = ModelCatalogFixtures.projectEnvironmentsFilter();

        assertThat(GitLabProjectEnvironmentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectForkDetailsFilterIsCopied() {
        final GitLabProjectForkDetailsFilter fixture = ModelCatalogFixtures.projectForkDetailsFilter();

        assertThat(GitLabProjectForkDetailsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectForkTargetsFilterIsCopied() {
        final GitLabProjectForkTargetsFilter fixture = ModelCatalogFixtures.projectForkTargetsFilter();

        assertThat(GitLabProjectForkTargetsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGitlabSubscriptionsPreviewBillableUserChangeFilterIsCopied() {
        final GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilter fixture =
                ModelCatalogFixtures.projectGitlabSubscriptionsPreviewBillableUserChangeFilter();

        assertThat(GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectHookWebhookEventFilterIsCopied() {
        final GitLabProjectHookWebhookEventFilter fixture = ModelCatalogFixtures.projectHookWebhookEventFilter();

        assertThat(GitLabProjectHookWebhookEventFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectHookWebhookEventsFilterIsCopied() {
        final GitLabProjectHookWebhookEventsFilter fixture = ModelCatalogFixtures.projectHookWebhookEventsFilter();

        assertThat(GitLabProjectHookWebhookEventsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIncidentManagementEscalationPoliciesFilterIsCopied() {
        final GitLabProjectIncidentManagementEscalationPoliciesFilter fixture =
                ModelCatalogFixtures.projectIncidentManagementEscalationPoliciesFilter();

        assertThat(GitLabProjectIncidentManagementEscalationPoliciesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIncidentManagementEscalationPolicyFilterIsCopied() {
        final GitLabProjectIncidentManagementEscalationPolicyFilter fixture =
                ModelCatalogFixtures.projectIncidentManagementEscalationPolicyFilter();

        assertThat(GitLabProjectIncidentManagementEscalationPolicyFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIncidentManagementOncallSchedulesFilterIsCopied() {
        final GitLabProjectIncidentManagementOncallSchedulesFilter fixture =
                ModelCatalogFixtures.projectIncidentManagementOncallSchedulesFilter();

        assertThat(GitLabProjectIncidentManagementOncallSchedulesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectInheritedCiVariablesFilterIsCopied() {
        final GitLabProjectInheritedCiVariablesFilter fixture =
                ModelCatalogFixtures.projectInheritedCiVariablesFilter();

        assertThat(GitLabProjectInheritedCiVariablesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssueFilterIsCopied() {
        final GitLabProjectIssueFilter fixture = ModelCatalogFixtures.projectIssueFilter();

        assertThat(GitLabProjectIssueFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssueStatusCountsFilterIsCopied() {
        final GitLabProjectIssueStatusCountsFilter fixture = ModelCatalogFixtures.projectIssueStatusCountsFilter();

        assertThat(GitLabProjectIssueStatusCountsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssuesFilterIsCopied() {
        final GitLabProjectIssuesFilter fixture = ModelCatalogFixtures.projectIssuesFilter();

        assertThat(GitLabProjectIssuesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIterationCadencesFilterIsCopied() {
        final GitLabProjectIterationCadencesFilter fixture = ModelCatalogFixtures.projectIterationCadencesFilter();

        assertThat(GitLabProjectIterationCadencesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIterationsFilterIsCopied() {
        final GitLabProjectIterationsFilter fixture = ModelCatalogFixtures.projectIterationsFilter();

        assertThat(GitLabProjectIterationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectJobAnalyticsFilterIsCopied() {
        final GitLabProjectJobAnalyticsFilter fixture = ModelCatalogFixtures.projectJobAnalyticsFilter();

        assertThat(GitLabProjectJobAnalyticsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectJobsFilterIsCopied() {
        final GitLabProjectJobsFilter fixture = ModelCatalogFixtures.projectJobsFilter();

        assertThat(GitLabProjectJobsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLabelsFilterIsCopied() {
        final GitLabProjectLabelsFilter fixture = ModelCatalogFixtures.projectLabelsFilter();

        assertThat(GitLabProjectLabelsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMemberBulkUpdateInputIsCopied() {
        final GitLabProjectMemberBulkUpdateInput fixture = ModelCatalogFixtures.projectMemberBulkUpdateInput();

        assertThat(GitLabProjectMemberBulkUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMemberRolesFilterIsCopied() {
        final GitLabProjectMemberRolesFilter fixture = ModelCatalogFixtures.projectMemberRolesFilter();

        assertThat(GitLabProjectMemberRolesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestsFilterIsCopied() {
        final GitLabProjectMergeRequestsFilter fixture = ModelCatalogFixtures.projectMergeRequestsFilter();

        assertThat(GitLabProjectMergeRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeTrainsFilterIsCopied() {
        final GitLabProjectMergeTrainsFilter fixture = ModelCatalogFixtures.projectMergeTrainsFilter();

        assertThat(GitLabProjectMergeTrainsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMilestonesFilterIsCopied() {
        final GitLabProjectMilestonesFilter fixture = ModelCatalogFixtures.projectMilestonesFilter();

        assertThat(GitLabProjectMilestonesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMlExperimentsFilterIsCopied() {
        final GitLabProjectMlExperimentsFilter fixture = ModelCatalogFixtures.projectMlExperimentsFilter();

        assertThat(GitLabProjectMlExperimentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMlModelsFilterIsCopied() {
        final GitLabProjectMlModelsFilter fixture = ModelCatalogFixtures.projectMlModelsFilter();

        assertThat(GitLabProjectMlModelsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilterIsCopied() {
        final GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilter fixture =
                ModelCatalogFixtures.projectNamespaceMarkdownPathsAutocompleteSourcesPathFilter();

        assertThat(GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNamespaceMarkdownPathsMarkdownPreviewPathFilterIsCopied() {
        final GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilter fixture =
                ModelCatalogFixtures.projectNamespaceMarkdownPathsMarkdownPreviewPathFilter();

        assertThat(GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNestedEnvironmentsFilterIsCopied() {
        final GitLabProjectNestedEnvironmentsFilter fixture = ModelCatalogFixtures.projectNestedEnvironmentsFilter();

        assertThat(GitLabProjectNestedEnvironmentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNewMergeRequestPipelinesFilterIsCopied() {
        final GitLabProjectNewMergeRequestPipelinesFilter fixture =
                ModelCatalogFixtures.projectNewMergeRequestPipelinesFilter();

        assertThat(GitLabProjectNewMergeRequestPipelinesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectObservabilityLogsLinksFilterIsCopied() {
        final GitLabProjectObservabilityLogsLinksFilter fixture =
                ModelCatalogFixtures.projectObservabilityLogsLinksFilter();

        assertThat(GitLabProjectObservabilityLogsLinksFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectObservabilityMetricsLinksFilterIsCopied() {
        final GitLabProjectObservabilityMetricsLinksFilter fixture =
                ModelCatalogFixtures.projectObservabilityMetricsLinksFilter();

        assertThat(GitLabProjectObservabilityMetricsLinksFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectObservabilityTracesLinksFilterIsCopied() {
        final GitLabProjectObservabilityTracesLinksFilter fixture =
                ModelCatalogFixtures.projectObservabilityTracesLinksFilter();

        assertThat(GitLabProjectObservabilityTracesLinksFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPackagesFilterIsCopied() {
        final GitLabProjectPackagesFilter fixture = ModelCatalogFixtures.projectPackagesFilter();

        assertThat(GitLabProjectPackagesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPagesDeploymentsFilterIsCopied() {
        final GitLabProjectPagesDeploymentsFilter fixture = ModelCatalogFixtures.projectPagesDeploymentsFilter();

        assertThat(GitLabProjectPagesDeploymentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPathLocksFilterIsCopied() {
        final GitLabProjectPathLocksFilter fixture = ModelCatalogFixtures.projectPathLocksFilter();

        assertThat(GitLabProjectPathLocksFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineAnalyticsFilterIsCopied() {
        final GitLabProjectPipelineAnalyticsFilter fixture = ModelCatalogFixtures.projectPipelineAnalyticsFilter();

        assertThat(GitLabProjectPipelineAnalyticsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineCountsFilterIsCopied() {
        final GitLabProjectPipelineCountsFilter fixture = ModelCatalogFixtures.projectPipelineCountsFilter();

        assertThat(GitLabProjectPipelineCountsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineExecutionPoliciesFilterIsCopied() {
        final GitLabProjectPipelineExecutionPoliciesFilter fixture =
                ModelCatalogFixtures.projectPipelineExecutionPoliciesFilter();

        assertThat(GitLabProjectPipelineExecutionPoliciesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineExecutionSchedulePoliciesFilterIsCopied() {
        final GitLabProjectPipelineExecutionSchedulePoliciesFilter fixture =
                ModelCatalogFixtures.projectPipelineExecutionSchedulePoliciesFilter();

        assertThat(GitLabProjectPipelineExecutionSchedulePoliciesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineFilterIsCopied() {
        final GitLabProjectPipelineFilter fixture = ModelCatalogFixtures.projectPipelineFilter();

        assertThat(GitLabProjectPipelineFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineSchedulesFilterIsCopied() {
        final GitLabProjectPipelineSchedulesFilter fixture = ModelCatalogFixtures.projectPipelineSchedulesFilter();

        assertThat(GitLabProjectPipelineSchedulesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelinesFilterIsCopied() {
        final GitLabProjectPipelinesFilter fixture = ModelCatalogFixtures.projectPipelinesFilter();

        assertThat(GitLabProjectPipelinesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectProjectMembersFilterIsCopied() {
        final GitLabProjectProjectMembersFilter fixture = ModelCatalogFixtures.projectProjectMembersFilter();

        assertThat(GitLabProjectProjectMembersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectReleasesFilterIsCopied() {
        final GitLabProjectReleasesFilter fixture = ModelCatalogFixtures.projectReleasesFilter();

        assertThat(GitLabProjectReleasesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRequirementComplianceStatusInputIsCopied() {
        final GitLabProjectRequirementComplianceStatusInput fixture =
                ModelCatalogFixtures.projectRequirementComplianceStatusInput();

        assertThat(GitLabProjectRequirementComplianceStatusInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRequirementFilterIsCopied() {
        final GitLabProjectRequirementFilter fixture = ModelCatalogFixtures.projectRequirementFilter();

        assertThat(GitLabProjectRequirementFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRequirementsFilterIsCopied() {
        final GitLabProjectRequirementsFilter fixture = ModelCatalogFixtures.projectRequirementsFilter();

        assertThat(GitLabProjectRequirementsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRunnersFilterIsCopied() {
        final GitLabProjectRunnersFilter fixture = ModelCatalogFixtures.projectRunnersFilter();

        assertThat(GitLabProjectRunnersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSavedReplyCreateInputIsCopied() {
        final GitLabProjectSavedReplyCreateInput fixture = ModelCatalogFixtures.projectSavedReplyCreateInput();

        assertThat(GitLabProjectSavedReplyCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSavedReplyDestroyInputIsCopied() {
        final GitLabProjectSavedReplyDestroyInput fixture = ModelCatalogFixtures.projectSavedReplyDestroyInput();

        assertThat(GitLabProjectSavedReplyDestroyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSavedReplyUpdateInputIsCopied() {
        final GitLabProjectSavedReplyUpdateInput fixture = ModelCatalogFixtures.projectSavedReplyUpdateInput();

        assertThat(GitLabProjectSavedReplyUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectScanExecutionPoliciesFilterIsCopied() {
        final GitLabProjectScanExecutionPoliciesFilter fixture =
                ModelCatalogFixtures.projectScanExecutionPoliciesFilter();

        assertThat(GitLabProjectScanExecutionPoliciesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectScanResultPoliciesFilterIsCopied() {
        final GitLabProjectScanResultPoliciesFilter fixture = ModelCatalogFixtures.projectScanResultPoliciesFilter();

        assertThat(GitLabProjectScanResultPoliciesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecretCreateFromLeakedTokenInputIsCopied() {
        final GitLabProjectSecretCreateFromLeakedTokenInput fixture =
                ModelCatalogFixtures.projectSecretCreateFromLeakedTokenInput();

        assertThat(GitLabProjectSecretCreateFromLeakedTokenInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecretCreateInputIsCopied() {
        final GitLabProjectSecretCreateInput fixture = ModelCatalogFixtures.projectSecretCreateInput();

        assertThat(GitLabProjectSecretCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecretDeleteInputIsCopied() {
        final GitLabProjectSecretDeleteInput fixture = ModelCatalogFixtures.projectSecretDeleteInput();

        assertThat(GitLabProjectSecretDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecretUpdateInputIsCopied() {
        final GitLabProjectSecretUpdateInput fixture = ModelCatalogFixtures.projectSecretUpdateInput();

        assertThat(GitLabProjectSecretUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecretsManagerDeprovisionInputIsCopied() {
        final GitLabProjectSecretsManagerDeprovisionInput fixture =
                ModelCatalogFixtures.projectSecretsManagerDeprovisionInput();

        assertThat(GitLabProjectSecretsManagerDeprovisionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecretsManagerInitializeInputIsCopied() {
        final GitLabProjectSecretsManagerInitializeInput fixture =
                ModelCatalogFixtures.projectSecretsManagerInitializeInput();

        assertThat(GitLabProjectSecretsManagerInitializeInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecretsPermissionDeleteInputIsCopied() {
        final GitLabProjectSecretsPermissionDeleteInput fixture =
                ModelCatalogFixtures.projectSecretsPermissionDeleteInput();

        assertThat(GitLabProjectSecretsPermissionDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecretsPermissionUpdateInputIsCopied() {
        final GitLabProjectSecretsPermissionUpdateInput fixture =
                ModelCatalogFixtures.projectSecretsPermissionUpdateInput();

        assertThat(GitLabProjectSecretsPermissionUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecurityExclusionCreateInputIsCopied() {
        final GitLabProjectSecurityExclusionCreateInput fixture =
                ModelCatalogFixtures.projectSecurityExclusionCreateInput();

        assertThat(GitLabProjectSecurityExclusionCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecurityExclusionDeleteInputIsCopied() {
        final GitLabProjectSecurityExclusionDeleteInput fixture =
                ModelCatalogFixtures.projectSecurityExclusionDeleteInput();

        assertThat(GitLabProjectSecurityExclusionDeleteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecurityExclusionFilterIsCopied() {
        final GitLabProjectSecurityExclusionFilter fixture = ModelCatalogFixtures.projectSecurityExclusionFilter();

        assertThat(GitLabProjectSecurityExclusionFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecurityExclusionUpdateInputIsCopied() {
        final GitLabProjectSecurityExclusionUpdateInput fixture =
                ModelCatalogFixtures.projectSecurityExclusionUpdateInput();

        assertThat(GitLabProjectSecurityExclusionUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecurityExclusionsFilterIsCopied() {
        final GitLabProjectSecurityExclusionsFilter fixture = ModelCatalogFixtures.projectSecurityExclusionsFilter();

        assertThat(GitLabProjectSecurityExclusionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecurityMetricsFilterIsCopied() {
        final GitLabProjectSecurityMetricsFilter fixture = ModelCatalogFixtures.projectSecurityMetricsFilter();

        assertThat(GitLabProjectSecurityMetricsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecurityPoliciesFilterIsCopied() {
        final GitLabProjectSecurityPoliciesFilter fixture = ModelCatalogFixtures.projectSecurityPoliciesFilter();

        assertThat(GitLabProjectSecurityPoliciesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecurityPolicyEligibleProjectsFilterIsCopied() {
        final GitLabProjectSecurityPolicyEligibleProjectsFilter fixture =
                ModelCatalogFixtures.projectSecurityPolicyEligibleProjectsFilter();

        assertThat(GitLabProjectSecurityPolicyEligibleProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecurityPolicyProjectLinkedGroupsFilterIsCopied() {
        final GitLabProjectSecurityPolicyProjectLinkedGroupsFilter fixture =
                ModelCatalogFixtures.projectSecurityPolicyProjectLinkedGroupsFilter();

        assertThat(GitLabProjectSecurityPolicyProjectLinkedGroupsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecurityPolicyProjectSuggestionsFilterIsCopied() {
        final GitLabProjectSecurityPolicyProjectSuggestionsFilter fixture =
                ModelCatalogFixtures.projectSecurityPolicyProjectSuggestionsFilter();

        assertThat(GitLabProjectSecurityPolicyProjectSuggestionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecurityTrackedRefsFilterIsCopied() {
        final GitLabProjectSecurityTrackedRefsFilter fixture = ModelCatalogFixtures.projectSecurityTrackedRefsFilter();

        assertThat(GitLabProjectSecurityTrackedRefsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecurityTrainingProvidersFilterIsCopied() {
        final GitLabProjectSecurityTrainingProvidersFilter fixture =
                ModelCatalogFixtures.projectSecurityTrainingProvidersFilter();

        assertThat(GitLabProjectSecurityTrainingProvidersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecurityTrainingUrlsFilterIsCopied() {
        final GitLabProjectSecurityTrainingUrlsFilter fixture =
                ModelCatalogFixtures.projectSecurityTrainingUrlsFilter();

        assertThat(GitLabProjectSecurityTrainingUrlsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectServicesFilterIsCopied() {
        final GitLabProjectServicesFilter fixture = ModelCatalogFixtures.projectServicesFilter();

        assertThat(GitLabProjectServicesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSetComplianceFrameworkInputIsCopied() {
        final GitLabProjectSetComplianceFrameworkInput fixture =
                ModelCatalogFixtures.projectSetComplianceFrameworkInput();

        assertThat(GitLabProjectSetComplianceFrameworkInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSetContinuousVulnerabilityScanningInputIsCopied() {
        final GitLabProjectSetContinuousVulnerabilityScanningInput fixture =
                ModelCatalogFixtures.projectSetContinuousVulnerabilityScanningInput();

        assertThat(GitLabProjectSetContinuousVulnerabilityScanningInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSetLockedInputIsCopied() {
        final GitLabProjectSetLockedInput fixture = ModelCatalogFixtures.projectSetLockedInput();

        assertThat(GitLabProjectSetLockedInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSettingsUpdateInputIsCopied() {
        final GitLabProjectSettingsUpdateInput fixture = ModelCatalogFixtures.projectSettingsUpdateInput();

        assertThat(GitLabProjectSettingsUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSnippetsFilterIsCopied() {
        final GitLabProjectSnippetsFilter fixture = ModelCatalogFixtures.projectSnippetsFilter();

        assertThat(GitLabProjectSnippetsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSourcedMergeRequestsFilterIsCopied() {
        final GitLabProjectSourcedMergeRequestsFilter fixture =
                ModelCatalogFixtures.projectSourcedMergeRequestsFilter();

        assertThat(GitLabProjectSourcedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSubscriptionCreateInputIsCopied() {
        final GitLabProjectSubscriptionCreateInput fixture = ModelCatalogFixtures.projectSubscriptionCreateInput();

        assertThat(GitLabProjectSubscriptionCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSubscriptionDeleteInputIsCopied() {
        final GitLabProjectSubscriptionDeleteInput fixture = ModelCatalogFixtures.projectSubscriptionDeleteInput();

        assertThat(GitLabProjectSubscriptionDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSyncForkInputIsCopied() {
        final GitLabProjectSyncForkInput fixture = ModelCatalogFixtures.projectSyncForkInput();

        assertThat(GitLabProjectSyncForkInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectTargetBranchRuleCreateInputIsCopied() {
        final GitLabProjectTargetBranchRuleCreateInput fixture =
                ModelCatalogFixtures.projectTargetBranchRuleCreateInput();

        assertThat(GitLabProjectTargetBranchRuleCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectTargetBranchRuleDestroyInputIsCopied() {
        final GitLabProjectTargetBranchRuleDestroyInput fixture =
                ModelCatalogFixtures.projectTargetBranchRuleDestroyInput();

        assertThat(GitLabProjectTargetBranchRuleDestroyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectTextReplaceInputIsCopied() {
        final GitLabProjectTextReplaceInput fixture = ModelCatalogFixtures.projectTextReplaceInput();

        assertThat(GitLabProjectTextReplaceInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectTimelogsFilterIsCopied() {
        final GitLabProjectTimelogsFilter fixture = ModelCatalogFixtures.projectTimelogsFilter();

        assertThat(GitLabProjectTimelogsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectTrackedContextInputIsCopied() {
        final GitLabProjectTrackedContextInput fixture = ModelCatalogFixtures.projectTrackedContextInput();

        assertThat(GitLabProjectTrackedContextInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectTransferInputIsCopied() {
        final GitLabProjectTransferInput fixture = ModelCatalogFixtures.projectTransferInput();

        assertThat(GitLabProjectTransferInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectUnprotectedBranchesFilterIsCopied() {
        final GitLabProjectUnprotectedBranchesFilter fixture = ModelCatalogFixtures.projectUnprotectedBranchesFilter();

        assertThat(GitLabProjectUnprotectedBranchesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectUpdateComplianceFrameworksInputIsCopied() {
        final GitLabProjectUpdateComplianceFrameworksInput fixture =
                ModelCatalogFixtures.projectUpdateComplianceFrameworksInput();

        assertThat(GitLabProjectUpdateComplianceFrameworksInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterIsCopied() {
        final GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilter fixture =
                ModelCatalogFixtures.projectValueStreamAnalyticsFlowMetricsCycleTimeFilter();

        assertThat(GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectValueStreamAnalyticsFlowMetricsIssueCountFilterIsCopied() {
        final GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilter fixture =
                ModelCatalogFixtures.projectValueStreamAnalyticsFlowMetricsIssueCountFilter();

        assertThat(GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterIsCopied() {
        final GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter fixture =
                ModelCatalogFixtures.projectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter();

        assertThat(GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterIsCopied() {
        final GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilter fixture =
                ModelCatalogFixtures.projectValueStreamAnalyticsFlowMetricsLeadTimeFilter();

        assertThat(GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilterIsCopied() {
        final GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilter fixture =
                ModelCatalogFixtures.projectValueStreamAnalyticsFlowMetricsTimeToMergeFilter();

        assertThat(GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectValueStreamsFilterIsCopied() {
        final GitLabProjectValueStreamsFilter fixture = ModelCatalogFixtures.projectValueStreamsFilter();

        assertThat(GitLabProjectValueStreamsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectVisibleForksFilterIsCopied() {
        final GitLabProjectVisibleForksFilter fixture = ModelCatalogFixtures.projectVisibleForksFilter();

        assertThat(GitLabProjectVisibleForksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectVulnerabilitiesFilterIsCopied() {
        final GitLabProjectVulnerabilitiesFilter fixture = ModelCatalogFixtures.projectVulnerabilitiesFilter();

        assertThat(GitLabProjectVulnerabilitiesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectVulnerabilityManagementPoliciesFilterIsCopied() {
        final GitLabProjectVulnerabilityManagementPoliciesFilter fixture =
                ModelCatalogFixtures.projectVulnerabilityManagementPoliciesFilter();

        assertThat(GitLabProjectVulnerabilityManagementPoliciesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectVulnerabilitySeveritiesCountFilterIsCopied() {
        final GitLabProjectVulnerabilitySeveritiesCountFilter fixture =
                ModelCatalogFixtures.projectVulnerabilitySeveritiesCountFilter();

        assertThat(GitLabProjectVulnerabilitySeveritiesCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectVulnerabilityWorkflowExecutionFilterIsCopied() {
        final GitLabProjectVulnerabilityWorkflowExecutionFilter fixture =
                ModelCatalogFixtures.projectVulnerabilityWorkflowExecutionFilter();

        assertThat(GitLabProjectVulnerabilityWorkflowExecutionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWikiPagesFilterIsCopied() {
        final GitLabProjectWikiPagesFilter fixture = ModelCatalogFixtures.projectWikiPagesFilter();

        assertThat(GitLabProjectWikiPagesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemStateCountsFilterIsCopied() {
        final GitLabProjectWorkItemStateCountsFilter fixture = ModelCatalogFixtures.projectWorkItemStateCountsFilter();

        assertThat(GitLabProjectWorkItemStateCountsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemTypesFilterIsCopied() {
        final GitLabProjectWorkItemTypesFilter fixture = ModelCatalogFixtures.projectWorkItemTypesFilter();

        assertThat(GitLabProjectWorkItemTypesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsFilterIsCopied() {
        final GitLabProjectWorkItemsFilter fixture = ModelCatalogFixtures.projectWorkItemsFilter();

        assertThat(GitLabProjectWorkItemsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPrometheusIntegrationCreateInputIsCopied() {
        final GitLabPrometheusIntegrationCreateInput fixture = ModelCatalogFixtures.prometheusIntegrationCreateInput();

        assertThat(GitLabPrometheusIntegrationCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPrometheusIntegrationResetTokenInputIsCopied() {
        final GitLabPrometheusIntegrationResetTokenInput fixture =
                ModelCatalogFixtures.prometheusIntegrationResetTokenInput();

        assertThat(GitLabPrometheusIntegrationResetTokenInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPrometheusIntegrationUpdateInputIsCopied() {
        final GitLabPrometheusIntegrationUpdateInput fixture = ModelCatalogFixtures.prometheusIntegrationUpdateInput();

        assertThat(GitLabPrometheusIntegrationUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPromoteToEpicInputIsCopied() {
        final GitLabPromoteToEpicInput fixture = ModelCatalogFixtures.promoteToEpicInput();

        assertThat(GitLabPromoteToEpicInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPushAccessLevelInputIsCopied() {
        final GitLabPushAccessLevelInput fixture = ModelCatalogFixtures.pushAccessLevelInput();

        assertThat(GitLabPushAccessLevelInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAddOnPurchasesFilterIsCopied() {
        final GitLabQueryAddOnPurchasesFilter fixture = ModelCatalogFixtures.queryAddOnPurchasesFilter();

        assertThat(GitLabQueryAddOnPurchasesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAdminDuoAvailabilityNamespacesFilterIsCopied() {
        final GitLabQueryAdminDuoAvailabilityNamespacesFilter fixture =
                ModelCatalogFixtures.queryAdminDuoAvailabilityNamespacesFilter();

        assertThat(GitLabQueryAdminDuoAvailabilityNamespacesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAdminGroupsFilterIsCopied() {
        final GitLabQueryAdminGroupsFilter fixture = ModelCatalogFixtures.queryAdminGroupsFilter();

        assertThat(GitLabQueryAdminGroupsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAdminMemberRoleFilterIsCopied() {
        final GitLabQueryAdminMemberRoleFilter fixture = ModelCatalogFixtures.queryAdminMemberRoleFilter();

        assertThat(GitLabQueryAdminMemberRoleFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAdminMemberRolesFilterIsCopied() {
        final GitLabQueryAdminMemberRolesFilter fixture = ModelCatalogFixtures.queryAdminMemberRolesFilter();

        assertThat(GitLabQueryAdminMemberRolesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAdminProjectsFilterIsCopied() {
        final GitLabQueryAdminProjectsFilter fixture = ModelCatalogFixtures.queryAdminProjectsFilter();

        assertThat(GitLabQueryAdminProjectsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAiCatalogConfiguredItemsFilterIsCopied() {
        final GitLabQueryAiCatalogConfiguredItemsFilter fixture =
                ModelCatalogFixtures.queryAiCatalogConfiguredItemsFilter();

        assertThat(GitLabQueryAiCatalogConfiguredItemsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAiCatalogCustomAndFoundationalItemsFilterIsCopied() {
        final GitLabQueryAiCatalogCustomAndFoundationalItemsFilter fixture =
                ModelCatalogFixtures.queryAiCatalogCustomAndFoundationalItemsFilter();

        assertThat(GitLabQueryAiCatalogCustomAndFoundationalItemsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAiCatalogItemFilterIsCopied() {
        final GitLabQueryAiCatalogItemFilter fixture = ModelCatalogFixtures.queryAiCatalogItemFilter();

        assertThat(GitLabQueryAiCatalogItemFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAiCatalogItemVersionsFilterIsCopied() {
        final GitLabQueryAiCatalogItemVersionsFilter fixture = ModelCatalogFixtures.queryAiCatalogItemVersionsFilter();

        assertThat(GitLabQueryAiCatalogItemVersionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAiCatalogItemsFilterIsCopied() {
        final GitLabQueryAiCatalogItemsFilter fixture = ModelCatalogFixtures.queryAiCatalogItemsFilter();

        assertThat(GitLabQueryAiCatalogItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAiChatAvailableModelsFilterIsCopied() {
        final GitLabQueryAiChatAvailableModelsFilter fixture = ModelCatalogFixtures.queryAiChatAvailableModelsFilter();

        assertThat(GitLabQueryAiChatAvailableModelsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAiChatContextPresetsFilterIsCopied() {
        final GitLabQueryAiChatContextPresetsFilter fixture = ModelCatalogFixtures.queryAiChatContextPresetsFilter();

        assertThat(GitLabQueryAiChatContextPresetsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAiChatIncludedProjectsFilterIsCopied() {
        final GitLabQueryAiChatIncludedProjectsFilter fixture =
                ModelCatalogFixtures.queryAiChatIncludedProjectsFilter();

        assertThat(GitLabQueryAiChatIncludedProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAiConversationThreadsFilterIsCopied() {
        final GitLabQueryAiConversationThreadsFilter fixture = ModelCatalogFixtures.queryAiConversationThreadsFilter();

        assertThat(GitLabQueryAiConversationThreadsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAiDomainSettingsFilterIsCopied() {
        final GitLabQueryAiDomainSettingsFilter fixture = ModelCatalogFixtures.queryAiDomainSettingsFilter();

        assertThat(GitLabQueryAiDomainSettingsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAiFeatureSettingsFilterIsCopied() {
        final GitLabQueryAiFeatureSettingsFilter fixture = ModelCatalogFixtures.queryAiFeatureSettingsFilter();

        assertThat(GitLabQueryAiFeatureSettingsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAiFlowsMetadataFilterIsCopied() {
        final GitLabQueryAiFlowsMetadataFilter fixture = ModelCatalogFixtures.queryAiFlowsMetadataFilter();

        assertThat(GitLabQueryAiFlowsMetadataFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAiFoundationalChatAgentsFilterIsCopied() {
        final GitLabQueryAiFoundationalChatAgentsFilter fixture =
                ModelCatalogFixtures.queryAiFoundationalChatAgentsFilter();

        assertThat(GitLabQueryAiFoundationalChatAgentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAiMessagesFilterIsCopied() {
        final GitLabQueryAiMessagesFilter fixture = ModelCatalogFixtures.queryAiMessagesFilter();

        assertThat(GitLabQueryAiMessagesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAiModelBoundaryFilterIsCopied() {
        final GitLabQueryAiModelBoundaryFilter fixture = ModelCatalogFixtures.queryAiModelBoundaryFilter();

        assertThat(GitLabQueryAiModelBoundaryFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAiSelfHostedModelsFilterIsCopied() {
        final GitLabQueryAiSelfHostedModelsFilter fixture = ModelCatalogFixtures.queryAiSelfHostedModelsFilter();

        assertThat(GitLabQueryAiSelfHostedModelsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryAiToolRulesFilterIsCopied() {
        final GitLabQueryAiToolRulesFilter fixture = ModelCatalogFixtures.queryAiToolRulesFilter();

        assertThat(GitLabQueryAiToolRulesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryArtifactCentralRoleAssignmentsFilterIsCopied() {
        final GitLabQueryArtifactCentralRoleAssignmentsFilter fixture =
                ModelCatalogFixtures.queryArtifactCentralRoleAssignmentsFilter();

        assertThat(GitLabQueryArtifactCentralRoleAssignmentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryArtifactCentralRoleGroupImportPreviewFilterIsCopied() {
        final GitLabQueryArtifactCentralRoleGroupImportPreviewFilter fixture =
                ModelCatalogFixtures.queryArtifactCentralRoleGroupImportPreviewFilter();

        assertThat(GitLabQueryArtifactCentralRoleGroupImportPreviewFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryArtifactRegistryRoleAssignmentsFilterIsCopied() {
        final GitLabQueryArtifactRegistryRoleAssignmentsFilter fixture =
                ModelCatalogFixtures.queryArtifactRegistryRoleAssignmentsFilter();

        assertThat(GitLabQueryArtifactRegistryRoleAssignmentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryBlobSearchFilterIsCopied() {
        final GitLabQueryBlobSearchFilter fixture = ModelCatalogFixtures.queryBlobSearchFilter();

        assertThat(GitLabQueryBlobSearchFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryBoardListFilterIsCopied() {
        final GitLabQueryBoardListFilter fixture = ModelCatalogFixtures.queryBoardListFilter();

        assertThat(GitLabQueryBoardListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryCiCatalogBundledResourcesFilterIsCopied() {
        final GitLabQueryCiCatalogBundledResourcesFilter fixture =
                ModelCatalogFixtures.queryCiCatalogBundledResourcesFilter();

        assertThat(GitLabQueryCiCatalogBundledResourcesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryCiCatalogResourceFilterIsCopied() {
        final GitLabQueryCiCatalogResourceFilter fixture = ModelCatalogFixtures.queryCiCatalogResourceFilter();

        assertThat(GitLabQueryCiCatalogResourceFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryCiCatalogResourcesFilterIsCopied() {
        final GitLabQueryCiCatalogResourcesFilter fixture = ModelCatalogFixtures.queryCiCatalogResourcesFilter();

        assertThat(GitLabQueryCiCatalogResourcesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryCiConfigFilterIsCopied() {
        final GitLabQueryCiConfigFilter fixture = ModelCatalogFixtures.queryCiConfigFilter();

        assertThat(GitLabQueryCiConfigFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryCiDedicatedHostedRunnerUsageFilterIsCopied() {
        final GitLabQueryCiDedicatedHostedRunnerUsageFilter fixture =
                ModelCatalogFixtures.queryCiDedicatedHostedRunnerUsageFilter();

        assertThat(GitLabQueryCiDedicatedHostedRunnerUsageFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryCiMinutesProjectMonthlyUsageFilterIsCopied() {
        final GitLabQueryCiMinutesProjectMonthlyUsageFilter fixture =
                ModelCatalogFixtures.queryCiMinutesProjectMonthlyUsageFilter();

        assertThat(GitLabQueryCiMinutesProjectMonthlyUsageFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryCiMinutesUsageFilterIsCopied() {
        final GitLabQueryCiMinutesUsageFilter fixture = ModelCatalogFixtures.queryCiMinutesUsageFilter();

        assertThat(GitLabQueryCiMinutesUsageFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryCiQueueingHistoryFilterIsCopied() {
        final GitLabQueryCiQueueingHistoryFilter fixture = ModelCatalogFixtures.queryCiQueueingHistoryFilter();

        assertThat(GitLabQueryCiQueueingHistoryFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryCiVariablesFilterIsCopied() {
        final GitLabQueryCiVariablesFilter fixture = ModelCatalogFixtures.queryCiVariablesFilter();

        assertThat(GitLabQueryCiVariablesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryComplianceFrameworkTemplatesFilterIsCopied() {
        final GitLabQueryComplianceFrameworkTemplatesFilter fixture =
                ModelCatalogFixtures.queryComplianceFrameworkTemplatesFilter();

        assertThat(GitLabQueryComplianceFrameworkTemplatesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryCustomDashboardsFilterIsCopied() {
        final GitLabQueryCustomDashboardsFilter fixture = ModelCatalogFixtures.queryCustomDashboardsFilter();

        assertThat(GitLabQueryCustomDashboardsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryDevopsAdoptionEnabledNamespacesFilterIsCopied() {
        final GitLabQueryDevopsAdoptionEnabledNamespacesFilter fixture =
                ModelCatalogFixtures.queryDevopsAdoptionEnabledNamespacesFilter();

        assertThat(GitLabQueryDevopsAdoptionEnabledNamespacesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryDuoChatUnavailableReasonFilterIsCopied() {
        final GitLabQueryDuoChatUnavailableReasonFilter fixture =
                ModelCatalogFixtures.queryDuoChatUnavailableReasonFilter();

        assertThat(GitLabQueryDuoChatUnavailableReasonFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryDuoWorkflowWorkflowsFilterIsCopied() {
        final GitLabQueryDuoWorkflowWorkflowsFilter fixture = ModelCatalogFixtures.queryDuoWorkflowWorkflowsFilter();

        assertThat(GitLabQueryDuoWorkflowWorkflowsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryEpicBoardListFilterIsCopied() {
        final GitLabQueryEpicBoardListFilter fixture = ModelCatalogFixtures.queryEpicBoardListFilter();

        assertThat(GitLabQueryEpicBoardListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryFrecentGroupsFilterIsCopied() {
        final GitLabQueryFrecentGroupsFilter fixture = ModelCatalogFixtures.queryFrecentGroupsFilter();

        assertThat(GitLabQueryFrecentGroupsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryGeoNodeFilterIsCopied() {
        final GitLabQueryGeoNodeFilter fixture = ModelCatalogFixtures.queryGeoNodeFilter();

        assertThat(GitLabQueryGeoNodeFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryGitlabCreditsAvailableFilterIsCopied() {
        final GitLabQueryGitlabCreditsAvailableFilter fixture =
                ModelCatalogFixtures.queryGitlabCreditsAvailableFilter();

        assertThat(GitLabQueryGitlabCreditsAvailableFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryGitlabCreditsUnavailableReasonFilterIsCopied() {
        final GitLabQueryGitlabCreditsUnavailableReasonFilter fixture =
                ModelCatalogFixtures.queryGitlabCreditsUnavailableReasonFilter();

        assertThat(GitLabQueryGitlabCreditsUnavailableReasonFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryGroupsFilterIsCopied() {
        final GitLabQueryGroupsFilter fixture = ModelCatalogFixtures.queryGroupsFilter();

        assertThat(GitLabQueryGroupsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryIssuesFilterIsCopied() {
        final GitLabQueryIssuesFilter fixture = ModelCatalogFixtures.queryIssuesFilter();

        assertThat(GitLabQueryIssuesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryJobsFilterIsCopied() {
        final GitLabQueryJobsFilter fixture = ModelCatalogFixtures.queryJobsFilter();

        assertThat(GitLabQueryJobsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryMemberRoleFilterIsCopied() {
        final GitLabQueryMemberRoleFilter fixture = ModelCatalogFixtures.queryMemberRoleFilter();

        assertThat(GitLabQueryMemberRoleFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryMemberRolesFilterIsCopied() {
        final GitLabQueryMemberRolesFilter fixture = ModelCatalogFixtures.queryMemberRolesFilter();

        assertThat(GitLabQueryMemberRolesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryMergeRequestsFilterIsCopied() {
        final GitLabQueryMergeRequestsFilter fixture = ModelCatalogFixtures.queryMergeRequestsFilter();

        assertThat(GitLabQueryMergeRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryNamespaceSecurityProjectsFilterIsCopied() {
        final GitLabQueryNamespaceSecurityProjectsFilter fixture =
                ModelCatalogFixtures.queryNamespaceSecurityProjectsFilter();

        assertThat(GitLabQueryNamespaceSecurityProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryOrganizationFilterIsCopied() {
        final GitLabQueryOrganizationFilter fixture = ModelCatalogFixtures.queryOrganizationFilter();

        assertThat(GitLabQueryOrganizationFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryOrganizationsFilterIsCopied() {
        final GitLabQueryOrganizationsFilter fixture = ModelCatalogFixtures.queryOrganizationsFilter();

        assertThat(GitLabQueryOrganizationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryPackageMetadataAdvisoriesFilterIsCopied() {
        final GitLabQueryPackageMetadataAdvisoriesFilter fixture =
                ModelCatalogFixtures.queryPackageMetadataAdvisoriesFilter();

        assertThat(GitLabQueryPackageMetadataAdvisoriesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryPackageMetadataAdvisoryFilterIsCopied() {
        final GitLabQueryPackageMetadataAdvisoryFilter fixture =
                ModelCatalogFixtures.queryPackageMetadataAdvisoryFilter();

        assertThat(GitLabQueryPackageMetadataAdvisoryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryProjectsFilterIsCopied() {
        final GitLabQueryProjectsFilter fixture = ModelCatalogFixtures.queryProjectsFilter();

        assertThat(GitLabQueryProjectsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryRunnerSetupFilterIsCopied() {
        final GitLabQueryRunnerSetupFilter fixture = ModelCatalogFixtures.queryRunnerSetupFilter();

        assertThat(GitLabQueryRunnerSetupFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryRunnerUsageByProjectFilterIsCopied() {
        final GitLabQueryRunnerUsageByProjectFilter fixture = ModelCatalogFixtures.queryRunnerUsageByProjectFilter();

        assertThat(GitLabQueryRunnerUsageByProjectFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryRunnerUsageFilterIsCopied() {
        final GitLabQueryRunnerUsageFilter fixture = ModelCatalogFixtures.queryRunnerUsageFilter();

        assertThat(GitLabQueryRunnerUsageFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryRunnersFilterIsCopied() {
        final GitLabQueryRunnersFilter fixture = ModelCatalogFixtures.queryRunnersFilter();

        assertThat(GitLabQueryRunnersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQuerySelfManagedAddOnEligibleUsersFilterIsCopied() {
        final GitLabQuerySelfManagedAddOnEligibleUsersFilter fixture =
                ModelCatalogFixtures.querySelfManagedAddOnEligibleUsersFilter();

        assertThat(GitLabQuerySelfManagedAddOnEligibleUsersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQuerySnippetsFilterIsCopied() {
        final GitLabQuerySnippetsFilter fixture = ModelCatalogFixtures.querySnippetsFilter();

        assertThat(GitLabQuerySnippetsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryStandardRoleFilterIsCopied() {
        final GitLabQueryStandardRoleFilter fixture = ModelCatalogFixtures.queryStandardRoleFilter();

        assertThat(GitLabQueryStandardRoleFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryStandardRolesFilterIsCopied() {
        final GitLabQueryStandardRolesFilter fixture = ModelCatalogFixtures.queryStandardRolesFilter();

        assertThat(GitLabQueryStandardRolesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQuerySubscriptionUsageFilterIsCopied() {
        final GitLabQuerySubscriptionUsageFilter fixture = ModelCatalogFixtures.querySubscriptionUsageFilter();

        assertThat(GitLabQuerySubscriptionUsageFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryTimelogsFilterIsCopied() {
        final GitLabQueryTimelogsFilter fixture = ModelCatalogFixtures.queryTimelogsFilter();

        assertThat(GitLabQueryTimelogsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryTopicsFilterIsCopied() {
        final GitLabQueryTopicsFilter fixture = ModelCatalogFixtures.queryTopicsFilter();

        assertThat(GitLabQueryTopicsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryTrialUsageFilterIsCopied() {
        final GitLabQueryTrialUsageFilter fixture = ModelCatalogFixtures.queryTrialUsageFilter();

        assertThat(GitLabQueryTrialUsageFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryUsageTrendsMeasurementsFilterIsCopied() {
        final GitLabQueryUsageTrendsMeasurementsFilter fixture =
                ModelCatalogFixtures.queryUsageTrendsMeasurementsFilter();

        assertThat(GitLabQueryUsageTrendsMeasurementsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryUserFilterIsCopied() {
        final GitLabQueryUserFilter fixture = ModelCatalogFixtures.queryUserFilter();

        assertThat(GitLabQueryUserFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryUsersFilterIsCopied() {
        final GitLabQueryUsersFilter fixture = ModelCatalogFixtures.queryUsersFilter();

        assertThat(GitLabQueryUsersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryVulnerabilitiesFilterIsCopied() {
        final GitLabQueryVulnerabilitiesFilter fixture = ModelCatalogFixtures.queryVulnerabilitiesFilter();

        assertThat(GitLabQueryVulnerabilitiesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryWikiPageFilterIsCopied() {
        final GitLabQueryWikiPageFilter fixture = ModelCatalogFixtures.queryWikiPageFilter();

        assertThat(GitLabQueryWikiPageFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryWorkItemAllowedStatusesFilterIsCopied() {
        final GitLabQueryWorkItemAllowedStatusesFilter fixture =
                ModelCatalogFixtures.queryWorkItemAllowedStatusesFilter();

        assertThat(GitLabQueryWorkItemAllowedStatusesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryWorkItemsByReferenceFilterIsCopied() {
        final GitLabQueryWorkItemsByReferenceFilter fixture = ModelCatalogFixtures.queryWorkItemsByReferenceFilter();

        assertThat(GitLabQueryWorkItemsByReferenceFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenQueryWorkspacesFilterIsCopied() {
        final GitLabQueryWorkspacesFilter fixture = ModelCatalogFixtures.queryWorkspacesFilter();

        assertThat(GitLabQueryWorkspacesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRefreshFindingTokenStatusInputIsCopied() {
        final GitLabRefreshFindingTokenStatusInput fixture = ModelCatalogFixtures.refreshFindingTokenStatusInput();

        assertThat(GitLabRefreshFindingTokenStatusInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRefreshSecurityFindingTokenStatusInputIsCopied() {
        final GitLabRefreshSecurityFindingTokenStatusInput fixture =
                ModelCatalogFixtures.refreshSecurityFindingTokenStatusInput();

        assertThat(GitLabRefreshSecurityFindingTokenStatusInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRefreshStandardsAdherenceChecksInputIsCopied() {
        final GitLabRefreshStandardsAdherenceChecksInput fixture =
                ModelCatalogFixtures.refreshStandardsAdherenceChecksInput();

        assertThat(GitLabRefreshStandardsAdherenceChecksInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRefreshVulnerabilityFindingTokenStatusInputIsCopied() {
        final GitLabRefreshVulnerabilityFindingTokenStatusInput fixture =
                ModelCatalogFixtures.refreshVulnerabilityFindingTokenStatusInput();

        assertThat(GitLabRefreshVulnerabilityFindingTokenStatusInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseAssetLinkCreateInputIsCopied() {
        final GitLabReleaseAssetLinkCreateInput fixture = ModelCatalogFixtures.releaseAssetLinkCreateInput();

        assertThat(GitLabReleaseAssetLinkCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseAssetLinkDeleteInputIsCopied() {
        final GitLabReleaseAssetLinkDeleteInput fixture = ModelCatalogFixtures.releaseAssetLinkDeleteInput();

        assertThat(GitLabReleaseAssetLinkDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseAssetLinkInputIsCopied() {
        final GitLabReleaseAssetLinkInput fixture = ModelCatalogFixtures.releaseAssetLinkInput();

        assertThat(GitLabReleaseAssetLinkInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseAssetLinkUpdateInputIsCopied() {
        final GitLabReleaseAssetLinkUpdateInput fixture = ModelCatalogFixtures.releaseAssetLinkUpdateInput();

        assertThat(GitLabReleaseAssetLinkUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseAssetsInputIsCopied() {
        final GitLabReleaseAssetsInput fixture = ModelCatalogFixtures.releaseAssetsInput();

        assertThat(GitLabReleaseAssetsInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseCreateInputIsCopied() {
        final GitLabReleaseCreateInput fixture = ModelCatalogFixtures.releaseCreateInput();

        assertThat(GitLabReleaseCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseDeleteInputIsCopied() {
        final GitLabReleaseDeleteInput fixture = ModelCatalogFixtures.releaseDeleteInput();

        assertThat(GitLabReleaseDeleteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseUpdateInputIsCopied() {
        final GitLabReleaseUpdateInput fixture = ModelCatalogFixtures.releaseUpdateInput();

        assertThat(GitLabReleaseUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveProjectFromSecurityDashboardInputIsCopied() {
        final GitLabRemoveProjectFromSecurityDashboardInput fixture =
                ModelCatalogFixtures.removeProjectFromSecurityDashboardInput();

        assertThat(GitLabRemoveProjectFromSecurityDashboardInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositionImageDiffNoteInputIsCopied() {
        final GitLabRepositionImageDiffNoteInput fixture = ModelCatalogFixtures.repositionImageDiffNoteInput();

        assertThat(GitLabRepositionImageDiffNoteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryBlobBlameFilterIsCopied() {
        final GitLabRepositoryBlobBlameFilter fixture = ModelCatalogFixtures.repositoryBlobBlameFilter();

        assertThat(GitLabRepositoryBlobBlameFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryBlobsFilterIsCopied() {
        final GitLabRepositoryBlobsFilter fixture = ModelCatalogFixtures.repositoryBlobsFilter();

        assertThat(GitLabRepositoryBlobsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryCodeOwnersPathFilterIsCopied() {
        final GitLabRepositoryCodeOwnersPathFilter fixture = ModelCatalogFixtures.repositoryCodeOwnersPathFilter();

        assertThat(GitLabRepositoryCodeOwnersPathFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryCommitsFilterIsCopied() {
        final GitLabRepositoryCommitsFilter fixture = ModelCatalogFixtures.repositoryCommitsFilter();

        assertThat(GitLabRepositoryCommitsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryLastCommitFilterIsCopied() {
        final GitLabRepositoryLastCommitFilter fixture = ModelCatalogFixtures.repositoryLastCommitFilter();

        assertThat(GitLabRepositoryLastCommitFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryPaginatedTreeFilterIsCopied() {
        final GitLabRepositoryPaginatedTreeFilter fixture = ModelCatalogFixtures.repositoryPaginatedTreeFilter();

        assertThat(GitLabRepositoryPaginatedTreeFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryTagsFilterIsCopied() {
        final GitLabRepositoryTagsFilter fixture = ModelCatalogFixtures.repositoryTagsFilter();

        assertThat(GitLabRepositoryTagsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryTreeFilterIsCopied() {
        final GitLabRepositoryTreeFilter fixture = ModelCatalogFixtures.repositoryTreeFilter();

        assertThat(GitLabRepositoryTreeFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryValidateCodeownerFileFilterIsCopied() {
        final GitLabRepositoryValidateCodeownerFileFilter fixture =
                ModelCatalogFixtures.repositoryValidateCodeownerFileFilter();

        assertThat(GitLabRepositoryValidateCodeownerFileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRequirementLegacyFilterInputIsCopied() {
        final GitLabRequirementLegacyFilterInput fixture = ModelCatalogFixtures.requirementLegacyFilterInput();

        assertThat(GitLabRequirementLegacyFilterInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRequirementTestReportsFilterIsCopied() {
        final GitLabRequirementTestReportsFilter fixture = ModelCatalogFixtures.requirementTestReportsFilter();

        assertThat(GitLabRequirementTestReportsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRestorePagesDeploymentInputIsCopied() {
        final GitLabRestorePagesDeploymentInput fixture = ModelCatalogFixtures.restorePagesDeploymentInput();

        assertThat(GitLabRestorePagesDeploymentInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenResyncSecurityPoliciesInputIsCopied() {
        final GitLabResyncSecurityPoliciesInput fixture = ModelCatalogFixtures.resyncSecurityPoliciesInput();

        assertThat(GitLabResyncSecurityPoliciesInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerAssignToProjectInputIsCopied() {
        final GitLabRunnerAssignToProjectInput fixture = ModelCatalogFixtures.runnerAssignToProjectInput();

        assertThat(GitLabRunnerAssignToProjectInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerBulkPauseInputIsCopied() {
        final GitLabRunnerBulkPauseInput fixture = ModelCatalogFixtures.runnerBulkPauseInput();

        assertThat(GitLabRunnerBulkPauseInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerCacheClearInputIsCopied() {
        final GitLabRunnerCacheClearInput fixture = ModelCatalogFixtures.runnerCacheClearInput();

        assertThat(GitLabRunnerCacheClearInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerCreateInputIsCopied() {
        final GitLabRunnerCreateInput fixture = ModelCatalogFixtures.runnerCreateInput();

        assertThat(GitLabRunnerCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerDeleteInputIsCopied() {
        final GitLabRunnerDeleteInput fixture = ModelCatalogFixtures.runnerDeleteInput();

        assertThat(GitLabRunnerDeleteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerUnassignFromProjectInputIsCopied() {
        final GitLabRunnerUnassignFromProjectInput fixture = ModelCatalogFixtures.runnerUnassignFromProjectInput();

        assertThat(GitLabRunnerUnassignFromProjectInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerUpdateInputIsCopied() {
        final GitLabRunnerUpdateInput fixture = ModelCatalogFixtures.runnerUpdateInput();

        assertThat(GitLabRunnerUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnersExportUsageInputIsCopied() {
        final GitLabRunnersExportUsageInput fixture = ModelCatalogFixtures.runnersExportUsageInput();

        assertThat(GitLabRunnersExportUsageInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnersRegistrationTokenResetInputIsCopied() {
        final GitLabRunnersRegistrationTokenResetInput fixture =
                ModelCatalogFixtures.runnersRegistrationTokenResetInput();

        assertThat(GitLabRunnersRegistrationTokenResetInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSafeDisablePipelineVariablesInputIsCopied() {
        final GitLabSafeDisablePipelineVariablesInput fixture =
                ModelCatalogFixtures.safeDisablePipelineVariablesInput();

        assertThat(GitLabSafeDisablePipelineVariablesInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSastCiConfigurationAnalyzersEntityInputIsCopied() {
        final GitLabSastCiConfigurationAnalyzersEntityInput fixture =
                ModelCatalogFixtures.sastCiConfigurationAnalyzersEntityInput();

        assertThat(GitLabSastCiConfigurationAnalyzersEntityInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSastCiConfigurationEntityInputIsCopied() {
        final GitLabSastCiConfigurationEntityInput fixture = ModelCatalogFixtures.sastCiConfigurationEntityInput();

        assertThat(GitLabSastCiConfigurationEntityInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSastCiConfigurationInputIsCopied() {
        final GitLabSastCiConfigurationInput fixture = ModelCatalogFixtures.sastCiConfigurationInput();

        assertThat(GitLabSastCiConfigurationInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSavedReplyCreateInputIsCopied() {
        final GitLabSavedReplyCreateInput fixture = ModelCatalogFixtures.savedReplyCreateInput();

        assertThat(GitLabSavedReplyCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSavedReplyDestroyInputIsCopied() {
        final GitLabSavedReplyDestroyInput fixture = ModelCatalogFixtures.savedReplyDestroyInput();

        assertThat(GitLabSavedReplyDestroyInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSavedReplyUpdateInputIsCopied() {
        final GitLabSavedReplyUpdateInput fixture = ModelCatalogFixtures.savedReplyUpdateInput();

        assertThat(GitLabSavedReplyUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScanExecutionPolicyCommitInputIsCopied() {
        final GitLabScanExecutionPolicyCommitInput fixture = ModelCatalogFixtures.scanExecutionPolicyCommitInput();

        assertThat(GitLabScanExecutionPolicyCommitInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretsManagerEnableAddOnInputIsCopied() {
        final GitLabSecretsManagerEnableAddOnInput fixture = ModelCatalogFixtures.secretsManagerEnableAddOnInput();

        assertThat(GitLabSecretsManagerEnableAddOnInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretsManagerInstanceEnableAddOnInputIsCopied() {
        final GitLabSecretsManagerInstanceEnableAddOnInput fixture =
                ModelCatalogFixtures.secretsManagerInstanceEnableAddOnInput();

        assertThat(GitLabSecretsManagerInstanceEnableAddOnInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretsManagerInstanceRefreshEntitlementInputIsCopied() {
        final GitLabSecretsManagerInstanceRefreshEntitlementInput fixture =
                ModelCatalogFixtures.secretsManagerInstanceRefreshEntitlementInput();

        assertThat(GitLabSecretsManagerInstanceRefreshEntitlementInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretsManagerInstanceStartTrialInputIsCopied() {
        final GitLabSecretsManagerInstanceStartTrialInput fixture =
                ModelCatalogFixtures.secretsManagerInstanceStartTrialInput();

        assertThat(GitLabSecretsManagerInstanceStartTrialInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretsManagerRefreshEntitlementInputIsCopied() {
        final GitLabSecretsManagerRefreshEntitlementInput fixture =
                ModelCatalogFixtures.secretsManagerRefreshEntitlementInput();

        assertThat(GitLabSecretsManagerRefreshEntitlementInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretsManagerStartTrialInputIsCopied() {
        final GitLabSecretsManagerStartTrialInput fixture = ModelCatalogFixtures.secretsManagerStartTrialInput();

        assertThat(GitLabSecretsManagerStartTrialInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityAiFlowFeedbackCreateInputIsCopied() {
        final GitLabSecurityAiFlowFeedbackCreateInput fixture =
                ModelCatalogFixtures.securityAiFlowFeedbackCreateInput();

        assertThat(GitLabSecurityAiFlowFeedbackCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityAttributeCreateInputIsCopied() {
        final GitLabSecurityAttributeCreateInput fixture = ModelCatalogFixtures.securityAttributeCreateInput();

        assertThat(GitLabSecurityAttributeCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityAttributeDestroyInputIsCopied() {
        final GitLabSecurityAttributeDestroyInput fixture = ModelCatalogFixtures.securityAttributeDestroyInput();

        assertThat(GitLabSecurityAttributeDestroyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityAttributeInputIsCopied() {
        final GitLabSecurityAttributeInput fixture = ModelCatalogFixtures.securityAttributeInput();

        assertThat(GitLabSecurityAttributeInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityAttributeProjectUpdateInputIsCopied() {
        final GitLabSecurityAttributeProjectUpdateInput fixture =
                ModelCatalogFixtures.securityAttributeProjectUpdateInput();

        assertThat(GitLabSecurityAttributeProjectUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityAttributeUpdateInputIsCopied() {
        final GitLabSecurityAttributeUpdateInput fixture = ModelCatalogFixtures.securityAttributeUpdateInput();

        assertThat(GitLabSecurityAttributeUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityCategoryCreateInputIsCopied() {
        final GitLabSecurityCategoryCreateInput fixture = ModelCatalogFixtures.securityCategoryCreateInput();

        assertThat(GitLabSecurityCategoryCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityCategoryDestroyInputIsCopied() {
        final GitLabSecurityCategoryDestroyInput fixture = ModelCatalogFixtures.securityCategoryDestroyInput();

        assertThat(GitLabSecurityCategoryDestroyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityCategoryUpdateInputIsCopied() {
        final GitLabSecurityCategoryUpdateInput fixture = ModelCatalogFixtures.securityCategoryUpdateInput();

        assertThat(GitLabSecurityCategoryUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityFindingConfirmInputIsCopied() {
        final GitLabSecurityFindingConfirmInput fixture = ModelCatalogFixtures.securityFindingConfirmInput();

        assertThat(GitLabSecurityFindingConfirmInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityFindingCreateIssueInputIsCopied() {
        final GitLabSecurityFindingCreateIssueInput fixture = ModelCatalogFixtures.securityFindingCreateIssueInput();

        assertThat(GitLabSecurityFindingCreateIssueInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityFindingCreateMergeRequestInputIsCopied() {
        final GitLabSecurityFindingCreateMergeRequestInput fixture =
                ModelCatalogFixtures.securityFindingCreateMergeRequestInput();

        assertThat(GitLabSecurityFindingCreateMergeRequestInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityFindingCreateVulnerabilityInputIsCopied() {
        final GitLabSecurityFindingCreateVulnerabilityInput fixture =
                ModelCatalogFixtures.securityFindingCreateVulnerabilityInput();

        assertThat(GitLabSecurityFindingCreateVulnerabilityInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityFindingDismissInputIsCopied() {
        final GitLabSecurityFindingDismissInput fixture = ModelCatalogFixtures.securityFindingDismissInput();

        assertThat(GitLabSecurityFindingDismissInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityFindingExternalIssueLinkCreateInputIsCopied() {
        final GitLabSecurityFindingExternalIssueLinkCreateInput fixture =
                ModelCatalogFixtures.securityFindingExternalIssueLinkCreateInput();

        assertThat(GitLabSecurityFindingExternalIssueLinkCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityFindingJiraIssueFormUrlCreateInputIsCopied() {
        final GitLabSecurityFindingJiraIssueFormUrlCreateInput fixture =
                ModelCatalogFixtures.securityFindingJiraIssueFormUrlCreateInput();

        assertThat(GitLabSecurityFindingJiraIssueFormUrlCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityFindingResolveInputIsCopied() {
        final GitLabSecurityFindingResolveInput fixture = ModelCatalogFixtures.securityFindingResolveInput();

        assertThat(GitLabSecurityFindingResolveInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityFindingRevertToDetectedInputIsCopied() {
        final GitLabSecurityFindingRevertToDetectedInput fixture =
                ModelCatalogFixtures.securityFindingRevertToDetectedInput();

        assertThat(GitLabSecurityFindingRevertToDetectedInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityFindingSeverityOverrideInputIsCopied() {
        final GitLabSecurityFindingSeverityOverrideInput fixture =
                ModelCatalogFixtures.securityFindingSeverityOverrideInput();

        assertThat(GitLabSecurityFindingSeverityOverrideInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityMetricsMttrOverTimeFilterIsCopied() {
        final GitLabSecurityMetricsMttrOverTimeFilter fixture =
                ModelCatalogFixtures.securityMetricsMttrOverTimeFilter();

        assertThat(GitLabSecurityMetricsMttrOverTimeFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityMetricsRiskScoreFilterIsCopied() {
        final GitLabSecurityMetricsRiskScoreFilter fixture = ModelCatalogFixtures.securityMetricsRiskScoreFilter();

        assertThat(GitLabSecurityMetricsRiskScoreFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityMetricsVulnerabilitiesByAgeFilterIsCopied() {
        final GitLabSecurityMetricsVulnerabilitiesByAgeFilter fixture =
                ModelCatalogFixtures.securityMetricsVulnerabilitiesByAgeFilter();

        assertThat(GitLabSecurityMetricsVulnerabilitiesByAgeFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityMetricsVulnerabilitiesByIdentifierFilterIsCopied() {
        final GitLabSecurityMetricsVulnerabilitiesByIdentifierFilter fixture =
                ModelCatalogFixtures.securityMetricsVulnerabilitiesByIdentifierFilter();

        assertThat(GitLabSecurityMetricsVulnerabilitiesByIdentifierFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityMetricsVulnerabilitiesOverTimeFilterIsCopied() {
        final GitLabSecurityMetricsVulnerabilitiesOverTimeFilter fixture =
                ModelCatalogFixtures.securityMetricsVulnerabilitiesOverTimeFilter();

        assertThat(GitLabSecurityMetricsVulnerabilitiesOverTimeFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityMetricsVulnerabilitiesPerSeverityFilterIsCopied() {
        final GitLabSecurityMetricsVulnerabilitiesPerSeverityFilter fixture =
                ModelCatalogFixtures.securityMetricsVulnerabilitiesPerSeverityFilter();

        assertThat(GitLabSecurityMetricsVulnerabilitiesPerSeverityFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityPolicyProjectAssignInputIsCopied() {
        final GitLabSecurityPolicyProjectAssignInput fixture = ModelCatalogFixtures.securityPolicyProjectAssignInput();

        assertThat(GitLabSecurityPolicyProjectAssignInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityPolicyProjectCreateAsyncInputIsCopied() {
        final GitLabSecurityPolicyProjectCreateAsyncInput fixture =
                ModelCatalogFixtures.securityPolicyProjectCreateAsyncInput();

        assertThat(GitLabSecurityPolicyProjectCreateAsyncInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityPolicyProjectCreateInputIsCopied() {
        final GitLabSecurityPolicyProjectCreateInput fixture = ModelCatalogFixtures.securityPolicyProjectCreateInput();

        assertThat(GitLabSecurityPolicyProjectCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityPolicyProjectUnassignInputIsCopied() {
        final GitLabSecurityPolicyProjectUnassignInput fixture =
                ModelCatalogFixtures.securityPolicyProjectUnassignInput();

        assertThat(GitLabSecurityPolicyProjectUnassignInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityRefInputIsCopied() {
        final GitLabSecurityRefInput fixture = ModelCatalogFixtures.securityRefInput();

        assertThat(GitLabSecurityRefInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityRefsTrackInputIsCopied() {
        final GitLabSecurityRefsTrackInput fixture = ModelCatalogFixtures.securityRefsTrackInput();

        assertThat(GitLabSecurityRefsTrackInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityRefsUntrackInputIsCopied() {
        final GitLabSecurityRefsUntrackInput fixture = ModelCatalogFixtures.securityRefsUntrackInput();

        assertThat(GitLabSecurityRefsUntrackInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityScanProfileAttachInputIsCopied() {
        final GitLabSecurityScanProfileAttachInput fixture = ModelCatalogFixtures.securityScanProfileAttachInput();

        assertThat(GitLabSecurityScanProfileAttachInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityScanProfileAutoRemediationInputIsCopied() {
        final GitLabSecurityScanProfileAutoRemediationInput fixture =
                ModelCatalogFixtures.securityScanProfileAutoRemediationInput();

        assertThat(GitLabSecurityScanProfileAutoRemediationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityScanProfileConfigurationInputIsCopied() {
        final GitLabSecurityScanProfileConfigurationInput fixture =
                ModelCatalogFixtures.securityScanProfileConfigurationInput();

        assertThat(GitLabSecurityScanProfileConfigurationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityScanProfileCreateInputIsCopied() {
        final GitLabSecurityScanProfileCreateInput fixture = ModelCatalogFixtures.securityScanProfileCreateInput();

        assertThat(GitLabSecurityScanProfileCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityScanProfileDeleteInputIsCopied() {
        final GitLabSecurityScanProfileDeleteInput fixture = ModelCatalogFixtures.securityScanProfileDeleteInput();

        assertThat(GitLabSecurityScanProfileDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityScanProfileDependencyScanningConfigurationInputIsCopied() {
        final GitLabSecurityScanProfileDependencyScanningConfigurationInput fixture =
                ModelCatalogFixtures.securityScanProfileDependencyScanningConfigurationInput();

        assertThat(GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenSecurityScanProfileDependencyScanningPostProcessingConfigurationInputIsCopied() {
        final GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInput fixture =
                ModelCatalogFixtures.securityScanProfileDependencyScanningPostProcessingConfigurationInput();

        assertThat(GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityScanProfileDetachInputIsCopied() {
        final GitLabSecurityScanProfileDetachInput fixture = ModelCatalogFixtures.securityScanProfileDetachInput();

        assertThat(GitLabSecurityScanProfileDetachInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityScanProfileRunInputIsCopied() {
        final GitLabSecurityScanProfileRunInput fixture = ModelCatalogFixtures.securityScanProfileRunInput();

        assertThat(GitLabSecurityScanProfileRunInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityScanProfileSastConfigurationInputIsCopied() {
        final GitLabSecurityScanProfileSastConfigurationInput fixture =
                ModelCatalogFixtures.securityScanProfileSastConfigurationInput();

        assertThat(GitLabSecurityScanProfileSastConfigurationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityScanProfileSastFalsePositiveInputIsCopied() {
        final GitLabSecurityScanProfileSastFalsePositiveInput fixture =
                ModelCatalogFixtures.securityScanProfileSastFalsePositiveInput();

        assertThat(GitLabSecurityScanProfileSastFalsePositiveInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityScanProfileSastVulnerabilityResolutionInputIsCopied() {
        final GitLabSecurityScanProfileSastVulnerabilityResolutionInput fixture =
                ModelCatalogFixtures.securityScanProfileSastVulnerabilityResolutionInput();

        assertThat(GitLabSecurityScanProfileSastVulnerabilityResolutionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityScanProfileSecretDetectionConfigurationInputIsCopied() {
        final GitLabSecurityScanProfileSecretDetectionConfigurationInput fixture =
                ModelCatalogFixtures.securityScanProfileSecretDetectionConfigurationInput();

        assertThat(GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityScanProfileSecretDetectionFalsePositiveInputIsCopied() {
        final GitLabSecurityScanProfileSecretDetectionFalsePositiveInput fixture =
                ModelCatalogFixtures.securityScanProfileSecretDetectionFalsePositiveInput();

        assertThat(GitLabSecurityScanProfileSecretDetectionFalsePositiveInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityScanProfileTriageAndRemediationConfigurationInputIsCopied() {
        final GitLabSecurityScanProfileTriageAndRemediationConfigurationInput fixture =
                ModelCatalogFixtures.securityScanProfileTriageAndRemediationConfigurationInput();

        assertThat(GitLabSecurityScanProfileTriageAndRemediationConfigurationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityScanProfileTriggerInputIsCopied() {
        final GitLabSecurityScanProfileTriggerInput fixture = ModelCatalogFixtures.securityScanProfileTriggerInput();

        assertThat(GitLabSecurityScanProfileTriggerInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityScanProfileUpdateInputIsCopied() {
        final GitLabSecurityScanProfileUpdateInput fixture = ModelCatalogFixtures.securityScanProfileUpdateInput();

        assertThat(GitLabSecurityScanProfileUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityScanProfileVulnerabilityEnrichmentInputIsCopied() {
        final GitLabSecurityScanProfileVulnerabilityEnrichmentInput fixture =
                ModelCatalogFixtures.securityScanProfileVulnerabilityEnrichmentInput();

        assertThat(GitLabSecurityScanProfileVulnerabilityEnrichmentInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityTrainingUpdateInputIsCopied() {
        final GitLabSecurityTrainingUpdateInput fixture = ModelCatalogFixtures.securityTrainingUpdateInput();

        assertThat(GitLabSecurityTrainingUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityUpdateTrackedContextQuotaInputIsCopied() {
        final GitLabSecurityUpdateTrackedContextQuotaInput fixture =
                ModelCatalogFixtures.securityUpdateTrackedContextQuotaInput();

        assertThat(GitLabSecurityUpdateTrackedContextQuotaInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSentryErrorCollectionErrorsFilterIsCopied() {
        final GitLabSentryErrorCollectionErrorsFilter fixture =
                ModelCatalogFixtures.sentryErrorCollectionErrorsFilter();

        assertThat(GitLabSentryErrorCollectionErrorsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetContainerScanningForRegistryInputIsCopied() {
        final GitLabSetContainerScanningForRegistryInput fixture =
                ModelCatalogFixtures.setContainerScanningForRegistryInput();

        assertThat(GitLabSetContainerScanningForRegistryInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCvsForContainerScanningInputIsCopied() {
        final GitLabSetCvsForContainerScanningInput fixture = ModelCatalogFixtures.setCvsForContainerScanningInput();

        assertThat(GitLabSetCvsForContainerScanningInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCvsForDependencyScanningInputIsCopied() {
        final GitLabSetCvsForDependencyScanningInput fixture = ModelCatalogFixtures.setCvsForDependencyScanningInput();

        assertThat(GitLabSetCvsForDependencyScanningInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetGroupCustomAttributeInputIsCopied() {
        final GitLabSetGroupCustomAttributeInput fixture = ModelCatalogFixtures.setGroupCustomAttributeInput();

        assertThat(GitLabSetGroupCustomAttributeInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetGroupSecretPushProtectionInputIsCopied() {
        final GitLabSetGroupSecretPushProtectionInput fixture =
                ModelCatalogFixtures.setGroupSecretPushProtectionInput();

        assertThat(GitLabSetGroupSecretPushProtectionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetGroupValidityChecksInputIsCopied() {
        final GitLabSetGroupValidityChecksInput fixture = ModelCatalogFixtures.setGroupValidityChecksInput();

        assertThat(GitLabSetGroupValidityChecksInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetLicenseConfigurationSourceInputIsCopied() {
        final GitLabSetLicenseConfigurationSourceInput fixture =
                ModelCatalogFixtures.setLicenseConfigurationSourceInput();

        assertThat(GitLabSetLicenseConfigurationSourceInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetLicenseScanningForCyclonedxInputIsCopied() {
        final GitLabSetLicenseScanningForCyclonedxInput fixture =
                ModelCatalogFixtures.setLicenseScanningForCyclonedxInput();

        assertThat(GitLabSetLicenseScanningForCyclonedxInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetPagesForceHttpsInputIsCopied() {
        final GitLabSetPagesForceHttpsInput fixture = ModelCatalogFixtures.setPagesForceHttpsInput();

        assertThat(GitLabSetPagesForceHttpsInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetPagesUseUniqueDomainInputIsCopied() {
        final GitLabSetPagesUseUniqueDomainInput fixture = ModelCatalogFixtures.setPagesUseUniqueDomainInput();

        assertThat(GitLabSetPagesUseUniqueDomainInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetPreReceiveSecretDetectionInputIsCopied() {
        final GitLabSetPreReceiveSecretDetectionInput fixture =
                ModelCatalogFixtures.setPreReceiveSecretDetectionInput();

        assertThat(GitLabSetPreReceiveSecretDetectionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetSecretPushProtectionInputIsCopied() {
        final GitLabSetSecretPushProtectionInput fixture = ModelCatalogFixtures.setSecretPushProtectionInput();

        assertThat(GitLabSetSecretPushProtectionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetValidityChecksInputIsCopied() {
        final GitLabSetValidityChecksInput fixture = ModelCatalogFixtures.setValidityChecksInput();

        assertThat(GitLabSetValidityChecksInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetBlobActionInputTypeIsCopied() {
        final GitLabSnippetBlobActionInputType fixture = ModelCatalogFixtures.snippetBlobActionInputType();

        assertThat(GitLabSnippetBlobActionInputTypeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetBlobsFilterIsCopied() {
        final GitLabSnippetBlobsFilter fixture = ModelCatalogFixtures.snippetBlobsFilter();

        assertThat(GitLabSnippetBlobsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetNotesFilterIsCopied() {
        final GitLabSnippetNotesFilter fixture = ModelCatalogFixtures.snippetNotesFilter();

        assertThat(GitLabSnippetNotesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSpendProfileCreateInputIsCopied() {
        final GitLabSpendProfileCreateInput fixture = ModelCatalogFixtures.spendProfileCreateInput();

        assertThat(GitLabSpendProfileCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSpendProfileDeleteInputIsCopied() {
        final GitLabSpendProfileDeleteInput fixture = ModelCatalogFixtures.spendProfileDeleteInput();

        assertThat(GitLabSpendProfileDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSpendProfileMembersAddInputIsCopied() {
        final GitLabSpendProfileMembersAddInput fixture = ModelCatalogFixtures.spendProfileMembersAddInput();

        assertThat(GitLabSpendProfileMembersAddInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSpendProfileMembersRemoveInputIsCopied() {
        final GitLabSpendProfileMembersRemoveInput fixture = ModelCatalogFixtures.spendProfileMembersRemoveInput();

        assertThat(GitLabSpendProfileMembersRemoveInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSpendProfileUpdateInputIsCopied() {
        final GitLabSpendProfileUpdateInput fixture = ModelCatalogFixtures.spendProfileUpdateInput();

        assertThat(GitLabSpendProfileUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStarProjectInputIsCopied() {
        final GitLabStarProjectInput fixture = ModelCatalogFixtures.starProjectInput();

        assertThat(GitLabStarProjectInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStartVulnerabilityWorkflowInputIsCopied() {
        final GitLabStartVulnerabilityWorkflowInput fixture = ModelCatalogFixtures.startVulnerabilityWorkflowInput();

        assertThat(GitLabStartVulnerabilityWorkflowInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStatusMappingInputIsCopied() {
        final GitLabStatusMappingInput fixture = ModelCatalogFixtures.statusMappingInput();

        assertThat(GitLabStatusMappingInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubscriptionActivateInputIsCopied() {
        final GitLabSubscriptionActivateInput fixture = ModelCatalogFixtures.subscriptionActivateInput();

        assertThat(GitLabSubscriptionActivateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubscriptionBudgetCapsUserOverridesFilterIsCopied() {
        final GitLabSubscriptionBudgetCapsUserOverridesFilter fixture =
                ModelCatalogFixtures.subscriptionBudgetCapsUserOverridesFilter();

        assertThat(GitLabSubscriptionBudgetCapsUserOverridesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubscriptionSpendProfileMembersFilterIsCopied() {
        final GitLabSubscriptionSpendProfileMembersFilter fixture =
                ModelCatalogFixtures.subscriptionSpendProfileMembersFilter();

        assertThat(GitLabSubscriptionSpendProfileMembersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubscriptionUsageDailyUsageFilterIsCopied() {
        final GitLabSubscriptionUsageDailyUsageFilter fixture =
                ModelCatalogFixtures.subscriptionUsageDailyUsageFilter();

        assertThat(GitLabSubscriptionUsageDailyUsageFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubscriptionUsageUserEventsFilterIsCopied() {
        final GitLabSubscriptionUsageUserEventsFilter fixture =
                ModelCatalogFixtures.subscriptionUsageUserEventsFilter();

        assertThat(GitLabSubscriptionUsageUserEventsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubscriptionUsageUserUsedFlowTypesFilterIsCopied() {
        final GitLabSubscriptionUsageUserUsedFlowTypesFilter fixture =
                ModelCatalogFixtures.subscriptionUsageUserUsedFlowTypesFilter();

        assertThat(GitLabSubscriptionUsageUserUsedFlowTypesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubscriptionUsageUsersUsageUsersFilterIsCopied() {
        final GitLabSubscriptionUsageUsersUsageUsersFilter fixture =
                ModelCatalogFixtures.subscriptionUsageUsersUsageUsersFilter();

        assertThat(GitLabSubscriptionUsageUsersUsageUsersFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTagCreateInputIsCopied() {
        final GitLabTagCreateInput fixture = ModelCatalogFixtures.tagCreateInput();

        assertThat(GitLabTagCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTagDeleteInputIsCopied() {
        final GitLabTagDeleteInput fixture = ModelCatalogFixtures.tagDeleteInput();

        assertThat(GitLabTagDeleteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTaskListToggleInputIsCopied() {
        final GitLabTaskListToggleInput fixture = ModelCatalogFixtures.taskListToggleInput();

        assertThat(GitLabTaskListToggleInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTerraformStateDeleteInputIsCopied() {
        final GitLabTerraformStateDeleteInput fixture = ModelCatalogFixtures.terraformStateDeleteInput();

        assertThat(GitLabTerraformStateDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTerraformStateDeletePermanentlyInputIsCopied() {
        final GitLabTerraformStateDeletePermanentlyInput fixture =
                ModelCatalogFixtures.terraformStateDeletePermanentlyInput();

        assertThat(GitLabTerraformStateDeletePermanentlyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTerraformStateLockInputIsCopied() {
        final GitLabTerraformStateLockInput fixture = ModelCatalogFixtures.terraformStateLockInput();

        assertThat(GitLabTerraformStateLockInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTerraformStateRestoreInputIsCopied() {
        final GitLabTerraformStateRestoreInput fixture = ModelCatalogFixtures.terraformStateRestoreInput();

        assertThat(GitLabTerraformStateRestoreInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTerraformStateUnlockInputIsCopied() {
        final GitLabTerraformStateUnlockInput fixture = ModelCatalogFixtures.terraformStateUnlockInput();

        assertThat(GitLabTerraformStateUnlockInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTimeframeIsCopied() {
        final GitLabTimeframe fixture = ModelCatalogFixtures.timeframe();

        assertThat(GitLabTimeframeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTimelineEventCreateInputIsCopied() {
        final GitLabTimelineEventCreateInput fixture = ModelCatalogFixtures.timelineEventCreateInput();

        assertThat(GitLabTimelineEventCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTimelineEventDestroyInputIsCopied() {
        final GitLabTimelineEventDestroyInput fixture = ModelCatalogFixtures.timelineEventDestroyInput();

        assertThat(GitLabTimelineEventDestroyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTimelineEventPromoteFromNoteInputIsCopied() {
        final GitLabTimelineEventPromoteFromNoteInput fixture =
                ModelCatalogFixtures.timelineEventPromoteFromNoteInput();

        assertThat(GitLabTimelineEventPromoteFromNoteInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTimelineEventTagCreateInputIsCopied() {
        final GitLabTimelineEventTagCreateInput fixture = ModelCatalogFixtures.timelineEventTagCreateInput();

        assertThat(GitLabTimelineEventTagCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTimelineEventUpdateInputIsCopied() {
        final GitLabTimelineEventUpdateInput fixture = ModelCatalogFixtures.timelineEventUpdateInput();

        assertThat(GitLabTimelineEventUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTimelogCategoryCreateInputIsCopied() {
        final GitLabTimelogCategoryCreateInput fixture = ModelCatalogFixtures.timelogCategoryCreateInput();

        assertThat(GitLabTimelogCategoryCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTimelogCreateInputIsCopied() {
        final GitLabTimelogCreateInput fixture = ModelCatalogFixtures.timelogCreateInput();

        assertThat(GitLabTimelogCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTimelogDeleteInputIsCopied() {
        final GitLabTimelogDeleteInput fixture = ModelCatalogFixtures.timelogDeleteInput();

        assertThat(GitLabTimelogDeleteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTimestampRangeIsCopied() {
        final GitLabTimestampRange fixture = ModelCatalogFixtures.timestampRange();

        assertThat(GitLabTimestampRangeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTodoCreateInputIsCopied() {
        final GitLabTodoCreateInput fixture = ModelCatalogFixtures.todoCreateInput();

        assertThat(GitLabTodoCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTodoDeleteAllDoneInputIsCopied() {
        final GitLabTodoDeleteAllDoneInput fixture = ModelCatalogFixtures.todoDeleteAllDoneInput();

        assertThat(GitLabTodoDeleteAllDoneInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTodoDeleteManyInputIsCopied() {
        final GitLabTodoDeleteManyInput fixture = ModelCatalogFixtures.todoDeleteManyInput();

        assertThat(GitLabTodoDeleteManyInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTodoMarkDoneInputIsCopied() {
        final GitLabTodoMarkDoneInput fixture = ModelCatalogFixtures.todoMarkDoneInput();

        assertThat(GitLabTodoMarkDoneInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTodoResolveManyInputIsCopied() {
        final GitLabTodoResolveManyInput fixture = ModelCatalogFixtures.todoResolveManyInput();

        assertThat(GitLabTodoResolveManyInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTodoRestoreInputIsCopied() {
        final GitLabTodoRestoreInput fixture = ModelCatalogFixtures.todoRestoreInput();

        assertThat(GitLabTodoRestoreInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTodoRestoreManyInputIsCopied() {
        final GitLabTodoRestoreManyInput fixture = ModelCatalogFixtures.todoRestoreManyInput();

        assertThat(GitLabTodoRestoreManyInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTodoSnoozeInputIsCopied() {
        final GitLabTodoSnoozeInput fixture = ModelCatalogFixtures.todoSnoozeInput();

        assertThat(GitLabTodoSnoozeInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTodoSnoozeManyInputIsCopied() {
        final GitLabTodoSnoozeManyInput fixture = ModelCatalogFixtures.todoSnoozeManyInput();

        assertThat(GitLabTodoSnoozeManyInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTodoUnSnoozeInputIsCopied() {
        final GitLabTodoUnSnoozeInput fixture = ModelCatalogFixtures.todoUnSnoozeInput();

        assertThat(GitLabTodoUnSnoozeInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTodoUnsnoozeManyInputIsCopied() {
        final GitLabTodoUnsnoozeManyInput fixture = ModelCatalogFixtures.todoUnsnoozeManyInput();

        assertThat(GitLabTodoUnsnoozeManyInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTodosMarkAllDoneInputIsCopied() {
        final GitLabTodosMarkAllDoneInput fixture = ModelCatalogFixtures.todosMarkAllDoneInput();

        assertThat(GitLabTodosMarkAllDoneInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTrackingEventInputIsCopied() {
        final GitLabTrackingEventInput fixture = ModelCatalogFixtures.trackingEventInput();

        assertThat(GitLabTrackingEventInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTreeLastCommitFilterIsCopied() {
        final GitLabTreeLastCommitFilter fixture = ModelCatalogFixtures.treeLastCommitFilter();

        assertThat(GitLabTreeLastCommitFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTrialUsersUsageUsersFilterIsCopied() {
        final GitLabTrialUsersUsageUsersFilter fixture = ModelCatalogFixtures.trialUsersUsageUsersFilter();

        assertThat(GitLabTrialUsersUsageUsersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnionedEpicFilterInputIsCopied() {
        final GitLabUnionedEpicFilterInput fixture = ModelCatalogFixtures.unionedEpicFilterInput();

        assertThat(GitLabUnionedEpicFilterInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnionedIssueFilterInputIsCopied() {
        final GitLabUnionedIssueFilterInput fixture = ModelCatalogFixtures.unionedIssueFilterInput();

        assertThat(GitLabUnionedIssueFilterInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnionedMergeRequestFilterInputIsCopied() {
        final GitLabUnionedMergeRequestFilterInput fixture = ModelCatalogFixtures.unionedMergeRequestFilterInput();

        assertThat(GitLabUnionedMergeRequestFilterInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnionedWorkItemFilterInputIsCopied() {
        final GitLabUnionedWorkItemFilterInput fixture = ModelCatalogFixtures.unionedWorkItemFilterInput();

        assertThat(GitLabUnionedWorkItemFilterInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnlinkProjectComplianceViolationIssueInputIsCopied() {
        final GitLabUnlinkProjectComplianceViolationIssueInput fixture =
                ModelCatalogFixtures.unlinkProjectComplianceViolationIssueInput();

        assertThat(GitLabUnlinkProjectComplianceViolationIssueInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateAiToolRuleInputIsCopied() {
        final GitLabUpdateAiToolRuleInput fixture = ModelCatalogFixtures.updateAiToolRuleInput();

        assertThat(GitLabUpdateAiToolRuleInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateAlertStatusInputIsCopied() {
        final GitLabUpdateAlertStatusInput fixture = ModelCatalogFixtures.updateAlertStatusInput();

        assertThat(GitLabUpdateAlertStatusInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBoardEpicUserPreferencesInputIsCopied() {
        final GitLabUpdateBoardEpicUserPreferencesInput fixture =
                ModelCatalogFixtures.updateBoardEpicUserPreferencesInput();

        assertThat(GitLabUpdateBoardEpicUserPreferencesInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBoardInputIsCopied() {
        final GitLabUpdateBoardInput fixture = ModelCatalogFixtures.updateBoardInput();

        assertThat(GitLabUpdateBoardInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBoardListInputIsCopied() {
        final GitLabUpdateBoardListInput fixture = ModelCatalogFixtures.updateBoardListInput();

        assertThat(GitLabUpdateBoardListInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateComplianceFrameworkInputIsCopied() {
        final GitLabUpdateComplianceFrameworkInput fixture = ModelCatalogFixtures.updateComplianceFrameworkInput();

        assertThat(GitLabUpdateComplianceFrameworkInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateComplianceRequirementInputIsCopied() {
        final GitLabUpdateComplianceRequirementInput fixture = ModelCatalogFixtures.updateComplianceRequirementInput();

        assertThat(GitLabUpdateComplianceRequirementInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateComplianceRequirementsControlInputIsCopied() {
        final GitLabUpdateComplianceRequirementsControlInput fixture =
                ModelCatalogFixtures.updateComplianceRequirementsControlInput();

        assertThat(GitLabUpdateComplianceRequirementsControlInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateContainerExpirationPolicyInputIsCopied() {
        final GitLabUpdateContainerExpirationPolicyInput fixture =
                ModelCatalogFixtures.updateContainerExpirationPolicyInput();

        assertThat(GitLabUpdateContainerExpirationPolicyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateContainerProtectionRepositoryRuleInputIsCopied() {
        final GitLabUpdateContainerProtectionRepositoryRuleInput fixture =
                ModelCatalogFixtures.updateContainerProtectionRepositoryRuleInput();

        assertThat(GitLabUpdateContainerProtectionRepositoryRuleInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateContainerProtectionTagRuleInputIsCopied() {
        final GitLabUpdateContainerProtectionTagRuleInput fixture =
                ModelCatalogFixtures.updateContainerProtectionTagRuleInput();

        assertThat(GitLabUpdateContainerProtectionTagRuleInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCustomDashboardInputIsCopied() {
        final GitLabUpdateCustomDashboardInput fixture = ModelCatalogFixtures.updateCustomDashboardInput();

        assertThat(GitLabUpdateCustomDashboardInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateDependencyProxyImageTtlGroupPolicyInputIsCopied() {
        final GitLabUpdateDependencyProxyImageTtlGroupPolicyInput fixture =
                ModelCatalogFixtures.updateDependencyProxyImageTtlGroupPolicyInput();

        assertThat(GitLabUpdateDependencyProxyImageTtlGroupPolicyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateDependencyProxyPackagesSettingsInputIsCopied() {
        final GitLabUpdateDependencyProxyPackagesSettingsInput fixture =
                ModelCatalogFixtures.updateDependencyProxyPackagesSettingsInput();

        assertThat(GitLabUpdateDependencyProxyPackagesSettingsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateDependencyProxySettingsInputIsCopied() {
        final GitLabUpdateDependencyProxySettingsInput fixture =
                ModelCatalogFixtures.updateDependencyProxySettingsInput();

        assertThat(GitLabUpdateDependencyProxySettingsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateDiffImagePositionInputIsCopied() {
        final GitLabUpdateDiffImagePositionInput fixture = ModelCatalogFixtures.updateDiffImagePositionInput();

        assertThat(GitLabUpdateDiffImagePositionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateDuoWorkflowAgentPrivilegesInputIsCopied() {
        final GitLabUpdateDuoWorkflowAgentPrivilegesInput fixture =
                ModelCatalogFixtures.updateDuoWorkflowAgentPrivilegesInput();

        assertThat(GitLabUpdateDuoWorkflowAgentPrivilegesInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateDuoWorkflowToolCallApprovalsInputIsCopied() {
        final GitLabUpdateDuoWorkflowToolCallApprovalsInput fixture =
                ModelCatalogFixtures.updateDuoWorkflowToolCallApprovalsInput();

        assertThat(GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateDuoWorkflowWebSearchInputIsCopied() {
        final GitLabUpdateDuoWorkflowWebSearchInput fixture = ModelCatalogFixtures.updateDuoWorkflowWebSearchInput();

        assertThat(GitLabUpdateDuoWorkflowWebSearchInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEpicBoardListInputIsCopied() {
        final GitLabUpdateEpicBoardListInput fixture = ModelCatalogFixtures.updateEpicBoardListInput();

        assertThat(GitLabUpdateEpicBoardListInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEpicInputIsCopied() {
        final GitLabUpdateEpicInput fixture = ModelCatalogFixtures.updateEpicInput();

        assertThat(GitLabUpdateEpicInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateImageDiffNoteInputIsCopied() {
        final GitLabUpdateImageDiffNoteInput fixture = ModelCatalogFixtures.updateImageDiffNoteInput();

        assertThat(GitLabUpdateImageDiffNoteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIssueInputIsCopied() {
        final GitLabUpdateIssueInput fixture = ModelCatalogFixtures.updateIssueInput();

        assertThat(GitLabUpdateIssueInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIterationInputIsCopied() {
        final GitLabUpdateIterationInput fixture = ModelCatalogFixtures.updateIterationInput();

        assertThat(GitLabUpdateIterationInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateNamespacePackageSettingsInputIsCopied() {
        final GitLabUpdateNamespacePackageSettingsInput fixture =
                ModelCatalogFixtures.updateNamespacePackageSettingsInput();

        assertThat(GitLabUpdateNamespacePackageSettingsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateNoteInputIsCopied() {
        final GitLabUpdateNoteInput fixture = ModelCatalogFixtures.updateNoteInput();

        assertThat(GitLabUpdateNoteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePackagesCleanupPolicyInputIsCopied() {
        final GitLabUpdatePackagesCleanupPolicyInput fixture = ModelCatalogFixtures.updatePackagesCleanupPolicyInput();

        assertThat(GitLabUpdatePackagesCleanupPolicyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePackagesProtectionRuleInputIsCopied() {
        final GitLabUpdatePackagesProtectionRuleInput fixture =
                ModelCatalogFixtures.updatePackagesProtectionRuleInput();

        assertThat(GitLabUpdatePackagesProtectionRuleInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateProjectComplianceViolationInputIsCopied() {
        final GitLabUpdateProjectComplianceViolationInput fixture =
                ModelCatalogFixtures.updateProjectComplianceViolationInput();

        assertThat(GitLabUpdateProjectComplianceViolationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRequirementInputIsCopied() {
        final GitLabUpdateRequirementInput fixture = ModelCatalogFixtures.updateRequirementInput();

        assertThat(GitLabUpdateRequirementInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateSnippetInputIsCopied() {
        final GitLabUpdateSnippetInput fixture = ModelCatalogFixtures.updateSnippetInput();

        assertThat(GitLabUpdateSnippetInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateTerraformStateProtectionRuleInputIsCopied() {
        final GitLabUpdateTerraformStateProtectionRuleInput fixture =
                ModelCatalogFixtures.updateTerraformStateProtectionRuleInput();

        assertThat(GitLabUpdateTerraformStateProtectionRuleInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateValueStreamStageInputIsCopied() {
        final GitLabUpdateValueStreamStageInput fixture = ModelCatalogFixtures.updateValueStreamStageInput();

        assertThat(GitLabUpdateValueStreamStageInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateVirtualRegistriesSettingInputIsCopied() {
        final GitLabUpdateVirtualRegistriesSettingInput fixture =
                ModelCatalogFixtures.updateVirtualRegistriesSettingInput();

        assertThat(GitLabUpdateVirtualRegistriesSettingInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUploadCreateInputIsCopied() {
        final GitLabUploadCreateInput fixture = ModelCatalogFixtures.uploadCreateInput();

        assertThat(GitLabUploadCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUploadDeleteInputIsCopied() {
        final GitLabUploadDeleteInput fixture = ModelCatalogFixtures.uploadDeleteInput();

        assertThat(GitLabUploadDeleteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpsertFlatUserCapInputIsCopied() {
        final GitLabUpsertFlatUserCapInput fixture = ModelCatalogFixtures.upsertFlatUserCapInput();

        assertThat(GitLabUpsertFlatUserCapInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpsertUserBudgetCapOverridesInputIsCopied() {
        final GitLabUpsertUserBudgetCapOverridesInput fixture =
                ModelCatalogFixtures.upsertUserBudgetCapOverridesInput();

        assertThat(GitLabUpsertUserBudgetCapOverridesInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserAchievementPrioritiesUpdateInputIsCopied() {
        final GitLabUserAchievementPrioritiesUpdateInput fixture =
                ModelCatalogFixtures.userAchievementPrioritiesUpdateInput();

        assertThat(GitLabUserAchievementPrioritiesUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserAchievementsDeleteInputIsCopied() {
        final GitLabUserAchievementsDeleteInput fixture = ModelCatalogFixtures.userAchievementsDeleteInput();

        assertThat(GitLabUserAchievementsDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserAchievementsUpdateInputIsCopied() {
        final GitLabUserAchievementsUpdateInput fixture = ModelCatalogFixtures.userAchievementsUpdateInput();

        assertThat(GitLabUserAchievementsUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserAddOnAssignmentBulkCreateInputIsCopied() {
        final GitLabUserAddOnAssignmentBulkCreateInput fixture =
                ModelCatalogFixtures.userAddOnAssignmentBulkCreateInput();

        assertThat(GitLabUserAddOnAssignmentBulkCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserAddOnAssignmentBulkRemoveInputIsCopied() {
        final GitLabUserAddOnAssignmentBulkRemoveInput fixture =
                ModelCatalogFixtures.userAddOnAssignmentBulkRemoveInput();

        assertThat(GitLabUserAddOnAssignmentBulkRemoveInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserAddOnAssignmentCreateInputIsCopied() {
        final GitLabUserAddOnAssignmentCreateInput fixture = ModelCatalogFixtures.userAddOnAssignmentCreateInput();

        assertThat(GitLabUserAddOnAssignmentCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserAddOnAssignmentRemoveInputIsCopied() {
        final GitLabUserAddOnAssignmentRemoveInput fixture = ModelCatalogFixtures.userAddOnAssignmentRemoveInput();

        assertThat(GitLabUserAddOnAssignmentRemoveInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCalloutCreateInputIsCopied() {
        final GitLabUserCalloutCreateInput fixture = ModelCatalogFixtures.userCalloutCreateInput();

        assertThat(GitLabUserCalloutCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCalloutDeleteInputIsCopied() {
        final GitLabUserCalloutDeleteInput fixture = ModelCatalogFixtures.userCalloutDeleteInput();

        assertThat(GitLabUserCalloutDeleteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCoreAssignedMergeRequestsFilterIsCopied() {
        final GitLabUserCoreAssignedMergeRequestsFilter fixture =
                ModelCatalogFixtures.userCoreAssignedMergeRequestsFilter();

        assertThat(GitLabUserCoreAssignedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCoreAuthoredMergeRequestsFilterIsCopied() {
        final GitLabUserCoreAuthoredMergeRequestsFilter fixture =
                ModelCatalogFixtures.userCoreAuthoredMergeRequestsFilter();

        assertThat(GitLabUserCoreAuthoredMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCoreContributedProjectsFilterIsCopied() {
        final GitLabUserCoreContributedProjectsFilter fixture =
                ModelCatalogFixtures.userCoreContributedProjectsFilter();

        assertThat(GitLabUserCoreContributedProjectsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCoreEventsFilterIsCopied() {
        final GitLabUserCoreEventsFilter fixture = ModelCatalogFixtures.userCoreEventsFilter();

        assertThat(GitLabUserCoreEventsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCoreGroupCountFilterIsCopied() {
        final GitLabUserCoreGroupCountFilter fixture = ModelCatalogFixtures.userCoreGroupCountFilter();

        assertThat(GitLabUserCoreGroupCountFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCoreGroupsFilterIsCopied() {
        final GitLabUserCoreGroupsFilter fixture = ModelCatalogFixtures.userCoreGroupsFilter();

        assertThat(GitLabUserCoreGroupsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCoreOrganizationsFilterIsCopied() {
        final GitLabUserCoreOrganizationsFilter fixture = ModelCatalogFixtures.userCoreOrganizationsFilter();

        assertThat(GitLabUserCoreOrganizationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCorePersonalAccessTokensFilterIsCopied() {
        final GitLabUserCorePersonalAccessTokensFilter fixture =
                ModelCatalogFixtures.userCorePersonalAccessTokensFilter();

        assertThat(GitLabUserCorePersonalAccessTokensFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCoreProjectCountFilterIsCopied() {
        final GitLabUserCoreProjectCountFilter fixture = ModelCatalogFixtures.userCoreProjectCountFilter();

        assertThat(GitLabUserCoreProjectCountFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCoreReviewRequestedMergeRequestsFilterIsCopied() {
        final GitLabUserCoreReviewRequestedMergeRequestsFilter fixture =
                ModelCatalogFixtures.userCoreReviewRequestedMergeRequestsFilter();

        assertThat(GitLabUserCoreReviewRequestedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCoreSnippetsFilterIsCopied() {
        final GitLabUserCoreSnippetsFilter fixture = ModelCatalogFixtures.userCoreSnippetsFilter();

        assertThat(GitLabUserCoreSnippetsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCoreStarredProjectsFilterIsCopied() {
        final GitLabUserCoreStarredProjectsFilter fixture = ModelCatalogFixtures.userCoreStarredProjectsFilter();

        assertThat(GitLabUserCoreStarredProjectsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCoreTimelogsFilterIsCopied() {
        final GitLabUserCoreTimelogsFilter fixture = ModelCatalogFixtures.userCoreTimelogsFilter();

        assertThat(GitLabUserCoreTimelogsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCoreTodosFilterIsCopied() {
        final GitLabUserCoreTodosFilter fixture = ModelCatalogFixtures.userCoreTodosFilter();

        assertThat(GitLabUserCoreTodosFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCoreUserAchievementsFilterIsCopied() {
        final GitLabUserCoreUserAchievementsFilter fixture = ModelCatalogFixtures.userCoreUserAchievementsFilter();

        assertThat(GitLabUserCoreUserAchievementsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCoreWorkspacesFilterIsCopied() {
        final GitLabUserCoreWorkspacesFilter fixture = ModelCatalogFixtures.userCoreWorkspacesFilter();

        assertThat(GitLabUserCoreWorkspacesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCustomAttributeSetInputIsCopied() {
        final GitLabUserCustomAttributeSetInput fixture = ModelCatalogFixtures.userCustomAttributeSetInput();

        assertThat(GitLabUserCustomAttributeSetInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserGroupCalloutCreateInputIsCopied() {
        final GitLabUserGroupCalloutCreateInput fixture = ModelCatalogFixtures.userGroupCalloutCreateInput();

        assertThat(GitLabUserGroupCalloutCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserNamespaceMarkdownPathsAutocompleteSourcesPathFilterIsCopied() {
        final GitLabUserNamespaceMarkdownPathsAutocompleteSourcesPathFilter fixture =
                ModelCatalogFixtures.userNamespaceMarkdownPathsAutocompleteSourcesPathFilter();

        assertThat(GitLabUserNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserNamespaceMarkdownPathsMarkdownPreviewPathFilterIsCopied() {
        final GitLabUserNamespaceMarkdownPathsMarkdownPreviewPathFilter fixture =
                ModelCatalogFixtures.userNamespaceMarkdownPathsMarkdownPreviewPathFilter();

        assertThat(GitLabUserNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserPreferencesUpdateInputIsCopied() {
        final GitLabUserPreferencesUpdateInput fixture = ModelCatalogFixtures.userPreferencesUpdateInput();

        assertThat(GitLabUserPreferencesUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserSetNamespaceCommitEmailInputIsCopied() {
        final GitLabUserSetNamespaceCommitEmailInput fixture = ModelCatalogFixtures.userSetNamespaceCommitEmailInput();

        assertThat(GitLabUserSetNamespaceCommitEmailInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenValueStreamCreateInputIsCopied() {
        final GitLabValueStreamCreateInput fixture = ModelCatalogFixtures.valueStreamCreateInput();

        assertThat(GitLabValueStreamCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenValueStreamDestroyInputIsCopied() {
        final GitLabValueStreamDestroyInput fixture = ModelCatalogFixtures.valueStreamDestroyInput();

        assertThat(GitLabValueStreamDestroyInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenValueStreamSettingInputIsCopied() {
        final GitLabValueStreamSettingInput fixture = ModelCatalogFixtures.valueStreamSettingInput();

        assertThat(GitLabValueStreamSettingInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenValueStreamStageMetricsFilterIsCopied() {
        final GitLabValueStreamStageMetricsFilter fixture = ModelCatalogFixtures.valueStreamStageMetricsFilter();

        assertThat(GitLabValueStreamStageMetricsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenValueStreamStageMetricsItemsFilterIsCopied() {
        final GitLabValueStreamStageMetricsItemsFilter fixture =
                ModelCatalogFixtures.valueStreamStageMetricsItemsFilter();

        assertThat(GitLabValueStreamStageMetricsItemsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenValueStreamStagesFilterIsCopied() {
        final GitLabValueStreamStagesFilter fixture = ModelCatalogFixtures.valueStreamStagesFilter();

        assertThat(GitLabValueStreamStagesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenValueStreamUpdateInputIsCopied() {
        final GitLabValueStreamUpdateInput fixture = ModelCatalogFixtures.valueStreamUpdateInput();

        assertThat(GitLabValueStreamUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVerificationStatusFilterInputIsCopied() {
        final GitLabVerificationStatusFilterInput fixture = ModelCatalogFixtures.verificationStatusFilterInput();

        assertThat(GitLabVerificationStatusFilterInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVerificationStatusInputIsCopied() {
        final GitLabVerificationStatusInput fixture = ModelCatalogFixtures.verificationStatusInput();

        assertThat(GitLabVerificationStatusInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVerifiedNamespaceCreateInputIsCopied() {
        final GitLabVerifiedNamespaceCreateInput fixture = ModelCatalogFixtures.verifiedNamespaceCreateInput();

        assertThat(GitLabVerifiedNamespaceCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVirtualRegistriesCleanupPolicyUpsertInputIsCopied() {
        final GitLabVirtualRegistriesCleanupPolicyUpsertInput fixture =
                ModelCatalogFixtures.virtualRegistriesCleanupPolicyUpsertInput();

        assertThat(GitLabVirtualRegistriesCleanupPolicyUpsertInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilitiesArchiveInputIsCopied() {
        final GitLabVulnerabilitiesArchiveInput fixture = ModelCatalogFixtures.vulnerabilitiesArchiveInput();

        assertThat(GitLabVulnerabilitiesArchiveInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilitiesCreateIssueInputIsCopied() {
        final GitLabVulnerabilitiesCreateIssueInput fixture = ModelCatalogFixtures.vulnerabilitiesCreateIssueInput();

        assertThat(GitLabVulnerabilitiesCreateIssueInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilitiesDismissInputIsCopied() {
        final GitLabVulnerabilitiesDismissInput fixture = ModelCatalogFixtures.vulnerabilitiesDismissInput();

        assertThat(GitLabVulnerabilitiesDismissInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilitiesRemoveAllFromProjectInputIsCopied() {
        final GitLabVulnerabilitiesRemoveAllFromProjectInput fixture =
                ModelCatalogFixtures.vulnerabilitiesRemoveAllFromProjectInput();

        assertThat(GitLabVulnerabilitiesRemoveAllFromProjectInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilitiesSeverityOverrideInputIsCopied() {
        final GitLabVulnerabilitiesSeverityOverrideInput fixture =
                ModelCatalogFixtures.vulnerabilitiesSeverityOverrideInput();

        assertThat(GitLabVulnerabilitiesSeverityOverrideInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityAutoRemediationInputIsCopied() {
        final GitLabVulnerabilityAutoRemediationInput fixture =
                ModelCatalogFixtures.vulnerabilityAutoRemediationInput();

        assertThat(GitLabVulnerabilityAutoRemediationInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityConfirmInputIsCopied() {
        final GitLabVulnerabilityConfirmInput fixture = ModelCatalogFixtures.vulnerabilityConfirmInput();

        assertThat(GitLabVulnerabilityConfirmInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityCountFilterInputIsCopied() {
        final GitLabVulnerabilityCountFilterInput fixture = ModelCatalogFixtures.vulnerabilityCountFilterInput();

        assertThat(GitLabVulnerabilityCountFilterInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityCreateInputIsCopied() {
        final GitLabVulnerabilityCreateInput fixture = ModelCatalogFixtures.vulnerabilityCreateInput();

        assertThat(GitLabVulnerabilityCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityDependenciesFilterIsCopied() {
        final GitLabVulnerabilityDependenciesFilter fixture = ModelCatalogFixtures.vulnerabilityDependenciesFilter();

        assertThat(GitLabVulnerabilityDependenciesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityDismissFalsePositiveFlagInputIsCopied() {
        final GitLabVulnerabilityDismissFalsePositiveFlagInput fixture =
                ModelCatalogFixtures.vulnerabilityDismissFalsePositiveFlagInput();

        assertThat(GitLabVulnerabilityDismissFalsePositiveFlagInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityDismissInputIsCopied() {
        final GitLabVulnerabilityDismissInput fixture = ModelCatalogFixtures.vulnerabilityDismissInput();

        assertThat(GitLabVulnerabilityDismissInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityExternalIssueLinkCreateInputIsCopied() {
        final GitLabVulnerabilityExternalIssueLinkCreateInput fixture =
                ModelCatalogFixtures.vulnerabilityExternalIssueLinkCreateInput();

        assertThat(GitLabVulnerabilityExternalIssueLinkCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityExternalIssueLinkDestroyInputIsCopied() {
        final GitLabVulnerabilityExternalIssueLinkDestroyInput fixture =
                ModelCatalogFixtures.vulnerabilityExternalIssueLinkDestroyInput();

        assertThat(GitLabVulnerabilityExternalIssueLinkDestroyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityIdentifierInputIsCopied() {
        final GitLabVulnerabilityIdentifierInput fixture = ModelCatalogFixtures.vulnerabilityIdentifierInput();

        assertThat(GitLabVulnerabilityIdentifierInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityIssueLinkCreateInputIsCopied() {
        final GitLabVulnerabilityIssueLinkCreateInput fixture =
                ModelCatalogFixtures.vulnerabilityIssueLinkCreateInput();

        assertThat(GitLabVulnerabilityIssueLinkCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityIssueLinksFilterIsCopied() {
        final GitLabVulnerabilityIssueLinksFilter fixture = ModelCatalogFixtures.vulnerabilityIssueLinksFilter();

        assertThat(GitLabVulnerabilityIssueLinksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityLinkMergeRequestInputIsCopied() {
        final GitLabVulnerabilityLinkMergeRequestInput fixture =
                ModelCatalogFixtures.vulnerabilityLinkMergeRequestInput();

        assertThat(GitLabVulnerabilityLinkMergeRequestInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityManagementBundleStartTrialInputIsCopied() {
        final GitLabVulnerabilityManagementBundleStartTrialInput fixture =
                ModelCatalogFixtures.vulnerabilityManagementBundleStartTrialInput();

        assertThat(GitLabVulnerabilityManagementBundleStartTrialInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityNotesFilterIsCopied() {
        final GitLabVulnerabilityNotesFilter fixture = ModelCatalogFixtures.vulnerabilityNotesFilter();

        assertThat(GitLabVulnerabilityNotesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityResolveInputIsCopied() {
        final GitLabVulnerabilityResolveInput fixture = ModelCatalogFixtures.vulnerabilityResolveInput();

        assertThat(GitLabVulnerabilityResolveInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityRevertToDetectedInputIsCopied() {
        final GitLabVulnerabilityRevertToDetectedInput fixture =
                ModelCatalogFixtures.vulnerabilityRevertToDetectedInput();

        assertThat(GitLabVulnerabilityRevertToDetectedInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityScannerInputIsCopied() {
        final GitLabVulnerabilityScannerInput fixture = ModelCatalogFixtures.vulnerabilityScannerInput();

        assertThat(GitLabVulnerabilityScannerInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityScannerVendorInputIsCopied() {
        final GitLabVulnerabilityScannerVendorInput fixture = ModelCatalogFixtures.vulnerabilityScannerVendorInput();

        assertThat(GitLabVulnerabilityScannerVendorInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityUnlinkMergeRequestInputIsCopied() {
        final GitLabVulnerabilityUnlinkMergeRequestInput fixture =
                ModelCatalogFixtures.vulnerabilityUnlinkMergeRequestInput();

        assertThat(GitLabVulnerabilityUnlinkMergeRequestInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWikiPageCreateInputIsCopied() {
        final GitLabWikiPageCreateInput fixture = ModelCatalogFixtures.wikiPageCreateInput();

        assertThat(GitLabWikiPageCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWikiPageDestroyInputIsCopied() {
        final GitLabWikiPageDestroyInput fixture = ModelCatalogFixtures.wikiPageDestroyInput();

        assertThat(GitLabWikiPageDestroyInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWikiPageNotesFilterIsCopied() {
        final GitLabWikiPageNotesFilter fixture = ModelCatalogFixtures.wikiPageNotesFilter();

        assertThat(GitLabWikiPageNotesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWikiPageSubscribeInputIsCopied() {
        final GitLabWikiPageSubscribeInput fixture = ModelCatalogFixtures.wikiPageSubscribeInput();

        assertThat(GitLabWikiPageSubscribeInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWikiPageUpdateInputIsCopied() {
        final GitLabWikiPageUpdateInput fixture = ModelCatalogFixtures.wikiPageUpdateInput();

        assertThat(GitLabWikiPageUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemAddClosingMergeRequestInputIsCopied() {
        final GitLabWorkItemAddClosingMergeRequestInput fixture =
                ModelCatalogFixtures.workItemAddClosingMergeRequestInput();

        assertThat(GitLabWorkItemAddClosingMergeRequestInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemAddLinkedItemsInputIsCopied() {
        final GitLabWorkItemAddLinkedItemsInput fixture = ModelCatalogFixtures.workItemAddLinkedItemsInput();

        assertThat(GitLabWorkItemAddLinkedItemsInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemAvailabilityToggleInputIsCopied() {
        final GitLabWorkItemAvailabilityToggleInput fixture = ModelCatalogFixtures.workItemAvailabilityToggleInput();

        assertThat(GitLabWorkItemAvailabilityToggleInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemBulkMoveInputIsCopied() {
        final GitLabWorkItemBulkMoveInput fixture = ModelCatalogFixtures.workItemBulkMoveInput();

        assertThat(GitLabWorkItemBulkMoveInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemBulkUpdateInputIsCopied() {
        final GitLabWorkItemBulkUpdateInput fixture = ModelCatalogFixtures.workItemBulkUpdateInput();

        assertThat(GitLabWorkItemBulkUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemConvertInputIsCopied() {
        final GitLabWorkItemConvertInput fixture = ModelCatalogFixtures.workItemConvertInput();

        assertThat(GitLabWorkItemConvertInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemConvertTaskInputIsCopied() {
        final GitLabWorkItemConvertTaskInput fixture = ModelCatalogFixtures.workItemConvertTaskInput();

        assertThat(GitLabWorkItemConvertTaskInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemCreateFromTaskInputIsCopied() {
        final GitLabWorkItemCreateFromTaskInput fixture = ModelCatalogFixtures.workItemCreateFromTaskInput();

        assertThat(GitLabWorkItemCreateFromTaskInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemCreateInputIsCopied() {
        final GitLabWorkItemCreateInput fixture = ModelCatalogFixtures.workItemCreateInput();

        assertThat(GitLabWorkItemCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemDecisionArchiveInputIsCopied() {
        final GitLabWorkItemDecisionArchiveInput fixture = ModelCatalogFixtures.workItemDecisionArchiveInput();

        assertThat(GitLabWorkItemDecisionArchiveInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemDecisionCreateInputIsCopied() {
        final GitLabWorkItemDecisionCreateInput fixture = ModelCatalogFixtures.workItemDecisionCreateInput();

        assertThat(GitLabWorkItemDecisionCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemDecisionDeleteInputIsCopied() {
        final GitLabWorkItemDecisionDeleteInput fixture = ModelCatalogFixtures.workItemDecisionDeleteInput();

        assertThat(GitLabWorkItemDecisionDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemDecisionOptionInputIsCopied() {
        final GitLabWorkItemDecisionOptionInput fixture = ModelCatalogFixtures.workItemDecisionOptionInput();

        assertThat(GitLabWorkItemDecisionOptionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemDecisionOptionUpdateInputIsCopied() {
        final GitLabWorkItemDecisionOptionUpdateInput fixture =
                ModelCatalogFixtures.workItemDecisionOptionUpdateInput();

        assertThat(GitLabWorkItemDecisionOptionUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemDecisionResolutionInputIsCopied() {
        final GitLabWorkItemDecisionResolutionInput fixture = ModelCatalogFixtures.workItemDecisionResolutionInput();

        assertThat(GitLabWorkItemDecisionResolutionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemDecisionResolveInputIsCopied() {
        final GitLabWorkItemDecisionResolveInput fixture = ModelCatalogFixtures.workItemDecisionResolveInput();

        assertThat(GitLabWorkItemDecisionResolveInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemDecisionUpdateInputIsCopied() {
        final GitLabWorkItemDecisionUpdateInput fixture = ModelCatalogFixtures.workItemDecisionUpdateInput();

        assertThat(GitLabWorkItemDecisionUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemDeleteInputIsCopied() {
        final GitLabWorkItemDeleteInput fixture = ModelCatalogFixtures.workItemDeleteInput();

        assertThat(GitLabWorkItemDeleteInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemDescriptionTemplateContentInputIsCopied() {
        final GitLabWorkItemDescriptionTemplateContentInput fixture =
                ModelCatalogFixtures.workItemDescriptionTemplateContentInput();

        assertThat(GitLabWorkItemDescriptionTemplateContentInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemDuoWorkflowLinksFilterIsCopied() {
        final GitLabWorkItemDuoWorkflowLinksFilter fixture = ModelCatalogFixtures.workItemDuoWorkflowLinksFilter();

        assertThat(GitLabWorkItemDuoWorkflowLinksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemEnableAiPlanningInputIsCopied() {
        final GitLabWorkItemEnableAiPlanningInput fixture = ModelCatalogFixtures.workItemEnableAiPlanningInput();

        assertThat(GitLabWorkItemEnableAiPlanningInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemExportInputIsCopied() {
        final GitLabWorkItemExportInput fixture = ModelCatalogFixtures.workItemExportInput();

        assertThat(GitLabWorkItemExportInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemGenerateWorkplanInputIsCopied() {
        final GitLabWorkItemGenerateWorkplanInput fixture = ModelCatalogFixtures.workItemGenerateWorkplanInput();

        assertThat(GitLabWorkItemGenerateWorkplanInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemHierarchyAddChildrenItemsInputIsCopied() {
        final GitLabWorkItemHierarchyAddChildrenItemsInput fixture =
                ModelCatalogFixtures.workItemHierarchyAddChildrenItemsInput();

        assertThat(GitLabWorkItemHierarchyAddChildrenItemsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemReferenceFilterIsCopied() {
        final GitLabWorkItemReferenceFilter fixture = ModelCatalogFixtures.workItemReferenceFilter();

        assertThat(GitLabWorkItemReferenceFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemRelativeDateFiltersInputIsCopied() {
        final GitLabWorkItemRelativeDateFiltersInput fixture = ModelCatalogFixtures.workItemRelativeDateFiltersInput();

        assertThat(GitLabWorkItemRelativeDateFiltersInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemRelativeDateInputIsCopied() {
        final GitLabWorkItemRelativeDateInput fixture = ModelCatalogFixtures.workItemRelativeDateInput();

        assertThat(GitLabWorkItemRelativeDateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemRemoveLinkedItemsInputIsCopied() {
        final GitLabWorkItemRemoveLinkedItemsInput fixture = ModelCatalogFixtures.workItemRemoveLinkedItemsInput();

        assertThat(GitLabWorkItemRemoveLinkedItemsInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemResolveDiscussionsInputIsCopied() {
        final GitLabWorkItemResolveDiscussionsInput fixture = ModelCatalogFixtures.workItemResolveDiscussionsInput();

        assertThat(GitLabWorkItemResolveDiscussionsInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemResolveWorkplanQuestionsInputIsCopied() {
        final GitLabWorkItemResolveWorkplanQuestionsInput fixture =
                ModelCatalogFixtures.workItemResolveWorkplanQuestionsInput();

        assertThat(GitLabWorkItemResolveWorkplanQuestionsInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemResumeWorkplanInputIsCopied() {
        final GitLabWorkItemResumeWorkplanInput fixture = ModelCatalogFixtures.workItemResumeWorkplanInput();

        assertThat(GitLabWorkItemResumeWorkplanInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemSavedViewCreateInputIsCopied() {
        final GitLabWorkItemSavedViewCreateInput fixture = ModelCatalogFixtures.workItemSavedViewCreateInput();

        assertThat(GitLabWorkItemSavedViewCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemSavedViewDeleteInputIsCopied() {
        final GitLabWorkItemSavedViewDeleteInput fixture = ModelCatalogFixtures.workItemSavedViewDeleteInput();

        assertThat(GitLabWorkItemSavedViewDeleteInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemSavedViewFilterInputIsCopied() {
        final GitLabWorkItemSavedViewFilterInput fixture = ModelCatalogFixtures.workItemSavedViewFilterInput();

        assertThat(GitLabWorkItemSavedViewFilterInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemSavedViewNegatedFilterInputIsCopied() {
        final GitLabWorkItemSavedViewNegatedFilterInput fixture =
                ModelCatalogFixtures.workItemSavedViewNegatedFilterInput();

        assertThat(GitLabWorkItemSavedViewNegatedFilterInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemSavedViewReorderInputIsCopied() {
        final GitLabWorkItemSavedViewReorderInput fixture = ModelCatalogFixtures.workItemSavedViewReorderInput();

        assertThat(GitLabWorkItemSavedViewReorderInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemSavedViewSubscribeInputIsCopied() {
        final GitLabWorkItemSavedViewSubscribeInput fixture = ModelCatalogFixtures.workItemSavedViewSubscribeInput();

        assertThat(GitLabWorkItemSavedViewSubscribeInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemSavedViewUnionedFilterInputIsCopied() {
        final GitLabWorkItemSavedViewUnionedFilterInput fixture =
                ModelCatalogFixtures.workItemSavedViewUnionedFilterInput();

        assertThat(GitLabWorkItemSavedViewUnionedFilterInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemSavedViewUnsubscribeInputIsCopied() {
        final GitLabWorkItemSavedViewUnsubscribeInput fixture =
                ModelCatalogFixtures.workItemSavedViewUnsubscribeInput();

        assertThat(GitLabWorkItemSavedViewUnsubscribeInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemSavedViewUpdateInputIsCopied() {
        final GitLabWorkItemSavedViewUpdateInput fixture = ModelCatalogFixtures.workItemSavedViewUpdateInput();

        assertThat(GitLabWorkItemSavedViewUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemSendToSoftwareFactoryInputIsCopied() {
        final GitLabWorkItemSendToSoftwareFactoryInput fixture =
                ModelCatalogFixtures.workItemSendToSoftwareFactoryInput();

        assertThat(GitLabWorkItemSendToSoftwareFactoryInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemSettingsUpdateInputIsCopied() {
        final GitLabWorkItemSettingsUpdateInput fixture = ModelCatalogFixtures.workItemSettingsUpdateInput();

        assertThat(GitLabWorkItemSettingsUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemStatusInputIsCopied() {
        final GitLabWorkItemStatusInput fixture = ModelCatalogFixtures.workItemStatusInput();

        assertThat(GitLabWorkItemStatusInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemSubscribeInputIsCopied() {
        final GitLabWorkItemSubscribeInput fixture = ModelCatalogFixtures.workItemSubscribeInput();

        assertThat(GitLabWorkItemSubscribeInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemTypeCreateInputIsCopied() {
        final GitLabWorkItemTypeCreateInput fixture = ModelCatalogFixtures.workItemTypeCreateInput();

        assertThat(GitLabWorkItemTypeCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemTypeUpdateInputIsCopied() {
        final GitLabWorkItemTypeUpdateInput fixture = ModelCatalogFixtures.workItemTypeUpdateInput();

        assertThat(GitLabWorkItemTypeUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemUpdateInputIsCopied() {
        final GitLabWorkItemUpdateInput fixture = ModelCatalogFixtures.workItemUpdateInput();

        assertThat(GitLabWorkItemUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemUserPreferenceUpdateInputIsCopied() {
        final GitLabWorkItemUserPreferenceUpdateInput fixture =
                ModelCatalogFixtures.workItemUserPreferenceUpdateInput();

        assertThat(GitLabWorkItemUserPreferenceUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetAgentPlanInputIsCopied() {
        final GitLabWorkItemWidgetAgentPlanInput fixture = ModelCatalogFixtures.workItemWidgetAgentPlanInput();

        assertThat(GitLabWorkItemWidgetAgentPlanInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetAssigneesInputIsCopied() {
        final GitLabWorkItemWidgetAssigneesInput fixture = ModelCatalogFixtures.workItemWidgetAssigneesInput();

        assertThat(GitLabWorkItemWidgetAssigneesInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetAwardEmojiUpdateInputIsCopied() {
        final GitLabWorkItemWidgetAwardEmojiUpdateInput fixture =
                ModelCatalogFixtures.workItemWidgetAwardEmojiUpdateInput();

        assertThat(GitLabWorkItemWidgetAwardEmojiUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetColorInputIsCopied() {
        final GitLabWorkItemWidgetColorInput fixture = ModelCatalogFixtures.workItemWidgetColorInput();

        assertThat(GitLabWorkItemWidgetColorInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetCrmContactsCreateInputIsCopied() {
        final GitLabWorkItemWidgetCrmContactsCreateInput fixture =
                ModelCatalogFixtures.workItemWidgetCrmContactsCreateInput();

        assertThat(GitLabWorkItemWidgetCrmContactsCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetCrmContactsUpdateInputIsCopied() {
        final GitLabWorkItemWidgetCrmContactsUpdateInput fixture =
                ModelCatalogFixtures.workItemWidgetCrmContactsUpdateInput();

        assertThat(GitLabWorkItemWidgetCrmContactsUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetCurrentUserTodosCurrentUserTodosFilterIsCopied() {
        final GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilter fixture =
                ModelCatalogFixtures.workItemWidgetCurrentUserTodosCurrentUserTodosFilter();

        assertThat(GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetCurrentUserTodosInputIsCopied() {
        final GitLabWorkItemWidgetCurrentUserTodosInput fixture =
                ModelCatalogFixtures.workItemWidgetCurrentUserTodosInput();

        assertThat(GitLabWorkItemWidgetCurrentUserTodosInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetCustomFieldFilterInputTypeIsCopied() {
        final GitLabWorkItemWidgetCustomFieldFilterInputType fixture =
                ModelCatalogFixtures.workItemWidgetCustomFieldFilterInputType();

        assertThat(GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetCustomFieldValueInputTypeIsCopied() {
        final GitLabWorkItemWidgetCustomFieldValueInputType fixture =
                ModelCatalogFixtures.workItemWidgetCustomFieldValueInputType();

        assertThat(GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetCustomFieldsCustomFieldValuesFilterIsCopied() {
        final GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilter fixture =
                ModelCatalogFixtures.workItemWidgetCustomFieldsCustomFieldValuesFilter();

        assertThat(GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetDecisionLogDecisionsFilterIsCopied() {
        final GitLabWorkItemWidgetDecisionLogDecisionsFilter fixture =
                ModelCatalogFixtures.workItemWidgetDecisionLogDecisionsFilter();

        assertThat(GitLabWorkItemWidgetDecisionLogDecisionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetDescriptionInputIsCopied() {
        final GitLabWorkItemWidgetDescriptionInput fixture = ModelCatalogFixtures.workItemWidgetDescriptionInput();

        assertThat(GitLabWorkItemWidgetDescriptionInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetDevelopmentCreateInputIsCopied() {
        final GitLabWorkItemWidgetDevelopmentCreateInput fixture =
                ModelCatalogFixtures.workItemWidgetDevelopmentCreateInput();

        assertThat(GitLabWorkItemWidgetDevelopmentCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetEscalationPolicyInputIsCopied() {
        final GitLabWorkItemWidgetEscalationPolicyInput fixture =
                ModelCatalogFixtures.workItemWidgetEscalationPolicyInput();

        assertThat(GitLabWorkItemWidgetEscalationPolicyInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetEscalationStatusInputIsCopied() {
        final GitLabWorkItemWidgetEscalationStatusInput fixture =
                ModelCatalogFixtures.workItemWidgetEscalationStatusInput();

        assertThat(GitLabWorkItemWidgetEscalationStatusInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetHealthStatusInputIsCopied() {
        final GitLabWorkItemWidgetHealthStatusInput fixture = ModelCatalogFixtures.workItemWidgetHealthStatusInput();

        assertThat(GitLabWorkItemWidgetHealthStatusInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetHierarchyChildrenFilterIsCopied() {
        final GitLabWorkItemWidgetHierarchyChildrenFilter fixture =
                ModelCatalogFixtures.workItemWidgetHierarchyChildrenFilter();

        assertThat(GitLabWorkItemWidgetHierarchyChildrenFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetHierarchyCreateInputIsCopied() {
        final GitLabWorkItemWidgetHierarchyCreateInput fixture =
                ModelCatalogFixtures.workItemWidgetHierarchyCreateInput();

        assertThat(GitLabWorkItemWidgetHierarchyCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetHierarchyUpdateInputIsCopied() {
        final GitLabWorkItemWidgetHierarchyUpdateInput fixture =
                ModelCatalogFixtures.workItemWidgetHierarchyUpdateInput();

        assertThat(GitLabWorkItemWidgetHierarchyUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetIterationInputIsCopied() {
        final GitLabWorkItemWidgetIterationInput fixture = ModelCatalogFixtures.workItemWidgetIterationInput();

        assertThat(GitLabWorkItemWidgetIterationInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetLabelsCreateInputIsCopied() {
        final GitLabWorkItemWidgetLabelsCreateInput fixture = ModelCatalogFixtures.workItemWidgetLabelsCreateInput();

        assertThat(GitLabWorkItemWidgetLabelsCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetLabelsUpdateInputIsCopied() {
        final GitLabWorkItemWidgetLabelsUpdateInput fixture = ModelCatalogFixtures.workItemWidgetLabelsUpdateInput();

        assertThat(GitLabWorkItemWidgetLabelsUpdateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetLinkedItemsCreateInputIsCopied() {
        final GitLabWorkItemWidgetLinkedItemsCreateInput fixture =
                ModelCatalogFixtures.workItemWidgetLinkedItemsCreateInput();

        assertThat(GitLabWorkItemWidgetLinkedItemsCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetLinkedItemsLinkedItemsFilterIsCopied() {
        final GitLabWorkItemWidgetLinkedItemsLinkedItemsFilter fixture =
                ModelCatalogFixtures.workItemWidgetLinkedItemsLinkedItemsFilter();

        assertThat(GitLabWorkItemWidgetLinkedItemsLinkedItemsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetMilestoneInputIsCopied() {
        final GitLabWorkItemWidgetMilestoneInput fixture = ModelCatalogFixtures.workItemWidgetMilestoneInput();

        assertThat(GitLabWorkItemWidgetMilestoneInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetNotesDiscussionsFilterIsCopied() {
        final GitLabWorkItemWidgetNotesDiscussionsFilter fixture =
                ModelCatalogFixtures.workItemWidgetNotesDiscussionsFilter();

        assertThat(GitLabWorkItemWidgetNotesDiscussionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetNotesInputIsCopied() {
        final GitLabWorkItemWidgetNotesInput fixture = ModelCatalogFixtures.workItemWidgetNotesInput();

        assertThat(GitLabWorkItemWidgetNotesInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetNotesNotesFilterIsCopied() {
        final GitLabWorkItemWidgetNotesNotesFilter fixture = ModelCatalogFixtures.workItemWidgetNotesNotesFilter();

        assertThat(GitLabWorkItemWidgetNotesNotesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetNotificationsUpdateInputIsCopied() {
        final GitLabWorkItemWidgetNotificationsUpdateInput fixture =
                ModelCatalogFixtures.workItemWidgetNotificationsUpdateInput();

        assertThat(GitLabWorkItemWidgetNotificationsUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetProgressInputIsCopied() {
        final GitLabWorkItemWidgetProgressInput fixture = ModelCatalogFixtures.workItemWidgetProgressInput();

        assertThat(GitLabWorkItemWidgetProgressInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetSeverityInputIsCopied() {
        final GitLabWorkItemWidgetSeverityInput fixture = ModelCatalogFixtures.workItemWidgetSeverityInput();

        assertThat(GitLabWorkItemWidgetSeverityInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetStartAndDueDateUpdateInputIsCopied() {
        final GitLabWorkItemWidgetStartAndDueDateUpdateInput fixture =
                ModelCatalogFixtures.workItemWidgetStartAndDueDateUpdateInput();

        assertThat(GitLabWorkItemWidgetStartAndDueDateUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetStatusFilterInputIsCopied() {
        final GitLabWorkItemWidgetStatusFilterInput fixture = ModelCatalogFixtures.workItemWidgetStatusFilterInput();

        assertThat(GitLabWorkItemWidgetStatusFilterInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetStatusInputIsCopied() {
        final GitLabWorkItemWidgetStatusInput fixture = ModelCatalogFixtures.workItemWidgetStatusInput();

        assertThat(GitLabWorkItemWidgetStatusInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetTimeTrackingInputIsCopied() {
        final GitLabWorkItemWidgetTimeTrackingInput fixture = ModelCatalogFixtures.workItemWidgetTimeTrackingInput();

        assertThat(GitLabWorkItemWidgetTimeTrackingInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetTimeTrackingTimelogInputIsCopied() {
        final GitLabWorkItemWidgetTimeTrackingTimelogInput fixture =
                ModelCatalogFixtures.workItemWidgetTimeTrackingTimelogInput();

        assertThat(GitLabWorkItemWidgetTimeTrackingTimelogInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetWeightInputIsCopied() {
        final GitLabWorkItemWidgetWeightInput fixture = ModelCatalogFixtures.workItemWidgetWeightInput();

        assertThat(GitLabWorkItemWidgetWeightInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemWidgetsFilterIsCopied() {
        final GitLabWorkItemWidgetsFilter fixture = ModelCatalogFixtures.workItemWidgetsFilter();

        assertThat(GitLabWorkItemWidgetsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsCsvExportInputIsCopied() {
        final GitLabWorkItemsCsvExportInput fixture = ModelCatalogFixtures.workItemsCsvExportInput();

        assertThat(GitLabWorkItemsCsvExportInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsCsvImportInputIsCopied() {
        final GitLabWorkItemsCsvImportInput fixture = ModelCatalogFixtures.workItemsCsvImportInput();

        assertThat(GitLabWorkItemsCsvImportInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsHierarchyReorderInputIsCopied() {
        final GitLabWorkItemsHierarchyReorderInput fixture = ModelCatalogFixtures.workItemsHierarchyReorderInput();

        assertThat(GitLabWorkItemsHierarchyReorderInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsReorderInputIsCopied() {
        final GitLabWorkItemsReorderInput fixture = ModelCatalogFixtures.workItemsReorderInput();

        assertThat(GitLabWorkItemsReorderInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkforceHierarchyUnitsFilterIsCopied() {
        final GitLabWorkforceHierarchyUnitsFilter fixture = ModelCatalogFixtures.workforceHierarchyUnitsFilter();

        assertThat(GitLabWorkforceHierarchyUnitsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkforceSyncCreateInputIsCopied() {
        final GitLabWorkforceSyncCreateInput fixture = ModelCatalogFixtures.workforceSyncCreateInput();

        assertThat(GitLabWorkforceSyncCreateInputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceCreateInputIsCopied() {
        final GitLabWorkspaceCreateInput fixture = ModelCatalogFixtures.workspaceCreateInput();

        assertThat(GitLabWorkspaceCreateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceUpdateInputIsCopied() {
        final GitLabWorkspaceUpdateInput fixture = ModelCatalogFixtures.workspaceUpdateInput();

        assertThat(GitLabWorkspaceUpdateInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceVariableInputIsCopied() {
        final GitLabWorkspaceVariableInput fixture = ModelCatalogFixtures.workspaceVariableInput();

        assertThat(GitLabWorkspaceVariableInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
