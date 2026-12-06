package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRecentFailuresSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestCaseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestCaseStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTestCaseSelectorImpl implements GitLabTestCaseSelector {

    private final Cursor cursor;

    GitLabTestCaseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String attachmentUrl() {
        return cursor.scalar("attachmentUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String classname() {
        return cursor.scalar("classname", LeafType.STRING);
    }

    @Override
    public @Nullable Double executionTime() {
        return cursor.scalar("executionTime", LeafType.FLOAT);
    }

    @Override
    public @Nullable String file() {
        return cursor.scalar("file", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R recentFailures(
            final Function<GitLabRecentFailuresSelector, R> selection) {
        return cursor.object("recentFailures", child -> selection.apply(new GitLabRecentFailuresSelectorImpl(child)));
    }

    @Override
    public @Nullable String stackTrace() {
        return cursor.scalar("stackTrace", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabTestCaseStatus status() {
        return cursor.scalar("status", LeafType.ofEnum(GitLabTestCaseStatus::of, GitLabTestCaseStatus.ERROR));
    }

    @Override
    public @Nullable String systemOutput() {
        return cursor.scalar("systemOutput", LeafType.STRING);
    }
}
