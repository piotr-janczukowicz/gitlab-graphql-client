package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAbuseReportUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAchievementUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementMetricImageUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAppearanceUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBulkImportExportUploadUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiSecureFileRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyListExportPartUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyListExportUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxyBlobRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxyManifestRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignManagementActionUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignManagementRepositoryRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsSessionFileRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeAbuseReportUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeAchievementUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeAppearanceUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeCiSecureFileRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeContainerRepositoryRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDependencyListExportPartUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDependencyListExportUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDependencyProxyBlobRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDependencyProxyManifestRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDesignManagementActionUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDesignManagementRepositoryRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeGroupUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeGroupWikiRepositoryRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeImportExportUploadUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeIssuableMetricImageUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeJobArtifactRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeLfsObjectRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeMergeRequestDiffRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeOrganizationDetailUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePackageFileRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePackagesNugetSymbolRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePagesDeploymentRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePersonalSnippetUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePipelineArtifactRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeProjectRepositoryRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeProjectTopicUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeProjectUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeProjectWikiRepositoryRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeSnippetRepositoryRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeTerraformStateVersionRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeUserUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeVulnerabilityArchiveExportUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeVulnerabilityExportPartUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeVulnerabilityExportUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeVulnerabilityRemediationUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoRegistrySort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupWikiRepositoryRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportExportUploadUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableMetricImageUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJobArtifactRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLfsObjectRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestDiffRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationDetailUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageFileRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesDebianProjectComponentFileRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesHelmMetadataCacheRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesNugetSymbolRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPagesDeploymentRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPersonalSnippetUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineArtifactRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectImportExportRelationExportUploadUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectRepositoryRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectTopicUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectWikiRepositoryRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReplicationStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSnippetRepositoryRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateVersionRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserPermissionExportUploadUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVerificationStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityArchiveExportUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityExportPartUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityExportUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityRemediationUploadRegistrySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabGeoNodeSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"abuseReportUploadRegistries\":{\"nodes\": [{\"abuseReportUploadId\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"achievementUploadRegistries\":{\"nodes\": [{\"achievementUploadId\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"alertManagementMetricImageUploadRegistries\":{\"nodes\": [{\"alertManagementMetricImageUploadId\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"appearanceUploadRegistries\":{\"nodes\": [{\"appearanceUploadId\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"bulkImportExportUploadUploadRegistries\":{\"nodes\": [{\"bulkImportExportUploadUploadId\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"checksumMismatchReportThreshold\":1" + "," + "\"checksumMismatchSelfHealCooldownMinutes\":1"
            + ","
            + "\"ciSecureFileRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"containerRepositoriesMaxCapacity\":1" + ","
            + "\"containerRepositoryRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"dependencyListExportPartUploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"dependencyListExportUploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"dependencyProxyBlobRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"dependencyProxyManifestRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"designManagementActionUploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"designManagementRepositoryRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"duoWorkflowsSessionFileRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"enabled\":true" + "," + "\"filesMaxCapacity\":1" + ","
            + "\"groupUploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"groupWikiRepositoryRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + ","
            + "\"importExportUploadUploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"internalUrl\":\"x\"" + ","
            + "\"issuableMetricImageUploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"jobArtifactRegistries\":{\"nodes\": [{\"artifactId\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"lfsObjectRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"mergeRequestDiffRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"minimumReverificationInterval\":1" + "," + "\"name\":\"x\"" + ","
            + "\"organizationDetailUploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"packageFileRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"packagesDebianProjectComponentFileRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"packagesHelmMetadataCacheRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"packagesNugetSymbolRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pagesDeploymentRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"personalSnippetUploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pipelineArtifactRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"primary\":true" + ","
            + "\"projectImportExportRelationExportUploadUploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"projectRepositoryRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"projectTopicUploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"projectUploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"projectWikiRepositoryRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"reposMaxCapacity\":1" + ","
            + "\"selectiveSyncNamespaces\":{\"nodes\": [{\"achievementsPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"selectiveSyncShards\":[\"x\"]" + "," + "\"selectiveSyncType\":\"x\"" + ","
            + "\"snippetRepositoryRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"syncObjectStorage\":true" + ","
            + "\"terraformStateVersionRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"uploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"url\":\"x\"" + ","
            + "\"userPermissionExportUploadUploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"userUploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"verificationMaxCapacity\":1" + ","
            + "\"vulnerabilityArchiveExportUploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"vulnerabilityExportPartUploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"vulnerabilityExportUploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"vulnerabilityRemediationUploadRegistries\":{\"nodes\": [{\"checksumMismatch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitLabGeoNodeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.abuseReportUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeAbuseReportUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabAbuseReportUploadRegistrySelector::abuseReportUploadId));
        values.add(selector.achievementUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeAchievementUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabAchievementUploadRegistrySelector::achievementUploadId));
        values.add(selector.alertManagementMetricImageUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabAlertManagementMetricImageUploadRegistrySelector::alertManagementMetricImageUploadId));
        values.add(selector.appearanceUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeAppearanceUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabAppearanceUploadRegistrySelector::appearanceUploadId));
        values.add(selector.bulkImportExportUploadUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabBulkImportExportUploadUploadRegistrySelector::bulkImportExportUploadUploadId));
        values.add(selector.checksumMismatchReportThreshold());
        values.add(selector.checksumMismatchSelfHealCooldownMinutes());
        values.add(selector.ciSecureFileRegistries(
                Paging.first(1),
                GitLabGeoNodeCiSecureFileRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabCiSecureFileRegistrySelector::checksumMismatch));
        values.add(selector.containerRepositoriesMaxCapacity());
        values.add(selector.containerRepositoryRegistries(
                Paging.first(1),
                GitLabGeoNodeContainerRepositoryRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabContainerRepositoryRegistrySelector::checksumMismatch));
        values.add(selector.dependencyListExportPartUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeDependencyListExportPartUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabDependencyListExportPartUploadRegistrySelector::checksumMismatch));
        values.add(selector.dependencyListExportUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeDependencyListExportUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabDependencyListExportUploadRegistrySelector::checksumMismatch));
        values.add(selector.dependencyProxyBlobRegistries(
                Paging.first(1),
                GitLabGeoNodeDependencyProxyBlobRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabDependencyProxyBlobRegistrySelector::checksumMismatch));
        values.add(selector.dependencyProxyManifestRegistries(
                Paging.first(1),
                GitLabGeoNodeDependencyProxyManifestRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabDependencyProxyManifestRegistrySelector::checksumMismatch));
        values.add(selector.designManagementActionUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeDesignManagementActionUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabDesignManagementActionUploadRegistrySelector::checksumMismatch));
        values.add(selector.designManagementRepositoryRegistries(
                Paging.first(1),
                GitLabGeoNodeDesignManagementRepositoryRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabDesignManagementRepositoryRegistrySelector::checksumMismatch));
        values.add(selector.duoWorkflowsSessionFileRegistries(
                Paging.first(1),
                GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabDuoWorkflowsSessionFileRegistrySelector::checksumMismatch));
        values.add(selector.enabled());
        values.add(selector.filesMaxCapacity());
        values.add(selector.groupUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeGroupUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabGroupUploadRegistrySelector::checksumMismatch));
        values.add(selector.groupWikiRepositoryRegistries(
                Paging.first(1),
                GitLabGeoNodeGroupWikiRepositoryRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabGroupWikiRepositoryRegistrySelector::checksumMismatch));
        values.add(selector.id());
        values.add(selector.importExportUploadUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeImportExportUploadUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabImportExportUploadUploadRegistrySelector::checksumMismatch));
        values.add(selector.internalUrl());
        values.add(selector.issuableMetricImageUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeIssuableMetricImageUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabIssuableMetricImageUploadRegistrySelector::checksumMismatch));
        values.add(selector.jobArtifactRegistries(
                Paging.first(1),
                GitLabGeoNodeJobArtifactRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabJobArtifactRegistrySelector::artifactId));
        values.add(selector.lfsObjectRegistries(
                Paging.first(1),
                GitLabGeoNodeLfsObjectRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabLfsObjectRegistrySelector::checksumMismatch));
        values.add(selector.mergeRequestDiffRegistries(
                Paging.first(1),
                GitLabGeoNodeMergeRequestDiffRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabMergeRequestDiffRegistrySelector::checksumMismatch));
        values.add(selector.minimumReverificationInterval());
        values.add(selector.name());
        values.add(selector.organizationDetailUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeOrganizationDetailUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabOrganizationDetailUploadRegistrySelector::checksumMismatch));
        values.add(selector.packageFileRegistries(
                Paging.first(1),
                GitLabGeoNodePackageFileRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabPackageFileRegistrySelector::checksumMismatch));
        values.add(selector.packagesDebianProjectComponentFileRegistries(
                Paging.first(1),
                GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabPackagesDebianProjectComponentFileRegistrySelector::checksumMismatch));
        values.add(selector.packagesHelmMetadataCacheRegistries(
                Paging.first(1),
                GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabPackagesHelmMetadataCacheRegistrySelector::checksumMismatch));
        values.add(selector.packagesNugetSymbolRegistries(
                Paging.first(1),
                GitLabGeoNodePackagesNugetSymbolRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabPackagesNugetSymbolRegistrySelector::checksumMismatch));
        values.add(selector.pagesDeploymentRegistries(
                Paging.first(1),
                GitLabGeoNodePagesDeploymentRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabPagesDeploymentRegistrySelector::checksumMismatch));
        values.add(selector.personalSnippetUploadRegistries(
                Paging.first(1),
                GitLabGeoNodePersonalSnippetUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabPersonalSnippetUploadRegistrySelector::checksumMismatch));
        values.add(selector.pipelineArtifactRegistries(
                Paging.first(1),
                GitLabGeoNodePipelineArtifactRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabPipelineArtifactRegistrySelector::checksumMismatch));
        values.add(selector.primary());
        values.add(selector.projectImportExportRelationExportUploadUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabProjectImportExportRelationExportUploadUploadRegistrySelector::checksumMismatch));
        values.add(selector.projectRepositoryRegistries(
                Paging.first(1),
                GitLabGeoNodeProjectRepositoryRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabProjectRepositoryRegistrySelector::checksumMismatch));
        values.add(selector.projectTopicUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeProjectTopicUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabProjectTopicUploadRegistrySelector::checksumMismatch));
        values.add(selector.projectUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeProjectUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabProjectUploadRegistrySelector::checksumMismatch));
        values.add(selector.projectWikiRepositoryRegistries(
                Paging.first(1),
                GitLabGeoNodeProjectWikiRepositoryRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabProjectWikiRepositoryRegistrySelector::checksumMismatch));
        values.add(selector.reposMaxCapacity());
        values.add(selector.selectiveSyncNamespaces(Paging.first(1), GitLabNamespaceSelector::achievementsPath));
        values.add(selector.selectiveSyncShards());
        values.add(selector.selectiveSyncType());
        values.add(selector.snippetRepositoryRegistries(
                Paging.first(1),
                GitLabGeoNodeSnippetRepositoryRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabSnippetRepositoryRegistrySelector::checksumMismatch));
        values.add(selector.syncObjectStorage());
        values.add(selector.terraformStateVersionRegistries(
                Paging.first(1),
                GitLabGeoNodeTerraformStateVersionRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabTerraformStateVersionRegistrySelector::checksumMismatch));
        values.add(selector.uploadRegistries(
                Paging.first(1),
                GitLabGeoNodeUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabUploadRegistrySelector::checksumMismatch));
        values.add(selector.url());
        values.add(selector.userPermissionExportUploadUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabUserPermissionExportUploadUploadRegistrySelector::checksumMismatch));
        values.add(selector.userUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeUserUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabUserUploadRegistrySelector::checksumMismatch));
        values.add(selector.verificationMaxCapacity());
        values.add(selector.vulnerabilityArchiveExportUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeVulnerabilityArchiveExportUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabVulnerabilityArchiveExportUploadRegistrySelector::checksumMismatch));
        values.add(selector.vulnerabilityExportPartUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeVulnerabilityExportPartUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabVulnerabilityExportPartUploadRegistrySelector::checksumMismatch));
        values.add(selector.vulnerabilityExportUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeVulnerabilityExportUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabVulnerabilityExportUploadRegistrySelector::checksumMismatch));
        values.add(selector.vulnerabilityRemediationUploadRegistries(
                Paging.first(1),
                GitLabGeoNodeVulnerabilityRemediationUploadRegistriesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .replicationState(GitLabReplicationStateEnum.PENDING)
                        .verificationState(GitLabVerificationStateEnum.PENDING)
                        .keyword("x")
                        .sort(GitLabGeoRegistrySort.ID_ASC)
                        .build(),
                GitLabVulnerabilityRemediationUploadRegistrySelector::checksumMismatch));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabGeoNodeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.abuseReportUploadRegistries(
                Paging.first(1), GitLabAbuseReportUploadRegistrySelector::abuseReportUploadId));
        values.add(selector.achievementUploadRegistries(
                Paging.first(1), GitLabAchievementUploadRegistrySelector::achievementUploadId));
        values.add(selector.alertManagementMetricImageUploadRegistries(
                Paging.first(1),
                GitLabAlertManagementMetricImageUploadRegistrySelector::alertManagementMetricImageUploadId));
        values.add(selector.appearanceUploadRegistries(
                Paging.first(1), GitLabAppearanceUploadRegistrySelector::appearanceUploadId));
        values.add(selector.bulkImportExportUploadUploadRegistries(
                Paging.first(1), GitLabBulkImportExportUploadUploadRegistrySelector::bulkImportExportUploadUploadId));
        values.add(
                selector.ciSecureFileRegistries(Paging.first(1), GitLabCiSecureFileRegistrySelector::checksumMismatch));
        values.add(selector.containerRepositoryRegistries(
                Paging.first(1), GitLabContainerRepositoryRegistrySelector::checksumMismatch));
        values.add(selector.dependencyListExportPartUploadRegistries(
                Paging.first(1), GitLabDependencyListExportPartUploadRegistrySelector::checksumMismatch));
        values.add(selector.dependencyListExportUploadRegistries(
                Paging.first(1), GitLabDependencyListExportUploadRegistrySelector::checksumMismatch));
        values.add(selector.dependencyProxyBlobRegistries(
                Paging.first(1), GitLabDependencyProxyBlobRegistrySelector::checksumMismatch));
        values.add(selector.dependencyProxyManifestRegistries(
                Paging.first(1), GitLabDependencyProxyManifestRegistrySelector::checksumMismatch));
        values.add(selector.designManagementActionUploadRegistries(
                Paging.first(1), GitLabDesignManagementActionUploadRegistrySelector::checksumMismatch));
        values.add(selector.designManagementRepositoryRegistries(
                Paging.first(1), GitLabDesignManagementRepositoryRegistrySelector::checksumMismatch));
        values.add(selector.duoWorkflowsSessionFileRegistries(
                Paging.first(1), GitLabDuoWorkflowsSessionFileRegistrySelector::checksumMismatch));
        values.add(
                selector.groupUploadRegistries(Paging.first(1), GitLabGroupUploadRegistrySelector::checksumMismatch));
        values.add(selector.groupWikiRepositoryRegistries(
                Paging.first(1), GitLabGroupWikiRepositoryRegistrySelector::checksumMismatch));
        values.add(selector.importExportUploadUploadRegistries(
                Paging.first(1), GitLabImportExportUploadUploadRegistrySelector::checksumMismatch));
        values.add(selector.issuableMetricImageUploadRegistries(
                Paging.first(1), GitLabIssuableMetricImageUploadRegistrySelector::checksumMismatch));
        values.add(selector.jobArtifactRegistries(Paging.first(1), GitLabJobArtifactRegistrySelector::artifactId));
        values.add(selector.lfsObjectRegistries(Paging.first(1), GitLabLfsObjectRegistrySelector::checksumMismatch));
        values.add(selector.mergeRequestDiffRegistries(
                Paging.first(1), GitLabMergeRequestDiffRegistrySelector::checksumMismatch));
        values.add(selector.organizationDetailUploadRegistries(
                Paging.first(1), GitLabOrganizationDetailUploadRegistrySelector::checksumMismatch));
        values.add(
                selector.packageFileRegistries(Paging.first(1), GitLabPackageFileRegistrySelector::checksumMismatch));
        values.add(selector.packagesDebianProjectComponentFileRegistries(
                Paging.first(1), GitLabPackagesDebianProjectComponentFileRegistrySelector::checksumMismatch));
        values.add(selector.packagesHelmMetadataCacheRegistries(
                Paging.first(1), GitLabPackagesHelmMetadataCacheRegistrySelector::checksumMismatch));
        values.add(selector.packagesNugetSymbolRegistries(
                Paging.first(1), GitLabPackagesNugetSymbolRegistrySelector::checksumMismatch));
        values.add(selector.pagesDeploymentRegistries(
                Paging.first(1), GitLabPagesDeploymentRegistrySelector::checksumMismatch));
        values.add(selector.personalSnippetUploadRegistries(
                Paging.first(1), GitLabPersonalSnippetUploadRegistrySelector::checksumMismatch));
        values.add(selector.pipelineArtifactRegistries(
                Paging.first(1), GitLabPipelineArtifactRegistrySelector::checksumMismatch));
        values.add(selector.projectImportExportRelationExportUploadUploadRegistries(
                Paging.first(1),
                GitLabProjectImportExportRelationExportUploadUploadRegistrySelector::checksumMismatch));
        values.add(selector.projectRepositoryRegistries(
                Paging.first(1), GitLabProjectRepositoryRegistrySelector::checksumMismatch));
        values.add(selector.projectTopicUploadRegistries(
                Paging.first(1), GitLabProjectTopicUploadRegistrySelector::checksumMismatch));
        values.add(selector.projectUploadRegistries(
                Paging.first(1), GitLabProjectUploadRegistrySelector::checksumMismatch));
        values.add(selector.projectWikiRepositoryRegistries(
                Paging.first(1), GitLabProjectWikiRepositoryRegistrySelector::checksumMismatch));
        values.add(selector.snippetRepositoryRegistries(
                Paging.first(1), GitLabSnippetRepositoryRegistrySelector::checksumMismatch));
        values.add(selector.terraformStateVersionRegistries(
                Paging.first(1), GitLabTerraformStateVersionRegistrySelector::checksumMismatch));
        values.add(selector.uploadRegistries(Paging.first(1), GitLabUploadRegistrySelector::checksumMismatch));
        values.add(selector.userPermissionExportUploadUploadRegistries(
                Paging.first(1), GitLabUserPermissionExportUploadUploadRegistrySelector::checksumMismatch));
        values.add(selector.userUploadRegistries(Paging.first(1), GitLabUserUploadRegistrySelector::checksumMismatch));
        values.add(selector.vulnerabilityArchiveExportUploadRegistries(
                Paging.first(1), GitLabVulnerabilityArchiveExportUploadRegistrySelector::checksumMismatch));
        values.add(selector.vulnerabilityExportPartUploadRegistries(
                Paging.first(1), GitLabVulnerabilityExportPartUploadRegistrySelector::checksumMismatch));
        values.add(selector.vulnerabilityExportUploadRegistries(
                Paging.first(1), GitLabVulnerabilityExportUploadRegistrySelector::checksumMismatch));
        values.add(selector.vulnerabilityRemediationUploadRegistries(
                Paging.first(1), GitLabVulnerabilityRemediationUploadRegistrySelector::checksumMismatch));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGeoNodeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabGeoNodeSelectorImpl::new, GitLabGeoNodeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        1,
                        1,
                        new Connection<>(List.of(true), false, null),
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        true,
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        new Connection<>(List.of(true), false, null),
                        "x",
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        1,
                        "x",
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        1,
                        new Connection<>(List.of("x"), false, null),
                        List.of("x"),
                        "x",
                        new Connection<>(List.of(true), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabGeoNodeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabGeoNodeSelectorImpl::new, GitLabGeoNodeSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null));
    }
}
