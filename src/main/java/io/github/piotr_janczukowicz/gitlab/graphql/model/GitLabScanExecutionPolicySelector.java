package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabScanExecutionPolicySelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean csp();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> deprecatedProperties();

    String description();

    String editPath();

    boolean enabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String id();

    String name();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String policyConfigurationId();

    <R extends @Nullable Object> @Nullable R policyScope(Function<GitLabPolicyScopeSelector, R> selection);

    <R extends @Nullable Object> R source(Function<GitLabSecurityPolicySourceSelector, R> selection);

    Instant updatedAt();

    String yaml();
}
