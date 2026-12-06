package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleBlockageReasonSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalScanResultPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabApprovalRuleSelectorImpl implements GitLabApprovalRuleSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabApprovalRuleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean allowMergeWhenInvalid() {
        return cursor.scalar("allowMergeWhenInvalid", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer approvalsRequired() {
        return cursor.scalar("approvalsRequired", LeafType.INT);
    }

    @Override
    public @Nullable Boolean approved() {
        return cursor.scalar("approved", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> approvedBy(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "approvedBy",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R blockageReason(
            final Function<GitLabApprovalRuleBlockageReasonSelector, R> selection) {
        return cursor.object(
                "blockageReason", child -> selection.apply(new GitLabApprovalRuleBlockageReasonSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> commentedBy(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "commentedBy",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Boolean containsHiddenGroups() {
        return cursor.scalar("containsHiddenGroups", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> eligibleApprovers(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.list("eligibleApprovers", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groups(
            final Paging paging, final Function<GitLabGroupSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "groups",
                child -> selection.apply(new GitLabGroupSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean invalid() {
        return cursor.scalar("invalid", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean overridden() {
        return cursor.scalar("overridden", LeafType.BOOLEAN);
    }

    @Override
    public List<String> patterns() {
        return cursor.scalarList("patterns", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> scanResultPolicies(
            final Function<GitLabApprovalScanResultPolicySelector, R> selection) {
        return cursor.list(
                "scanResultPolicies", child -> selection.apply(new GitLabApprovalScanResultPolicySelectorImpl(child)));
    }

    @Override
    public @Nullable String section() {
        return cursor.scalar("section", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sourceRule(
            final Function<GitLabApprovalRuleSelector, R> selection) {
        return cursor.object("sourceRule", child -> selection.apply(new GitLabApprovalRuleSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabApprovalRuleType type() {
        return cursor.scalar("type", LeafType.ofEnum(GitLabApprovalRuleType::of, GitLabApprovalRuleType.REGULAR));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> users(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "users",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }
}
