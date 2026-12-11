package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabOrganizationSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R analytics(Function<GitLabAnalyticsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentral(Function<GitLabArtifactCentralSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> artifactCentralRepositories(
            Paging paging,
            GitLabOrganizationArtifactCentralRepositoriesFilter filter,
            Function<GitLabArtifactCentralRepositorySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> artifactCentralRepositories(
            Paging paging, Function<GitLabArtifactCentralRepositorySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralRepository(
            String name, Function<GitLabArtifactCentralRepositoryDetailsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactCentralTrial(
            Function<GitLabArtifactCentralTrialSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistry(Function<GitLabArtifactCentralSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> artifactRegistryRepositories(
            Paging paging,
            GitLabOrganizationArtifactRegistryRepositoriesFilter filter,
            Function<GitLabArtifactCentralRepositorySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> artifactRegistryRepositories(
            Paging paging, Function<GitLabArtifactCentralRepositorySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryRepository(
            String name, Function<GitLabArtifactCentralRepositoryDetailsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R artifactRegistryTrial(
            Function<GitLabArtifactCentralTrialSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String avatarUrl();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdApplication(
            String id, Function<GitLabCdApplicationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> cdApplications(
            Paging paging,
            GitLabOrganizationCdApplicationsFilter filter,
            Function<GitLabCdApplicationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> cdApplications(
            Paging paging, Function<GitLabCdApplicationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> cdAvailableAgents(
            Paging paging, Function<GitLabClusterAgentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> cdAvailableDeployDrivers();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdEnvironment(
            String id, Function<GitLabCdEnvironmentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<GitLabCdEnvironmentTier> cdEnvironmentTiers();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> cdEnvironments(
            Paging paging,
            GitLabOrganizationCdEnvironmentsFilter filter,
            Function<GitLabCdEnvironmentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> cdEnvironments(
            Paging paging, Function<GitLabCdEnvironmentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdRollout(String id, Function<GitLabCdRolloutSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdService(String id, Function<GitLabCdServiceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R cdVersionSet(String id, Function<GitLabCdVersionSetSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String description();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String descriptionHtml();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> groups(
            Paging paging, GitLabOrganizationGroupsFilter filter, Function<GitLabGroupSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> groups(Paging paging, Function<GitLabGroupSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String name();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> organizationUsers(
            Paging paging,
            GitLabOrganizationOrganizationUsersFilter filter,
            Function<GitLabOrganizationUserSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> organizationUsers(
            Paging paging, Function<GitLabOrganizationUserSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String path();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R policyStore(Function<GitLabPolicyStoreSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> projects(
            Paging paging, GitLabOrganizationProjectsFilter filter, Function<GitLabProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> projects(Paging paging, Function<GitLabProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String rootPath();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityMetrics(
            GitLabOrganizationSecurityMetricsFilter filter, Function<GitLabSecurityMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityMetrics(Function<GitLabSecurityMetricsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R securityTrackedContextQuota(
            Function<GitLabSecurityTrackedContextQuotaSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Instant softDeletedAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    GitLabOrganizationState state();

    <R extends @Nullable Object> R userPermissions(Function<GitLabOrganizationPermissionsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String uuid();

    @Nullable GitLabOrganizationVisibility visibility();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String webPath();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String webUrl();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workItemSettings(Function<GitLabWorkItemSettingsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workItemTypes(
            Paging paging,
            GitLabOrganizationWorkItemTypesFilter filter,
            Function<GitLabWorkItemTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workItemTypes(
            Paging paging, Function<GitLabWorkItemTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workspacesClusterAgents(
            GitLabOrganizationClusterAgentFilter filter,
            Paging paging,
            Function<GitLabClusterAgentSelector, R> selection);
}
