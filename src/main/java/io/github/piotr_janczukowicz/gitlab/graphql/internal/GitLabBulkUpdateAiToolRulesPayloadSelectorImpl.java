package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBulkToolRuleResultSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBulkUpdateAiToolRulesPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabBulkUpdateAiToolRulesPayloadSelectorImpl implements GitLabBulkUpdateAiToolRulesPayloadSelector {

    private final Cursor cursor;

    GitLabBulkUpdateAiToolRulesPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> List<R> results(final Function<GitLabBulkToolRuleResultSelector, R> selection) {
        return cursor.requiredList(
                "results", child -> selection.apply(new GitLabBulkToolRuleResultSelectorImpl(child)));
    }
}
