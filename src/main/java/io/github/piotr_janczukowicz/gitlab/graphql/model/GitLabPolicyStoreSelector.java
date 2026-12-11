package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabPolicyStoreSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> actions(Function<GitLabPolicyStoreActionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R impact(
            GitLabPolicyStoreImpactFilter filter, Function<GitLabGovernPolicyImpactSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R impact(Function<GitLabGovernPolicyImpactSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> policies(
            Paging paging, GitLabPolicyStorePoliciesFilter filter, Function<GitLabGovernPolicySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> policies(
            Paging paging, Function<GitLabGovernPolicySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> policyEvaluations(
            Paging paging,
            GitLabPolicyStorePolicyEvaluationsFilter filter,
            Function<GitLabGovernPolicyEvaluationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> policyEvaluations(
            Paging paging, Function<GitLabGovernPolicyEvaluationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> rules(Function<GitLabPolicyStoreRuleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> toolCallPresets(
            Function<GitLabPolicyStoreToolCallPresetSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> triggers(Function<GitLabPolicyStoreTriggerSelector, R> selection);
}
