package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabSecurityPolicyTypeSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean csp();

    String description();

    String editPath();

    boolean enabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer linkedProjectsCount();

    String name();

    <R extends @Nullable Object> R policyAttributes(Function<GitLabPolicyAttributesUnionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String policyConfigurationId();

    <R extends @Nullable Object> @Nullable R policyScope(Function<GitLabPolicyScopeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> testRuns(
            Paging paging, Function<GitLabPolicyScheduleTestRunSelector, R> selection);

    @Nullable String type();

    Instant updatedAt();

    String yaml();
}
