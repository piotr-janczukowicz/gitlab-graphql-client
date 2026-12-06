package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabApprovalRuleSelector {

    @Nullable Boolean allowMergeWhenInvalid();

    @Nullable Integer approvalsRequired();

    @Nullable Boolean approved();

    <R extends @Nullable Object> Connection<R> approvedBy(Paging paging, Function<GitLabUserCoreSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R blockageReason(
            Function<GitLabApprovalRuleBlockageReasonSelector, R> selection);

    <R extends @Nullable Object> Connection<R> commentedBy(
            Paging paging, Function<GitLabUserCoreSelector, R> selection);

    @Nullable Boolean containsHiddenGroups();

    <R extends @Nullable Object> List<R> eligibleApprovers(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> Connection<R> groups(Paging paging, Function<GitLabGroupSelector, R> selection);

    String id();

    @Nullable Boolean invalid();

    @Nullable String name();

    @Nullable Boolean overridden();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> patterns();

    <R extends @Nullable Object> List<R> scanResultPolicies(
            Function<GitLabApprovalScanResultPolicySelector, R> selection);

    @Nullable String section();

    <R extends @Nullable Object> @Nullable R sourceRule(Function<GitLabApprovalRuleSelector, R> selection);

    @Nullable GitLabApprovalRuleType type();

    <R extends @Nullable Object> Connection<R> users(Paging paging, Function<GitLabUserCoreSelector, R> selection);
}
