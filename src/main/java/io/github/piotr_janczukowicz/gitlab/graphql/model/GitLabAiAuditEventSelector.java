package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiAuditEventSelector {

    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> complianceViolations(
            Function<GitLabProjectComplianceViolationSelector, R> selection);

    Instant createdAt();

    @Nullable GitLabJson details();

    @Nullable String eventName();

    <R extends @Nullable Object> @Nullable R humanAuthor(Function<GitLabUserCoreSelector, R> selection);

    String id();

    @Nullable String ipAddress();

    @Nullable String sessionId();

    @Nullable String workflowId();
}
