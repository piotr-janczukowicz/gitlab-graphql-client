package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalProjectRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabApprovalProjectRuleSelectorImpl implements GitLabApprovalProjectRuleSelector {

    private final Cursor cursor;

    GitLabApprovalProjectRuleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer approvalsRequired() {
        return cursor.scalar("approvalsRequired", LeafType.INT);
    }

    @Override
    public @Nullable Double coverageMinimumThreshold() {
        return cursor.scalar("coverageMinimumThreshold", LeafType.FLOAT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> eligibleApprovers(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "eligibleApprovers",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabApprovalRuleType type() {
        return cursor.scalar("type", LeafType.ofEnum(GitLabApprovalRuleType::of, GitLabApprovalRuleType.REGULAR));
    }
}
