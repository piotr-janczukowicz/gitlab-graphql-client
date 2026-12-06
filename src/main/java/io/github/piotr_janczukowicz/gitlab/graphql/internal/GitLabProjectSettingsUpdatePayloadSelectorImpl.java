package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSettingsUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectSettingsUpdatePayloadSelectorImpl implements GitLabProjectSettingsUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabProjectSettingsUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> R projectSettings(final Function<GitLabProjectSettingSelector, R> selection) {
        return cursor.requiredObject(
                "projectSettings", child -> selection.apply(new GitLabProjectSettingSelectorImpl(child)));
    }
}
