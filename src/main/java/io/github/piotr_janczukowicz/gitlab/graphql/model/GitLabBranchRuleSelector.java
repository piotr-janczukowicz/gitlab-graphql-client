package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabBranchRuleSelector {

    <R extends @Nullable Object> Connection<R> approvalRules(
            Paging paging, Function<GitLabApprovalProjectRuleSelector, R> selection);

    <R extends @Nullable Object> @Nullable R branchProtection(Function<GitLabBranchProtectionSelector, R> selection);

    @Nullable Instant createdAt();

    <R extends @Nullable Object> Connection<R> externalStatusChecks(
            Paging paging, Function<GitLabExternalStatusCheckSelector, R> selection);

    @Nullable String id();

    boolean isDefault();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean isGroupLevel();

    boolean isProtected();

    int matchingBranchesCount();

    String name();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R squashOption(Function<GitLabSquashOptionSelector, R> selection);

    @Nullable Instant updatedAt();
}
