package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCiJobTokenScopeAllowlistEntrySelector {

    <R extends @Nullable Object> @Nullable R addedBy(Function<GitLabUserCoreSelector, R> selection);

    @Nullable Boolean autopopulated();

    Instant createdAt();

    @Nullable Boolean defaultPermissions();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.0")
    @Nullable String direction();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<GitLabCiJobTokenScopePolicies> jobTokenPolicies();

    <R extends @Nullable Object> R sourceProject(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R target(Function<GitLabCiJobTokenScopeTargetSelector, R> selection);
}
