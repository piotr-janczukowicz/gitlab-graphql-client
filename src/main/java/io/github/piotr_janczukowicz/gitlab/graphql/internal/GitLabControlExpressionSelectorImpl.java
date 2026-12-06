package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabControlExpressionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExpressionValueSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabControlExpressionSelectorImpl implements GitLabControlExpressionSelector {

    private final Cursor cursor;

    GitLabControlExpressionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R expression(final Function<GitLabExpressionValueSelector, R> selection) {
        return cursor.requiredObject(
                "expression", child -> selection.apply(new GitLabExpressionValueSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
