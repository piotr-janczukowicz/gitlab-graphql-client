package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabEnvironmentSelector {

    @Nullable Instant autoDeleteAt();

    @Nullable Instant autoStopAt();

    @Nullable GitLabAutoStopSetting autoStopSetting();

    <R extends @Nullable Object> @Nullable R clusterAgent(Function<GitLabClusterAgentSelector, R> selection);

    @Nullable Instant createdAt();

    <R extends @Nullable Object> List<R> deployFreezes(Function<GitLabCiFreezePeriodSelector, R> selection);

    <R extends @Nullable Object> Connection<R> deployments(
            Paging paging, GitLabEnvironmentDeploymentsFilter filter, Function<GitLabDeploymentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> deployments(
            Paging paging, Function<GitLabDeploymentSelector, R> selection);

    @Nullable String deploymentsDisplayCount();

    @Nullable String description();

    @Nullable String descriptionHtml();

    @Nullable String environmentType();

    @Nullable String externalUrl();

    @Nullable String fluxResourcePath();

    String id();

    @Nullable String kubernetesNamespace();

    <R extends @Nullable Object> @Nullable R lastDeployment(
            GitLabDeploymentStatus status, Function<GitLabDeploymentSelector, R> selection);

    <R extends @Nullable Object> @Nullable R latestOpenedMostSevereAlert(
            Function<GitLabAlertManagementAlertSelector, R> selection);

    String name();

    String path();

    <R extends @Nullable Object> Connection<R> protectedEnvironments(
            Paging paging, Function<GitLabProtectedEnvironmentSelector, R> selection);

    @Nullable String slug();

    String state();

    @Nullable GitLabDeploymentTier tier();

    @Nullable Instant updatedAt();

    <R extends @Nullable Object> R userPermissions(Function<GitLabEnvironmentPermissionsSelector, R> selection);
}
