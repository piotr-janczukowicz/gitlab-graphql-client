package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDetailedStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemRelatedBranchSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemRelatedBranchSelectorImpl implements GitLabWorkItemRelatedBranchSelector {

    private final Cursor cursor;

    GitLabWorkItemRelatedBranchSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String comparePath() {
        return cursor.scalar("comparePath", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pipelineStatus(
            final Function<GitLabDetailedStatusSelector, R> selection) {
        return cursor.object("pipelineStatus", child -> selection.apply(new GitLabDetailedStatusSelectorImpl(child)));
    }
}
