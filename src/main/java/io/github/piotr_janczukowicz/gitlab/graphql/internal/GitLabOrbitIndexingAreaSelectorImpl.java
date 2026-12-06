package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingAreaSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitIndexingAreaSelectorImpl implements GitLabOrbitIndexingAreaSelector {

    private final Cursor cursor;

    GitLabOrbitIndexingAreaSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabOrbitIndexingState state() {
        return cursor.scalar(
                "state", LeafType.ofEnum(GitLabOrbitIndexingState::of, GitLabOrbitIndexingState.NOT_STARTED));
    }
}
