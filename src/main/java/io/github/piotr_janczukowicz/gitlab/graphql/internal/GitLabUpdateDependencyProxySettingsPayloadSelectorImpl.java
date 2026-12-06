package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxySettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpdateDependencyProxySettingsPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUpdateDependencyProxySettingsPayloadSelectorImpl
        implements GitLabUpdateDependencyProxySettingsPayloadSelector {

    private final Cursor cursor;

    GitLabUpdateDependencyProxySettingsPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dependencyProxySetting(
            final Function<GitLabDependencyProxySettingSelector, R> selection) {
        return cursor.object(
                "dependencyProxySetting",
                child -> selection.apply(new GitLabDependencyProxySettingSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
