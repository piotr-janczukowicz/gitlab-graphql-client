package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPipelineExecutionSchedulePolicySelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean csp();

    String description();

    String editPath();

    boolean enabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String id();

    String name();

    String policyBlobFilePath();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String policyConfigurationId();

    <R extends @Nullable Object> @Nullable R policyScope(Function<GitLabPolicyScopeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> schedulePipelines(
            Paging paging, Function<GitLabPolicySchedulePipelineSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer scheduleTimeWindowSeconds();

    <R extends @Nullable Object> R source(Function<GitLabSecurityPolicySourceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> upcomingSchedules(
            Paging paging, Function<GitLabPipelineExecutionProjectScheduleSelector, R> selection);

    Instant updatedAt();

    List<String> warnings();

    String yaml();
}
