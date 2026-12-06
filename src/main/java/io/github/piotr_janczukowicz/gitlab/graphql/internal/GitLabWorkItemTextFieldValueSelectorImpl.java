package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTextFieldValueSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemTextFieldValueSelectorImpl implements GitLabWorkItemTextFieldValueSelector {

    private final Cursor cursor;

    GitLabWorkItemTextFieldValueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R customField(final Function<GitLabCustomFieldSelector, R> selection) {
        return cursor.requiredObject("customField", child -> selection.apply(new GitLabCustomFieldSelectorImpl(child)));
    }

    @Override
    public @Nullable String value() {
        return cursor.scalar("value", LeafType.STRING);
    }
}
