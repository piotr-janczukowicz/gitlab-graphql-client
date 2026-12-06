package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitItemCountDomainSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitItemCountEntitySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitItemCountDomainSelectorImpl implements GitLabOrbitItemCountDomainSelector {

    private final Cursor cursor;

    GitLabOrbitItemCountDomainSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> entities(
            final Function<GitLabOrbitItemCountEntitySelector, R> selection) {
        return cursor.list("entities", child -> selection.apply(new GitLabOrbitItemCountEntitySelectorImpl(child)));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
