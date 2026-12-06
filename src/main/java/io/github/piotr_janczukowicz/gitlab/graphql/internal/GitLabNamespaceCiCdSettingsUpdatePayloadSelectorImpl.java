package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceCiCdSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceCiCdSettingsUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabNamespaceCiCdSettingsUpdatePayloadSelectorImpl
        implements GitLabNamespaceCiCdSettingsUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabNamespaceCiCdSettingsUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R ciCdSettings(
            final Function<GitLabNamespaceCiCdSettingSelector, R> selection) {
        return cursor.requiredObject(
                "ciCdSettings", child -> selection.apply(new GitLabNamespaceCiCdSettingSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
