package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabWorkspacesAgentConfigSelector {

    boolean allowPrivilegeEscalation();

    <R extends @Nullable Object> List<R> annotations(Function<GitLabKubernetesAnnotationSelector, R> selection);

    <R extends @Nullable Object> R clusterAgent(Function<GitLabClusterAgentSelector, R> selection);

    Instant createdAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R defaultResourcesPerWorkspaceContainer(
            Function<GitLabWorkspaceResourcesSelector, R> selection);

    String defaultRuntimeClass();

    String dnsZone();

    boolean enabled();

    String gitlabWorkspacesProxyNamespace();

    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> imagePullSecrets(Function<GitLabImagePullSecretsSelector, R> selection);

    <R extends @Nullable Object> List<R> labels(Function<GitLabKubernetesLabelSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R maxResourcesPerWorkspace(Function<GitLabWorkspaceResourcesSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> networkPolicyEgress(Function<GitLabNetworkPolicyEgressSelector, R> selection);

    boolean networkPolicyEnabled();

    @Nullable String projectId();

    Instant updatedAt();

    boolean useKubernetesUserNamespaces();

    int workspacesPerUserQuota();

    int workspacesQuota();
}
