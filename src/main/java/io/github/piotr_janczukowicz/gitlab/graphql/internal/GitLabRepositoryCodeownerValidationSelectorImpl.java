package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryCodeownerErrorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryCodeownerValidationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabRepositoryCodeownerValidationSelectorImpl implements GitLabRepositoryCodeownerValidationSelector {

    private final Cursor cursor;

    GitLabRepositoryCodeownerValidationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int total() {
        return cursor.requiredScalar("total", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> validationErrors(
            final Function<GitLabRepositoryCodeownerErrorSelector, R> selection) {
        return cursor.requiredList(
                "validationErrors", child -> selection.apply(new GitLabRepositoryCodeownerErrorSelectorImpl(child)));
    }
}
