package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralVersionSelectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralVersionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralVersionSelectionSelectorImpl implements GitLabArtifactCentralVersionSelectionSelector {

    private final Cursor cursor;

    GitLabArtifactCentralVersionSelectionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean hasMore() {
        return cursor.requiredScalar("hasMore", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> nodes(
            final Function<GitLabArtifactCentralVersionSelector, R> selection) {
        return cursor.requiredList(
                "nodes", child -> selection.apply(new GitLabArtifactCentralVersionSelectorImpl(child)));
    }
}
