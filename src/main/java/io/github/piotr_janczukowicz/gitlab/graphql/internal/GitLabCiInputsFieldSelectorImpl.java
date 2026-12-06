package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsValue;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabCiInputsFieldSelectorImpl implements GitLabCiInputsFieldSelector {

    private final Cursor cursor;

    GitLabCiInputsFieldSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabCiInputsValue value() {
        return cursor.scalar("value", LeafType.ofValueUnion(GitLabCiInputsValue.class, GitLabCiInputsValue.of("")));
    }
}
