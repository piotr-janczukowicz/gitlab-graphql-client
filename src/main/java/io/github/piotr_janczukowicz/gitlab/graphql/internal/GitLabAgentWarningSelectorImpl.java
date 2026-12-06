package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentVersionWarningSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentWarningSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAgentWarningSelectorImpl implements GitLabAgentWarningSelector {

    private final Cursor cursor;

    GitLabAgentWarningSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R version(
            final Function<GitLabAgentVersionWarningSelector, R> selection) {
        return cursor.object("version", child -> selection.apply(new GitLabAgentVersionWarningSelectorImpl(child)));
    }
}
