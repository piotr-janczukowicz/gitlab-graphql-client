package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpdateNamespacePackageSettingsPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUpdateNamespacePackageSettingsPayloadSelectorImpl
        implements GitLabUpdateNamespacePackageSettingsPayloadSelector {

    private final Cursor cursor;

    GitLabUpdateNamespacePackageSettingsPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R packageSettings(
            final Function<GitLabPackageSettingsSelector, R> selection) {
        return cursor.object("packageSettings", child -> selection.apply(new GitLabPackageSettingsSelectorImpl(child)));
    }
}
