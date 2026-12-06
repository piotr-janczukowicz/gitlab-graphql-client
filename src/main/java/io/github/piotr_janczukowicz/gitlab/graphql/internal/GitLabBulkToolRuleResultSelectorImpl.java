package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBulkToolRuleResultSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabBulkToolRuleResultSelectorImpl implements GitLabBulkToolRuleResultSelector {

    private final Cursor cursor;

    GitLabBulkToolRuleResultSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public String toolId() {
        return cursor.requiredScalar("toolId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R toolRule(final Function<GitLabAiToolRuleSelector, R> selection) {
        return cursor.object("toolRule", child -> selection.apply(new GitLabAiToolRuleSelectorImpl(child)));
    }
}
