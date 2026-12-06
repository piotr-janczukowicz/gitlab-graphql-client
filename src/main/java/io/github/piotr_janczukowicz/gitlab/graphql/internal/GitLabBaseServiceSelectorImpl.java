package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBaseServiceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabServiceType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabBaseServiceSelectorImpl implements GitLabBaseServiceSelector {

    private final Cursor cursor;

    GitLabBaseServiceSelectorImpl(final Cursor cursor) {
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
}
