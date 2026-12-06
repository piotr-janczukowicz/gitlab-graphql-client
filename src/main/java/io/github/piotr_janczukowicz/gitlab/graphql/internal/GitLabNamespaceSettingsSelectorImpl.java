package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabNamespaceSettingsSelectorImpl implements GitLabNamespaceSettingsSelector {

    private final Cursor cursor;

    GitLabNamespaceSettingsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String stepUpAuthRequiredOauthProvider() {
        return cursor.scalar("stepUpAuthRequiredOauthProvider", LeafType.STRING);
    }
}
