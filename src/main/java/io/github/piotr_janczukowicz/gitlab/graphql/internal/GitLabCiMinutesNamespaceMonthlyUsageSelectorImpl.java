package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiMinutesNamespaceMonthlyUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiMinutesProjectMonthlyUsageSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiMinutesNamespaceMonthlyUsageSelectorImpl implements GitLabCiMinutesNamespaceMonthlyUsageSelector {

    private final Cursor cursor;

    GitLabCiMinutesNamespaceMonthlyUsageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer minutes() {
        return cursor.scalar("minutes", LeafType.INT);
    }

    @Override
    public @Nullable String month() {
        return cursor.scalar("month", LeafType.STRING);
    }

    @Override
    public @Nullable LocalDate monthIso8601() {
        return cursor.scalar("monthIso8601", LeafType.LOCAL_DATE);
    }

    @Deprecated(since = "19.1")
    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging, final Function<GitLabCiMinutesProjectMonthlyUsageSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "projects",
                child -> selection.apply(new GitLabCiMinutesProjectMonthlyUsageSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable Integer sharedRunnersDuration() {
        return cursor.scalar("sharedRunnersDuration", LeafType.INT);
    }
}
