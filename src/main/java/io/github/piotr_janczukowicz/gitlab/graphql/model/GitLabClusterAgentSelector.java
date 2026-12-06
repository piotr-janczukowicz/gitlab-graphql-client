package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabClusterAgentSelector {

    <R extends @Nullable Object> Connection<R> activityEvents(
            Paging paging, Function<GitLabClusterAgentActivityEventSelector, R> selection);

    <R extends @Nullable Object> Connection<R> connections(
            Paging paging, Function<GitLabConnectedAgentSelector, R> selection);

    @Nullable Instant createdAt();

    <R extends @Nullable Object> @Nullable R createdByUser(Function<GitLabUserCoreSelector, R> selection);

    String id();

    @Nullable Boolean isReceptive();

    @Nullable String name();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> tokens(
            Paging paging, Function<GitLabClusterAgentTokenSelector, R> selection);

    @Nullable Instant updatedAt();

    <R extends @Nullable Object> Connection<R> urlConfigurations(
            Paging paging, Function<GitLabClusterAgentUrlConfigurationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R userAccessAuthorizations(
            Function<GitLabClusterAgentAuthorizationUserAccessSelector, R> selection);

    <R extends @Nullable Object> Connection<R> vulnerabilityImages(
            Paging paging, Function<GitLabVulnerabilityContainerImageSelector, R> selection);

    @Nullable String webPath();

    <R extends @Nullable Object> Connection<R> workspaces(
            Paging paging, GitLabClusterAgentWorkspacesFilter filter, Function<GitLabWorkspaceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> workspaces(
            Paging paging, Function<GitLabWorkspaceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R workspacesAgentConfig(
            Function<GitLabWorkspacesAgentConfigSelector, R> selection);
}
