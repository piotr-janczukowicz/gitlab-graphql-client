package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceToolCallsByRiskSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceToolCallsRiskSliceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiGovernanceToolCallsByRiskSelectorImpl implements GitLabAiGovernanceToolCallsByRiskSelector {

    private final Cursor cursor;

    GitLabAiGovernanceToolCallsByRiskSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean approximate() {
        return cursor.requiredScalar("approximate", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> slices(
            final Function<GitLabAiGovernanceToolCallsRiskSliceSelector, R> selection) {
        return cursor.requiredList(
                "slices", child -> selection.apply(new GitLabAiGovernanceToolCallsRiskSliceSelectorImpl(child)));
    }

    @Override
    public int total() {
        return cursor.requiredScalar("total", LeafType.INT);
    }
}
