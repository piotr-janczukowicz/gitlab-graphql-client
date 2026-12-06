package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBranchRuleDeletePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBranchRuleSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabBranchRuleDeletePayloadSelectorImpl implements GitLabBranchRuleDeletePayloadSelector {

    private final Cursor cursor;

    GitLabBranchRuleDeletePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R branchRule(final Function<GitLabBranchRuleSelector, R> selection) {
        return cursor.object("branchRule", child -> selection.apply(new GitLabBranchRuleSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
