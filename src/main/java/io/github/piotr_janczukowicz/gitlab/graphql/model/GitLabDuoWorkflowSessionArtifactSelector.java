package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDuoWorkflowSessionArtifactSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String agentType();

    <R extends @Nullable Object> Connection<R> auditEvents(
            Paging paging, Function<GitLabAiAuditEventSelector, R> selection);

    int auditEventsCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Double creditsUsed();

    @Nullable String downloadPath();

    String id();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R triggeredBy(Function<GitLabUserCoreSelector, R> selection);

    @Nullable String webPath();

    Instant workflowCreatedAt();

    String workflowDefinition();
}
