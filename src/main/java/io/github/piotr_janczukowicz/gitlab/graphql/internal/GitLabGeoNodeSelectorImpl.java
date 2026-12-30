package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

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
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeAbuseReportUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeAbuseReportUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeAchievementUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeAchievementUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeAppearanceUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeAppearanceUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeCiSecureFileRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeCiSecureFileRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeContainerRepositoryRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeContainerRepositoryRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDependencyListExportPartUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDependencyListExportPartUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDependencyListExportUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDependencyListExportUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDependencyProxyBlobRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDependencyProxyBlobRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDependencyProxyManifestRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDependencyProxyManifestRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDesignManagementActionUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDesignManagementActionUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDesignManagementRepositoryRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDesignManagementRepositoryRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeGroupUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeGroupUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeGroupWikiRepositoryRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeGroupWikiRepositoryRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeImportExportUploadUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeImportExportUploadUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeIssuableMetricImageUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeIssuableMetricImageUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeJobArtifactRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeJobArtifactRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeLfsObjectRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeLfsObjectRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeMergeRequestDiffRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeMergeRequestDiffRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeOrganizationDetailUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeOrganizationDetailUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePackageFileRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePackageFileRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePackagesNugetSymbolRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePackagesNugetSymbolRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePagesDeploymentRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePagesDeploymentRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePersonalSnippetUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePersonalSnippetUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePipelineArtifactRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodePipelineArtifactRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeProjectRepositoryRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeProjectRepositoryRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeProjectTopicUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeProjectTopicUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeProjectUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeProjectUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeProjectWikiRepositoryRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeProjectWikiRepositoryRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeSnippetRepositoryRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeSnippetRepositoryRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeTerraformStateVersionRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeTerraformStateVersionRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeUserUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeUserUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeVulnerabilityArchiveExportUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeVulnerabilityArchiveExportUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeVulnerabilityExportPartUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeVulnerabilityExportPartUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeVulnerabilityExportUploadRegistriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeVulnerabilityExportUploadRegistriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoNodeVulnerabilityRemediationUploadRegistriesFilter;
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
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGeoNodeSelectorImpl implements GitLabGeoNodeSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_REPLICATION_STATE_ENUM = "ReplicationStateEnum";
    private static final String TYPE_VERIFICATION_STATE_ENUM = "VerificationStateEnum";
    private static final String TYPE_GEO_REGISTRY_SORT = "GeoRegistrySort";
    private static final String PARAM_PAGING = "paging";
    private static final String PARAM_FILTER = "filter";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String IDS = "ids";
    private static final String REPLICATION_STATE = "replicationState";
    private static final String VERIFICATION_STATE = "verificationState";
    private static final String KEYWORD = "keyword";
    private static final String SORT = "sort";

    private final Cursor cursor;

    GitLabGeoNodeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> abuseReportUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeAbuseReportUploadRegistriesFilter filter,
            final Function<GitLabAbuseReportUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "abuseReportUploadRegistries",
                child -> selection.apply(new GitLabAbuseReportUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoAbuseReportUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> abuseReportUploadRegistries(
            final Paging paging, final Function<GitLabAbuseReportUploadRegistrySelector, R> selection) {
        return abuseReportUploadRegistries(
                paging,
                GitLabGeoNodeAbuseReportUploadRegistriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> achievementUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeAchievementUploadRegistriesFilter filter,
            final Function<GitLabAchievementUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "achievementUploadRegistries",
                child -> selection.apply(new GitLabAchievementUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoAchievementUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> achievementUploadRegistries(
            final Paging paging, final Function<GitLabAchievementUploadRegistrySelector, R> selection) {
        return achievementUploadRegistries(
                paging,
                GitLabGeoNodeAchievementUploadRegistriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> alertManagementMetricImageUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilter filter,
            final Function<GitLabAlertManagementMetricImageUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "alertManagementMetricImageUploadRegistries",
                child -> selection.apply(new GitLabAlertManagementMetricImageUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoAlertManagementMetricImageUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> alertManagementMetricImageUploadRegistries(
            final Paging paging, final Function<GitLabAlertManagementMetricImageUploadRegistrySelector, R> selection) {
        return alertManagementMetricImageUploadRegistries(
                paging,
                GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> appearanceUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeAppearanceUploadRegistriesFilter filter,
            final Function<GitLabAppearanceUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "appearanceUploadRegistries",
                child -> selection.apply(new GitLabAppearanceUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoAppearanceUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> appearanceUploadRegistries(
            final Paging paging, final Function<GitLabAppearanceUploadRegistrySelector, R> selection) {
        return appearanceUploadRegistries(
                paging,
                GitLabGeoNodeAppearanceUploadRegistriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> bulkImportExportUploadUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilter filter,
            final Function<GitLabBulkImportExportUploadUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "bulkImportExportUploadUploadRegistries",
                child -> selection.apply(new GitLabBulkImportExportUploadUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoBulkImportExportUploadUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> bulkImportExportUploadUploadRegistries(
            final Paging paging, final Function<GitLabBulkImportExportUploadUploadRegistrySelector, R> selection) {
        return bulkImportExportUploadUploadRegistries(
                paging,
                GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable Integer checksumMismatchReportThreshold() {
        return cursor.scalar("checksumMismatchReportThreshold", LeafType.INT);
    }

    @Override
    public @Nullable Integer checksumMismatchSelfHealCooldownMinutes() {
        return cursor.scalar("checksumMismatchSelfHealCooldownMinutes", LeafType.INT);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> ciSecureFileRegistries(
            final Paging paging,
            final GitLabGeoNodeCiSecureFileRegistriesFilter filter,
            final Function<GitLabCiSecureFileRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "ciSecureFileRegistries",
                child -> selection.apply(new GitLabCiSecureFileRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoCiSecureFileRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ciSecureFileRegistries(
            final Paging paging, final Function<GitLabCiSecureFileRegistrySelector, R> selection) {
        return ciSecureFileRegistries(
                paging,
                GitLabGeoNodeCiSecureFileRegistriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable Integer containerRepositoriesMaxCapacity() {
        return cursor.scalar("containerRepositoriesMaxCapacity", LeafType.INT);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> containerRepositoryRegistries(
            final Paging paging,
            final GitLabGeoNodeContainerRepositoryRegistriesFilter filter,
            final Function<GitLabContainerRepositoryRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "containerRepositoryRegistries",
                child -> selection.apply(new GitLabContainerRepositoryRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoContainerRepositoryRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> containerRepositoryRegistries(
            final Paging paging, final Function<GitLabContainerRepositoryRegistrySelector, R> selection) {
        return containerRepositoryRegistries(
                paging,
                GitLabGeoNodeContainerRepositoryRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> dependencyListExportPartUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeDependencyListExportPartUploadRegistriesFilter filter,
            final Function<GitLabDependencyListExportPartUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "dependencyListExportPartUploadRegistries",
                child -> selection.apply(new GitLabDependencyListExportPartUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoDependencyListExportPartUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> dependencyListExportPartUploadRegistries(
            final Paging paging, final Function<GitLabDependencyListExportPartUploadRegistrySelector, R> selection) {
        return dependencyListExportPartUploadRegistries(
                paging,
                GitLabGeoNodeDependencyListExportPartUploadRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> dependencyListExportUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeDependencyListExportUploadRegistriesFilter filter,
            final Function<GitLabDependencyListExportUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "dependencyListExportUploadRegistries",
                child -> selection.apply(new GitLabDependencyListExportUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoDependencyListExportUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> dependencyListExportUploadRegistries(
            final Paging paging, final Function<GitLabDependencyListExportUploadRegistrySelector, R> selection) {
        return dependencyListExportUploadRegistries(
                paging,
                GitLabGeoNodeDependencyListExportUploadRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> dependencyProxyBlobRegistries(
            final Paging paging,
            final GitLabGeoNodeDependencyProxyBlobRegistriesFilter filter,
            final Function<GitLabDependencyProxyBlobRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "dependencyProxyBlobRegistries",
                child -> selection.apply(new GitLabDependencyProxyBlobRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoDependencyProxyBlobRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> dependencyProxyBlobRegistries(
            final Paging paging, final Function<GitLabDependencyProxyBlobRegistrySelector, R> selection) {
        return dependencyProxyBlobRegistries(
                paging,
                GitLabGeoNodeDependencyProxyBlobRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> dependencyProxyManifestRegistries(
            final Paging paging,
            final GitLabGeoNodeDependencyProxyManifestRegistriesFilter filter,
            final Function<GitLabDependencyProxyManifestRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "dependencyProxyManifestRegistries",
                child -> selection.apply(new GitLabDependencyProxyManifestRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoDependencyProxyManifestRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> dependencyProxyManifestRegistries(
            final Paging paging, final Function<GitLabDependencyProxyManifestRegistrySelector, R> selection) {
        return dependencyProxyManifestRegistries(
                paging,
                GitLabGeoNodeDependencyProxyManifestRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> designManagementActionUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeDesignManagementActionUploadRegistriesFilter filter,
            final Function<GitLabDesignManagementActionUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "designManagementActionUploadRegistries",
                child -> selection.apply(new GitLabDesignManagementActionUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoDesignManagementActionUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> designManagementActionUploadRegistries(
            final Paging paging, final Function<GitLabDesignManagementActionUploadRegistrySelector, R> selection) {
        return designManagementActionUploadRegistries(
                paging,
                GitLabGeoNodeDesignManagementActionUploadRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> designManagementRepositoryRegistries(
            final Paging paging,
            final GitLabGeoNodeDesignManagementRepositoryRegistriesFilter filter,
            final Function<GitLabDesignManagementRepositoryRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "designManagementRepositoryRegistries",
                child -> selection.apply(new GitLabDesignManagementRepositoryRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoDesignManagementRepositoryRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> designManagementRepositoryRegistries(
            final Paging paging, final Function<GitLabDesignManagementRepositoryRegistrySelector, R> selection) {
        return designManagementRepositoryRegistries(
                paging,
                GitLabGeoNodeDesignManagementRepositoryRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> duoWorkflowsSessionFileRegistries(
            final Paging paging,
            final GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilter filter,
            final Function<GitLabDuoWorkflowsSessionFileRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "duoWorkflowsSessionFileRegistries",
                child -> selection.apply(new GitLabDuoWorkflowsSessionFileRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoDuoWorkflowsSessionFileRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> duoWorkflowsSessionFileRegistries(
            final Paging paging, final Function<GitLabDuoWorkflowsSessionFileRegistrySelector, R> selection) {
        return duoWorkflowsSessionFileRegistries(
                paging,
                GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable Boolean enabled() {
        return cursor.scalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer filesMaxCapacity() {
        return cursor.scalar("filesMaxCapacity", LeafType.INT);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> groupUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeGroupUploadRegistriesFilter filter,
            final Function<GitLabGroupUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "groupUploadRegistries",
                child -> selection.apply(new GitLabGroupUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoGroupUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groupUploadRegistries(
            final Paging paging, final Function<GitLabGroupUploadRegistrySelector, R> selection) {
        return groupUploadRegistries(
                paging,
                GitLabGeoNodeGroupUploadRegistriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> groupWikiRepositoryRegistries(
            final Paging paging,
            final GitLabGeoNodeGroupWikiRepositoryRegistriesFilter filter,
            final Function<GitLabGroupWikiRepositoryRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "groupWikiRepositoryRegistries",
                child -> selection.apply(new GitLabGroupWikiRepositoryRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoGroupWikiRepositoryRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groupWikiRepositoryRegistries(
            final Paging paging, final Function<GitLabGroupWikiRepositoryRegistrySelector, R> selection) {
        return groupWikiRepositoryRegistries(
                paging,
                GitLabGeoNodeGroupWikiRepositoryRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> importExportUploadUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeImportExportUploadUploadRegistriesFilter filter,
            final Function<GitLabImportExportUploadUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "importExportUploadUploadRegistries",
                child -> selection.apply(new GitLabImportExportUploadUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoImportExportUploadUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> importExportUploadUploadRegistries(
            final Paging paging, final Function<GitLabImportExportUploadUploadRegistrySelector, R> selection) {
        return importExportUploadUploadRegistries(
                paging,
                GitLabGeoNodeImportExportUploadUploadRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable String internalUrl() {
        return cursor.scalar("internalUrl", LeafType.STRING);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> issuableMetricImageUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeIssuableMetricImageUploadRegistriesFilter filter,
            final Function<GitLabIssuableMetricImageUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "issuableMetricImageUploadRegistries",
                child -> selection.apply(new GitLabIssuableMetricImageUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoIssuableMetricImageUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issuableMetricImageUploadRegistries(
            final Paging paging, final Function<GitLabIssuableMetricImageUploadRegistrySelector, R> selection) {
        return issuableMetricImageUploadRegistries(
                paging,
                GitLabGeoNodeIssuableMetricImageUploadRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> jobArtifactRegistries(
            final Paging paging,
            final GitLabGeoNodeJobArtifactRegistriesFilter filter,
            final Function<GitLabJobArtifactRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "jobArtifactRegistries",
                child -> selection.apply(new GitLabJobArtifactRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoJobArtifactRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> jobArtifactRegistries(
            final Paging paging, final Function<GitLabJobArtifactRegistrySelector, R> selection) {
        return jobArtifactRegistries(
                paging,
                GitLabGeoNodeJobArtifactRegistriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> lfsObjectRegistries(
            final Paging paging,
            final GitLabGeoNodeLfsObjectRegistriesFilter filter,
            final Function<GitLabLfsObjectRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "lfsObjectRegistries",
                child -> selection.apply(new GitLabLfsObjectRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoLfsObjectRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> lfsObjectRegistries(
            final Paging paging, final Function<GitLabLfsObjectRegistrySelector, R> selection) {
        return lfsObjectRegistries(
                paging, GitLabGeoNodeLfsObjectRegistriesFilterBuilder.builder().build(), selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> mergeRequestDiffRegistries(
            final Paging paging,
            final GitLabGeoNodeMergeRequestDiffRegistriesFilter filter,
            final Function<GitLabMergeRequestDiffRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "mergeRequestDiffRegistries",
                child -> selection.apply(new GitLabMergeRequestDiffRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoMergeRequestDiffRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> mergeRequestDiffRegistries(
            final Paging paging, final Function<GitLabMergeRequestDiffRegistrySelector, R> selection) {
        return mergeRequestDiffRegistries(
                paging,
                GitLabGeoNodeMergeRequestDiffRegistriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable Integer minimumReverificationInterval() {
        return cursor.scalar("minimumReverificationInterval", LeafType.INT);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> organizationDetailUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeOrganizationDetailUploadRegistriesFilter filter,
            final Function<GitLabOrganizationDetailUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "organizationDetailUploadRegistries",
                child -> selection.apply(new GitLabOrganizationDetailUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoOrganizationDetailUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> organizationDetailUploadRegistries(
            final Paging paging, final Function<GitLabOrganizationDetailUploadRegistrySelector, R> selection) {
        return organizationDetailUploadRegistries(
                paging,
                GitLabGeoNodeOrganizationDetailUploadRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> packageFileRegistries(
            final Paging paging,
            final GitLabGeoNodePackageFileRegistriesFilter filter,
            final Function<GitLabPackageFileRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "packageFileRegistries",
                child -> selection.apply(new GitLabPackageFileRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoPackageFileRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> packageFileRegistries(
            final Paging paging, final Function<GitLabPackageFileRegistrySelector, R> selection) {
        return packageFileRegistries(
                paging,
                GitLabGeoNodePackageFileRegistriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> packagesDebianProjectComponentFileRegistries(
            final Paging paging,
            final GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilter filter,
            final Function<GitLabPackagesDebianProjectComponentFileRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "packagesDebianProjectComponentFileRegistries",
                child -> selection.apply(new GitLabPackagesDebianProjectComponentFileRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoPackagesDebianProjectComponentFileRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> packagesDebianProjectComponentFileRegistries(
            final Paging paging,
            final Function<GitLabPackagesDebianProjectComponentFileRegistrySelector, R> selection) {
        return packagesDebianProjectComponentFileRegistries(
                paging,
                GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> packagesHelmMetadataCacheRegistries(
            final Paging paging,
            final GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilter filter,
            final Function<GitLabPackagesHelmMetadataCacheRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "packagesHelmMetadataCacheRegistries",
                child -> selection.apply(new GitLabPackagesHelmMetadataCacheRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoPackagesHelmMetadataCacheRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> packagesHelmMetadataCacheRegistries(
            final Paging paging, final Function<GitLabPackagesHelmMetadataCacheRegistrySelector, R> selection) {
        return packagesHelmMetadataCacheRegistries(
                paging,
                GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> packagesNugetSymbolRegistries(
            final Paging paging,
            final GitLabGeoNodePackagesNugetSymbolRegistriesFilter filter,
            final Function<GitLabPackagesNugetSymbolRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "packagesNugetSymbolRegistries",
                child -> selection.apply(new GitLabPackagesNugetSymbolRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoPackagesNugetSymbolRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> packagesNugetSymbolRegistries(
            final Paging paging, final Function<GitLabPackagesNugetSymbolRegistrySelector, R> selection) {
        return packagesNugetSymbolRegistries(
                paging,
                GitLabGeoNodePackagesNugetSymbolRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> pagesDeploymentRegistries(
            final Paging paging,
            final GitLabGeoNodePagesDeploymentRegistriesFilter filter,
            final Function<GitLabPagesDeploymentRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "pagesDeploymentRegistries",
                child -> selection.apply(new GitLabPagesDeploymentRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoPagesDeploymentRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pagesDeploymentRegistries(
            final Paging paging, final Function<GitLabPagesDeploymentRegistrySelector, R> selection) {
        return pagesDeploymentRegistries(
                paging,
                GitLabGeoNodePagesDeploymentRegistriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> personalSnippetUploadRegistries(
            final Paging paging,
            final GitLabGeoNodePersonalSnippetUploadRegistriesFilter filter,
            final Function<GitLabPersonalSnippetUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "personalSnippetUploadRegistries",
                child -> selection.apply(new GitLabPersonalSnippetUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoPersonalSnippetUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> personalSnippetUploadRegistries(
            final Paging paging, final Function<GitLabPersonalSnippetUploadRegistrySelector, R> selection) {
        return personalSnippetUploadRegistries(
                paging,
                GitLabGeoNodePersonalSnippetUploadRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> pipelineArtifactRegistries(
            final Paging paging,
            final GitLabGeoNodePipelineArtifactRegistriesFilter filter,
            final Function<GitLabPipelineArtifactRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "pipelineArtifactRegistries",
                child -> selection.apply(new GitLabPipelineArtifactRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoPipelineArtifactRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pipelineArtifactRegistries(
            final Paging paging, final Function<GitLabPipelineArtifactRegistrySelector, R> selection) {
        return pipelineArtifactRegistries(
                paging,
                GitLabGeoNodePipelineArtifactRegistriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable Boolean primary() {
        return cursor.scalar("primary", LeafType.BOOLEAN);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> projectImportExportRelationExportUploadUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilter filter,
            final Function<GitLabProjectImportExportRelationExportUploadUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "projectImportExportRelationExportUploadUploadRegistries",
                child -> selection.apply(
                        new GitLabProjectImportExportRelationExportUploadUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoProjectImportExportRelationExportUploadUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectImportExportRelationExportUploadUploadRegistries(
            final Paging paging,
            final Function<GitLabProjectImportExportRelationExportUploadUploadRegistrySelector, R> selection) {
        return projectImportExportRelationExportUploadUploadRegistries(
                paging,
                GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> projectRepositoryRegistries(
            final Paging paging,
            final GitLabGeoNodeProjectRepositoryRegistriesFilter filter,
            final Function<GitLabProjectRepositoryRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "projectRepositoryRegistries",
                child -> selection.apply(new GitLabProjectRepositoryRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoProjectRepositoryRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectRepositoryRegistries(
            final Paging paging, final Function<GitLabProjectRepositoryRegistrySelector, R> selection) {
        return projectRepositoryRegistries(
                paging,
                GitLabGeoNodeProjectRepositoryRegistriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> projectTopicUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeProjectTopicUploadRegistriesFilter filter,
            final Function<GitLabProjectTopicUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "projectTopicUploadRegistries",
                child -> selection.apply(new GitLabProjectTopicUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoProjectTopicUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectTopicUploadRegistries(
            final Paging paging, final Function<GitLabProjectTopicUploadRegistrySelector, R> selection) {
        return projectTopicUploadRegistries(
                paging,
                GitLabGeoNodeProjectTopicUploadRegistriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> projectUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeProjectUploadRegistriesFilter filter,
            final Function<GitLabProjectUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "projectUploadRegistries",
                child -> selection.apply(new GitLabProjectUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoProjectUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectUploadRegistries(
            final Paging paging, final Function<GitLabProjectUploadRegistrySelector, R> selection) {
        return projectUploadRegistries(
                paging,
                GitLabGeoNodeProjectUploadRegistriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> projectWikiRepositoryRegistries(
            final Paging paging,
            final GitLabGeoNodeProjectWikiRepositoryRegistriesFilter filter,
            final Function<GitLabProjectWikiRepositoryRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "projectWikiRepositoryRegistries",
                child -> selection.apply(new GitLabProjectWikiRepositoryRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoProjectWikiRepositoryRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectWikiRepositoryRegistries(
            final Paging paging, final Function<GitLabProjectWikiRepositoryRegistrySelector, R> selection) {
        return projectWikiRepositoryRegistries(
                paging,
                GitLabGeoNodeProjectWikiRepositoryRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable Integer reposMaxCapacity() {
        return cursor.scalar("reposMaxCapacity", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> selectiveSyncNamespaces(
            final Paging paging, final Function<GitLabNamespaceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "selectiveSyncNamespaces",
                child -> selection.apply(new GitLabNamespaceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public List<String> selectiveSyncShards() {
        return cursor.scalarList("selectiveSyncShards", LeafType.STRING);
    }

    @Override
    public @Nullable String selectiveSyncType() {
        return cursor.scalar("selectiveSyncType", LeafType.STRING);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> snippetRepositoryRegistries(
            final Paging paging,
            final GitLabGeoNodeSnippetRepositoryRegistriesFilter filter,
            final Function<GitLabSnippetRepositoryRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "snippetRepositoryRegistries",
                child -> selection.apply(new GitLabSnippetRepositoryRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoSnippetRepositoryRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> snippetRepositoryRegistries(
            final Paging paging, final Function<GitLabSnippetRepositoryRegistrySelector, R> selection) {
        return snippetRepositoryRegistries(
                paging,
                GitLabGeoNodeSnippetRepositoryRegistriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable Boolean syncObjectStorage() {
        return cursor.scalar("syncObjectStorage", LeafType.BOOLEAN);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> terraformStateVersionRegistries(
            final Paging paging,
            final GitLabGeoNodeTerraformStateVersionRegistriesFilter filter,
            final Function<GitLabTerraformStateVersionRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "terraformStateVersionRegistries",
                child -> selection.apply(new GitLabTerraformStateVersionRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoTerraformStateVersionRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> terraformStateVersionRegistries(
            final Paging paging, final Function<GitLabTerraformStateVersionRegistrySelector, R> selection) {
        return terraformStateVersionRegistries(
                paging,
                GitLabGeoNodeTerraformStateVersionRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Deprecated(since = "19.7")
    @Override
    public <R extends @Nullable Object> Connection<R> uploadRegistries(
            final Paging paging,
            final GitLabGeoNodeUploadRegistriesFilter filter,
            final Function<GitLabUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "uploadRegistries",
                child -> selection.apply(new GitLabUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Deprecated(since = "19.7")
    @Override
    public <R extends @Nullable Object> Connection<R> uploadRegistries(
            final Paging paging, final Function<GitLabUploadRegistrySelector, R> selection) {
        return uploadRegistries(
                paging, GitLabGeoNodeUploadRegistriesFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> userPermissionExportUploadUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilter filter,
            final Function<GitLabUserPermissionExportUploadUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "userPermissionExportUploadUploadRegistries",
                child -> selection.apply(new GitLabUserPermissionExportUploadUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoUserPermissionExportUploadUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> userPermissionExportUploadUploadRegistries(
            final Paging paging, final Function<GitLabUserPermissionExportUploadUploadRegistrySelector, R> selection) {
        return userPermissionExportUploadUploadRegistries(
                paging,
                GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> userUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeUserUploadRegistriesFilter filter,
            final Function<GitLabUserUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "userUploadRegistries",
                child -> selection.apply(new GitLabUserUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoUserUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> userUploadRegistries(
            final Paging paging, final Function<GitLabUserUploadRegistrySelector, R> selection) {
        return userUploadRegistries(
                paging, GitLabGeoNodeUserUploadRegistriesFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Integer verificationMaxCapacity() {
        return cursor.scalar("verificationMaxCapacity", LeafType.INT);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> vulnerabilityArchiveExportUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeVulnerabilityArchiveExportUploadRegistriesFilter filter,
            final Function<GitLabVulnerabilityArchiveExportUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "vulnerabilityArchiveExportUploadRegistries",
                child -> selection.apply(new GitLabVulnerabilityArchiveExportUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoVulnerabilityArchiveExportUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilityArchiveExportUploadRegistries(
            final Paging paging, final Function<GitLabVulnerabilityArchiveExportUploadRegistrySelector, R> selection) {
        return vulnerabilityArchiveExportUploadRegistries(
                paging,
                GitLabGeoNodeVulnerabilityArchiveExportUploadRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> vulnerabilityExportPartUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeVulnerabilityExportPartUploadRegistriesFilter filter,
            final Function<GitLabVulnerabilityExportPartUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "vulnerabilityExportPartUploadRegistries",
                child -> selection.apply(new GitLabVulnerabilityExportPartUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoVulnerabilityExportPartUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilityExportPartUploadRegistries(
            final Paging paging, final Function<GitLabVulnerabilityExportPartUploadRegistrySelector, R> selection) {
        return vulnerabilityExportPartUploadRegistries(
                paging,
                GitLabGeoNodeVulnerabilityExportPartUploadRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> vulnerabilityExportUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeVulnerabilityExportUploadRegistriesFilter filter,
            final Function<GitLabVulnerabilityExportUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "vulnerabilityExportUploadRegistries",
                child -> selection.apply(new GitLabVulnerabilityExportUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoVulnerabilityExportUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilityExportUploadRegistries(
            final Paging paging, final Function<GitLabVulnerabilityExportUploadRegistrySelector, R> selection) {
        return vulnerabilityExportUploadRegistries(
                paging,
                GitLabGeoNodeVulnerabilityExportUploadRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> vulnerabilityRemediationUploadRegistries(
            final Paging paging,
            final GitLabGeoNodeVulnerabilityRemediationUploadRegistriesFilter filter,
            final Function<GitLabVulnerabilityRemediationUploadRegistrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "vulnerabilityRemediationUploadRegistries",
                child -> selection.apply(new GitLabVulnerabilityRemediationUploadRegistrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(IDS, "[GeoVulnerabilityRemediationUploadRegistryID!]", filter.ids()),
                Argument.of(
                        REPLICATION_STATE,
                        TYPE_REPLICATION_STATE_ENUM,
                        filter.replicationState(),
                        GitLabReplicationStateEnum::value),
                Argument.of(
                        VERIFICATION_STATE,
                        TYPE_VERIFICATION_STATE_ENUM,
                        filter.verificationState(),
                        GitLabVerificationStateEnum::value),
                Argument.of(KEYWORD, TYPE_STRING, filter.keyword()),
                Argument.of(SORT, TYPE_GEO_REGISTRY_SORT, filter.sort(), GitLabGeoRegistrySort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilityRemediationUploadRegistries(
            final Paging paging, final Function<GitLabVulnerabilityRemediationUploadRegistrySelector, R> selection) {
        return vulnerabilityRemediationUploadRegistries(
                paging,
                GitLabGeoNodeVulnerabilityRemediationUploadRegistriesFilterBuilder.builder()
                        .build(),
                selection);
    }
}
