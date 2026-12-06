package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerReportGenerationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerReportSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCodequalityReportsComparerSelectorImpl implements GitLabCodequalityReportsComparerSelector {

    private final Cursor cursor;

    GitLabCodequalityReportsComparerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R report(
            final Function<GitLabCodequalityReportsComparerReportSelector, R> selection) {
        return cursor.object(
                "report", child -> selection.apply(new GitLabCodequalityReportsComparerReportSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabCodequalityReportsComparerReportGenerationStatus status() {
        return cursor.scalar(
                "status",
                LeafType.ofEnum(
                        GitLabCodequalityReportsComparerReportGenerationStatus::of,
                        GitLabCodequalityReportsComparerReportGenerationStatus.PARSED));
    }
}
