package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectCiCdSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectCiCdSettingsUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectCiCdSettingsUpdatePayloadSelectorImpl
        implements GitLabProjectCiCdSettingsUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabProjectCiCdSettingsUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R ciCdSettings(final Function<GitLabProjectCiCdSettingSelector, R> selection) {
        return cursor.requiredObject(
                "ciCdSettings", child -> selection.apply(new GitLabProjectCiCdSettingSelectorImpl(child)));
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
