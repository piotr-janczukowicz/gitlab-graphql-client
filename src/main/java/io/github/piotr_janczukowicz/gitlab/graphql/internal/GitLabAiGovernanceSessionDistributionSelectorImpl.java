package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionDistributionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionDistributionSliceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiGovernanceSessionDistributionSelectorImpl implements GitLabAiGovernanceSessionDistributionSelector {

    private final Cursor cursor;

    GitLabAiGovernanceSessionDistributionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> slices(
            final Function<GitLabAiGovernanceSessionDistributionSliceSelector, R> selection) {
        return cursor.requiredList(
                "slices", child -> selection.apply(new GitLabAiGovernanceSessionDistributionSliceSelectorImpl(child)));
    }

    @Override
    public int totalDevelopers() {
        return cursor.requiredScalar("totalDevelopers", LeafType.INT);
    }

    @Override
    public int totalSessions() {
        return cursor.requiredScalar("totalSessions", LeafType.INT);
    }
}
