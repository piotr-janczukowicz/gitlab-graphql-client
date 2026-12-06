package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabServiceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabServiceType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabServiceSelectorImpl implements GitLabServiceSelector {

    private final Cursor cursor;

    GitLabServiceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean active() {
        return cursor.scalar("active", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabServiceType serviceType() {
        return cursor.scalar(
                "serviceType", LeafType.ofEnum(GitLabServiceType::of, GitLabServiceType.APPLE_APP_STORE_SERVICE));
    }

    @Override
    public @Nullable String type() {
        return cursor.scalar("type", LeafType.STRING);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitLabServiceSelector.class, type, selection);
    }
}
