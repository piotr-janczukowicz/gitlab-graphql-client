package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitItemCountAreaSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitItemCountDomainSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitItemCountsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitItemCountsSelectorImpl implements GitLabOrbitItemCountsSelector {

    private final Cursor cursor;

    GitLabOrbitItemCountsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> areas(final Function<GitLabOrbitItemCountAreaSelector, R> selection) {
        return cursor.list("areas", child -> selection.apply(new GitLabOrbitItemCountAreaSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> domains(
            final Function<GitLabOrbitItemCountDomainSelector, R> selection) {
        return cursor.list("domains", child -> selection.apply(new GitLabOrbitItemCountDomainSelectorImpl(child)));
    }
}
