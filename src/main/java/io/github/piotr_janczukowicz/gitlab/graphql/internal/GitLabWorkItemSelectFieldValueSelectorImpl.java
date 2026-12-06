package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldSelectOptionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelectFieldValueSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemSelectFieldValueSelectorImpl implements GitLabWorkItemSelectFieldValueSelector {

    private final Cursor cursor;

    GitLabWorkItemSelectFieldValueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R customField(final Function<GitLabCustomFieldSelector, R> selection) {
        return cursor.requiredObject("customField", child -> selection.apply(new GitLabCustomFieldSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> selectedOptions(
            final Function<GitLabCustomFieldSelectOptionSelector, R> selection) {
        return cursor.list(
                "selectedOptions", child -> selection.apply(new GitLabCustomFieldSelectOptionSelectorImpl(child)));
    }
}
