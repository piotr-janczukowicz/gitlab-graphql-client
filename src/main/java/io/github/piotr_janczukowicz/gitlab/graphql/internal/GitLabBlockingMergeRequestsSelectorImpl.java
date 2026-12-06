package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBlockingMergeRequestsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabBlockingMergeRequestsSelectorImpl implements GitLabBlockingMergeRequestsSelector {

    private final Cursor cursor;

    GitLabBlockingMergeRequestsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int hiddenCount() {
        return cursor.requiredScalar("hiddenCount", LeafType.INT);
    }

    @Override
    public int totalCount() {
        return cursor.requiredScalar("totalCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> visibleMergeRequests(
            final Function<GitLabMergeRequestSelector, R> selection) {
        return cursor.list("visibleMergeRequests", child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)));
    }
}
