package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestCaseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestSuiteSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTestSuiteSelectorImpl implements GitLabTestSuiteSelector {

    private final Cursor cursor;

    GitLabTestSuiteSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer errorCount() {
        return cursor.scalar("errorCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer failedCount() {
        return cursor.scalar("failedCount", LeafType.INT);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable Integer skippedCount() {
        return cursor.scalar("skippedCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer successCount() {
        return cursor.scalar("successCount", LeafType.INT);
    }

    @Override
    public @Nullable String suiteError() {
        return cursor.scalar("suiteError", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> testCases(
            final Paging paging, final Function<GitLabTestCaseSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "testCases",
                child -> selection.apply(new GitLabTestCaseSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable Integer totalCount() {
        return cursor.scalar("totalCount", LeafType.INT);
    }

    @Override
    public @Nullable Double totalTime() {
        return cursor.scalar("totalTime", LeafType.FLOAT);
    }
}
