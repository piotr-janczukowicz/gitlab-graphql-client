package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkspaceSelector {

    String actualState();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    Instant actualStateUpdatedAt();

    <R extends @Nullable Object> R clusterAgent(Function<GitLabClusterAgentSelector, R> selection);

    Instant createdAt();

    @Nullable Integer deploymentResourceVersion();

    String desiredState();

    Instant desiredStateUpdatedAt();

    String devfile();

    @Nullable String devfilePath();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.8")
    String devfileRef();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.8")
    @Nullable String devfileWebUrl();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    String editor();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean forceIncludeAllResources();

    String id();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.9")
    int maxHoursBeforeTermination();

    String name();

    String namespace();

    String processedDevfile();

    String projectId();

    String projectRef();

    @Nullable Instant respondedToAgentAt();

    Instant updatedAt();

    String url();

    <R extends @Nullable Object> R user(Function<GitLabUserCoreSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workspaceVariables(
            Paging paging, Function<GitLabWorkspaceVariableSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int workspacesAgentConfigVersion();
}
