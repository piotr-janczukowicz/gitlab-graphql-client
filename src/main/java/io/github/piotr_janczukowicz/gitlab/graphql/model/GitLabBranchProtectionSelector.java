package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabBranchProtectionSelector {

    boolean allowForcePush();

    boolean codeOwnerApprovalRequired();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean isGroupLevel();

    <R extends @Nullable Object> Connection<R> mergeAccessLevels(
            Paging paging, Function<GitLabMergeAccessLevelSelector, R> selection);

    boolean modificationBlockedByPolicy();

    boolean protectedFromPushBySecurityPolicy();

    <R extends @Nullable Object> Connection<R> pushAccessLevels(
            Paging paging, Function<GitLabPushAccessLevelSelector, R> selection);

    <R extends @Nullable Object> Connection<R> unprotectAccessLevels(
            Paging paging, Function<GitLabUnprotectAccessLevelSelector, R> selection);

    boolean warnModificationBlockedByPolicy();

    boolean warnProtectedFromPushBySecurityPolicy();
}
