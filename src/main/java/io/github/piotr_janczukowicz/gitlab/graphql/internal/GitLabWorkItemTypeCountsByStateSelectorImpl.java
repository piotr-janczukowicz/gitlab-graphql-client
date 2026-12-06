package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStateCountsTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeCountsByStateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemTypeCountsByStateSelectorImpl implements GitLabWorkItemTypeCountsByStateSelector {

    private final Cursor cursor;

    GitLabWorkItemTypeCountsByStateSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R countsByState(
            final Function<GitLabWorkItemStateCountsTypeSelector, R> selection) {
        return cursor.requiredObject(
                "countsByState", child -> selection.apply(new GitLabWorkItemStateCountsTypeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R workItemType(final Function<GitLabWorkItemTypeSelector, R> selection) {
        return cursor.requiredObject(
                "workItemType", child -> selection.apply(new GitLabWorkItemTypeSelectorImpl(child)));
    }
}
