package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeDepthLimitReachedByTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemTypeDepthLimitReachedByTypeSelectorImpl
        implements GitLabWorkItemTypeDepthLimitReachedByTypeSelector {

    private final Cursor cursor;

    GitLabWorkItemTypeDepthLimitReachedByTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean depthLimitReached() {
        return cursor.requiredScalar("depthLimitReached", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R workItemType(final Function<GitLabWorkItemTypeSelector, R> selection) {
        return cursor.requiredObject(
                "workItemType", child -> selection.apply(new GitLabWorkItemTypeSelectorImpl(child)));
    }
}
