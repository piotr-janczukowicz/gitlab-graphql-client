package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceToolCallSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceToolCallsByRiskSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceToolCallsReportSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiGovernanceToolCallsReportSelectorImpl implements GitLabAiGovernanceToolCallsReportSelector {

    private final Cursor cursor;

    GitLabAiGovernanceToolCallsReportSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean approximate() {
        return cursor.requiredScalar("approximate", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R byRisk(
            final Function<GitLabAiGovernanceToolCallsByRiskSelector, R> selection) {
        return cursor.object(
                "byRisk", child -> selection.apply(new GitLabAiGovernanceToolCallsByRiskSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> nodes(final Function<GitLabAiGovernanceToolCallSelector, R> selection) {
        return cursor.requiredList(
                "nodes", child -> selection.apply(new GitLabAiGovernanceToolCallSelectorImpl(child)));
    }
}
