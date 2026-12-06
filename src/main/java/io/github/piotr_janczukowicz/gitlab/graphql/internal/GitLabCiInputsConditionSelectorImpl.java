package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsConditionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsValue;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiInputsConditionSelectorImpl implements GitLabCiInputsConditionSelector {

    private final Cursor cursor;

    GitLabCiInputsConditionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> children(final Function<GitLabCiInputsConditionSelector, R> selection) {
        return cursor.list("children", child -> selection.apply(new GitLabCiInputsConditionSelectorImpl(child)));
    }

    @Override
    public @Nullable String field() {
        return cursor.scalar("field", LeafType.STRING);
    }

    @Override
    public String operator() {
        return cursor.requiredScalar("operator", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabCiInputsValue value() {
        return cursor.scalar("value", LeafType.ofValueUnion(GitLabCiInputsValue.class, GitLabCiInputsValue.of("")));
    }
}
