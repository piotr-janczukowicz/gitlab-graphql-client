package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpdateAiToolRulePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUpdateAiToolRulePayloadSelectorImpl implements GitLabUpdateAiToolRulePayloadSelector {

    private final Cursor cursor;

    GitLabUpdateAiToolRulePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R toolRule(final Function<GitLabAiToolRuleSelector, R> selection) {
        return cursor.object("toolRule", child -> selection.apply(new GitLabAiToolRuleSelectorImpl(child)));
    }
}
