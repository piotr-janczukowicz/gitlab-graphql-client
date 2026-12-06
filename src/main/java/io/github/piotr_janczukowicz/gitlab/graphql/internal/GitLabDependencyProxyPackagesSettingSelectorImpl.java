package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxyPackagesSettingSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDependencyProxyPackagesSettingSelectorImpl implements GitLabDependencyProxyPackagesSettingSelector {

    private final Cursor cursor;

    GitLabDependencyProxyPackagesSettingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String mavenExternalRegistryUrl() {
        return cursor.scalar("mavenExternalRegistryUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String mavenExternalRegistryUsername() {
        return cursor.scalar("mavenExternalRegistryUsername", LeafType.STRING);
    }
}
