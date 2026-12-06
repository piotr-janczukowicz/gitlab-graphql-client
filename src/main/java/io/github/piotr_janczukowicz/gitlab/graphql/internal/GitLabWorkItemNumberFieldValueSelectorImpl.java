package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemNumberFieldValueSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemNumberFieldValueSelectorImpl implements GitLabWorkItemNumberFieldValueSelector {

    private final Cursor cursor;

    GitLabWorkItemNumberFieldValueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R customField(final Function<GitLabCustomFieldSelector, R> selection) {
        return cursor.requiredObject("customField", child -> selection.apply(new GitLabCustomFieldSelectorImpl(child)));
    }

    @Override
    public @Nullable Double value() {
        return cursor.scalar("value", LeafType.FLOAT);
    }
}
