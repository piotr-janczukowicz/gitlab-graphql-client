package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImagePullSecretsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabKubernetesAnnotationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabKubernetesLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNetworkPolicyEgressSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspaceResourcesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspacesAgentConfigSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkspacesAgentConfigSelectorImpl implements GitLabWorkspacesAgentConfigSelector {

    private final Cursor cursor;

    GitLabWorkspacesAgentConfigSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean allowPrivilegeEscalation() {
        return cursor.requiredScalar("allowPrivilegeEscalation", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> annotations(
            final Function<GitLabKubernetesAnnotationSelector, R> selection) {
        return cursor.requiredList(
                "annotations", child -> selection.apply(new GitLabKubernetesAnnotationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R clusterAgent(final Function<GitLabClusterAgentSelector, R> selection) {
        return cursor.requiredObject(
                "clusterAgent", child -> selection.apply(new GitLabClusterAgentSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R defaultResourcesPerWorkspaceContainer(
            final Function<GitLabWorkspaceResourcesSelector, R> selection) {
        return cursor.requiredObject(
                "defaultResourcesPerWorkspaceContainer",
                child -> selection.apply(new GitLabWorkspaceResourcesSelectorImpl(child)));
    }

    @Override
    public String defaultRuntimeClass() {
        return cursor.requiredScalar("defaultRuntimeClass", LeafType.STRING);
    }

    @Override
    public String dnsZone() {
        return cursor.requiredScalar("dnsZone", LeafType.STRING);
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public String gitlabWorkspacesProxyNamespace() {
        return cursor.requiredScalar("gitlabWorkspacesProxyNamespace", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> imagePullSecrets(
            final Function<GitLabImagePullSecretsSelector, R> selection) {
        return cursor.requiredList(
                "imagePullSecrets", child -> selection.apply(new GitLabImagePullSecretsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> labels(final Function<GitLabKubernetesLabelSelector, R> selection) {
        return cursor.requiredList("labels", child -> selection.apply(new GitLabKubernetesLabelSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R maxResourcesPerWorkspace(
            final Function<GitLabWorkspaceResourcesSelector, R> selection) {
        return cursor.requiredObject(
                "maxResourcesPerWorkspace", child -> selection.apply(new GitLabWorkspaceResourcesSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> networkPolicyEgress(
            final Function<GitLabNetworkPolicyEgressSelector, R> selection) {
        return cursor.requiredList(
                "networkPolicyEgress", child -> selection.apply(new GitLabNetworkPolicyEgressSelectorImpl(child)));
    }

    @Override
    public boolean networkPolicyEnabled() {
        return cursor.requiredScalar("networkPolicyEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String projectId() {
        return cursor.scalar("projectId", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public boolean useKubernetesUserNamespaces() {
        return cursor.requiredScalar("useKubernetesUserNamespaces", LeafType.BOOLEAN);
    }

    @Override
    public int workspacesPerUserQuota() {
        return cursor.requiredScalar("workspacesPerUserQuota", LeafType.INT);
    }

    @Override
    public int workspacesQuota() {
        return cursor.requiredScalar("workspacesQuota", LeafType.INT);
    }
}
