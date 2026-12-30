package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryRuleCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundarySummarySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiModelBoundarySummarySelectorImpl implements GitLabAiModelBoundarySummarySelector {

    private final Cursor cursor;

    GitLabAiModelBoundarySummarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int allowed() {
        return cursor.requiredScalar("allowed", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> blockedByRule(
            final Function<GitLabAiModelBoundaryRuleCountSelector, R> selection) {
        return cursor.requiredList(
                "blockedByRule", child -> selection.apply(new GitLabAiModelBoundaryRuleCountSelectorImpl(child)));
    }

    @Override
    public int total() {
        return cursor.requiredScalar("total", LeafType.INT);
    }
}
