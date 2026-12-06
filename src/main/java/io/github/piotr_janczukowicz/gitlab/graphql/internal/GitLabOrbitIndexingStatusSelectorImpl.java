package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingDomainSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingPhase;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingProjectsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitIndexingStatusSelectorImpl implements GitLabOrbitIndexingStatusSelector {

    private final Cursor cursor;

    GitLabOrbitIndexingStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> domains(
            final Function<GitLabOrbitIndexingDomainSelector, R> selection) {
        return cursor.list("domains", child -> selection.apply(new GitLabOrbitIndexingDomainSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabOrbitIndexingPhase phase() {
        return cursor.scalar(
                "phase", LeafType.ofEnum(GitLabOrbitIndexingPhase::of, GitLabOrbitIndexingPhase.NOT_STARTED));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R projects(
            final Function<GitLabOrbitIndexingProjectsSelector, R> selection) {
        return cursor.object("projects", child -> selection.apply(new GitLabOrbitIndexingProjectsSelectorImpl(child)));
    }
}
