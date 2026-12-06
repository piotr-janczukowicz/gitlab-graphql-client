package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryValidationMessageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryValidationResultSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDapFactoryValidationResultSelectorImpl implements GitLabDapFactoryValidationResultSelector {

    private final Cursor cursor;

    GitLabDapFactoryValidationResultSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> errors(
            final Function<GitLabDapFactoryValidationMessageSelector, R> selection) {
        return cursor.requiredList(
                "errors", child -> selection.apply(new GitLabDapFactoryValidationMessageSelectorImpl(child)));
    }

    @Override
    public boolean valid() {
        return cursor.requiredScalar("valid", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> warnings(
            final Function<GitLabDapFactoryValidationMessageSelector, R> selection) {
        return cursor.requiredList(
                "warnings", child -> selection.apply(new GitLabDapFactoryValidationMessageSelectorImpl(child)));
    }
}
