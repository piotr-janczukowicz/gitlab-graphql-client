package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabSecurityPolicyLimitsSelector {

    <R extends @Nullable Object> R approval(Function<GitLabSecurityPolicyTypeLimitsSelector, R> selection);

    <R extends @Nullable Object> R pipelineExecution(Function<GitLabSecurityPolicyTypeLimitsSelector, R> selection);

    <R extends @Nullable Object> R scanExecution(Function<GitLabScanExecutionPolicyLimitsSelector, R> selection);

    <R extends @Nullable Object> R vulnerabilityManagement(
            Function<GitLabSecurityPolicyTypeLimitsSelector, R> selection);
}
