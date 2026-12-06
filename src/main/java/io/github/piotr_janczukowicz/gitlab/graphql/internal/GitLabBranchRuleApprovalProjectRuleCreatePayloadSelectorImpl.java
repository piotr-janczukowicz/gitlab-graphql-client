package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalProjectRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBranchRuleApprovalProjectRuleCreatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabBranchRuleApprovalProjectRuleCreatePayloadSelectorImpl
        implements GitLabBranchRuleApprovalProjectRuleCreatePayloadSelector {

    private final Cursor cursor;

    GitLabBranchRuleApprovalProjectRuleCreatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R approvalRule(
            final Function<GitLabApprovalProjectRuleSelector, R> selection) {
        return cursor.object(
                "approvalRule", child -> selection.apply(new GitLabApprovalProjectRuleSelectorImpl(child)));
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
