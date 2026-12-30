package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryRuleCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabAiModelBoundaryRuleCountSelectorImpl implements GitLabAiModelBoundaryRuleCountSelector {

    private final Cursor cursor;

    GitLabAiModelBoundaryRuleCountSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }

    @Override
    public String rule() {
        return cursor.requiredScalar("rule", LeafType.STRING);
    }
}
