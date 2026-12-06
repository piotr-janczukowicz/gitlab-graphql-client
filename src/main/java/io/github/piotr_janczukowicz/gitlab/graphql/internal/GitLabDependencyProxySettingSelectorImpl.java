package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxySettingSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDependencyProxySettingSelectorImpl implements GitLabDependencyProxySettingSelector {

    private final Cursor cursor;

    GitLabDependencyProxySettingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String identity() {
        return cursor.scalar("identity", LeafType.STRING);
    }
}
