package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoSettingsUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoSettingsUpdatePayloadSelectorImpl implements GitLabDuoSettingsUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabDuoSettingsUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R duoSettings(final Function<GitLabDuoSettingsSelector, R> selection) {
        return cursor.requiredObject("duoSettings", child -> selection.apply(new GitLabDuoSettingsSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
