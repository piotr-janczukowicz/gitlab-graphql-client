package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleBlockageReasonKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleBlockageReasonSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabApprovalRuleBlockageReasonSelectorImpl implements GitLabApprovalRuleBlockageReasonSelector {

    private final Cursor cursor;

    GitLabApprovalRuleBlockageReasonSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double baseCoverage() {
        return cursor.scalar("baseCoverage", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double coverage() {
        return cursor.scalar("coverage", LeafType.FLOAT);
    }

    @Override
    public GitLabApprovalRuleBlockageReasonKind reason() {
        return cursor.requiredScalar(
                "reason",
                LeafType.ofEnum(
                        GitLabApprovalRuleBlockageReasonKind::of,
                        GitLabApprovalRuleBlockageReasonKind.BELOW_THRESHOLD));
    }

    @Override
    public @Nullable Double threshold() {
        return cursor.scalar("threshold", LeafType.FLOAT);
    }
}
