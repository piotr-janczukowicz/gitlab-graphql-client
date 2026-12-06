package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBusinessLogicConfigurationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabBusinessLogicConfigurationSelectorImpl implements GitLabBusinessLogicConfigurationSelector {

    private final Cursor cursor;

    GitLabBusinessLogicConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean postReviewThreads() {
        return cursor.scalar("postReviewThreads", LeafType.BOOLEAN);
    }
}
