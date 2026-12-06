package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRiskFactorsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityAverageScoreFactorSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabRiskFactorsSelectorImpl implements GitLabRiskFactorsSelector {

    private final Cursor cursor;

    GitLabRiskFactorsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R vulnerabilitiesAverageScore(
            final Function<GitLabVulnerabilityAverageScoreFactorSelector, R> selection) {
        return cursor.object(
                "vulnerabilitiesAverageScore",
                child -> selection.apply(new GitLabVulnerabilityAverageScoreFactorSelectorImpl(child)));
    }
}
