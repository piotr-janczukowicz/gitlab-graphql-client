package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComparedSecurityReportSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFindingReportsComparerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFindingReportsComparerStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabFindingReportsComparerSelectorImpl implements GitLabFindingReportsComparerSelector {

    private final Cursor cursor;

    GitLabFindingReportsComparerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R report(
            final Function<GitLabComparedSecurityReportSelector, R> selection) {
        return cursor.object("report", child -> selection.apply(new GitLabComparedSecurityReportSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabFindingReportsComparerStatus status() {
        return cursor.scalar(
                "status",
                LeafType.ofEnum(GitLabFindingReportsComparerStatus::of, GitLabFindingReportsComparerStatus.PARSED));
    }

    @Override
    public @Nullable String statusReason() {
        return cursor.scalar("statusReason", LeafType.STRING);
    }
}
