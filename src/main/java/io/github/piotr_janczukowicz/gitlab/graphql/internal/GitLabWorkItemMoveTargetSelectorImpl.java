package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemMoveTargetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemMoveTargetSelectorImpl implements GitLabWorkItemMoveTargetSelector {

    private final Cursor cursor;

    GitLabWorkItemMoveTargetSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R sourceType(final Function<GitLabWorkItemTypeSelector, R> selection) {
        return cursor.requiredObject("sourceType", child -> selection.apply(new GitLabWorkItemTypeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R suggestedTargetType(
            final Function<GitLabWorkItemTypeSelector, R> selection) {
        return cursor.object(
                "suggestedTargetType", child -> selection.apply(new GitLabWorkItemTypeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> validTargetTypes(
            final Function<GitLabWorkItemTypeSelector, R> selection) {
        return cursor.requiredList(
                "validTargetTypes", child -> selection.apply(new GitLabWorkItemTypeSelectorImpl(child)));
    }
}
