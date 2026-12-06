package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComparedSecurityReportFindingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComparedSecurityReportSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabComparedSecurityReportSelectorImpl implements GitLabComparedSecurityReportSelector {

    private final Cursor cursor;

    GitLabComparedSecurityReportSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> added(
            final Function<GitLabComparedSecurityReportFindingSelector, R> selection) {
        return cursor.list(
                "added", child -> selection.apply(new GitLabComparedSecurityReportFindingSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant baseReportCreatedAt() {
        return cursor.scalar("baseReportCreatedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Boolean baseReportOutOfDate() {
        return cursor.scalar("baseReportOutOfDate", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> fixed(
            final Function<GitLabComparedSecurityReportFindingSelector, R> selection) {
        return cursor.list(
                "fixed", child -> selection.apply(new GitLabComparedSecurityReportFindingSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant headReportCreatedAt() {
        return cursor.scalar("headReportCreatedAt", LeafType.INSTANT);
    }
}
