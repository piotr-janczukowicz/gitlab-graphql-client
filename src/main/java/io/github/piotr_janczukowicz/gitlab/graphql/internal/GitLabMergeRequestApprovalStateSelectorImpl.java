package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestApprovalStateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestApprovalStateSelectorImpl implements GitLabMergeRequestApprovalStateSelector {

    private final Cursor cursor;

    GitLabMergeRequestApprovalStateSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean approvalRulesOverwritten() {
        return cursor.scalar("approvalRulesOverwritten", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> invalidApproversRules(
            final Function<GitLabApprovalRuleSelector, R> selection) {
        return cursor.list(
                "invalidApproversRules", child -> selection.apply(new GitLabApprovalRuleSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> rules(final Function<GitLabApprovalRuleSelector, R> selection) {
        return cursor.list("rules", child -> selection.apply(new GitLabApprovalRuleSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> suggestedApprovers(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "suggestedApprovers",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
