package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitDiscoveryCardExperimentContextSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitDiscoveryCardSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitDiscoveryCardSelectorImpl implements GitLabOrbitDiscoveryCardSelector {

    private final Cursor cursor;

    GitLabOrbitDiscoveryCardSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R experimentContext(
            final Function<GitLabOrbitDiscoveryCardExperimentContextSelector, R> selection) {
        return cursor.object(
                "experimentContext",
                child -> selection.apply(new GitLabOrbitDiscoveryCardExperimentContextSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean show() {
        return cursor.scalar("show", LeafType.BOOLEAN);
    }
}
