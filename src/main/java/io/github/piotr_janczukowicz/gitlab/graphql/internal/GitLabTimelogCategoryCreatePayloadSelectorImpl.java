package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeTrackingTimelogCategorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogCategoryCreatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTimelogCategoryCreatePayloadSelectorImpl implements GitLabTimelogCategoryCreatePayloadSelector {

    private final Cursor cursor;

    GitLabTimelogCategoryCreatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R timelogCategory(
            final Function<GitLabTimeTrackingTimelogCategorySelector, R> selection) {
        return cursor.object(
                "timelogCategory", child -> selection.apply(new GitLabTimeTrackingTimelogCategorySelectorImpl(child)));
    }
}
