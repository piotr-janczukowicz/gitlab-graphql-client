package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDateFieldValueSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemDateFieldValueSelectorImpl implements GitLabWorkItemDateFieldValueSelector {

    private final Cursor cursor;

    GitLabWorkItemDateFieldValueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R customField(final Function<GitLabCustomFieldSelector, R> selection) {
        return cursor.requiredObject("customField", child -> selection.apply(new GitLabCustomFieldSelectorImpl(child)));
    }

    @Override
    public @Nullable LocalDate value() {
        return cursor.scalar("value", LeafType.LOCAL_DATE);
    }
}
