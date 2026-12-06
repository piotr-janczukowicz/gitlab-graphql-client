package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDuoWorkflowAgentPresenceSelector {

    @Nullable String agentCatalogWebPath();

    @Nullable String agentName();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R flowTrigger(Function<GitLabAiFlowTriggerTypeSelector, R> selection);

    String sessionId();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String sessionWebPath();

    @Nullable String sourceLink();

    @Nullable GitLabDuoWorkflowSourceType sourceType();

    @Nullable GitLabDuoWorkflowTriggerSource triggerSource();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> R userPermissions(
            Function<GitLabDuoWorkflowAgentPresencePermissionsSelector, R> selection);
}
