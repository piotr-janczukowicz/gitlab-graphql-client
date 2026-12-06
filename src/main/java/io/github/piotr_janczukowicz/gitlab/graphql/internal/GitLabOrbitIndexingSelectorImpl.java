package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingAreaSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingProjectsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitIndexingSelectorImpl implements GitLabOrbitIndexingSelector {

    private final Cursor cursor;

    GitLabOrbitIndexingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> areas(final Function<GitLabOrbitIndexingAreaSelector, R> selection) {
        return cursor.list("areas", child -> selection.apply(new GitLabOrbitIndexingAreaSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant lastCompletedAt() {
        return cursor.scalar("lastCompletedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R projects(
            final Function<GitLabOrbitIndexingProjectsSelector, R> selection) {
        return cursor.object("projects", child -> selection.apply(new GitLabOrbitIndexingProjectsSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabOrbitIndexingState state() {
        return cursor.scalar(
                "state", LeafType.ofEnum(GitLabOrbitIndexingState::of, GitLabOrbitIndexingState.NOT_STARTED));
    }
}
