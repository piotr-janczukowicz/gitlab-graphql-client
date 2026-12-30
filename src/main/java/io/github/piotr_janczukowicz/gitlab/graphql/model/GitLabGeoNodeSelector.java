package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabGeoNodeSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> abuseReportUploadRegistries(
            Paging paging,
            GitLabGeoNodeAbuseReportUploadRegistriesFilter filter,
            Function<GitLabAbuseReportUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> abuseReportUploadRegistries(
            Paging paging, Function<GitLabAbuseReportUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> achievementUploadRegistries(
            Paging paging,
            GitLabGeoNodeAchievementUploadRegistriesFilter filter,
            Function<GitLabAchievementUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> achievementUploadRegistries(
            Paging paging, Function<GitLabAchievementUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> alertManagementMetricImageUploadRegistries(
            Paging paging,
            GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilter filter,
            Function<GitLabAlertManagementMetricImageUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> alertManagementMetricImageUploadRegistries(
            Paging paging, Function<GitLabAlertManagementMetricImageUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> appearanceUploadRegistries(
            Paging paging,
            GitLabGeoNodeAppearanceUploadRegistriesFilter filter,
            Function<GitLabAppearanceUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> appearanceUploadRegistries(
            Paging paging, Function<GitLabAppearanceUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> bulkImportExportUploadUploadRegistries(
            Paging paging,
            GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilter filter,
            Function<GitLabBulkImportExportUploadUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> bulkImportExportUploadUploadRegistries(
            Paging paging, Function<GitLabBulkImportExportUploadUploadRegistrySelector, R> selection);

    @Nullable Integer checksumMismatchReportThreshold();

    @Nullable Integer checksumMismatchSelfHealCooldownMinutes();

    <R extends @Nullable Object> Connection<R> ciSecureFileRegistries(
            Paging paging,
            GitLabGeoNodeCiSecureFileRegistriesFilter filter,
            Function<GitLabCiSecureFileRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> ciSecureFileRegistries(
            Paging paging, Function<GitLabCiSecureFileRegistrySelector, R> selection);

    @Nullable Integer containerRepositoriesMaxCapacity();

    <R extends @Nullable Object> Connection<R> containerRepositoryRegistries(
            Paging paging,
            GitLabGeoNodeContainerRepositoryRegistriesFilter filter,
            Function<GitLabContainerRepositoryRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> containerRepositoryRegistries(
            Paging paging, Function<GitLabContainerRepositoryRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> dependencyListExportPartUploadRegistries(
            Paging paging,
            GitLabGeoNodeDependencyListExportPartUploadRegistriesFilter filter,
            Function<GitLabDependencyListExportPartUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> dependencyListExportPartUploadRegistries(
            Paging paging, Function<GitLabDependencyListExportPartUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> dependencyListExportUploadRegistries(
            Paging paging,
            GitLabGeoNodeDependencyListExportUploadRegistriesFilter filter,
            Function<GitLabDependencyListExportUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> dependencyListExportUploadRegistries(
            Paging paging, Function<GitLabDependencyListExportUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> dependencyProxyBlobRegistries(
            Paging paging,
            GitLabGeoNodeDependencyProxyBlobRegistriesFilter filter,
            Function<GitLabDependencyProxyBlobRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> dependencyProxyBlobRegistries(
            Paging paging, Function<GitLabDependencyProxyBlobRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> dependencyProxyManifestRegistries(
            Paging paging,
            GitLabGeoNodeDependencyProxyManifestRegistriesFilter filter,
            Function<GitLabDependencyProxyManifestRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> dependencyProxyManifestRegistries(
            Paging paging, Function<GitLabDependencyProxyManifestRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> designManagementActionUploadRegistries(
            Paging paging,
            GitLabGeoNodeDesignManagementActionUploadRegistriesFilter filter,
            Function<GitLabDesignManagementActionUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> designManagementActionUploadRegistries(
            Paging paging, Function<GitLabDesignManagementActionUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> designManagementRepositoryRegistries(
            Paging paging,
            GitLabGeoNodeDesignManagementRepositoryRegistriesFilter filter,
            Function<GitLabDesignManagementRepositoryRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> designManagementRepositoryRegistries(
            Paging paging, Function<GitLabDesignManagementRepositoryRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> duoWorkflowsSessionFileRegistries(
            Paging paging,
            GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilter filter,
            Function<GitLabDuoWorkflowsSessionFileRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> duoWorkflowsSessionFileRegistries(
            Paging paging, Function<GitLabDuoWorkflowsSessionFileRegistrySelector, R> selection);

    @Nullable Boolean enabled();

    @Nullable Integer filesMaxCapacity();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> groupUploadRegistries(
            Paging paging,
            GitLabGeoNodeGroupUploadRegistriesFilter filter,
            Function<GitLabGroupUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> groupUploadRegistries(
            Paging paging, Function<GitLabGroupUploadRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> groupWikiRepositoryRegistries(
            Paging paging,
            GitLabGeoNodeGroupWikiRepositoryRegistriesFilter filter,
            Function<GitLabGroupWikiRepositoryRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> groupWikiRepositoryRegistries(
            Paging paging, Function<GitLabGroupWikiRepositoryRegistrySelector, R> selection);

    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> importExportUploadUploadRegistries(
            Paging paging,
            GitLabGeoNodeImportExportUploadUploadRegistriesFilter filter,
            Function<GitLabImportExportUploadUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> importExportUploadUploadRegistries(
            Paging paging, Function<GitLabImportExportUploadUploadRegistrySelector, R> selection);

    @Nullable String internalUrl();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> issuableMetricImageUploadRegistries(
            Paging paging,
            GitLabGeoNodeIssuableMetricImageUploadRegistriesFilter filter,
            Function<GitLabIssuableMetricImageUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> issuableMetricImageUploadRegistries(
            Paging paging, Function<GitLabIssuableMetricImageUploadRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> jobArtifactRegistries(
            Paging paging,
            GitLabGeoNodeJobArtifactRegistriesFilter filter,
            Function<GitLabJobArtifactRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> jobArtifactRegistries(
            Paging paging, Function<GitLabJobArtifactRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> lfsObjectRegistries(
            Paging paging,
            GitLabGeoNodeLfsObjectRegistriesFilter filter,
            Function<GitLabLfsObjectRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> lfsObjectRegistries(
            Paging paging, Function<GitLabLfsObjectRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> mergeRequestDiffRegistries(
            Paging paging,
            GitLabGeoNodeMergeRequestDiffRegistriesFilter filter,
            Function<GitLabMergeRequestDiffRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> mergeRequestDiffRegistries(
            Paging paging, Function<GitLabMergeRequestDiffRegistrySelector, R> selection);

    @Nullable Integer minimumReverificationInterval();

    @Nullable String name();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> organizationDetailUploadRegistries(
            Paging paging,
            GitLabGeoNodeOrganizationDetailUploadRegistriesFilter filter,
            Function<GitLabOrganizationDetailUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> organizationDetailUploadRegistries(
            Paging paging, Function<GitLabOrganizationDetailUploadRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> packageFileRegistries(
            Paging paging,
            GitLabGeoNodePackageFileRegistriesFilter filter,
            Function<GitLabPackageFileRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> packageFileRegistries(
            Paging paging, Function<GitLabPackageFileRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> packagesDebianProjectComponentFileRegistries(
            Paging paging,
            GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilter filter,
            Function<GitLabPackagesDebianProjectComponentFileRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> packagesDebianProjectComponentFileRegistries(
            Paging paging, Function<GitLabPackagesDebianProjectComponentFileRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> packagesHelmMetadataCacheRegistries(
            Paging paging,
            GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilter filter,
            Function<GitLabPackagesHelmMetadataCacheRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> packagesHelmMetadataCacheRegistries(
            Paging paging, Function<GitLabPackagesHelmMetadataCacheRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> packagesNugetSymbolRegistries(
            Paging paging,
            GitLabGeoNodePackagesNugetSymbolRegistriesFilter filter,
            Function<GitLabPackagesNugetSymbolRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> packagesNugetSymbolRegistries(
            Paging paging, Function<GitLabPackagesNugetSymbolRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pagesDeploymentRegistries(
            Paging paging,
            GitLabGeoNodePagesDeploymentRegistriesFilter filter,
            Function<GitLabPagesDeploymentRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pagesDeploymentRegistries(
            Paging paging, Function<GitLabPagesDeploymentRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> personalSnippetUploadRegistries(
            Paging paging,
            GitLabGeoNodePersonalSnippetUploadRegistriesFilter filter,
            Function<GitLabPersonalSnippetUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> personalSnippetUploadRegistries(
            Paging paging, Function<GitLabPersonalSnippetUploadRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineArtifactRegistries(
            Paging paging,
            GitLabGeoNodePipelineArtifactRegistriesFilter filter,
            Function<GitLabPipelineArtifactRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineArtifactRegistries(
            Paging paging, Function<GitLabPipelineArtifactRegistrySelector, R> selection);

    @Nullable Boolean primary();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> projectImportExportRelationExportUploadUploadRegistries(
            Paging paging,
            GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilter filter,
            Function<GitLabProjectImportExportRelationExportUploadUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> projectImportExportRelationExportUploadUploadRegistries(
            Paging paging, Function<GitLabProjectImportExportRelationExportUploadUploadRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> projectRepositoryRegistries(
            Paging paging,
            GitLabGeoNodeProjectRepositoryRegistriesFilter filter,
            Function<GitLabProjectRepositoryRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> projectRepositoryRegistries(
            Paging paging, Function<GitLabProjectRepositoryRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> projectTopicUploadRegistries(
            Paging paging,
            GitLabGeoNodeProjectTopicUploadRegistriesFilter filter,
            Function<GitLabProjectTopicUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> projectTopicUploadRegistries(
            Paging paging, Function<GitLabProjectTopicUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> projectUploadRegistries(
            Paging paging,
            GitLabGeoNodeProjectUploadRegistriesFilter filter,
            Function<GitLabProjectUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> projectUploadRegistries(
            Paging paging, Function<GitLabProjectUploadRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> projectWikiRepositoryRegistries(
            Paging paging,
            GitLabGeoNodeProjectWikiRepositoryRegistriesFilter filter,
            Function<GitLabProjectWikiRepositoryRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> projectWikiRepositoryRegistries(
            Paging paging, Function<GitLabProjectWikiRepositoryRegistrySelector, R> selection);

    @Nullable Integer reposMaxCapacity();

    <R extends @Nullable Object> Connection<R> selectiveSyncNamespaces(
            Paging paging, Function<GitLabNamespaceSelector, R> selection);

    List<String> selectiveSyncShards();

    @Nullable String selectiveSyncType();

    <R extends @Nullable Object> Connection<R> snippetRepositoryRegistries(
            Paging paging,
            GitLabGeoNodeSnippetRepositoryRegistriesFilter filter,
            Function<GitLabSnippetRepositoryRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> snippetRepositoryRegistries(
            Paging paging, Function<GitLabSnippetRepositoryRegistrySelector, R> selection);

    @Nullable Boolean syncObjectStorage();

    <R extends @Nullable Object> Connection<R> terraformStateVersionRegistries(
            Paging paging,
            GitLabGeoNodeTerraformStateVersionRegistriesFilter filter,
            Function<GitLabTerraformStateVersionRegistrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> terraformStateVersionRegistries(
            Paging paging, Function<GitLabTerraformStateVersionRegistrySelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.7")
    <R extends @Nullable Object> Connection<R> uploadRegistries(
            Paging paging,
            GitLabGeoNodeUploadRegistriesFilter filter,
            Function<GitLabUploadRegistrySelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.7")
    <R extends @Nullable Object> Connection<R> uploadRegistries(
            Paging paging, Function<GitLabUploadRegistrySelector, R> selection);

    @Nullable String url();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> userPermissionExportUploadUploadRegistries(
            Paging paging,
            GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilter filter,
            Function<GitLabUserPermissionExportUploadUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> userPermissionExportUploadUploadRegistries(
            Paging paging, Function<GitLabUserPermissionExportUploadUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> userUploadRegistries(
            Paging paging,
            GitLabGeoNodeUserUploadRegistriesFilter filter,
            Function<GitLabUserUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> userUploadRegistries(
            Paging paging, Function<GitLabUserUploadRegistrySelector, R> selection);

    @Nullable Integer verificationMaxCapacity();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> vulnerabilityArchiveExportUploadRegistries(
            Paging paging,
            GitLabGeoNodeVulnerabilityArchiveExportUploadRegistriesFilter filter,
            Function<GitLabVulnerabilityArchiveExportUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> vulnerabilityArchiveExportUploadRegistries(
            Paging paging, Function<GitLabVulnerabilityArchiveExportUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> vulnerabilityExportPartUploadRegistries(
            Paging paging,
            GitLabGeoNodeVulnerabilityExportPartUploadRegistriesFilter filter,
            Function<GitLabVulnerabilityExportPartUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> vulnerabilityExportPartUploadRegistries(
            Paging paging, Function<GitLabVulnerabilityExportPartUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> vulnerabilityExportUploadRegistries(
            Paging paging,
            GitLabGeoNodeVulnerabilityExportUploadRegistriesFilter filter,
            Function<GitLabVulnerabilityExportUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> vulnerabilityExportUploadRegistries(
            Paging paging, Function<GitLabVulnerabilityExportUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> vulnerabilityRemediationUploadRegistries(
            Paging paging,
            GitLabGeoNodeVulnerabilityRemediationUploadRegistriesFilter filter,
            Function<GitLabVulnerabilityRemediationUploadRegistrySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> vulnerabilityRemediationUploadRegistries(
            Paging paging, Function<GitLabVulnerabilityRemediationUploadRegistrySelector, R> selection);
}
