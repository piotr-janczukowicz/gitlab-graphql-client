package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBranchProtectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPushAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnprotectAccessLevelSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabBranchProtectionSelectorImpl implements GitLabBranchProtectionSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabBranchProtectionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean allowForcePush() {
        return cursor.requiredScalar("allowForcePush", LeafType.BOOLEAN);
    }

    @Override
    public boolean codeOwnerApprovalRequired() {
        return cursor.requiredScalar("codeOwnerApprovalRequired", LeafType.BOOLEAN);
    }

    @Override
    public boolean isGroupLevel() {
        return cursor.requiredScalar("isGroupLevel", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> mergeAccessLevels(
            final Paging paging, final Function<GitLabMergeAccessLevelSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "mergeAccessLevels",
                child -> selection.apply(new GitLabMergeAccessLevelSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public boolean modificationBlockedByPolicy() {
        return cursor.requiredScalar("modificationBlockedByPolicy", LeafType.BOOLEAN);
    }

    @Override
    public boolean protectedFromPushBySecurityPolicy() {
        return cursor.requiredScalar("protectedFromPushBySecurityPolicy", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pushAccessLevels(
            final Paging paging, final Function<GitLabPushAccessLevelSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "pushAccessLevels",
                child -> selection.apply(new GitLabPushAccessLevelSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> unprotectAccessLevels(
            final Paging paging, final Function<GitLabUnprotectAccessLevelSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "unprotectAccessLevels",
                child -> selection.apply(new GitLabUnprotectAccessLevelSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public boolean warnModificationBlockedByPolicy() {
        return cursor.requiredScalar("warnModificationBlockedByPolicy", LeafType.BOOLEAN);
    }

    @Override
    public boolean warnProtectedFromPushBySecurityPolicy() {
        return cursor.requiredScalar("warnProtectedFromPushBySecurityPolicy", LeafType.BOOLEAN);
    }
}
