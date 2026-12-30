package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralArtifactFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositorySort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralTrialSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAttributeFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAttributeFilterOperator;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBaseGroupsResolverNegatedParamsBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentTier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoLicensedFeature;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationArtifactCentralRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationCdApplicationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationCdEnvironmentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationClusterAgentFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationOrganizationUsersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationSecurityMetricsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationWorkItemTypesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreActionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectArchived;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRiskScoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrackedContextQuotaSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityLevelsEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabOrganizationSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{"
            + "\"analytics\":{\"agentPlatformCreditsSyncedAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"artifactCentral\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"artifactCentralRepositories\":{\"nodes\": [{\"artifactFilters\": [\"NAME\"]}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"artifactCentralRepository\":{\"artifactFilters\": [\"NAME\"]}" + ","
            + "\"artifactCentralTrial\":{\"expiresOn\": \"2024-05-01\"}" + ","
            + "\"artifactRegistry\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"artifactRegistryRepositories\":{\"nodes\": [{\"artifactFilters\": [\"NAME\"]}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"artifactRegistryRepository\":{\"artifactFilters\": [\"NAME\"]}" + ","
            + "\"artifactRegistryTrial\":{\"expiresOn\": \"2024-05-01\"}" + "," + "\"avatarUrl\":\"x\"" + ","
            + "\"cdApplication\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"cdApplications\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"cdAvailableAgents\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"cdAvailableDeployDrivers\":[\"x\"]" + "," + "\"cdEnvironment\":{\"applicationsCount\": 1}" + ","
            + "\"cdEnvironmentTiers\":[\"DEVELOPMENT\"]" + ","
            + "\"cdEnvironments\":{\"nodes\": [{\"applicationsCount\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"cdRollout\":{\"awaitingApproval\": true}" + ","
            + "\"cdService\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"cdVersionSet\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"description\":\"x\"" + ","
            + "\"descriptionHtml\":\"x\"" + ","
            + "\"groups\":{\"nodes\": [{\"achievementsPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"organizationUsers\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"path\":\"x\"" + "," + "\"policyStore\":{\"actions\": [{\"id\": \"x\"}]}" + ","
            + "\"projects\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"rootPath\":\"x\"" + "," + "\"securityMetrics\":{\"riskScore\": {\"projectCount\": 1}}" + ","
            + "\"securityTrackedContextQuota\":{\"explicitlySet\": true}" + ","
            + "\"softDeletedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"state\":\"UNCONFIRMED\"" + ","
            + "\"userPermissions\":{\"readCiCdAnalytics\": true}" + "," + "\"uuid\":\"x\"" + ","
            + "\"visibility\":\"private\"" + "," + "\"webPath\":\"x\"" + "," + "\"webUrl\":\"x\"" + ","
            + "\"workItemSettings\":{\"customizableTypeVisibility\": true}" + ","
            + "\"workItemTypes\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"workspacesClusterAgents\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabOrganizationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.analytics(GitLabAnalyticsSelector::agentPlatformCreditsSyncedAt));
        values.add(selector.artifactCentral(GitLabArtifactCentralSelector::createdAt));
        values.add(selector.artifactCentralRepositories(
                Paging.first(1),
                GitLabOrganizationArtifactCentralRepositoriesFilterBuilder.builder()
                        .format(GitLabArtifactCentralRepositoryFormat.DOCKER)
                        .formats(List.of(GitLabArtifactCentralRepositoryFormat.DOCKER))
                        .kind(GitLabArtifactCentralRepositoryKind.HOSTED)
                        .kinds(List.of(GitLabArtifactCentralRepositoryKind.HOSTED))
                        .sort(GitLabArtifactCentralRepositorySort.NAME_ASC)
                        .build(),
                GitLabArtifactCentralRepositorySelector::artifactFilters));
        values.add(selector.artifactCentralRepository(
                "x", GitLabArtifactCentralRepositoryDetailsSelector::artifactFilters));
        values.add(selector.artifactCentralTrial(GitLabArtifactCentralTrialSelector::expiresOn));
        values.add(selector.artifactRegistry(GitLabArtifactCentralSelector::createdAt));
        values.add(selector.artifactRegistryRepositories(
                Paging.first(1),
                GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder.builder()
                        .format(GitLabArtifactCentralRepositoryFormat.DOCKER)
                        .formats(List.of(GitLabArtifactCentralRepositoryFormat.DOCKER))
                        .kind(GitLabArtifactCentralRepositoryKind.HOSTED)
                        .kinds(List.of(GitLabArtifactCentralRepositoryKind.HOSTED))
                        .sort(GitLabArtifactCentralRepositorySort.NAME_ASC)
                        .build(),
                GitLabArtifactCentralRepositorySelector::artifactFilters));
        values.add(selector.artifactRegistryRepository(
                "x", GitLabArtifactCentralRepositoryDetailsSelector::artifactFilters));
        values.add(selector.artifactRegistryTrial(GitLabArtifactCentralTrialSelector::expiresOn));
        values.add(selector.avatarUrl());
        values.add(selector.cdApplication("x", GitLabCdApplicationSelector::createdAt));
        values.add(selector.cdApplications(
                Paging.first(1),
                GitLabOrganizationCdApplicationsFilterBuilder.builder()
                        .search("x")
                        .status(GitLabCdApplicationStatus.HEALTHY)
                        .build(),
                GitLabCdApplicationSelector::createdAt));
        values.add(selector.cdAvailableAgents(Paging.first(1), GitLabClusterAgentSelector::createdAt));
        values.add(selector.cdAvailableDeployDrivers());
        values.add(selector.cdEnvironment("x", GitLabCdEnvironmentSelector::applicationsCount));
        values.add(selector.cdEnvironmentTiers());
        values.add(selector.cdEnvironments(
                Paging.first(1),
                GitLabOrganizationCdEnvironmentsFilterBuilder.builder()
                        .tier(GitLabCdEnvironmentTier.DEVELOPMENT)
                        .search("x")
                        .applicationId("x")
                        .status(GitLabCdEnvironmentStatus.HEALTHY)
                        .build(),
                GitLabCdEnvironmentSelector::applicationsCount));
        values.add(selector.cdRollout("x", GitLabCdRolloutSelector::awaitingApproval));
        values.add(selector.cdService("x", GitLabCdServiceSelector::createdAt));
        values.add(selector.cdVersionSet("x", GitLabCdVersionSetSelector::createdAt));
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.groups(
                Paging.first(1),
                GitLabOrganizationGroupsFilterBuilder.builder()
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
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.organizationUsers(
                Paging.first(1),
                GitLabOrganizationOrganizationUsersFilterBuilder.builder()
                        .search("x")
                        .build(),
                GitLabOrganizationUserSelector::id));
        values.add(selector.path());
        values.add(selector.policyStore(child -> child.actions(GitLabPolicyStoreActionSelector::id)));
        values.add(selector.projects(
                Paging.first(1),
                GitLabOrganizationProjectsFilterBuilder.builder()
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
                        .includeLinkedGroup(true)
                        .build(),
                GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.rootPath());
        values.add(selector.securityMetrics(
                GitLabOrganizationSecurityMetricsFilterBuilder.builder()
                        .projectId(List.of("x"))
                        .reportType(List.of(GitLabVulnerabilityReportType.SAST))
                        .securityAttributesFilters(List.of(GitLabAttributeFilterInputBuilder.builder()
                                .operator(GitLabAttributeFilterOperator.IS_ONE_OF)
                                .attributes(List.of("x"))
                                .build()))
                        .trackedRefIds(List.of("x"))
                        .build(),
                child -> child.riskScore(GitLabRiskScoreSelector::projectCount)));
        values.add(selector.securityTrackedContextQuota(GitLabSecurityTrackedContextQuotaSelector::explicitlySet));
        values.add(selector.softDeletedAt());
        values.add(selector.state());
        values.add(selector.userPermissions(GitLabOrganizationPermissionsSelector::readCiCdAnalytics));
        values.add(selector.uuid());
        values.add(selector.visibility());
        values.add(selector.webPath());
        values.add(selector.webUrl());
        values.add(selector.workItemSettings(GitLabWorkItemSettingsSelector::customizableTypeVisibility));
        values.add(selector.workItemTypes(
                Paging.first(1),
                GitLabOrganizationWorkItemTypesFilterBuilder.builder()
                        .name(GitLabIssueType.ISSUE)
                        .onlyAvailable(true)
                        .build(),
                GitLabWorkItemTypeSelector::archived));
        values.add(selector.workspacesClusterAgents(
                GitLabOrganizationClusterAgentFilter.DIRECTLY_MAPPED,
                Paging.first(1),
                GitLabClusterAgentSelector::createdAt));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabOrganizationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.artifactCentralRepositories(
                Paging.first(1), GitLabArtifactCentralRepositorySelector::artifactFilters));
        values.add(selector.artifactRegistryRepositories(
                Paging.first(1), GitLabArtifactCentralRepositorySelector::artifactFilters));
        values.add(selector.cdApplications(Paging.first(1), GitLabCdApplicationSelector::createdAt));
        values.add(selector.cdEnvironments(Paging.first(1), GitLabCdEnvironmentSelector::applicationsCount));
        values.add(selector.groups(Paging.first(1), GitLabGroupSelector::achievementsPath));
        values.add(selector.organizationUsers(Paging.first(1), GitLabOrganizationUserSelector::id));
        values.add(selector.projects(Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.securityMetrics(child -> child.riskScore(GitLabRiskScoreSelector::projectCount)));
        values.add(selector.workItemTypes(Paging.first(1), GitLabWorkItemTypeSelector::archived));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrganizationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabOrganizationSelectorImpl::new, GitLabOrganizationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(List.of(GitLabArtifactCentralArtifactFilter.NAME)), false, null),
                        List.of(GitLabArtifactCentralArtifactFilter.NAME),
                        LocalDate.of(2024, 5, 1),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(List.of(GitLabArtifactCentralArtifactFilter.NAME)), false, null),
                        List.of(GitLabArtifactCentralArtifactFilter.NAME),
                        LocalDate.of(2024, 5, 1),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        List.of("x"),
                        1,
                        List.of(GitLabCdEnvironmentTier.DEVELOPMENT),
                        new Connection<>(List.of(1), false, null),
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        List.of("x"),
                        new Connection<>(List.of(1.5), false, null),
                        "x",
                        1,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabOrganizationState.UNCONFIRMED,
                        true,
                        "x",
                        GitLabOrganizationVisibility.PRIVATE,
                        "x",
                        "x",
                        true,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabOrganizationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrganizationSelectorImpl::new,
                GitLabOrganizationSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(List.of(GitLabArtifactCentralArtifactFilter.NAME)), false, null),
                        new Connection<>(List.of(List.of(GitLabArtifactCentralArtifactFilter.NAME)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        1,
                        new Connection<>(List.of(true), false, null));
    }
}
