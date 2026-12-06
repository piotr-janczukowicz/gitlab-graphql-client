package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalProjectRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBranchProtectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBranchRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExternalStatusCheckSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSquashOptionSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabBranchRuleSelectorImpl implements GitLabBranchRuleSelector {

    private final Cursor cursor;

    GitLabBranchRuleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> approvalRules(
            final Paging paging, final Function<GitLabApprovalProjectRuleSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "approvalRules",
                child -> selection.apply(new GitLabApprovalProjectRuleSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R branchProtection(
            final Function<GitLabBranchProtectionSelector, R> selection) {
        return cursor.object(
                "branchProtection", child -> selection.apply(new GitLabBranchProtectionSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> externalStatusChecks(
            final Paging paging, final Function<GitLabExternalStatusCheckSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "externalStatusChecks",
                child -> selection.apply(new GitLabExternalStatusCheckSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }

    @Override
    public boolean isDefault() {
        return cursor.requiredScalar("isDefault", LeafType.BOOLEAN);
    }

    @Override
    public boolean isGroupLevel() {
        return cursor.requiredScalar("isGroupLevel", LeafType.BOOLEAN);
    }

    @Override
    public boolean isProtected() {
        return cursor.requiredScalar("isProtected", LeafType.BOOLEAN);
    }

    @Override
    public int matchingBranchesCount() {
        return cursor.requiredScalar("matchingBranchesCount", LeafType.INT);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R squashOption(
            final Function<GitLabSquashOptionSelector, R> selection) {
        return cursor.object("squashOption", child -> selection.apply(new GitLabSquashOptionSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }
}
