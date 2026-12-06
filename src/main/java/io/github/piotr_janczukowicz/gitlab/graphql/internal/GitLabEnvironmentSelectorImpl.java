package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAutoStopSetting;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiFreezePeriodSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentTier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsOrderByInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnvironmentDeploymentsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnvironmentDeploymentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnvironmentPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProtectedEnvironmentSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabEnvironmentSelectorImpl implements GitLabEnvironmentSelector {

    private final Cursor cursor;

    GitLabEnvironmentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant autoDeleteAt() {
        return cursor.scalar("autoDeleteAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant autoStopAt() {
        return cursor.scalar("autoStopAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabAutoStopSetting autoStopSetting() {
        return cursor.scalar(
                "autoStopSetting", LeafType.ofEnum(GitLabAutoStopSetting::of, GitLabAutoStopSetting.ALWAYS));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R clusterAgent(
            final Function<GitLabClusterAgentSelector, R> selection) {
        return cursor.object("clusterAgent", child -> selection.apply(new GitLabClusterAgentSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> List<R> deployFreezes(
            final Function<GitLabCiFreezePeriodSelector, R> selection) {
        return cursor.list("deployFreezes", child -> selection.apply(new GitLabCiFreezePeriodSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> deployments(
            final Paging paging,
            final GitLabEnvironmentDeploymentsFilter filter,
            final Function<GitLabDeploymentSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "deployments",
                child -> selection.apply(new GitLabDeploymentSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("statuses", "[DeploymentStatus!]", filter.statuses(), GitLabDeploymentStatus::value),
                Argument.of(
                        "orderBy",
                        "DeploymentsOrderByInput",
                        filter.orderBy(),
                        GitLabDeploymentsOrderByInput::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> deployments(
            final Paging paging, final Function<GitLabDeploymentSelector, R> selection) {
        return deployments(
                paging, GitLabEnvironmentDeploymentsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String deploymentsDisplayCount() {
        return cursor.scalar("deploymentsDisplayCount", LeafType.STRING);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String descriptionHtml() {
        return cursor.scalar("descriptionHtml", LeafType.STRING);
    }

    @Override
    public @Nullable String environmentType() {
        return cursor.scalar("environmentType", LeafType.STRING);
    }

    @Override
    public @Nullable String externalUrl() {
        return cursor.scalar("externalUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String fluxResourcePath() {
        return cursor.scalar("fluxResourcePath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String kubernetesNamespace() {
        return cursor.scalar("kubernetesNamespace", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lastDeployment(
            final GitLabDeploymentStatus status, final Function<GitLabDeploymentSelector, R> selection) {
        requireNonNull(status, "status");
        return cursor.object(
                "lastDeployment",
                child -> selection.apply(new GitLabDeploymentSelectorImpl(child)),
                Argument.of("status", "DeploymentStatus!", status, GitLabDeploymentStatus::value));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R latestOpenedMostSevereAlert(
            final Function<GitLabAlertManagementAlertSelector, R> selection) {
        return cursor.object(
                "latestOpenedMostSevereAlert",
                child -> selection.apply(new GitLabAlertManagementAlertSelectorImpl(child)));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> protectedEnvironments(
            final Paging paging, final Function<GitLabProtectedEnvironmentSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "protectedEnvironments",
                child -> selection.apply(new GitLabProtectedEnvironmentSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String slug() {
        return cursor.scalar("slug", LeafType.STRING);
    }

    @Override
    public String state() {
        return cursor.requiredScalar("state", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabDeploymentTier tier() {
        return cursor.scalar("tier", LeafType.ofEnum(GitLabDeploymentTier::of, GitLabDeploymentTier.PRODUCTION));
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabEnvironmentPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabEnvironmentPermissionsSelectorImpl(child)));
    }
}
